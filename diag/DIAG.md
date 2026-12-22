## gradle (tail)
To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/8.7/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 
> Task :app:preBuild UP-TO-DATE
> Task :app:preDebugBuild UP-TO-DATE
> Task :app:mergeDebugNativeDebugMetadata NO-SOURCE
> Task :app:checkKotlinGradlePluginConfigurationErrors
> Task :app:compileDebugAidl
> Task :app:generateDebugResValues
> Task :app:checkDebugAarMetadata
> Task :app:mapDebugSourceSetPaths
> Task :app:generateDebugResources
> Task :app:packageDebugResources
> Task :app:createDebugCompatibleScreenManifests
> Task :app:extractDeepLinksDebug
> Task :app:parseDebugLocalResources
> Task :app:mergeDebugResources
> Task :app:processDebugMainManifest
> Task :app:processDebugManifest
> Task :app:javaPreCompileDebug
> Task :app:mergeDebugShaders
> Task :app:compileDebugShaders NO-SOURCE
> Task :app:generateDebugAssets UP-TO-DATE
> Task :app:mergeDebugAssets
> Task :app:processDebugManifestForPackage
> Task :app:compressDebugAssets
> Task :app:desugarDebugFileDependencies
> Task :app:checkDebugDuplicateClasses
> Task :app:mergeDebugJniLibFolders
> Task :app:processDebugResources
> Task :app:mergeExtDexDebug
> Task :app:mergeLibDexDebug
> Task :app:mergeDebugNativeLibs
> Task :app:validateSigningDebug
> Task :app:writeDebugAppMetadata
> Task :app:writeDebugSigningConfigVersions

> Task :app:stripDebugDebugSymbols
Unable to strip the following libraries, packaging them as they are: libjnidispatch.so, libtunekit_core.so.

> Task :app:compileDebugKotlin FAILED
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:18:8 Unresolved reference: uniffi
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:19:8 Unresolved reference: uniffi
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:20:8 Unresolved reference: uniffi
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:25:32 Unresolved reference: TunekitCore
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:55:16 Unresolved reference: TunekitCore
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:77:49 Type mismatch: inferred type is Runnable but Shizuku.OnBinderReceivedListener was expected
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:89:52 Type mismatch: inferred type is Runnable but Shizuku.OnBinderReceivedListener was expected
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:117:87 Unresolved reference: Preset
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:119:82 Unresolved reference: Preset
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:121:82 Unresolved reference: Preset
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:123:78 Unresolved reference: Preset
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:176:80 Unresolved reference: ShellCommand
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:235:61 Unresolved reference: ShellCommand
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:246:82 Unresolved reference: it
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:248:36 Not enough information to infer type variable R
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:260:36 Unresolved reference: ShellCommand
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:271:76 Unresolved reference: it

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':app:compileDebugKotlin'.
> A failure occurred while executing org.jetbrains.kotlin.compilerRunner.GradleCompilerRunnerWithWorkers$GradleKotlinCompilerWorkAction
   > Compilation error. See log for more details

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights.
> Get more help at https://help.gradle.org.

BUILD FAILED in 1m 36s
29 actionable tasks: 29 executed
## ndk (tail)
[1m[92m   Compiling[0m serde v1.0.230
[1m[92m   Compiling[0m thiserror v1.0.69
[1m[92m   Compiling[0m serde_json v1.0.157
[1m[92m   Compiling[0m camino v1.2.6
[1m[92m   Compiling[0m anyhow v1.0.105
[1m[92m   Compiling[0m memchr v2.8.4
[1m[92m   Compiling[0m itoa v1.0.19
[1m[92m   Compiling[0m log v0.4.35
[1m[92m   Compiling[0m bytes v1.12.2
[1m[92m   Compiling[0m static_assertions v1.1.0
[1m[92m   Compiling[0m once_cell v1.21.4
[1m[92m   Compiling[0m uniffi_core v0.28.3
[1m[92m   Compiling[0m semver v1.0.28
[1m[92m   Compiling[0m cargo-platform v0.1.9
[1m[92m   Compiling[0m cargo_metadata v0.15.4
[1m[92m   Compiling[0m uniffi v0.28.3
[1m[92m   Compiling[0m tunekit-core v0.1.0 (/home/runner/work/tunekit/tunekit/core)
[1m[92m    Finished[0m `release` profile [optimized] target(s) in 6.32s
    Building x86_64 (x86_64-linux-android)
[1m[92m   Compiling[0m serde_core v1.0.230
[1m[92m   Compiling[0m zmij v1.0.23
[1m[92m   Compiling[0m serde v1.0.230
[1m[92m   Compiling[0m serde_json v1.0.157
[1m[92m   Compiling[0m camino v1.2.6
[1m[92m   Compiling[0m thiserror v1.0.69
[1m[92m   Compiling[0m anyhow v1.0.105
[1m[92m   Compiling[0m memchr v2.8.4
[1m[92m   Compiling[0m itoa v1.0.19
[1m[92m   Compiling[0m bytes v1.12.2
[1m[92m   Compiling[0m static_assertions v1.1.0
[1m[92m   Compiling[0m once_cell v1.21.4
[1m[92m   Compiling[0m log v0.4.35
[1m[92m   Compiling[0m uniffi_core v0.28.3
[1m[92m   Compiling[0m semver v1.0.28
[1m[92m   Compiling[0m cargo-platform v0.1.9
[1m[92m   Compiling[0m cargo_metadata v0.15.4
[1m[92m   Compiling[0m uniffi v0.28.3
[1m[92m   Compiling[0m tunekit-core v0.1.0 (/home/runner/work/tunekit/tunekit/core)
[1m[92m    Finished[0m `release` profile [optimized] target(s) in 6.59s
     Copying libraries to /home/runner/work/tunekit/tunekit/app/src/main/jniLibs
