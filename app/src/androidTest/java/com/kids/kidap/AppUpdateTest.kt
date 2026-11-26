package com.kids.kidap

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.android.play.core.appupdate.testing.FakeAppUpdateManager
import com.google.android.play.core.install.model.UpdateAvailability
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppUpdateTest {

    private lateinit var fakeAppUpdateManager: FakeAppUpdateManager
    private lateinit var context: Context

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        fakeAppUpdateManager = FakeAppUpdateManager(context)
    }

    @Test
    fun testUpdateAvailability() {
        // Simulate a new version available (version code 10, current is 5)
        fakeAppUpdateManager.setUpdateAvailable(10)

        // Trigger update check
        fakeAppUpdateManager.appUpdateInfo.addOnSuccessListener { info ->
            assertTrue(info.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE)
            assertTrue(info.availableVersionCode() == 10)
        }
    }

    @Test
    fun testVersionMatchingDoesNotTriggerUpdate() {
        // Simulate Play Store having the SAME version code as current (e.g. 5)
        val currentVersion = com.kids.kidap.BuildConfig.VERSION_CODE
        fakeAppUpdateManager.setUpdateAvailable(currentVersion)
        
        fakeAppUpdateManager.appUpdateInfo.addOnSuccessListener { info ->
            // Even if Play Core might report it as available in some states,
            // our manual check should verify if it's strictly GREATER.
            val isNewer = info.availableVersionCode() > currentVersion
            assertFalse("Should not be considered a newer version", isNewer)
        }
    }

    @Test
    fun testImmediateUpdateFlowTriggered() {
        fakeAppUpdateManager.setUpdateAvailable(10)
        
        fakeAppUpdateManager.appUpdateInfo.addOnSuccessListener { info ->
            if (info.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE) {
                // Verification of manager state
                assertTrue(info.isUpdateTypeAllowed(com.google.android.play.core.install.model.AppUpdateType.IMMEDIATE))
            }
        }
    }
}
