# LiveTV App for Android TV

Decompiled source code and supporting files for the **LiveTV** Android TV app
(`com.nk.live_tv`), pulled from a device over ADB and decompiled with
[jadx](https://github.com/skylot/jadx) v1.5.7.

## Contents

| Path | Description |
|---|---|
| `sources/` | Decompiled Java source code (jadx output) |
| `resources/` | Decoded `AndroidManifest.xml`, resources (`res/`), assets, and other supporting files |
| `com.nk.live_tv.apk` | Original APK backup (local only — see `.gitignore`) |

## About the APK

- **Package:** `com.nk.live_tv`
- **Backup size:** ~48 MB
- **Source device:** Hisense Android TV (connected via ADB over Wi-Fi)
- **Framework:** Built with **Flutter** (Dart code compiled to native — see
  `resources/assets/flutter_assets/`); decompiled output is Java/Kotlin as
  recovered from the dex, with heavy obfuscation (`A`, `a0`, `p000a`, …)

## Decompilation

To reproduce the decompilation yourself:

```bash
jadx -d output --show-bad-code com.nk.live_tv.apk
```

> Note: this is **decompiled** code, not the original build output. Class and
> method names recovered from the dex may be obfuscated or incomplete, and some
> methods may not decompile cleanly.

## Disclaimer

This repository is for **educational and research purposes only**. The
application is the property of its respective developers/owners. No affiliation
or endorsement is implied. Make sure you have the right to redistribute
decided content before publishing.
