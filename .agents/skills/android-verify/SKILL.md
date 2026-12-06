---
name: android-verify
description: Runs tiered Gradle gates (checkFast, checkTask), verifies pinned JDK 21 daemon consistency, renders headless android preview, and deploys via Wireless ADB. Don't use for pure documentation updates or non-Android repos.
---
# Android Verify

1. Confirm `gradle/gradle-daemon-jvm.properties` is pinned to `toolchainVersion=21` (do not delete it).
2. Run `./gradlew checkFast` first; only proceed to `./gradlew checkTask` once formatting and compilation pass.
3. For Jetpack Compose UI changes, run `android preview` to visually verify rendered components in the terminal before installing an APK.
4. When deploying to hardware (direct TLS Wireless ADB over home Wi-Fi/Tailscale, Googlebook VM reverse SSH fallback, or direct HP Googlebook 14 target), run `android run` and verify live UI with `android layout` and `android screen capture --annotate -o ui.png`.
