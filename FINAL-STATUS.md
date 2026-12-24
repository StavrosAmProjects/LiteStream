# LiteStream macOS finalization status

## Implemented

- DualView resolution limits are stored in the Media3 compatibility state and passed to VLC before opening a stream.
- VLC scales decoded frames to the requested dimensions, capped at 2560×1440.
- The Android-only bitrate limit is removed from generated macOS source because this VLC wrapper cannot enforce it reliably.
- The packaged app uses `mac/icons/LiteStream.icns`.
- The desktop window also uses the LiteStream brand mark during development runs.
- Arrow keys, Enter, Space, Escape, Backspace and M are mapped to the Android-TV-compatible key codes.
- F11 and Command-F toggle native fullscreen.
- Unit checks cover the video-limit handoff and desktop key mappings.
- Graphify outputs and update automation are part of the checkout.

## Required verification on macOS

Run `./tools/build-release.sh` from the checkout root. It tests, builds, verifies the signature and creates `release/LiteStream.app` plus a portable ZIP. Open the app and verify focus navigation, icons, fullscreen and playback with VLC installed.

The assistant sandbox could not start Gradle because network sockets used by Gradle's file-lock service are denied. This is an environment failure, not a successful compiler result.
