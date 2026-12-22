package dev.tunekit.app

import android.content.pm.PackageManager
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ScrollView
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayout
import rikka.shizuku.Shizuku
import uniffi.tunekit_core.Preset
import uniffi.tunekit_core.ShellCommand
import uniffi.tunekit_core.TunekitCore

class MainActivity : AppCompatActivity(), Shizuku.OnRequestPermissionResultListener {

    private lateinit var core: TunekitCore
    private lateinit var container: FrameLayout
    private lateinit var tabLayout: TabLayout
    private val tabViews = ArrayList<View>()
    private var chart: RamChartView? = null
    private var dashboardOut: TextView? = null
    private var ramOut: TextView? = null

    private val layouts = listOf(
        R.layout.tab_dashboard,
        R.layout.tab_preset,
        R.layout.tab_ram,
        R.layout.tab_game,
        R.layout.tab_sistem,
        R.layout.tab_ekstra,
        R.layout.tab_tentang
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        core = TunekitCore()
        setContentView(R.layout.activity_main)
        tabLayout = findViewById(R.id.tab_layout)
        container = findViewById(R.id.tab_container)

        val titles = listOf("Dashboard", "Preset", "RAM", "Game", "Sistem", "Ekstra", "Tentang")
        for (t in titles) tabLayout.addTab(tabLayout.newTab().setText(t))
        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                container.removeAllViews()
                container.addView(tabViews[tab.position])
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })

        for (l in layouts) tabViews.add(layoutInflater.inflate(l, container, false))
        container.addView(tabViews[0])
        bindActions()

        Shizuku.addRequestPermissionResultListener(this)
    }

    override fun onDestroy() {
        super.onDestroy()
        Shizuku.removeRequestPermissionResultListener(this)
    }

    override fun onRequestPermissionResult(requestCode: Int, grantResult: Int) {
        toast(
            if (grantResult == PackageManager.PERMISSION_GRANTED) "Izin Shizuku diberikan"
            else "Izin Shizuku ditolak"
        )
    }

    private fun bindActions() {
        // Dashboard
        val dash = tabViews[0]
        chart = dash.findViewById(R.id.chart_ram)
        dashboardOut = dash.findViewById(R.id.tv_out_dashboard)
        dash.findViewById<Button>(R.id.btn_refresh).setOnClickListener { refreshDashboard() }

        // Preset (varian enum UniFFI = SCREAMING_SNAKE_CASE)
        val preset = tabViews[1]
        preset.findViewById<Button>(R.id.btn_preset_battery)
            .setOnClickListener { runSafe("Preset: Hemat Baterai") { core.buildPreset(Preset.BATTERY) } }
        preset.findViewById<Button>(R.id.btn_preset_balanced)
            .setOnClickListener { runSafe("Preset: Seimbang") { core.buildPreset(Preset.BALANCED) } }
        preset.findViewById<Button>(R.id.btn_preset_performance)
            .setOnClickListener { runSafe("Preset: Performa") { core.buildPreset(Preset.PERFORMANCE) } }
        preset.findViewById<Button>(R.id.btn_preset_game)
            .setOnClickListener { runSafe("Preset: Game") { core.buildPreset(Preset.GAME) } }

        // RAM
        val ram = tabViews[2]
        ramOut = ram.findViewById(R.id.tv_out_ram)
        ram.findViewById<Button>(R.id.btn_zram)
            .setOnClickListener { runSafe("ZRAM") { core.buildZramInfo() } }
        ram.findViewById<Button>(R.id.btn_preload).setOnClickListener {
            val p = ram.findViewById<EditText>(R.id.et_preload).text.toString().trim()
            if (p.isNotEmpty()) runSafe("Preload") { core.buildPreload(listOf(p)) }
        }
        ram.findViewById<Button>(R.id.btn_pmclear).setOnClickListener {
            val p = ram.findViewById<EditText>(R.id.et_pmclear).text.toString().trim()
            if (p.isNotEmpty()) hardConfirm(
                "pm clear $p",
                "SEMUA data aplikasi $p akan DIHAPUS PERMANEN dan tidak bisa dipulihkan.\n\nKetik HAPUS untuk konfirmasi."
            ) { runSafe("pm clear") { core.buildPmClear(p) } }
        }

        // Game
        val game = tabViews[3]
        bindSwitch(game.findViewById(R.id.sw_keep_on), "jaga layar nyala") { core.buildKeepScreenOn(it) }
        game.findViewById<Button>(R.id.btn_anim_full)
            .setOnClickListener { runSafe("Animasi penuh") { core.buildAnimScale(1f, 1f, 1f) } }
        game.findViewById<Button>(R.id.btn_anim_half)
            .setOnClickListener { runSafe("Animasi setengah") { core.buildAnimScale(0.5f, 0.5f, 0.5f) } }

        // Sistem
        val sistem = tabViews[4]
        bindSwitch(sistem.findViewById(R.id.sw_lowpower), "mode hemat daya") { core.buildLowPower(it) }
        bindSwitch(sistem.findViewById(R.id.sw_fixedperf), "mode performa tetap") { core.buildFixedPerfMode(it) }
        sistem.findViewById<Button>(R.id.btn_thermal)
            .setOnClickListener { runSafe("Thermal override") { core.buildThermalOverrideOff() } }
        sistem.findViewById<Button>(R.id.btn_thermal_reset)
            .setOnClickListener { runSafe("Thermal reset") { core.buildThermalReset() } }

        // Ekstra
        val ekstra = tabViews[5]
        ekstra.findViewById<Button>(R.id.btn_renice).setOnClickListener {
            val p = ekstra.findViewById<EditText>(R.id.et_pkg).text.toString().trim()
            val prio = ekstra.findViewById<EditText>(R.id.et_prio).text.toString().toIntOrNull()
            if (p.isNotEmpty() && prio != null) runSafe("Renice") { core.buildRenice(p, prio) }
            else toast("Isi nama paket dan prioritas (-20..19).")
        }
        ekstra.findViewById<Button>(R.id.btn_cpuinfo)
            .setOnClickListener { runSafe("CPU") { core.buildMonitorCpu() } }
    }

    private fun bindSwitch(sw: Switch, label: String, build: (Boolean) -> List<ShellCommand>) {
        sw.setOnCheckedChangeListener { v, checked ->
            if (v.tag == "busy") {
                v.tag = null
                return@setOnCheckedChangeListener
            }
            AlertDialog.Builder(this)
                .setTitle(label)
                .setMessage((if (checked) "Aktifkan " else "Nonaktifkan ") + label + "?")
                .setPositiveButton("Jalankan") { _, _ ->
                    runSafe(label) { build(checked) }
                }
                .setNegativeButton("Batal") { _, _ ->
                    v.tag = "busy"
                    v.isChecked = !checked
                }
                .show()
        }
    }

    private fun refreshDashboard() {
        if (!ensureShell()) return
        try {
            val out = ShellRunner.run("dumpsys meminfo")
            val info = core.parseMeminfo(out)
            val totalKb = info.totalRamKb.toLong()
            val freeKb = info.freeRamKb.toLong()
            val total = totalKb.toFloat()
            if (total > 0f) {
                val used = (totalKb - freeKb).coerceAtLeast(0L).toFloat() / total
                chart?.addPoint(used)
            }
            dashboardOut?.text =
                "Total: ${totalKb / 1024} MB\n" +
                "Bebas: ${freeKb / 1024} MB\n" +
                "Terpakai: ${info.usedRamKb.toLong() / 1024} MB\n" +
                "Buffer: ${info.buffersKb.toLong() / 1024} MB\n" +
                "Cache: ${info.cachedKb.toLong() / 1024} MB"
        } catch (e: Exception) {
            dashboardOut?.text = "Gagal: ${e.message}"
        }
    }

    private fun runSafe(label: String, provider: () -> List<ShellCommand>) {
        val cmds = try {
            provider()
        } catch (e: Exception) {
            showOutput(label, "Gagal membangun perintah: ${e.message}")
            return
        }
        if (cmds.isEmpty()) {
            showOutput(label, "Tidak ada perintah.")
            return
        }
        val confirmMsg = cmds.filter { it.confirmRequired }.joinToString("\n") { it.cmd }
        if (confirmMsg.isNotEmpty()) {
            val restoreInfo = cmds.mapNotNull { it.restoreCmd }.joinToString("\n").ifBlank { "tidak ada" }
            AlertDialog.Builder(this)
                .setTitle("Konfirmasi diperlukan")
                .setMessage("Perintah berisiko:\n$confirmMsg\n\nPemulihan: $restoreInfo\n\nLanjutkan?")
                .setPositiveButton("Lanjut") { _, _ -> execute(cmds, label) }
                .setNegativeButton("Batal", null)
                .show()
        } else {
            execute(cmds, label)
        }
    }

    private fun execute(cmds: List<ShellCommand>, label: String) {
        if (!ensureShell()) return
        val sb = StringBuilder()
        for (c in cmds) {
            sb.append("$ ").append(c.cmd).append('\n')
            try {
                sb.append(ShellRunner.run(c.cmd)).append('\n')
            } catch (e: Exception) {
                sb.append("Gagal: ").append(e.message).append('\n')
            }
            c.restoreCmd?.let { sb.append("(pulihkan dengan: ").append(it).append(")\n") }
        }
        showOutput(label, sb.toString())
    }

    private fun hardConfirm(title: String, message: String, onOk: () -> Unit) {
        val input = EditText(this)
        input.hint = "Ketik HAPUS"
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setView(input)
            .setPositiveButton("Hapus") { _, _ ->
                if (input.text.toString() == "HAPUS") onOk()
                else toast("Konfirmasi salah — dibatalkan.")
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun ensureShell(): Boolean {
        if (!ShellRunner.available()) {
            toast("Shizuku tidak aktif. Buka aplikasi Shizuku lalu jalankan layanannya.")
            return false
        }
        if (!ShellRunner.hasPermission()) {
            ShellRunner.request()
            toast("Izin Shizuku diminta — setujui lalu coba lagi.")
            return false
        }
        return true
    }

    private fun showOutput(title: String, text: String) {
        val tv = TextView(this)
        tv.typeface = Typeface.MONOSPACE
        tv.setPadding(32, 24, 32, 24)
        tv.text = text.ifBlank { "(tanpa output)" }
        val scroll = ScrollView(this)
        scroll.addView(tv)
        AlertDialog.Builder(this)
            .setTitle(title)
            .setView(scroll)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
