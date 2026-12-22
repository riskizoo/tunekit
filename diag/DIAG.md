===== bindgen.log (tail) =====
[1m[92m Downloading[0m crates ...
[1m[92m  Downloaded[0m anstream v1.0.1
[1m[92m  Downloaded[0m clap_derive v4.6.9
[1m[92m  Downloaded[0m anstyle-query v1.1.6
[1m[92m  Downloaded[0m clap_lex v1.1.2
[1m[92m  Downloaded[0m anstyle v1.0.15
[1m[92m  Downloaded[0m anstyle-parse v1.0.1
[1m[92m  Downloaded[0m colorchoice v1.0.6
[1m[92m  Downloaded[0m is_terminal_polyfill v1.70.2
[1m[92m  Downloaded[0m clap v4.6.10
[1m[92m  Downloaded[0m clap_builder v4.6.10
[1m[92m   Compiling[0m syn v3.0.10
[1m[92m   Compiling[0m unicase v2.10.0
[1m[92m   Compiling[0m fs-err v2.11.0
[1m[92m   Compiling[0m minimal-lexical v0.2.1
[1m[92m   Compiling[0m memchr v2.8.4
[1m[92m   Compiling[0m mime_guess v2.0.5
[1m[92m   Compiling[0m nom v7.1.3
[1m[92m   Compiling[0m siphasher v0.3.11
[1m[92m   Compiling[0m utf8parse v0.2.2
[1m[92m   Compiling[0m mime v0.3.18
[1m[92m   Compiling[0m uniffi_meta v0.28.3
[1m[92m   Compiling[0m anstyle-parse v1.0.1
[1m[92m   Compiling[0m scroll_derive v0.12.1
[1m[92m   Compiling[0m askama_parser v0.2.1
[1m[92m   Compiling[0m anstyle v1.0.15
[1m[92m   Compiling[0m colorchoice v1.0.6
[1m[92m   Compiling[0m heck v0.5.0
[1m[92m   Compiling[0m is_terminal_polyfill v1.70.2
[1m[92m   Compiling[0m anstyle-query v1.1.6
[1m[92m   Compiling[0m smawk v0.3.3
[1m[92m   Compiling[0m textwrap v0.16.4
[1m[92m   Compiling[0m weedle2 v5.0.0
[1m[92m   Compiling[0m anstream v1.0.1
[1m[92m   Compiling[0m scroll v0.12.0
[1m[92m   Compiling[0m plain v0.2.3
[1m[92m   Compiling[0m clap_lex v1.1.2
[1m[92m   Compiling[0m serde_derive v1.0.230
[1m[92m   Compiling[0m askama_escape v0.10.3
[1m[92m   Compiling[0m strsim v0.11.1
[1m[92m   Compiling[0m clap_derive v4.6.9
[1m[92m   Compiling[0m clap_builder v4.6.10
[1m[92m   Compiling[0m goblin v0.8.2
[1m[92m   Compiling[0m glob v0.3.4
[1m[92m   Compiling[0m clap v4.6.10
[1m[92m   Compiling[0m serde v1.0.230
[1m[92m   Compiling[0m basic-toml v0.1.10
[1m[92m   Compiling[0m cargo-platform v0.1.9
[1m[92m   Compiling[0m cargo_metadata v0.15.4
[1m[92m   Compiling[0m askama_derive v0.12.5
[1m[92m   Compiling[0m toml v0.5.11
[1m[92m   Compiling[0m uniffi_testing v0.28.3
[1m[92m   Compiling[0m askama v0.12.1
[1m[92m   Compiling[0m uniffi_udl v0.28.3
[1m[92m   Compiling[0m bincode v1.3.3
[1m[92m   Compiling[0m uniffi_bindgen v0.28.3
[1m[92m   Compiling[0m uniffi_macros v0.28.3
[1m[92m   Compiling[0m uniffi v0.28.3
[1m[92m   Compiling[0m uniffi-bindgen v0.1.0 (/home/runner/work/tunekit/tunekit/uniffi-bindgen)
[1m[92m    Finished[0m `dev` profile [unoptimized + debuginfo] target(s) in 16.72s
[1m[92m     Running[0m `target/debug/uniffi-bindgen generate --library target/debug/libtunekit_core.so --language kotlin --out-dir app/src/main/java`
Warning: Unable to auto-format tunekit_core.kt using ktlint: Os { code: 2, kind: NotFound, message: "No such file or directory" }
===== gradle-build.log (tail) =====
To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/8.7/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 
> Task :app:preBuild UP-TO-DATE
> Task :app:preDebugBuild UP-TO-DATE
> Task :app:mergeDebugNativeDebugMetadata NO-SOURCE
> Task :app:compileDebugAidl
> Task :app:checkKotlinGradlePluginConfigurationErrors
> Task :app:generateDebugResValues
> Task :app:checkDebugAarMetadata
> Task :app:mapDebugSourceSetPaths
> Task :app:generateDebugResources
> Task :app:packageDebugResources
> Task :app:createDebugCompatibleScreenManifests
> Task :app:extractDeepLinksDebug
> Task :app:parseDebugLocalResources
> Task :app:processDebugMainManifest
> Task :app:mergeDebugResources
> Task :app:processDebugManifest
> Task :app:javaPreCompileDebug
> Task :app:mergeDebugShaders
> Task :app:compileDebugShaders NO-SOURCE
> Task :app:generateDebugAssets UP-TO-DATE
> Task :app:mergeDebugAssets
> Task :app:compressDebugAssets
> Task :app:desugarDebugFileDependencies
> Task :app:checkDebugDuplicateClasses
> Task :app:mergeDebugJniLibFolders
> Task :app:mergeLibDexDebug
> Task :app:processDebugManifestForPackage
> Task :app:mergeDebugNativeLibs

> Task :app:stripDebugDebugSymbols
Unable to strip the following libraries, packaging them as they are: libjnidispatch.so, libtunekit_core.so.

> Task :app:validateSigningDebug
> Task :app:writeDebugAppMetadata
> Task :app:writeDebugSigningConfigVersions
> Task :app:processDebugResources
> Task :app:mergeExtDexDebug

> Task :app:compileDebugKotlin FAILED
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:77:49 Type mismatch: inferred type is Runnable but Shizuku.OnBinderReceivedListener was expected
e: file:///home/runner/work/tunekit/tunekit/app/src/main/java/dev/tunekit/app/MainActivity.kt:89:52 Type mismatch: inferred type is Runnable but Shizuku.OnBinderReceivedListener was expected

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

BUILD FAILED in 2m 26s
29 actionable tasks: 29 executed
===== ndk-build.log (tail) =====
warning: Environment variable `ANDROID_NDK_HOME = "/home/runner/work/tunekit/tunekit/android-sdk/ndk/26.3.11579264"` doesn't match `ANDROID_NDK_ROOT = "/usr/local/lib/android/sdk/ndk/27.3.13750724"`
    Building arm64-v8a (aarch64-linux-android)
[1m[92m   Compiling[0m serde_core v1.0.230
[1m[92m   Compiling[0m zmij v1.0.23
[1m[92m   Compiling[0m serde v1.0.230
[1m[92m   Compiling[0m camino v1.2.6
[1m[92m   Compiling[0m thiserror v1.0.69
[1m[92m   Compiling[0m serde_json v1.0.157
[1m[92m   Compiling[0m anyhow v1.0.105
[1m[92m   Compiling[0m memchr v2.8.4
[1m[92m   Compiling[0m itoa v1.0.19
[1m[92m   Compiling[0m static_assertions v1.1.0
[1m[92m   Compiling[0m once_cell v1.21.4
[1m[92m   Compiling[0m log v0.4.35
[1m[92m   Compiling[0m bytes v1.12.2
[1m[92m   Compiling[0m semver v1.0.28
[1m[92m   Compiling[0m cargo-platform v0.1.9
[1m[92m   Compiling[0m uniffi_core v0.28.3
[1m[92m   Compiling[0m cargo_metadata v0.15.4
[1m[92m   Compiling[0m uniffi v0.28.3
[1m[92m   Compiling[0m tunekit-core v0.1.0 (/home/runner/work/tunekit/tunekit/core)
[1m[92m    Finished[0m `release` profile [optimized] target(s) in 7.06s
    Building armeabi-v7a (armv7-linux-androideabi)
[1m[92m   Compiling[0m serde_core v1.0.230
[1m[92m   Compiling[0m zmij v1.0.23
[1m[92m   Compiling[0m serde v1.0.230
[1m[92m   Compiling[0m thiserror v1.0.69
[1m[92m   Compiling[0m serde_json v1.0.157
[1m[92m   Compiling[0m camino v1.2.6
[1m[92m   Compiling[0m anyhow v1.0.105
[1m[92m   Compiling[0m itoa v1.0.19
[1m[92m   Compiling[0m memchr v2.8.4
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
[1m[92m    Finished[0m `release` profile [optimized] target(s) in 6.27s
    Building x86_64 (x86_64-linux-android)
[1m[92m   Compiling[0m serde_core v1.0.230
[1m[92m   Compiling[0m zmij v1.0.23
[1m[92m   Compiling[0m serde v1.0.230
[1m[92m   Compiling[0m thiserror v1.0.69
[1m[92m   Compiling[0m serde_json v1.0.157
[1m[92m   Compiling[0m camino v1.2.6
[1m[92m   Compiling[0m anyhow v1.0.105
[1m[92m   Compiling[0m memchr v2.8.4
[1m[92m   Compiling[0m itoa v1.0.19
[1m[92m   Compiling[0m static_assertions v1.1.0
[1m[92m   Compiling[0m once_cell v1.21.4
[1m[92m   Compiling[0m log v0.4.35
[1m[92m   Compiling[0m bytes v1.12.2
[1m[92m   Compiling[0m uniffi_core v0.28.3
[1m[92m   Compiling[0m semver v1.0.28
[1m[92m   Compiling[0m cargo-platform v0.1.9
[1m[92m   Compiling[0m cargo_metadata v0.15.4
[1m[92m   Compiling[0m uniffi v0.28.3
[1m[92m   Compiling[0m tunekit-core v0.1.0 (/home/runner/work/tunekit/tunekit/core)
[1m[92m    Finished[0m `release` profile [optimized] target(s) in 6.45s
     Copying libraries to /home/runner/work/tunekit/tunekit/app/src/main/jniLibs
===== test.log (tail) =====
[1m[92m  Downloaded[0m uniffi_testing v0.28.3
[1m[92m  Downloaded[0m siphasher v0.3.11
[1m[92m  Downloaded[0m uniffi_meta v0.28.3
[1m[92m  Downloaded[0m scroll v0.12.0
[1m[92m  Downloaded[0m bincode v1.3.3
[1m[92m  Downloaded[0m glob v0.3.4
[1m[92m  Downloaded[0m mime v0.3.18
[1m[92m  Downloaded[0m paste v1.0.15
[1m[92m  Downloaded[0m quote v1.0.47
[1m[92m  Downloaded[0m zmij v1.0.23
[1m[92m  Downloaded[0m cargo_metadata v0.15.4
[1m[92m  Downloaded[0m static_assertions v1.1.0
[1m[92m  Downloaded[0m smawk v0.3.3
[1m[92m  Downloaded[0m unicase v2.10.0
[1m[92m  Downloaded[0m autocfg v1.5.2
[1m[92m  Downloaded[0m unicode-ident v1.0.27
[1m[92m  Downloaded[0m uniffi_core v0.28.3
[1m[92m  Downloaded[0m uniffi_udl v0.28.3
[1m[92m  Downloaded[0m weedle2 v5.0.0
[1m[92m  Downloaded[0m serde_core v1.0.230
[1m[92m  Downloaded[0m once_cell v1.21.4
[1m[92m  Downloaded[0m semver v1.0.28
[1m[92m  Downloaded[0m textwrap v0.16.4
[1m[92m  Downloaded[0m toml v0.5.11
[1m[92m  Downloaded[0m uniffi_macros v0.28.3
[1m[92m  Downloaded[0m basic-toml v0.1.10
[1m[92m  Downloaded[0m log v0.4.35
[1m[92m  Downloaded[0m minimal-lexical v0.2.1
[1m[92m  Downloaded[0m serde v1.0.230
[1m[92m  Downloaded[0m serde_derive v1.0.230
[1m[92m  Downloaded[0m bytes v1.12.2
[1m[92m  Downloaded[0m memchr v2.8.4
[1m[92m  Downloaded[0m nom v7.1.3
[1m[92m  Downloaded[0m uniffi_bindgen v0.28.3
[1m[92m  Downloaded[0m serde_json v1.0.157
[1m[92m  Downloaded[0m goblin v0.8.2
[1m[92m  Downloaded[0m unicode-width v0.2.3
[1m[92m  Downloaded[0m syn v3.0.10
[1m[92m  Downloaded[0m syn v2.0.119
[1m[92m   Compiling[0m proc-macro2 v1.0.107
[1m[92m   Compiling[0m unicode-ident v1.0.27
[1m[92m   Compiling[0m quote v1.0.47
[1m[92m   Compiling[0m serde v1.0.230
[1m[92m   Compiling[0m serde_core v1.0.230
[1m[92m   Compiling[0m anyhow v1.0.105
[1m[92m   Compiling[0m zmij v1.0.23
[1m[92m   Compiling[0m autocfg v1.5.2
[1m[92m   Compiling[0m fs-err v2.11.0
[1m[92m   Compiling[0m syn v3.0.10
[1m[92m   Compiling[0m syn v2.0.119
[1m[92m   Compiling[0m thiserror v1.0.69
[1m[92m   Compiling[0m camino v1.2.6
[1m[92m   Compiling[0m paste v1.0.15
[1m[92m   Compiling[0m serde_json v1.0.157
[1m[92m   Compiling[0m serde_derive v1.0.230
[1m[92m   Compiling[0m siphasher v0.3.11
[1m[92m   Compiling[0m itoa v1.0.19
[1m[92m   Compiling[0m bytes v1.12.2
[1m[92m   Compiling[0m memchr v2.8.4
[1m[92m   Compiling[0m thiserror-impl v1.0.69
[1m[92m   Compiling[0m uniffi_checksum_derive v0.28.3
[1m[92m   Compiling[0m uniffi_meta v0.28.3
[1m[92m   Compiling[0m bincode v1.3.3
[1m[92m   Compiling[0m cargo-platform v0.1.9
[1m[92m   Compiling[0m toml v0.5.11
[1m[92m   Compiling[0m semver v1.0.28
[1m[92m   Compiling[0m log v0.4.35
[1m[92m   Compiling[0m static_assertions v1.1.0
[1m[92m   Compiling[0m once_cell v1.21.4
[1m[92m   Compiling[0m cargo_metadata v0.15.4
[1m[92m   Compiling[0m uniffi_macros v0.28.3
[1m[92m   Compiling[0m uniffi_core v0.28.3
[1m[92m   Compiling[0m uniffi v0.28.3
[1m[92m   Compiling[0m tunekit-core v0.1.0 (/home/runner/work/tunekit/tunekit/core)
[1m[92m    Finished[0m `release` profile [optimized] target(s) in 13.12s
[1m[92m     Running[0m unittests src/lib.rs (target/release/build/tunekit-core/7815dbfa4e8222da/out/tunekit_core-7815dbfa4e8222da)

running 13 tests
test tests::test_anim_scale_and_format ... ok
test tests::test_fixed_perf_mode_on_off ... ok
test tests::test_forbidden_token_rejected ... ok
test tests::test_keep_screen_on_off ... ok
test tests::test_low_power_on_off ... ok
test tests::test_parse_meminfo_commas ... ok
test tests::test_parse_zram_mm_stat ... ok
test tests::test_pm_clear_confirm_no_restore ... ok
test tests::test_preset_game_keep_screen_on ... ok
test tests::test_preset_performance_thermal_override ... ok
test tests::test_preset_battery ... ok
test tests::test_renice_clamp ... ok
test tests::test_renice_rejects_bad_package ... ok

test result: ok. 13 passed; 0 failed; 0 ignored; 0 measured; 0 filtered out; finished in 0.00s

[1m[92m   Doc-tests[0m tunekit_core

running 0 tests

test result: ok. 0 passed; 0 failed; 0 ignored; 0 measured; 0 filtered out; finished in 0.01s

