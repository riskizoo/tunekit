#!/usr/bin/env bash
# Uji TuneKit di emulator (revisi 4): install x86_64 native dulu (APK build kini universal,
# berisi lib x86_64), fallback --abi arm64-v8a; Shizuku via starter adb dengan retry.
set +e
cd "$GITHUB_WORKSPACE" || exit 1
mkdir -p emu-test

dump_ui() { # $1 file tujuan
  adb shell uiautomator dump /sdcard/ui.xml >/dev/null 2>&1
  adb pull /sdcard/ui.xml "$1" >/dev/null 2>&1
}

tap_text() { # $1 file ui dump, $2 potongan teks
  local node b x1 y1 x2 y2
  node=$(grep -o '<node[^>]*text="[^"]*'"$2"'["\]*[^"]*"[^>]*' "$1" 2>/dev/null | head -1)
  if [ -z "$node" ]; then
    echo "tap_text: teks '$2' tidak ditemukan di $1" >> emu-test/EMU.md
    return 1
  fi
  b=$(echo "$node" | grep -o 'bounds="\[[0-9]*,[0-9]*\]\[[0-9]*,[0-9]*\]"' | head -1 | grep -o '[0-9]*' | tr '\n' ' ')
  set -- $b
  x1=$1; y1=$2; x2=$3; y2=$4
  echo "tap_text: '$2' di $(( (x1+x2)/2 )),$(( (y1+y2)/2 ))" >> emu-test/EMU.md
  adb shell input tap $(( (x1+x2)/2 )) $(( (y1+y2)/2 ))
}

# 1) Install aplikasi
adb devices > emu-test/adb-devices.txt 2>&1
adb shell getprop ro.product.cpu.abilist > emu-test/abilist.txt 2>&1
adb install -r app.apk > emu-test/install-tunekit.txt 2>&1 || adb install --abi arm64-v8a app.apk >> emu-test/install-tunekit.txt 2>&1
adb shell pm path dev.tunekit.app >> emu-test/install-tunekit.txt 2>&1

# Shizuku terbaru
SHIZUKU_URL=$(curl -s https://api.github.com/repos/RikkaApps/Shizuku/releases/latest | grep -o 'https://[^"]*release\.apk' | tail -1)
echo "$SHIZUKU_URL" > emu-test/shizuku-url.txt
curl -sL -o shizuku.apk "$SHIZUKU_URL"
adb install -r shizuku.apk > emu-test/install-shizuku.txt 2>&1

# 2) Bukti manifest / izin
adb shell pm list packages > emu-test/packages.txt 2>&1
adb shell dumpsys package dev.tunekit.app > emu-test/pkg-tunekit.txt 2>&1
{
  echo "== izin pada manifest gabungan (dumpsys) =="
  grep -E 'android.permission' emu-test/pkg-tunekit.txt | grep -v 'CANNOT' | head -40
  echo ""
  echo "jumlah kemunculan INTERNET di manifest dump: $(grep -c INTERNET emu-test/pkg-tunekit.txt)"
} > emu-test/pkg-perms.txt

# 3) Shizuku: launch app, tunggu start.sh muncul, jalankan starter via adb (shell user)
adb shell monkey -p moe.shizuku.privileged.api 1 >/dev/null 2>&1
sleep 8
adb exec-out screencap -p > emu-test/01-shizuku-app.png
: > emu-test/shizuku-starter.txt
for p in /sdcard/Android/data/moe.shizuku.privileged.api/start.sh /storage/emulated/0/Android/data/moe.shizuku.privileged.api/start.sh; do
  echo "--- starter: $p ---" >> emu-test/shizuku-starter.txt
  adb shell sh "$p" >> emu-test/shizuku-starter.txt 2>&1
  sleep 5
  if adb shell ps -A 2>/dev/null | grep -qi shizuku_server; then
    echo "shizuku_server JALAN" >> emu-test/shizuku-starter.txt
    break
  fi
done
if ! adb shell ps -A 2>/dev/null | grep -qi shizuku_server; then
  echo "server belum jalan, coba launch Shizuku lagi lalu starter sekali lagi" >> emu-test/shizuku-starter.txt
  adb shell am force-stop moe.shizuku.privileged.api 2>/dev/null
  adb shell monkey -p moe.shizuku.privileged.api 1 >/dev/null 2>&1
  sleep 10
  adb shell sh /storage/emulated/0/Android/data/moe.shizuku.privileged.api/start.sh >> emu-test/shizuku-starter.txt 2>&1
  sleep 5
fi
adb shell ps -A | grep -i shizuku > emu-test/shizuku-proc.txt 2>&1
adb shell pm grant dev.tunekit.app moe.shizuku.manager.permission.API_V23 >> emu-test/shizuku-starter.txt 2>&1

# 4) Launch TuneKit (Shizuku app distop agar tidak menutupi foreground; server-nya memang tidak jalan)
adb shell am force-stop moe.shizuku.privileged.api 2>/dev/null
sleep 1
adb shell am start -W -n dev.tunekit.app/.MainActivity > emu-test/am-start.txt 2>&1
sleep 5
{ adb shell dumpsys activity activities 2>/dev/null | grep -E 'ResumedActivity|mFocusedWindow' | head -3; } > emu-test/foreground.txt
if ! grep -q tunekit emu-test/foreground.txt; then
  echo "foreground bukan TuneKit, start ulang" >> emu-test/am-start.txt
  adb shell am start -W -n dev.tunekit.app/.MainActivity >> emu-test/am-start.txt 2>&1
  sleep 5
  { adb shell dumpsys activity activities 2>/dev/null | grep -E 'ResumedActivity|mFocusedWindow' | head -3; } > emu-test/foreground.txt
fi
cat emu-test/foreground.txt >> emu-test/am-start.txt
adb exec-out screencap -p > emu-test/02-tunekit-launch.png

dump_ui emu-test/ui-launch.xml

# 5) Dashboard: Segarkan -> ShellRunner lewat Shizuku -> output dumpsys meminfo
tap_text emu-test/ui-launch.xml "Segarkan"
sleep 5
adb exec-out screencap -p > emu-test/03-dashboard-refresh.png
dump_ui emu-test/ui-dashboard.xml
{ grep -o 'text="[^"]\{3,\}"' emu-test/ui-dashboard.xml | head -40; } > emu-test/dashboard-output.txt

# 6) Tab Preset -> Seimbang -> dialog konfirmasi/eksekusi
tap_text emu-test/ui-dashboard.xml "Preset" || adb shell input tap 540 110
sleep 2
dump_ui emu-test/ui-preset.xml
tap_text emu-test/ui-preset.xml "Seimbang"
sleep 3
adb exec-out screencap -p > emu-test/04-preset-balanced.png
dump_ui emu-test/ui-preset-dialog.xml
grep -o 'text="[^"]\{4,\}"' emu-test/ui-preset-dialog.xml | head -40 > emu-test/preset-dialog.txt
if grep -q 'text="Lanjut"' emu-test/ui-preset-dialog.xml; then
  tap_text emu-test/ui-preset-dialog.xml "Lanjut"
  echo "dialog konfirmasi muncul, Lanjut diklik" >> emu-test/preset-dialog.txt
else
  echo "dialog konfirmasi tidak muncul (kemungkinan preset langsung aman atau Shizuku belum aktif)" >> emu-test/preset-dialog.txt
fi
sleep 4
adb exec-out screencap -p > emu-test/05-preset-result.png
dump_ui emu-test/ui-preset-result.xml
grep -o 'text="[^"]\{4,\}"' emu-test/ui-preset-result.xml | head -40 > emu-test/preset-result-text.txt
tap_text emu-test/ui-preset-result.xml "OK" 2>/dev/null

# 7) Logcat (window lebih panjang + deteksi crash)
adb logcat -d -t 5000 > emu-test/logcat.txt 2>&1
adb logcat -d 2>&1 | grep -E 'FATAL EXCEPTION|Force finishing activity|Process .*dev\.tunekit' | tail -20 > emu-test/crash.txt 2>&1

# 8) Ringkasan
{
  echo "# Uji emulator TuneKit (revisi 4)"
  echo ""
  echo "## ABI emulator"
  cat emu-test/abilist.txt
  echo ""
  echo "## Install TuneKit"
  cat emu-test/install-tunekit.txt
  echo ""
  echo "## am start -W + foreground"
  cat emu-test/am-start.txt
  echo ""
  echo "## Crash check"
  cat emu-test/crash.txt
  echo ""
  echo "## Shizuku starter + grant"
  tail -30 emu-test/shizuku-starter.txt
  echo ""
  echo "## Proses shizuku_server"
  cat emu-test/shizuku-proc.txt
  echo ""
  echo "## Teks UI dashboard setelah Segarkan"
  cat emu-test/dashboard-output.txt
  echo ""
  echo "## Dialog preset Seimbang"
  cat emu-test/preset-dialog.txt
  echo ""
  echo "## Teks hasil preset"
  cat emu-test/preset-result-text.txt
  echo ""
  echo "## Izin"
  cat emu-test/pkg-perms.txt
} > emu-test/EMU.md

# 9) Screenshot juga disimpan base64 agar bisa di-commit ke repo
for f in emu-test/*.png; do base64 -w0 "$f" > "$f.b64"; done

echo "EMULATOR SCRIPT SELESAI"
