package com.ipvio.stream

import android.content.Context

/** Detect known earlier app identities without requesting broad package visibility. */
object ExistingInstalls {
    fun otherEditions(c: Context): List<String> = listOf(
        "com.litestream.tv" to "LiteStream production",
        "com.litestream.tv.test" to "LiteStream debug",
        "com.ipvio.stream" to "IPVIO Stream"
    ).filter { (id, _) -> id != c.packageName && runCatching { c.packageManager.getPackageInfo(id, 0) }.isSuccess }
        .map { it.second }
}
