# Uji emulator TuneKit (revisi 5)

## ABI emulator
x86_64

## Install TuneKit
Performing Streamed Install
Success
package:/data/app/~~XHxl_5PcSIifDUBK4FLUJw==/dev.tunekit.app-QVLNLjGxyJNSUKxMUlUPXA==/base.apk

## am start -W + foreground
Starting: Intent { cmp=dev.tunekit.app/.MainActivity }
Status: ok
LaunchState: UNKNOWN (0)
Activity: dev.tunekit.app/.MainActivity
WaitTime: 1145
Complete
Starting: Intent { cmp=dev.tunekit.app/.MainActivity }
Status: ok
LaunchState: UNKNOWN (0)
Activity: dev.tunekit.app/.MainActivity
WaitTime: 482
Complete
      topResumedActivity=ActivityRecord{c3aa123 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity} t8}
  ResumedActivity: ActivityRecord{c3aa123 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity} t8}

## Crash check
12-22 08:36:22.237   489  2181 W InputManager-JNI: Input channel object '600f57a Splash Screen dev.tunekit.app (client)' was disposed without first being removed with the input manager!
12-22 08:36:22.533   489   514 W ActivityTaskManager: Activity top resumed state loss timeout for ActivityRecord{30f0422 u0 dev.tunekit.app/.MainActivity} t-1 f}}
12-22 08:36:28.353   489   897 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=dev.tunekit.app/.MainActivity} from uid 2000
12-22 08:36:28.385   489   523 I ActivityManager: Start proc 6715:dev.tunekit.app/u0a174 for next-top-activity {dev.tunekit.app/dev.tunekit.app.MainActivity}
12-22 08:36:28.386   489  1825 D CoreBackPreview: Window{8376682 u0 Splash Screen dev.tunekit.app}: Setting back callback OnBackInvokedCallbackInfo{mCallback=android.window.IOnBackInvokedCallback$Stub$Proxy@88355d0, mPriority=0}
12-22 08:36:28.396  6715  6715 I dev.tunekit.app: Late-enabling -Xcheck:jni
12-22 08:36:28.486  6715  6715 I dev.tunekit.app: Using CollectorTypeCC GC.
12-22 08:36:28.486  6715  6715 W dev.tunekit.app: Unexpected CPU variant for x86: x86_64.
12-22 08:36:28.486  6715  6715 W dev.tunekit.app: Known variants: atom, sandybridge, silvermont, kabylake, default
12-22 08:36:28.524  6715  6715 W ziparchive: Unable to open '/data/app/~~XHxl_5PcSIifDUBK4FLUJw==/dev.tunekit.app-QVLNLjGxyJNSUKxMUlUPXA==/base.dm': No such file or directory
12-22 08:36:28.524  6715  6715 W ziparchive: Unable to open '/data/app/~~XHxl_5PcSIifDUBK4FLUJw==/dev.tunekit.app-QVLNLjGxyJNSUKxMUlUPXA==/base.dm': No such file or directory
12-22 08:36:28.677  6715  6715 D nativeloader: Configuring classloader-namespace for other apk /data/app/~~XHxl_5PcSIifDUBK4FLUJw==/dev.tunekit.app-QVLNLjGxyJNSUKxMUlUPXA==/base.apk. target_sdk_version=34, uses_libraries=, library_path=/data/app/~~XHxl_5PcSIifDUBK4FLUJw==/dev.tunekit.app-QVLNLjGxyJNSUKxMUlUPXA==/lib/x86_64:/data/app/~~XHxl_5PcSIifDUBK4FLUJw==/dev.tunekit.app-QVLNLjGxyJNSUKxMUlUPXA==/base.apk!/lib/x86_64, permitted_path=/data:/mnt/expand:/data/user/0/dev.tunekit.app
12-22 08:36:28.686  6715  6715 V GraphicsEnvironment: ANGLE Developer option for 'dev.tunekit.app' set to: 'default'
12-22 08:36:28.687  6715  6715 V GraphicsEnvironment: ANGLE GameManagerService for dev.tunekit.app: false
12-22 08:36:28.697  6715  6715 W dev.tunekit.app: Accessing hidden method Landroid/os/ServiceManager;->getService(Ljava/lang/String;)Landroid/os/IBinder; (unsupported, reflection, allowed)
12-22 08:36:28.817  6715  6715 E AndroidRuntime: FATAL EXCEPTION: main
12-22 08:36:28.817  6715  6715 E AndroidRuntime: Process: dev.tunekit.app, PID: 6715
12-22 08:36:28.817  6715  6715 E AndroidRuntime: 	at dev.tunekit.app.MainActivity.onCreate(MainActivity.kt:44)
12-22 08:36:28.821   489  1867 W ActivityTaskManager:   Force finishing activity dev.tunekit.app/.MainActivity
12-22 08:36:28.832   489   512 I ActivityManager: Showing crash dialog for package dev.tunekit.app u0
12-22 08:36:28.968   489   512 D CoreBackPreview: Window{217c748 u0 Application Error: dev.tunekit.app}: Setting back callback OnBackInvokedCallbackInfo{mCallback=android.window.WindowOnBackInvokedDispatcher$OnBackInvokedCallbackWrapper@38d0419, mPriority=0}
12-22 08:36:29.322   489   514 W ActivityTaskManager: Activity top resumed state loss timeout for ActivityRecord{5b130f6 u0 dev.tunekit.app/.MainActivity} t11 f}}
12-22 08:36:29.330   489   514 W ActivityTaskManager: Activity pause timeout for ActivityRecord{5b130f6 u0 dev.tunekit.app/.MainActivity} t11 f}}
12-22 08:36:29.563   489   515 W InputManager-JNI: Input channel object '8376682 Splash Screen dev.tunekit.app (client)' was disposed without first being removed with the input manager!
12-22 08:36:37.253   489   547 I AppsFilter: interaction: PackageSetting{e380d9a dev.tunekit.app/10174} -> PackageSetting{11ee6cb com.google.android.googlequicksearchbox/10119} BLOCKED
12-22 08:36:39.581   489   514 W ActivityTaskManager: Activity destroy timeout for ActivityRecord{5b130f6 u0 dev.tunekit.app/.MainActivity} t11 f}}
12-22 08:36:47.023   489   512 D CoreBackPreview: Window{217c748 u0 Application Error: dev.tunekit.app}: Setting back callback null
12-22 08:36:47.031   489   512 W InputManager-JNI: Input channel object '217c748 Application Error: dev.tunekit.app (client)' was disposed without first being removed with the input manager!
12-22 08:36:47.054   489  1867 I ActivityManager: Killing 6715:dev.tunekit.app/u0a174 (adj 900): crash
12-22 08:36:47.202   489   766 V ActivityManager: Got obituary of 6715:dev.tunekit.app

## Dropbox (crash entries, tail)

android.os.strictmode.LeakedClosableViolation: A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.
	at android.os.StrictMode$AndroidCloseGuardReporter.report(StrictMode.java:1986)
	at dalvik.system.CloseGuard.warnIfOpen(CloseGuard.java:336)
	at android.hardware.HardwareBuffer.finalize(HardwareBuffer.java:278)
	at java.lang.Daemons$FinalizerDaemon.doFinalize(Daemons.java:319)
	at java.lang.Daemons$FinalizerDaemon.runInternal(Daemons.java:306)
	at java.lang.Daemons$Daemon.run(Daemons.java:140)
	at java.lang.Thread.run(Thread.java:1012)
Caused by: java.lang.Throwable: Explicit termination method 'HardwareBuffer.close' not called
	at dalvik.system.CloseGuard.openWithCallSite(CloseGuard.java:288)
	at dalvik.system.CloseGuard.open(CloseGuard.java:257)
	at android.hardware.HardwareBuffer.<init>(HardwareBuffer.java:272)

A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.

========================================
2026-12-22 08:36:28 data_app_crash (text, 2256 bytes)
Process: dev.tunekit.app
PID: 6715
UID: 10174
Frozen: false
Flags: 0x20883e46
Package: dev.tunekit.app v1 (0.1.0)
Foreground: Yes
Process-Runtime: 449
Build: google/sdk_gphone64_x86_64/emu64x:13/TE1A.240213.009/12342917:userdebug/dev-keys
Loading-Progress: 1.0
Dropped-Count: 0

java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/android-x86-64/libjnidispatch.so) not found in resource path (.)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Native.java:1055)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Native.java:1011)
	at com.sun.jna.Native.<clinit>(Native.java:221)
	at com.sun.jna.Native.getStructureAlignment(Native.java:852)
	at com.sun.jna.Structure.setAlignType(Structure.java:291)
	at com.sun.jna.Structure.<init>(Structure.java:208)
	at com.sun.jna.Structure.<init>(Structure.java:204)
	at com.sun.jna.Structure.<init>(Structure.java:191)
	at com.sun.jna.Structure.<init>(Structure.java:183)
	at uniffi.tunekit_core.UniffiRustCallStatus.<init>(tunekit_core.kt:223)
	at uniffi.tunekit_core.TunekitCore.<init>(tunekit_core.kt:2122)
	at dev.tunekit.app.MainActivity.onCreate(MainActivity.kt:44)
	at android.app.Activity.performCreate(Activity.java:8342)
	at android.app.Activity.performCreate(Activity.java:8321)
	at android.app.Instrumentation.callActivityOnCreate(Instrumentation.java:1417)
	at android.app.ActivityThread.performLaunchActivity(ActivityThread.java:3626)
	at android.app.ActivityThread.handleLaunchActivity(ActivityThread.java:3782)
	at android.app.servertransaction.LaunchActivityItem.execute(LaunchActivityItem.java:101)
	at android.app.servertransaction.TransactionExecutor.executeCallbacks(TransactionExecutor.java:138)
	at android.app.servertransaction.TransactionExecutor.execute(TransactionExecutor.java:95)
	at android.app.ActivityThread$H.handleMessage(ActivityThread.java:2307)
	at android.os.Handler.dispatchMessage(Handler.java:106)
	at android.os.Looper.loopOnce(Looper.java:201)
	at android.os.Looper.loop(Looper.java:288)
	at android.app.ActivityThread.main(ActivityThread.java:7924)
	at java.lang.reflect.Method.invoke(Native Method)
	at com.android.internal.os.RuntimeInit$MethodAndArgsCaller.run(RuntimeInit.java:548)
	at com.android.internal.os.ZygoteInit.main(ZygoteInit.java:936)


## Shizuku (server + grant + log)
nohup: exec CLASSPATH=/data/app/~~4tvznk693F4vstTqW0FLlg==/moe.shizuku.privileged.api-B5IeftmLzGDcCcm1jVoqwg==/base.apk: No such file or directory

## Proses shizuku
u0_a175       3270   287 13594532 50428 0                   0 S moe.shizuku.privileged.api

## Teks UI dashboard setelah Segarkan
text="TuneKit keeps stopping"
text="App info"
text="Close app"

## Teks dialog preset Seimbang
text="Tue, Dec 22"
text="Phone"
text="Messages"
text="Shizuku"
text="Chrome"
text="Camera"

## Teks UI setelah preset
text="Tue, Dec 22"
text="Phone"
text="Messages"
text="Shizuku"
text="Chrome"
text="Camera"

## Izin
== izin pada manifest gabungan (dumpsys) ==

jumlah kemunculan INTERNET di manifest dump: 0

## Catatan berjalan (notes)
[08:35:00] install TuneKit: 1 x Success
[08:35:05] install Shizuku: 1 x Success
[08:35:15] APK Shizuku: /data/app/~~4tvznk693F4vstTqW0FLlg==/moe.shizuku.privileged.api-B5IeftmLzGDcCcm1jVoqwg==/base.apk
[08:36:19] pm grant API_V23 selesai
[08:36:28] pidof tunekit: 
[08:36:28] foreground:       topResumedActivity=ActivityRecord{c3aa123 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity} t8}
  ResumedActivity: ActivityRecord{c3aa123 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity} t8}
[08:36:28] foreground bukan TuneKit, start ulang
[08:36:35] foreground setelah retry:       topResumedActivity=ActivityRecord{c3aa123 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity} t8}
  ResumedActivity: ActivityRecord{c3aa123 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity} t8}
[08:36:35] pidof tunekit akhir: 6715
[08:36:38] tap_text: teks 'Segarkan' TIDAK ditemukan di emu-test/ui-launch.xml
[08:36:47] Total meminfo muncul: 0
[08:36:47] tap_text: teks 'Preset' TIDAK ditemukan di emu-test/ui-dashboard.xml
[08:36:51] tap_text: teks 'Seimbang' TIDAK ditemukan di emu-test/ui-preset.xml
[08:36:58] dialog preset: 0 tombol OK
[08:36:58] tap_text: teks 'OK' TIDAK ditemukan di emu-test/ui-preset-dialog.xml
