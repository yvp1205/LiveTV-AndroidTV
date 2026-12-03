# LiveTV App for Android TV

Decompiled source code and supporting files for the **LiveTV** Android TV app
(`com.nk.live_tv`), pulled from a device over ADB and decompiled with
[jadx](https://github.com/skylot/jadx) v1.5.7.

## Contents

| Path | Description |
|---|---|
| `sources/` | Decompiled Java source code (jadx output), for reference |
| `resources/` | Decoded `AndroidManifest.xml`, resources (`res/`), assets, and other supporting files |
| `app-src/` | Rebuildable smali + resources (`apktool` output), used by CI to rebuild the APK |
| `.github/workflows/release-apk.yml` | GitHub Actions workflow that rebuilds, signs, and releases the APK |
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
apktool d com.nk.live_tv.apk -o app-src
```

> Note: this is **decompiled** code, not the original build output. Class and
> method names recovered from the dex may be obfuscated or incomplete, and some
> methods may not decompile cleanly.

## Releasing a new APK

`.github/workflows/release-apk.yml` runs on every pushed `v*` tag. It rebuilds
`app-src/` with apktool, zipaligns and signs the APK with your keystore, then
attaches `app-release.apk` to a GitHub Release.

Before tagging, add these four **repository secrets** (Settings → Secrets and
variables → Actions → New repository secret):

| Secret | Value |
|---|---|
| `KEYSTORE_BASE64` | Base64 of your signing keystore (`base64 -w0 release.jks`) |
| `KEYSTORE_PASSWORD` | Keystore password |
| `KEY_ALIAS` | Key alias inside the keystore |
| `KEY_PASSWORD` | Key password |

Then create and push a tag:

```bash
git tag v2.1.0
git push origin v2.1.0
```

To generate a fresh keystore locally:

```bash
keytool -genkeypair -v -keystore release.jks -alias livetv \
  -keyalg RSA -keysize 2048 -validity 10000
```

Never commit the keystore — `*.jks` / `*.keystore` are gitignored.

## Disclaimer

This repository is for **educational and research purposes only**. The
application is the property of its respective developers/owners. No affiliation
or endorsement is implied. Make sure you have the right to redistribute
this content before publishing.
