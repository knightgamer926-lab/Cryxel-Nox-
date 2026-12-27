# Cryxel NOX

**Phase 1 source prototype. Not yet built or tested on a device.**

Android-first local media player with a simple file picker, playback controls, a Media3 playback service and initial Android Auto discovery metadata.

## Build APK
Open **Actions > Build Cryxel NOX debug APK** and run the workflow, or wait for the automatic build triggered by a push to `main`. If it succeeds, download the `Cryxel-NOX-debug-apk` artifact and extract `app-debug.apk`.

## Test plan
1. Verify GitHub Actions build passes.
2. Install debug APK on HONOR X9c.
3. Choose a local audio file, play/pause/stop.
4. Lock the phone and verify background audio and notification controls.
5. Verify Android Auto discovery and playback with Google's Desktop Head Unit, then test actual head unit.

## Known limitations
- Android Auto browsing currently returns an empty library; full in-car playback is not ready.
- YouTube background playback is not implemented.
- No PixelPlayer code has been copied.
- No real device testing or build verification yet.
- Preserve the older Cryxel player and its data; no destructive changes.
- No external distribution without user approval.
