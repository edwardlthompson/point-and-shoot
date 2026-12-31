package dev.pointandshoot

import kotlin.math.abs

/**
 * Edge detector for the horizon "level lock" tick (IMP-13).
 *
 * Reports `true` once when the roll delta **enters** the level band ([enterDeg]). It re-arms only
 * after the delta leaves the wider [exitDeg] band, so a phone held near the 1.5° line does not
 * buzz on every sensor jitter. Pure math: the haptic itself lives in [CaptureHaptics].
 */
class LevelLockTracker(
    val enterDeg: Float = 1.5f,
    val exitDeg: Float = 2.5f,
) {
    init {
        require(enterDeg > 0f && exitDeg > enterDeg) { "need 0 < enterDeg < exitDeg" }
    }

    private var inLevel = false

    /**
     * @param rollDeltaDeg signed degrees from the nearest cardinal, or NaN when gravity is not
     *   usable (face-up / face-down). NaN disarms the tracker.
     * @return true only on the update that enters the level band.
     */
    fun update(rollDeltaDeg: Float): Boolean {
        if (rollDeltaDeg.isNaN()) {
            inLevel = false
            return false
        }
        val mag = abs(rollDeltaDeg)
        if (!inLevel) {
            if (mag <= enterDeg) {
                inLevel = true
                return true
            }
            return false
        }
        if (mag > exitDeg) inLevel = false
        return false
    }
}
