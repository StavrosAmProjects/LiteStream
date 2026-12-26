# LiteStream macOS checkout

Source snapshot for continuing the macOS port. The macOS Gradle project uses shared Kotlin and resources under app/src. Keep the app and mac directories together.

## Build on macOS

Install JDK 17+ and VLC 3.x. From the checkout root run

    cd mac
    ./tools/check.sh
    ./tools/check.sh test
    ./gradlew createDistributable

The packaged app is under build/compose/binaries/main/app/LiteStream.app inside mac. For a DMG run ./gradlew packageDmg.

## Status

The last source compiled on the user's Mac for the delivered Apple Silicon app. Visual icons, keyboard navigation and playback still need hands-on verification. The desktop port omits the Android adaptive bitrate cap. Arrow keys, Enter and Escape are mapped through the desktop compatibility layer.

This is a source snapshot without Git history or generated build outputs. The shared app directory contains the sources used by the desktop build and is not a standalone Android checkout. The macOS icon is included in mac/icons.

Authoritative repository: https://github.com/StavrosAmProjects/LiteStream, branch `LiteStream_Mac`. See V9-STATUS.md for test and release status. Keep the v8 checkpoint until v9 has passed hands-on playback testing.
