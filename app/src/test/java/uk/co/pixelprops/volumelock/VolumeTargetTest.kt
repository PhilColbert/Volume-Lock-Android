package uk.co.pixelprops.volumelock
import org.junit.Assert.assertEquals
import org.junit.Test
class VolumeTargetTest {
    private fun targetIndex(percent: Int, max: Int): Int = ((percent.coerceIn(0, 100) / 100.0) * max).toInt().coerceIn(0, max)
    @Test fun targetPercentIsClamped() {
        assertEquals(0, targetIndex(-5, 15))
        assertEquals(15, targetIndex(120, 15))
        assertEquals(12, targetIndex(80, 15))
    }
    @Test fun targetIndexUsesDeviceStreamRange() {
        assertEquals(8, targetIndex(80, 10))
        assertEquals(4, targetIndex(40, 10))
    }
}
