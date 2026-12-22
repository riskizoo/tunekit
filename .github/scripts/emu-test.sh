#!/usr/bin/env bash
# Uji TuneKit di emulator (revisi 7):
# - APK universal (x86_64 ada) -> install biasa
# - Shizuku server via app_process, sesi adb dipertahankan dari sisi runner;
#   fallback adb root jika shell domain ditolak
# - grant API_V23, restart TuneKit, Segarkan, preset Seimbang
set +e
cd "$GITHUB_WORKSPACE" || exit 1
mkdir -p emu-test
: > emu-test/notes.txt

note() { echo "[$(date -u +%H:%M:%S)] $*" | tee -a emu-test/notes.txt; }

dump_ui() { # $1 file tujuan
  adb shell uiautomator dump /sdcard/ui.xml >/dev/null 2>&1
  adb pull /sdcard/ui.xml "$1" >/dev/null 2>&1
}

focus() { adb shell "dumpsys window windows 2>/dev/null | grep -E 'mCurrentFocus|mFocusedApp' | head -2" >> emu-test/notes.txt; }

tap_text() { # $1 file ui dump, $2 potongan teks
  local node b x1 y1 x2 y2
  node=$(grep -o '<node[^>]*text="[^"]*'"$2"'[^"]*"[^>]*' "$1" 2>/dev/null | head -1)
  if [ -z "$node" ]; then
    note "tap_text: teks '$2' TIDAK ditemukan di $1"
    return 1
  fi
  b=$(echo "$node" | grep -o 'bounds="\[[0-9]*,[0-9]*\]\[[0-9]*,[0-9]*\]"' | head -1 | grep -o '[0-9]*' | tr '\n' ' ')
  set -- $b
  x1=$1; y1=$2; x2=$3; y2=$4
  note "tap_text: '$2' di $(( (x1+x2)/2 )),$(( (y1+y2)/2 ))"
  adb shell input tap $(( (x1+x2)/2 )) $(( (y1+y2)/2 ))
}

server_alive() { adb shell ps -A 2>/dev/null | grep -qiE 'rikka.shizuku'; }

# 1) Install aplikasi
adb devices > emu-test/adb-devices.txt 2>&1
adb shell getprop ro.product.cpu.abilist > emu-test/abilist.txt 2>&1
adb install -r app.apk > emu-test/install-tunekit.txt 2>&1 || adb install --abi arm64-v8a app.apk >> emu-test/install-tunekit.txt 2>&1
adb shell pm path dev.tunekit.app >> emu-test/install-tunekit.txt 2>&1
note "install TuneKit: $(grep -c Success emu-test/install-tunekit.txt) x Success"

SHIZUKU_URL=$(curl -s https://api.github.com/repos/RikkaApps/Shizuku/releases/latest | grep -o 'https://[^\"]*release\.apk' | tail -1)
echo "$SHIZUKU_URL" > emu-test/shizuku-url.txt
curl -sL -o shizuku.apk "$SHIZUKU_URL"
adb install -r shizuku.apk > emu-test/install-shizuku.txt 2>&1
note "install Shizuku: $(grep -c Success emu-test/install-shizuku.txt) x Success"

# 2) Bukti manifest / izin
adb shell pm list packages > emu-test/packages.txt 2>&1
adb shell dumpsys package dev.tunekit.app > emu-test/pkg-tunekit.txt 2>&1
{
  echo "== izin pada manifest gabungan (dumpsys) =="
  grep -E 'android.permission' emu-test/pkg-tunekit.txt | grep -v 'CANNOT' | head -40
  echo ""
  echo "jumlah kemunculan INTERNET di manifest dump: $(grep -c INTERNET emu-test/pkg-tunekit.txt)"
} > emu-test/pkg-perms.txt

# 3) Shizuku server via app_process, sesi adb dari sisi runner (cara manual standar)
adb shell monkey -p moe.shizuku.privileged.api 1 >/dev/null 2>&1
sleep 8
adb exec-out screencap -p > emu-test/01-shizuku-app.png
APK_PATH=$(adb shell pm path moe.shizuku.privileged.api | head -1 | sed 's/package://' | tr -d '\r')
note "APK Shizuku: $APK_PATH"
adb shell getenforce > emu-test/getenforce.txt 2>&1
: > emu-test/shizuku-starter.txt

start_server() {
  ( adb shell "CLASSPATH=$APK_PATH app_process /system/bin --nice-name=rikka.shizuku rikka.shizuku.server.ShizukuService" >> emu-test/shizuku-starter.txt 2>&1 & )
}

start_server
for i in $(seq 1 10); do
  sleep 5
  if server_alive; then note "shizuku server JALAN (tahap $i)"; break; fi
done
if ! server_alive; then
  note "server belum jalan, coba adb root"
  adb root >> emu-test/shizuku-starter.txt 2>&1
  sleep 4
  start_server
  for i in $(seq 1 8); do
    sleep 5
    if server_alive; then note "shizuku server JALAN via root (tahap $i)"; break; fi
  done
fi
adb shell ps -A | grep -iE 'rikka.shizuku|shizuku' > emu-test/shizuku-proc.txt 2>&1
adb shell pm grant dev.tunekit.app moe.shizuku.manager.permission.API_V23 >> emu-test/shizuku-starter.txt 2>&1
note "pm grant API_V23 selesai"

# 4) Launch TuneKit (Shizuku APP distop agar tidak menutupi foreground; server proses terpisah tetap hidup)
adb shell am force-stop dev.tunekit.app 2>/dev/null
adb shell am force-stop moe.shizuku.privileged.api 2>/dev/null
sleep 2
adb shell am start -W -n dev.tunekit.app/.MainActivity > emu-test/am-start.txt 2>&1
sleep 6
note "pidof tunekit: $(adb shell pidof dev.tunekit.app 2>/dev/null | tr -d '\r')"
{ adb shell dumpsys activity activities 2>/dev/null | grep -E 'ResumedActivity' | head -2; } > emu-test/foreground.txt
note "foreground: $(cat emu-test/foreground.txt)"
if ! grep -q tunekit emu-test/foreground.txt; then
  note "foreground bukan TuneKit, start ulang"
  adb shell am force-stop moe.shizuku.privileged.api 2>/dev/null
  adb shell am start -W -n dev.tunekit.app/.MainActivity >> emu-test/am-start.txt 2>&1
  sleep 6
  { adb shell dumpsys activity activities 2>/dev/null | grep -E 'ResumedActivity' | head -2; } > emu-test/foreground.txt
  note "foreground setelah retry: $(cat emu-test/foreground.txt)"
fi
cat emu-test/foreground.txt >> emu-test/am-start.txt
note "pidof tunekit akhir: $(adb shell pidof dev.tunekit.app 2>/dev/null | tr -d '\r')"
focus
adb exec-out screencap -p > emu-test/02-tunekit-launch.png

dump_ui emu-test/ui-launch.xml

# 5) Dashboard: Segarkan -> ShellRunner lewat Shizuku -> output dumpsys meminfo
tap_text emu-test/ui-launch.xml "Segarkan"
sleep 8
adb exec-out screencap -p > emu-test/03-dashboard-refresh.png
dump_ui emu-test/ui-dashboard.xml
focus
grep -o 'text="[^"]\{3,\}"' emu-test/ui-dashboard.xml | head -40 > emu-test/dashboard-output.txt
note "Total meminfo muncul: $(grep -c 'Total:' emu-test/dashboard-output.txt)"

# 6) Tab Preset -> Seimbang -> dialog hasil preset
tap_text emu-test/ui-dashboard.xml "Preset" || adb shell input tap 540 110
sleep 2
dump_ui emu-test/ui-preset.xml
tap_text emu-test/ui-preset.xml "Seimbang"
sleep 5
adb exec-out screencap -p > emu-test/04-preset-balanced.png
dump_ui emu-test/ui-preset-dialog.xml
grep -o 'text="[^"]\{4,\}"' emu-test/ui-preset-dialog.xml | head -40 > emu-test/preset-dialog.txt
note "dialog preset: $(grep -c 'OK' emu-test/preset-dialog.txt) tombol OK"
tap_text emu-test/ui-preset-dialog.xml "OK" 2>/dev/null
sleep 3
adb exec-out screencap -p > emu-test/05-preset-result.png
dump_ui emu-test/ui-preset-result.xml
focus
grep -o 'text="[^"]\{4,\}"' emu-test/ui-preset-result.xml | head -40 > emu-test/preset-result-text.txt

# 7) Logcat + crash + dropbox
adb logcat -d -t 8000 > emu-test/logcat.txt 2>&1
adb logcat -d 2>&1 | grep -E 'FATAL EXCEPTION|Force finishing activity|Process .*dev\.tunekit|dev\.tunekit' | tail -30 > emu-test/crash.txt 2>&1
adb shell dumpsys dropbox --print 2>/dev/null | tail -c 30000 > emu-test/dropbox.txt

# 8) Ringkasan (termasuk notes.txt yang di-append selama uji)
{
  echo "# Uji emulator TuneKit (revisi 7)"
  echo ""
  echo "## ABI emulator"
  cat emu-test/abilist.txt
  echo ""
  echo "## Install TuneKit"
  cat emu-test/install-tunekit.txt
  echo ""
  echo "## am start -W + foreground"
  cat emu-test/am-start.txt
  echo ""
  echo "## Crash check"
  cat emu-test/crash.txt
  echo ""
  echo "## Dropbox (crash entries, tail)"
  tail -60 emu-test/dropbox.txt
  echo ""
  echo "## SELinux"
  cat emu-test/getenforce.txt
  echo ""
  echo "## Shizuku (server + grant + log)"
  tail -40 emu-test/shizuku-starter.txt
  echo ""
  echo "## Proses shizuku"
  cat emu-test/shizuku-proc.txt
  echo ""
  echo "## Teks UI dashboard setelah Segarkan"
  cat emu-test/dashboard-output.txt
  echo ""
  echo "## Teks dialog preset Seimbang"
  cat emu-test/preset-dialog.txt
  echo ""
  echo "## Teks UI setelah preset"
  cat emu-test/preset-result-text.txt
  echo ""
  echo "## Izin"
  cat emu-test/pkg-perms.txt
  echo ""
  echo "## Catatan berjalan (notes)"
  cat emu-test/notes.txt
} > emu-test/EMU.md

# 9) Screenshot juga disimpan base64 agar bisa di-commit ke repo
for f in emu-test/*.png; do base64 -w0 "$f" > "$f.b64"; done

echo "EMULATOR SCRIPT SELESAI"
