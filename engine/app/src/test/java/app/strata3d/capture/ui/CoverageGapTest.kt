package app.strata3d.capture.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CoverageGapTest {
    @Test fun `complete ring has no gap`() {
        assertNull(largestGap(List(24) { true }))
    }

    @Test fun `empty ring is one full gap`() {
        assertEquals(0 to 360, largestGap(List(24) { false }))
    }

    @Test fun `largest gap is reported in degrees from the top of the dial`() {
        val ring = MutableList(24) { true }
        for (i in 8..13) ring[i] = false
        ring[5] = false
        assertEquals(120 to 210, largestGap(ring))
    }

    @Test fun `a gap that wraps around the start is counted once`() {
        val ring = MutableList(24) { true }
        for (i in listOf(22, 23, 0, 1)) ring[i] = false
        assertEquals(330 to 30, largestGap(ring))
    }
}
