# TuneKit

App tuner Android dengan **UI Kotlin** dan **core Rust** (di-bind ke Kotlin via UniFFI). Eksekusi shell dilakukan lewat **Shizuku**.

> Status: build debug dari GitHub Actions. **Semua fitur BELUM diuji di perangkat nyata** — gunakan dengan sadar risiko.

## Fitur

- 7 tab (ala UltDroid, branding orisinal): Dashboard (grafik RAM), Preset, RAM, Game, Sistem, Ekstra, Tentang
- Preset perintah: Hemat Baterai / Seimbang / Performa / Game (thermal override/reset, fixed perf mode, skala animasi, low_power)
- Renice per-app (prioritas di-clamp -20..19)
- Monitoring RAM/CPU via `dumpsys` (parser meminfo di Rust)
- `pm clear` dengan **konfirmasi keras** (harus ketik HAPUS; data hilang permanen, tanpa restore)
- Keep-screen-on + nilai pemulihan
- Info ZRAM read-only (`mm_stat`)
- Preloader gaya vmtouch (file masuk page cache)
- 13 unit test Rust, termasuk uji anti-brick (token terlarang) dan wajib-konfirmasi perintah berisiko

## Batasan keamanan (disengaja)

- **TANPA izin INTERNET** di manifest
- **TANPA PacketSDK / sharing bandwidth**
- Tidak ada komponen exported tanpa proteksi (provider Shizuku dilindungi permission sistem, sesuai dokumentasi resmi)
- Semua perintah berisiko wajib konfirmasi + membawa perintah pemulihan; tidak ada perintah yang bisa merusak perangkat
- Tanpa keystore/rahasia di source; build debug saja

## Cara pasang

1. Build debug ini **tidak ditandatangani key rilis** — pasang langsung (install APK debug).
2. Install [Shizuku](https://shizuku.rikka.app/) di HP, lalu jalankan layanannya (via wireless debugging di Android 11+ atau lewat adb/PC).
3. Buka TuneKit → akan diminta izin Shizuku → setujui (setelah Shizuku berjalan).
4. Mulai dari tab Dashboard → Segarkan untuk cek RAM.

## Build sendiri

Workflow GitHub Actions (`.github/workflows/build.yml`) menjalankan: `cargo test` → generate binding UniFFI → `cargo ndk` (arm64-v8a + armeabi-v7a) → `gradle assembleDebug` → upload artifact + release.

Struktur:

- `core/` — crate Rust `tunekit-core` (pembangun & validator perintah, parser, tes)
- `uniffi-bindgen/` — helper generate binding Kotlin
- `app/` — proyek Android (Kotlin, Material 3, minSdk 26 / targetSdk 34, teks Indonesia)
