//! tunekit-core: pembangun perintah shell untuk TuneKit.
//! Semua fungsi HANYA membangun dan memvalidasi perintah — tidak mengeksekusi apa pun.
//! Eksekusi dilakukan di sisi Android melalui Shizuku.

pub const FORBIDDEN_TOKENS: &[&str] = &[
    "rm ",
    "rm\t",
    "mkfs",
    "dd ",
    "fastboot",
    "reboot",
    "shutdown",
    "halt",
    "flash_",
    "chmod 777 /",
    ":(){",
    "/dev/block",
    "mmcblk",
    "su -",
];

fn is_safe_value(s: &str) -> bool {
    !s.is_empty()
        && s.len() <= 256
        && s
            .chars()
            .all(|c| c.is_ascii_alphanumeric() || matches!(c, '.' | '_' | '/' | '-' | '+'))
}

fn fmt_scale(v: f32) -> String {
    if (v - v.round()).abs() < 0.01 {
        format!("{}", v.round() as i32)
    } else {
        format!("{v}")
    }
}

fn grab_kb(text: &str, label: &str) -> Option<u64> {
    let idx = text.find(label)?;
    let rest = &text[idx + label.len()..];
    let mut num = String::new();
    for c in rest.chars() {
        if c == ',' {
            continue;
        }
        if c.is_ascii_digit() {
            num.push(c);
        } else if num.is_empty() {
            continue;
        } else {
            break;
        }
    }
    num.parse::<u64>().ok()
}

fn finalize(
    cmd: String,
    risk: RiskLevel,
    restore: Option<&str>,
) -> Result<ShellCommand, TunekitError> {
    for t in FORBIDDEN_TOKENS {
        if cmd.contains(t) || restore.map(|r| r.contains(t)).unwrap_or(false) {
            return Err(TunekitError::Invalid {
                msg: format!("token terlarang terdeteksi: {t}"),
            });
        }
    }
    if let Some(r) = restore {
        if r.is_empty() || r.len() > 256 {
            return Err(TunekitError::Invalid {
                msg: "perintah restore tidak valid".into(),
            });
        }
    }
    Ok(ShellCommand {
        cmd,
        risk,
        confirm_required: risk == RiskLevel::Confirm,
        restore_cmd: restore.map(|s| s.to_string()),
    })
}

fn shell(cmd: String) -> Result<ShellCommand, TunekitError> {
    finalize(cmd, RiskLevel::Safe, None)
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, uniffi::Enum)]
pub enum RiskLevel {
    Safe,
    Confirm,
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, uniffi::Enum)]
pub enum Preset {
    Battery,
    Balanced,
    Performance,
    Game,
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct ShellCommand {
    pub cmd: String,
    pub risk: RiskLevel,
    pub confirm_required: bool,
    pub restore_cmd: Option<String>,
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct MemInfo {
    pub total_ram_kb: u64,
    pub free_ram_kb: u64,
    pub used_ram_kb: u64,
    pub buffers_kb: u64,
    pub cached_kb: u64,
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct ZramInfo {
    pub disk_size_bytes: u64,
    pub orig_data_bytes: u64,
    pub compr_data_bytes: u64,
    pub mem_used_bytes: u64,
}

#[derive(Debug, Clone, uniffi::Error)]
pub enum TunekitError {
    Invalid { msg: String },
}

impl std::fmt::Display for TunekitError {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        match self {
            TunekitError::Invalid { msg } => write!(f, "{msg}"),
        }
    }
}

impl std::error::Error for TunekitError {}

#[derive(uniffi::Object)]
pub struct TunekitCore;

#[uniffi::export]
impl TunekitCore {
    #[uniffi::constructor]
    pub fn new() -> Self {
        TunekitCore
    }

    /// Kembalikan thermal ke default (aman, tanpa override).
    pub fn build_thermal_reset(&self) -> Result<Vec<ShellCommand>, TunekitError> {
        Ok(vec![shell("cmd thermalservice override-status reset".into())?])
    }

    /// Override thermal (matikan throttling) — berisiko (panas), wajib konfirmasi.
    pub fn build_thermal_override_off(&self) -> Result<Vec<ShellCommand>, TunekitError> {
        Ok(vec![finalize(
            "cmd thermalservice override-status 0".into(),
            RiskLevel::Confirm,
            Some("cmd thermalservice override-status reset"),
        )?])
    }

    /// Paket perintah sesuai preset. Semua berisiko-tinggi sudah ditandai Confirm
    /// dan membawa perintah restore.
    pub fn build_preset(&self, preset: Preset) -> Result<Vec<ShellCommand>, TunekitError> {
        let mut v = Vec::new();
        match preset {
            Preset::Battery => {
                v.extend(self.build_thermal_reset()?);
                v.extend(self.build_low_power(true)?);
                v.extend(self.build_anim_scale(0.5, 0.5, 0.5)?);
            }
            Preset::Balanced => {
                v.extend(self.build_thermal_reset()?);
                v.extend(self.build_low_power(false)?);
                v.extend(self.build_anim_scale(1.0, 1.0, 1.0)?);
            }
            Preset::Performance => {
                v.extend(self.build_thermal_override_off()?);
                v.extend(self.build_low_power(false)?);
                v.extend(self.build_anim_scale(1.0, 1.0, 1.0)?);
                v.extend(self.build_fixed_perf_mode(true)?);
            }
            Preset::Game => {
                v.extend(self.build_thermal_override_off()?);
                v.extend(self.build_anim_scale(1.0, 1.0, 1.0)?);
                v.extend(self.build_fixed_perf_mode(true)?);
                v.extend(self.build_keep_screen_on(true)?);
            }
        }
        Ok(v)
    }

    pub fn build_anim_scale(
        &self,
        window: f32,
        transition: f32,
        animator: f32,
    ) -> Result<Vec<ShellCommand>, TunekitError> {
        let mut v = Vec::new();
        for (name, val) in [
            ("window_animation_scale", window),
            ("transition_animation_scale", transition),
            ("animator_duration_scale", animator),
        ] {
            let s = fmt_scale(val);
            v.push(finalize(
                format!("settings put global {name} {s}"),
                RiskLevel::Safe,
                Some(&format!("settings put global {name} 1")),
            )?);
        }
        Ok(v)
    }

    pub fn build_low_power(&self, on: bool) -> Result<Vec<ShellCommand>, TunekitError> {
        Ok(vec![finalize(
            format!("settings put global low_power {}", if on { 1 } else { 0 }),
            RiskLevel::Safe,
            Some(&format!(
                "settings put global low_power {}",
                if on { 0 } else { 1 }
            )),
        )?])
    }

    pub fn build_fixed_perf_mode(&self, on: bool) -> Result<Vec<ShellCommand>, TunekitError> {
        Ok(vec![finalize(
            format!(
                "cmd power set-fixed-performance-mode-enabled {}",
                if on { "true" } else { "false" }
            ),
            RiskLevel::Confirm,
            Some(&format!(
                "cmd power set-fixed-performance-mode-enabled {}",
                if on { "false" } else { "true" }
            )),
        )?])
    }

    pub fn build_keep_screen_on(&self, on: bool) -> Result<Vec<ShellCommand>, TunekitError> {
        Ok(vec![finalize(
            format!(
                "settings put global stay_on_while_plugged_in {}",
                if on { 7 } else { 0 }
            ),
            RiskLevel::Safe,
            if on {
                Some("settings put global stay_on_while_plugged_in 0")
            } else {
                None
            },
        )?])
    }

    /// Renice per-app: prioritas di-clamp ke -20..=19. Nilai asli tidak diketahui,
    /// jadi tidak ada restore otomatis (dicatat di UI).
    pub fn build_renice(&self, pkg: String, priority: i32) -> Result<Vec<ShellCommand>, TunekitError> {
        if !is_safe_value(&pkg) {
            return Err(TunekitError::Invalid {
                msg: "nama paket tidak valid".into(),
            });
        }
        let prio = priority.clamp(-20, 19);
        Ok(vec![finalize(
            format!("renice -n {prio} -p $(pidof {pkg})"),
            RiskLevel::Confirm,
            None,
        )?])
    }

    /// pm clear: HAPUS DATA aplikasi secara permanen. Wajib konfirmasi keras,
    /// tidak ada restore yang mungkin.
    pub fn build_pm_clear(&self, pkg: String) -> Result<Vec<ShellCommand>, TunekitError> {
        if !is_safe_value(&pkg) {
            return Err(TunekitError::Invalid {
                msg: "nama paket tidak valid".into(),
            });
        }
        Ok(vec![finalize(
            format!("pm clear {pkg}"),
            RiskLevel::Confirm,
            None,
        )?])
    }

    pub fn build_monitor_meminfo(
        &self,
        pkg: Option<String>,
    ) -> Result<Vec<ShellCommand>, TunekitError> {
        if let Some(p) = &pkg {
            if !is_safe_value(p) {
                return Err(TunekitError::Invalid {
                    msg: "nama paket tidak valid".into(),
                });
            }
            return Ok(vec![shell(format!("dumpsys meminfo {p}"))?]);
        }
        Ok(vec![shell("dumpsys meminfo".into())?])
    }

    pub fn build_monitor_cpu(&self) -> Result<Vec<ShellCommand>, TunekitError> {
        Ok(vec![shell("dumpsys cpuinfo".into())?])
    }

    /// Info ZRAM, read-only.
    pub fn build_zram_info(&self) -> Result<Vec<ShellCommand>, TunekitError> {
        Ok(vec![shell("cat /sys/block/zram0/mm_stat".into())?])
    }

    /// Preloader gaya vmtouch: paksa file masuk page cache (read-only terhadap file).
    pub fn build_preload(&self, paths: Vec<String>) -> Result<Vec<ShellCommand>, TunekitError> {
        let mut v = Vec::new();
        for p in &paths {
            if !is_safe_value(p) {
                return Err(TunekitError::Invalid {
                    msg: "path tidak valid".into(),
                });
            }
            v.push(shell(format!("cat {p} > /dev/null"))?);
        }
        Ok(v)
    }

    /// Parser output `dumpsys meminfo` (angka bisa berkoma).
    pub fn parse_meminfo(&self, text: String) -> Result<MemInfo, TunekitError> {
        let total = grab_kb(&text, "Total RAM:")
            .ok_or(TunekitError::Invalid { msg: "Total RAM tidak ditemukan".into() })?;
        let free = grab_kb(&text, "Free RAM:").unwrap_or(0);
        let used = grab_kb(&text, "Used RAM:").unwrap_or(total.saturating_sub(free));
        let buffers = grab_kb(&text, "Buffers:").unwrap_or(0);
        let cached = grab_kb(&text, "Cached:").unwrap_or(0);
        Ok(MemInfo {
            total_ram_kb: total,
            free_ram_kb: free,
            used_ram_kb: used,
            buffers_kb: buffers,
            cached_kb: cached,
        })
    }

    /// Parser baris mm_stat zram:
    /// disksize orig_data_size compr_data_size mem_used_total ...
    pub fn parse_zram_mm_stat(&self, line: String) -> Result<ZramInfo, TunekitError> {
        let fields: Vec<&str> = line.split_whitespace().collect();
        if fields.len() < 4 {
            return Err(TunekitError::Invalid {
                msg: "mm_stat butuh minimal 4 kolom".into(),
            });
        }
        let mut nums = [0u64; 4];
        for i in 0..4 {
            nums[i] = fields[i]
                .parse::<u64>()
                .map_err(|_| TunekitError::Invalid { msg: "kolom mm_stat bukan angka".into() })?;
        }
        Ok(ZramInfo {
            disk_size_bytes: nums[0],
            orig_data_bytes: nums[1],
            compr_data_bytes: nums[2],
            mem_used_bytes: nums[3],
        })
    }
}

uniffi::setup_scaffolding!();

#[cfg(test)]
mod tests {
    use super::*;

    fn core() -> TunekitCore {
        TunekitCore
    }

    #[test]
    fn test_preset_battery() {
        let cmds = core().build_preset(Preset::Battery).unwrap();
        assert!(cmds.iter().any(|c| c.cmd.contains("low_power 1")));
        assert!(cmds.iter().any(|c| c.cmd.contains("override-status reset")));
        assert!(cmds.iter().all(|c| !c.confirm_required));
    }

    #[test]
    fn test_preset_performance_thermal_override() {
        let cmds = core().build_preset(Preset::Performance).unwrap();
        let th = cmds.iter().find(|c| c.cmd.contains("override-status 0")).unwrap();
        assert!(th.confirm_required);
        assert!(th.restore_cmd.as_deref().unwrap().contains("reset"));
        assert!(cmds.iter().any(|c| c.cmd.contains("set-fixed-performance-mode-enabled true")));
    }

    #[test]
    fn test_preset_game_keep_screen_on() {
        let cmds = core().build_preset(Preset::Game).unwrap();
        let k = cmds.iter().find(|c| c.cmd.contains("stay_on_while_plugged_in 7")).unwrap();
        assert!(k.restore_cmd.as_deref().unwrap().ends_with(" 0"));
    }

    #[test]
    fn test_anim_scale_and_format() {
        let cmds = core().build_anim_scale(1.0, 1.0, 1.0).unwrap();
        assert_eq!(cmds.len(), 3);
        for c in &cmds {
            assert!(c.restore_cmd.as_deref().unwrap().ends_with(" 1"));
        }
        let half = core().build_anim_scale(0.5, 1.0, 0.5).unwrap();
        assert!(half[0].cmd.ends_with("window_animation_scale 0.5"));
        assert!(half[1].cmd.ends_with("transition_animation_scale 1"));
    }

    #[test]
    fn test_renice_clamp() {
        let low = core().build_renice("com.a.b".into(), -25).unwrap();
        assert!(low[0].cmd.contains("renice -n -20 -p $(pidof com.a.b)"));
        let high = core().build_renice("com.a.b".into(), 50).unwrap();
        assert!(high[0].cmd.contains("renice -n 19 -p $(pidof com.a.b)"));
        assert!(high[0].confirm_required);
    }

    #[test]
    fn test_renice_rejects_bad_package() {
        let r = core().build_renice("com.a.b; rm -rf /".into(), 5);
        assert!(r.is_err());
        let r2 = core().build_renice("".into(), 5);
        assert!(r2.is_err());
    }

    #[test]
    fn test_pm_clear_confirm_no_restore() {
        let cmds = core().build_pm_clear("com.example.app".into()).unwrap();
        assert_eq!(cmds[0].cmd, "pm clear com.example.app");
        assert!(cmds[0].confirm_required);
        assert!(cmds[0].restore_cmd.is_none());
    }

    #[test]
    fn test_keep_screen_on_off() {
        let on = core().build_keep_screen_on(true).unwrap();
        assert!(on[0].cmd.ends_with("stay_on_while_plugged_in 7"));
        assert_eq!(on[0].restore_cmd.as_deref().unwrap(), "settings put global stay_on_while_plugged_in 0");
        let off = core().build_keep_screen_on(false).unwrap();
        assert!(off[0].cmd.ends_with("stay_on_while_plugged_in 0"));
        assert!(off[0].restore_cmd.is_none());
    }

    #[test]
    fn test_low_power_on_off() {
        let on = core().build_low_power(true).unwrap();
        assert!(on[0].cmd.ends_with("low_power 1"));
        assert!(on[0].restore_cmd.as_deref().unwrap().ends_with("low_power 0"));
        let off = core().build_low_power(false).unwrap();
        assert!(off[0].cmd.ends_with("low_power 0"));
        assert!(off[0].restore_cmd.as_deref().unwrap().ends_with("low_power 1"));
    }

    #[test]
    fn test_fixed_perf_mode_on_off() {
        let on = core().build_fixed_perf_mode(true).unwrap();
        assert!(on[0].cmd.ends_with("set-fixed-performance-mode-enabled true"));
        assert!(on[0].confirm_required);
        assert!(on[0].restore_cmd.as_deref().unwrap().ends_with("false"));
        let off = core().build_fixed_perf_mode(false).unwrap();
        assert!(off[0].cmd.ends_with("set-fixed-performance-mode-enabled false"));
    }

    #[test]
    fn test_parse_meminfo_commas() {
        let text = "Total RAM: 7,981,896K (approx.)\n Free RAM: 4,725,040K ( 1,732,656K used PSS)\n Used RAM: 3,256,856K (2,988,320K used PSS)\n Buffers: 128,000K\n Cached: 2,000,000K\n";
        let m = core().parse_meminfo(text.into()).unwrap();
        assert_eq!(m.total_ram_kb, 7981896);
        assert_eq!(m.free_ram_kb, 4725040);
        assert_eq!(m.used_ram_kb, 3256856);
        assert_eq!(m.buffers_kb, 128000);
        assert_eq!(m.cached_kb, 2000000);
    }

    #[test]
    fn test_parse_zram_mm_stat() {
        let z = core().parse_zram_mm_stat(" 8589934592 1073741824 536870912 6442450944 0 0 0 0".into()).unwrap();
        assert_eq!(z.disk_size_bytes, 8589934592);
        assert_eq!(z.orig_data_bytes, 1073741824);
        assert_eq!(z.compr_data_bytes, 536870912);
        assert_eq!(z.mem_used_bytes, 6442450944);
        assert!(core().parse_zram_mm_stat("1 2 3".into()).is_err());
    }

    #[test]
    fn test_forbidden_token_rejected() {
        let r = core().build_preload(vec!["/dev/block/mmcblk0".into()]);
        assert!(r.is_err());
        let r2 = core().build_renice("com.a$(reboot)".into(), 0);
        assert!(r2.is_err());
    }
}
