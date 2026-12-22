package dev.tunekit.app

/** Dijalankan Shizuku di proses terpisah dengan hak shell (UID 2000).
 *  Tidak ada penyimpanan berbagi bandwith, tidak ada jaringan. */
class ShellService : IShellService.Stub() {
    override fun run(cmd: String): String {
        val p = ProcessBuilder("sh", "-c", cmd).redirectErrorStream(true).start()
        val out = p.inputStream.bufferedReader().readText()
        p.waitFor()
        return out
    }
}
