package app.tick.kimai.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UpdaterTest {
    @Test
    fun picksOnlyThePhoneApk() {
        assertTrue(Updater.isPhoneApk("tick-0.17.0.apk", "0.17.0"))
        assertFalse(Updater.isPhoneApk("tick-wear-0.17.0.apk", "0.17.0"))
    }
}
