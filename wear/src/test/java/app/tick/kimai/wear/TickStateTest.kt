package app.tick.kimai.wear

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant

private const val H = 3600L

class TickStateTest {
    // Wednesday 03:00 in New York; the timer began Tuesday 22:00.
    private val now = Instant.parse("2026-12-30T08:00:00Z").toEpochMilli()
    private val state =
        TickState(
            running = true,
            begin = now - 5 * H * 1000,
            weekDone = 4 * H,
            todayDone = H,
            todayDate = "2026-12-30",
            zoneId = "America/New_York",
        )

    @Test
    fun countsARunningTimerFromMidnight() {
        assertEquals(4 * H, state.today(now))
        assertEquals(9 * H, state.week(now))
    }

    @Test
    fun countsAllOfATimerStartedToday() {
        assertEquals(3 * H, state.copy(begin = now - 2 * H * 1000).today(now))
    }

    @Test
    fun ignoresYesterdaysFinishedHours() {
        assertEquals(3 * H, state.copy(todayDate = "2026-12-29").today(now))
    }
}
