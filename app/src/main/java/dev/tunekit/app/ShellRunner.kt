package dev.tunekit.app

import android.content.ComponentName
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.IBinder
import rikka.shizuku.Shizuku
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/** Eksekusi shell lewat Shizuku via UserService (newProcess sudah private di API 13.x).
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
        return s.run(cmd)
    }

    @Synchronized
    private fun bindAndWait(): IShellService {
        svc?.let { return it }
        val args = Shizuku.UserServiceArgs(ComponentName("dev.tunekit.app", ShellService::class.java.name))
            .processNameSuffix("shell")
            .debuggable(false)
            .version(1)
        val l = CountDownLatch(1)
        latch = l
        Shizuku.bindUserService(args, conn)
        if (!l.await(15, TimeUnit.SECONDS) || svc == null) {
            throw IllegalStateException("Gagal menghubungkan service shell Shizuku")
        }
        return svc!!
    }
}
