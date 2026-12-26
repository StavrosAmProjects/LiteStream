#!/usr/bin/env python3
"""Regenerates desktop-src/DesktopRoot.kt from the Android MainActivity.kt (drops the Activity class, keeps App/SmoothSpec/...).
Run from the mac/ folder after pulling changes to ../app: python3 tools/make-desktop-sources.py"""
import pathlib
src = pathlib.Path('../app/src/main/java/com/ipvio/stream/MainActivity.kt').read_text()
a = src.index('class MainActivity : ComponentActivity() {')
b = src.index('@OptIn(ExperimentalFoundationApi::class)\nval SmoothSpec')
out = src[:a] + src[b:]
for imp in ['import android.os.Bundle\n', 'import androidx.activity.ComponentActivity\n', 'import androidx.activity.compose.setContent\n',
            'import coil.Coil\n', 'import coil.ImageLoader\n', 'import coil.memory.MemoryCache\n']:
    out = out.replace(imp, '')
out = out.replace('package com.ipvio.stream\n', 'package com.ipvio.stream\n\n// Generated from app/.../MainActivity.kt by tools/make-desktop-sources.py: the Activity class is removed, the UI root is unchanged.\n', 1)
pathlib.Path('desktop-src/DesktopRoot.kt').write_text(out)
print('desktop-src/DesktopRoot.kt written,', len(out.splitlines()), 'lines')

# LiveTimeshift: the live buffer (tap://) is a Media3 data source, so on the desktop live TV plays directly.
lt = pathlib.Path('../app/src/main/java/com/ipvio/stream/LiveTimeshift.kt').read_text()
a = "fun wanted(url: String, forRecording: Boolean = false): Boolean = (LiveSettings.timeshift || forRecording) && TapLogic.tappable(url)"
assert a in lt, "LiveTimeshift.wanted changed: update tools/make-desktop-sources.py"
lt = lt.replace(a, "fun wanted(url: String, forRecording: Boolean = false): Boolean = false   // desktop: no live buffer yet, plays directly")
b = "    fun start(c: Context, player: ExoPlayer, url: String): Boolean {\n"
assert b in lt, "LiveTimeshift.start changed: update tools/make-desktop-sources.py"
lt = lt.replace(b, b + "        return false   // desktop: no live buffer yet; the caller then plays the stream directly\n        @Suppress(\"UNREACHABLE_CODE\")\n", 1)
# VLC prepare already opens the stream; avoid seekToDefaultPosition + prepare (two connections).
retry = "else -> { player.seekToDefaultPosition(); player.prepare() }"
assert retry in lt, "LiveTimeshift.reconnect changed: review desktop retry"
lt = lt.replace(retry, "else -> player.currentMediaItem?.let { player.setMediaItem(it, 0L); player.prepare() }")
lt = lt.replace('package com.ipvio.stream\n', 'package com.ipvio.stream\n\n// Generated from app/.../LiveTimeshift.kt by tools/make-desktop-sources.py (live buffer switched off on the desktop).\n', 1)
pathlib.Path('desktop-src/LiveTimeshift.kt').write_text(lt)
print('desktop-src/LiveTimeshift.kt written')
