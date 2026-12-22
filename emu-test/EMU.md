# Uji emulator TuneKit (revisi 3)

## ABI emulator
x86_64

## Install TuneKit
Performing Streamed Install
adb: failed to install app.apk: 
Exception occurred while executing 'install':
java.lang.IllegalArgumentException: ABI arm64-v8a not supported on this device
	at com.android.server.pm.PackageManagerShellCommand.checkAbiArgument(PackageManagerShellCommand.java:3416)
	at com.android.server.pm.PackageManagerShellCommand.makeInstallParams(PackageManagerShellCommand.java:3113)
	at com.android.server.pm.PackageManagerShellCommand.runInstall(PackageManagerShellCommand.java:1408)
	at com.android.server.pm.PackageManagerShellCommand.onCommand(PackageManagerShellCommand.java:221)
	at com.android.modules.utils.BasicShellCommandHandler.exec(BasicShellCommandHandler.java:97)
	at android.os.ShellCommand.exec(ShellCommand.java:38)
	at com.android.server.pm.PackageManagerService$IPackageManagerImpl.onShellCommand(PackageManagerService.java:5996)
	at android.os.Binder.shellCommand(Binder.java:1049)
	at android.os.Binder.onTransact(Binder.java:877)
	at android.content.pm.IPackageManager$Stub.onTransact(IPackageManager.java:4313)
	at com.android.server.pm.PackageManagerService$IPackageManagerImpl.onTransact(PackageManagerService.java:5980)
	at android.os.Binder.execTransactInternal(Binder.java:1285)
	at android.os.Binder.execTransact(Binder.java:1244)

Performing Streamed Install
Success
package:/data/app/~~7mO4nkl2ziiVy2iyN-cSqg==/dev.tunekit.app-ncxlaltczmblbCazx7MKCQ==/base.apk

## am start -W
Starting: Intent { cmp=dev.tunekit.app/.MainActivity }
Status: ok
LaunchState: UNKNOWN (0)
Activity: dev.tunekit.app/.MainActivity
WaitTime: 1009
Complete

## Shizuku (server + grant + log)

## Proses shizuku
u0_a175       3454   285 13775128 58924 0                   0 S moe.shizuku.privileged.api

## Teks UI dashboard setelah Segarkan
text="Shizuku is not running"
text="Start via Wireless debugging"
text="On Android 11 or above, you can enable Wireless debugging and start Shizuku directly from your device, without connecting to a computer.&#10;&#10;Please view the step-by-step guide first."
text="Step-by-step guide"
text="Pairing"
text="Start"
text="Start by connecting to a computer"
text="Shizuku"

## Teks dialog preset Seimbang
text="Shizuku is not running"
text="Start via Wireless debugging"
text="On Android 11 or above, you can enable Wireless debugging and start Shizuku directly from your device, without connecting to a computer.&#10;&#10;Please view the step-by-step guide first."
text="Step-by-step guide"
text="Pairing"
text="Start"
text="Start by connecting to a computer"
text="Shizuku"

## Teks UI setelah preset
text="Shizuku is not running"
text="Start via Wireless debugging"
text="On Android 11 or above, you can enable Wireless debugging and start Shizuku directly from your device, without connecting to a computer.&#10;&#10;Please view the step-by-step guide first."
text="Step-by-step guide"
text="Pairing"
text="Start"
text="Start by connecting to a computer"
text="Shizuku"

## Izin
== izin pada manifest gabungan (dumpsys) ==

jumlah kemunculan INTERNET di manifest dump: 0

## Catatan berjalan (notes)
[08:27:54] install TuneKit: 1 x Success
[08:28:01] install Shizuku: 1 x Success
[08:28:12] APK Shizuku: /data/app/~~DoJ5uZAcVbAuXWgkdSd6Yw==/moe.shizuku.privileged.api-5rLHHCvHr1ZK9rL95y4p1g==/base.apk
[08:29:14] pm grant API_V23 selesai
[08:29:23] pidof tunekit: 
[08:29:27] tap_text: teks 'Segarkan' TIDAK ditemukan di emu-test/ui-launch.xml
[08:29:36] Total meminfo muncul: 0
[08:29:36] tap_text: teks 'Preset' TIDAK ditemukan di emu-test/ui-dashboard.xml
[08:29:40] tap_text: teks 'Seimbang' TIDAK ditemukan di emu-test/ui-preset.xml
[08:29:46] dialog preset: 0 tombol OK
[08:29:46] tap_text: teks 'OK' TIDAK ditemukan di emu-test/ui-preset-dialog.xml
