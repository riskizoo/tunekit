package dev.tunekit.app

import android.content.pm.PackageManager
import rikka.shizuku.Shizuku

/** Eksekusi shell lewat Shizuku. Tidak ada jaringan sama sekali. */
object ShellRunner {

    fun available(): Boolean = try {
        Shizuku.pingBinder()
    } catch (e: Exception) {
        false
    }

    fun hasPermission(): Boolean = try {
        Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
    } catch (e: Exception) {
        false
    }

    fun request() {
        Shizuku.requestPermission(0)
    }

    fun run(cmd: String): String {
        val p = Shizuku.newProcess(arrayOf("sh", "-c", cmd), null, null)
        val out = p.inputStream.bufferedReader().readText()
        val err = p.errorStream.bufferedReader().readText()
        p.waitFor()
        return if (err.isBlank()) out else out + "\n" + err
    }
}
