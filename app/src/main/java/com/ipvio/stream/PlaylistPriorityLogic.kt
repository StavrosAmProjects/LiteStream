package com.ipvio.stream

/** Load the chosen primary first, then secondary subscriptions in saved rank order. */
object PlaylistPriorityLogic {
    fun startupIndex(ranked: Boolean, active: Int, size: Int): Int =
        if (ranked && size > 0) 0 else active.coerceIn(0, maxOf(0, size - 1))

    fun secondaryIndices(size: Int, active: Int, shown: (Int) -> Boolean): List<Int> =
        (0 until size).filter { it != active && shown(it) }
}
