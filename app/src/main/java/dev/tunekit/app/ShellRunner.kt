package dev.tunekit.app

import android.content.ComponentName
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.IBinder
import rikka.shizuku.Shizuku
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/** Eksekusi shell lewat Shizuku via UserService.
 *  - bind dicoba dengan version 1 lalu 2 (version bump memaksa server Shizuku
 *    membuang cache proses :shell yang basi, mis. setelah app di-install ulang)
 *  - dipanggil dari thread latar (executor di MainActivity), bukan main thread
 *  Tidak ada jaringan sama sekali. */
object ShellRunner {

    @Volatile private var svc: IShellService? = null
    @Volatile private var latch: CountDownLatch = CountDownLatch(0)

    private val conn = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, binder: IBinder?) {
            svc = IShellService.Stub.asInterface(binder)
            latch.countDown()
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            svc = null
        }
    }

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
        val s = svc ?: bindAndWait()
        return try {
            s.run(cmd)
        } catch (e: Exception) {
            // binder user service bisa mati (mis. app di-update) -> reset lalu coba bind ulang sekali
            svc = null
            val s2 = bindAndWait()
            s2.run(cmd)
        }
    }

    @Synchronized
    private fun bindAndWait(): IShellService {
        svc?.let { return it }
        for (v in intArrayOf(1, 2)) {
            val args = Shizuku.UserServiceArgs(ComponentName("dev.tunekit.app", ShellService::class.java.name))
                .processNameSuffix("shell")
                .debuggable(false)
                .version(v)
            val l = CountDownLatch(1)
            latch = l
            Shizuku.bindUserService(args, conn)
            if (l.await(20, TimeUnit.SECONDS) && svc != null) {
                return svc!!
            }
            svc = null
        }
        throw IllegalStateException(
            "Gagal menghubungkan service shell Shizuku " +
            "(Shizuku aktif=${available()}, izin=${hasPermission()}). " +
            "Coba: buka aplikasi Shizuku, hentikan lalu jalankan lagi servernya, lalu tekan Segarkan."
        )
    }
}
