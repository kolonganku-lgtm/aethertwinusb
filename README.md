# AetherSX2 Twin USB Multiplayer (experimental reconstruction)

**Version:** 0.1.0-twin-usb  
**Base package:** AetherSX2 alpha-1452 (versionCode 11714)  
**Package ID in supplied manifest:** `xyz.aethersx2.custom`

## Goal
Investigate direct support for two physical, identical Twin USB gamepads:
- keep the original controller name in the UI;
- distinguish connected Android input-device instances;
- keep Player 1 and Player 2 button/axis mappings independent;
- do not use a virtual gamepad, Shizuku, `uinput`, or an external remapper.

## What is in this repository
This repository contains the supplied JADX-style decompiler export (`sources/`, `smali/`,
`resources/`, native library files, and decompiler report), plus an experimental Java
patch proposal in `patches/twin-usb-experimental.patch`.

## Important build limitation
This is **not a complete Android/Gradle source project**. The supplied archive has no
`settings.gradle`, root/app `build.gradle`, Gradle wrapper, original APK, or native C/C++
source. `ANDROID-RECONSTRUCTION.txt` also reports seven failed Java method reconstructions.
The `.so` files are prebuilt binaries. Therefore this package cannot honestly produce a
working APK just by running Gradle, and the workflow intentionally reports this limitation
instead of generating a misleading artifact.

The patch is a proposal, not a verified final implementation. Android `InputDevice.getId()`
identifies an input instance while connected, but may change after reconnect/reboot. Also,
AetherSX2's native input-device registration and persisted binding format must be checked
before claiming independent player mappings work end-to-end.

## GitHub use
1. Upload the contents of this ZIP to a new GitHub repository (not the ZIP file itself).
2. Open **Actions** and run **Repository preflight**.
3. Read the workflow summary. It checks for Gradle build files and reports whether a real
   APK build can run.
4. To produce an APK, add/recover the complete buildable Android project and required
   native build inputs, then replace/extend the workflow with the project's actual build
   tasks.

## Version description
`0.1.0-twin-usb` — initial experimental reconstruction package; dual physical controller
separation is a development target, not yet a verified release feature.
