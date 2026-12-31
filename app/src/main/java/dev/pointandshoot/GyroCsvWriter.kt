package dev.pointandshoot

/**
 * Gyroflow `.gcsv` IMU log writer (NEW-03). Follows the documented layout: identifier line,
 * `version,1.3`, scale keys, then `t,gx,gy,gz,ax,ay,az` rows.
 *
 * Units written: `t` is an integer count of milliseconds with `tscale=0.001` (seconds);
 * gyro in rad/s with `gscale=1`; accel in g with `ascale=1`. Orientation `XYZ` is the
 * identity mapping; confirm against the phone's IMU axes before relying on it in Gyroflow.
 */
object GyroCsvWriter {
    const val ID_LINE = "GYROFLOW IMU LOG"
    const val FORMAT_VERSION = "1.3"
    const val COLUMN_HEADER = "t,gx,gy,gz,ax,ay,az"
    const val TSCALE = "0.001"
    const val GSCALE = "1"
    const val ASCALE = "1"
    private const val NS_PER_MS = 1_000_000L
    private const val STANDARD_GRAVITY = 9.80665

    /** One IMU sample: timestamp in ns, gyro in rad/s, accel in m/s². */
    data class Sample(
        val timestampNs: Long,
        val gx: Double,
        val gy: Double,
        val gz: Double,
        val ax: Double,
        val ay: Double,
        val az: Double,
    )

    fun header(logId: String): String = buildString {
        append(ID_LINE).append('\n')
        append("version,").append(FORMAT_VERSION).append('\n')
        append("id,").append(logId.replace(',', '_')).append('\n')
        append("orientation,XYZ\n")
        append("tscale,").append(TSCALE).append('\n')
        append("gscale,").append(GSCALE).append('\n')
        append("ascale,").append(ASCALE).append('\n')
        append(COLUMN_HEADER).append('\n')
    }

    fun row(s: Sample): String {
        val tMs = s.timestampNs / NS_PER_MS
        return "$tMs,${num(s.gx)},${num(s.gy)},${num(s.gz)}," +
            "${num(s.ax / STANDARD_GRAVITY)},${num(s.ay / STANDARD_GRAVITY)},${num(s.az / STANDARD_GRAVITY)}"
    }

    fun format(logId: String, samples: List<Sample>): String = buildString {
        append(header(logId))
        samples.sortedBy { it.timestampNs }.forEach { append(row(it)).append('\n') }
    }

    private fun num(v: Double): String = "%.6f".format(java.util.Locale.ROOT, v)
}
