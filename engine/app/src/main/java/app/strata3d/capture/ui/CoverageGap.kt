package app.strata3d.capture.ui

/**
 * Largest run of empty cells in a coverage ring as (startDeg, endDeg) on the dial: 0 degrees is the top of the dial
 * (the first photo), degrees grow clockwise as the dial is drawn. Null when the ring is complete.
 */
internal fun largestGap(ring: List<Boolean>): Pair<Int, Int>? {
    val n = ring.size
    if (n == 0 || ring.all { it }) return null
    val cellDeg = 360 / n
    if (ring.none { it }) return 0 to 360
    val first = ring.indexOfFirst { it }
    var bestStart = 0
    var bestLen = 0
    var curStart = 0
    var curLen = 0
    for (k in 1..n) {
        val i = (first + k) % n
        if (!ring[i]) {
            if (curLen == 0) curStart = i
            curLen++
            if (curLen > bestLen) {
                bestLen = curLen
                bestStart = curStart
            }
        } else {
            curLen = 0
        }
    }
    val startDeg = bestStart * cellDeg
    val endDeg = (startDeg + bestLen * cellDeg) % 360
    return startDeg to (if (endDeg == 0) 360 else endDeg)
}
