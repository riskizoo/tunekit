## gradle (tail)

Welcome to Gradle 9.9.4!

Here are the highlights of this release:
 - Performance improvements for Kotlin DSL compilation
 - Test filtering for non-method JUnit Platform tests
 - Wrapper settings preserved on upgrade
 - Predefined groups in the Problems API

For more details see https://docs.gradle.org/9.9.4/release-notes.html

To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/9.9.4/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 
> Task :app:preBuild UP-TO-DATE
> Task :app:preDebugBuild UP-TO-DATE
> Task :app:mergeDebugNativeDebugMetadata NO-SOURCE
> Task :app:compileDebugAidl FAILED

[Incubating] Problems report is available at: file:///home/runner/work/tunekit/tunekit/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':app:compileDebugAidl' (registered by plugin 'com.android.internal.application').
> Cannot mutate the dependencies of configuration ':app:debugCompileClasspath' after the configuration was resolved. After a configuration has been observed, it should not be modified.

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights from a Build Scan (powered by Develocity).
> Get more help at https://help.gradle.org.

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.9.4/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD FAILED in 1m 12s
1 actionable task: 1 executed
## ndk (tail)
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
[1m[92m    Finished[0m `release` profile [optimized] target(s) in 6.30s
    Building x86_64 (x86_64-linux-android)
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
[1m[92m    Finished[0m `release` profile [optimized] target(s) in 6.55s
     Copying libraries to /home/runner/work/tunekit/tunekit/app/src/main/jniLibs
