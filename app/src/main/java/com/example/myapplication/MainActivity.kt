package com.kids.kidap

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.google.android.gms.ads.MobileAds
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.install.InstallStateUpdatedListener
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.InstallStatus
import com.google.android.play.core.install.model.UpdateAvailability
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.google.android.play.core.appupdate.AppUpdateInfo
import com.google.android.play.core.install.InstallException
import com.kids.kidap.BuildConfig
import com.kids.kidap.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val TAG = "AppUpdateManager"
    private var appUpdateManager: AppUpdateManager? = null
    private val updateRequestCode = 123
    private var showUpdateDialog by mutableStateOf(false)
    private var pendingUpdateInfo: AppUpdateInfo? = null

    private val installStateUpdatedListener = InstallStateUpdatedListener { state ->
        if (state.installStatus() == InstallStatus.DOWNLOADED) {
            showUpdateCompletedToast()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialize the ads SDK without loading full-screen ads during cold start.
        try {
            MobileAds.initialize(this) {
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize MobileAds: ${e.message}", e)
        }

        // Initialize AppUpdateManager safely
        try {
            appUpdateManager = AppUpdateManagerFactory.create(this)
            appUpdateManager?.registerListener(installStateUpdatedListener)
            checkForUpdate()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize AppUpdateManager: ${e.message}", e)
        }
        
        // Initialize SoundUtils (TTS) safely
        try {
            SoundUtils.init(this)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize SoundUtils: ${e.message}", e)
        }

        // Hide system bars (Immersive Mode) safely
        try {
            val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
            windowInsetsController.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
        } catch (e: Exception) {
            Log.e(TAG, "Failed to set immersive mode: ${e.message}", e)
        }

        setContent {
            MyApplicationTheme {
                AppNavGraph()
                
                if (showUpdateDialog) {
                    UpdateDialog(
                        onUpdateClick = {
                            showUpdateDialog = false
                            startActualUpdate()
                        },
                        onDismiss = { showUpdateDialog = false }
                    )
                }
            }
        }
    }

    private fun checkForUpdate() {
        val manager = appUpdateManager ?: return
        try {
            Log.d(TAG, "Checking for update... Current version: ${BuildConfig.VERSION_CODE}")
            val appUpdateInfoTask = manager.appUpdateInfo
            appUpdateInfoTask.addOnSuccessListener { appUpdateInfo ->
                val availability = appUpdateInfo.updateAvailability()
                val availableVersion = appUpdateInfo.availableVersionCode()
                
                Log.d(TAG, "Update availability: $availability, Available version: $availableVersion")

                val isUpdateAvailable = availability == UpdateAvailability.UPDATE_AVAILABLE
                val isNewerVersion = availableVersion > BuildConfig.VERSION_CODE
                val isUpdateAllowed = appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE) || 
                                    appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)

                if (isUpdateAvailable && isNewerVersion && isUpdateAllowed) {
                    Log.i(TAG, "New version available! Showing update dialog.")
                    pendingUpdateInfo = appUpdateInfo
                    showUpdateDialog = true
                } else {
                    Log.d(TAG, "No update needed or allowed. " +
                            "Available: $isUpdateAvailable, Newer: $isNewerVersion, Allowed: $isUpdateAllowed")
                }
            }.addOnFailureListener { exception ->
                if (exception is InstallException && exception.errorCode == -6) {
                    Log.d(TAG, "Update check failed: Install not allowed due to device state (-6).")
                } else {
                    Log.e(TAG, "Failed to check for updates: ${exception.message}", exception)
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Exception during checkForUpdate: ${e.message}", e)
        }
    }

    private fun startActualUpdate() {
        val manager = appUpdateManager ?: return
        pendingUpdateInfo?.let { appUpdateInfo ->
            try {
                if (appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)) {
                    manager.startUpdateFlowForResult(
                        appUpdateInfo,
                        AppUpdateType.IMMEDIATE,
                        this,
                        updateRequestCode
                    )
                } else if (appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)) {
                    manager.startUpdateFlowForResult(
                        appUpdateInfo,
                        AppUpdateType.FLEXIBLE,
                        this,
                        updateRequestCode
                    )
                }
            } catch (e: Exception) {
                Log.e(TAG, "Exception during startActualUpdate: ${e.message}", e)
            }
        }
    }

    private fun showUpdateCompletedToast() {
        Toast.makeText(
            applicationContext,
            "Update downloaded! Restarting to install...",
            Toast.LENGTH_LONG
        ).show()
        // Automatically complete the update after a short delay
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            try {
                appUpdateManager?.completeUpdate()
            } catch (e: Exception) {
                Log.e(TAG, "Exception completing update: ${e.message}", e)
            }
        }, 2000)
    }

    override fun onResume() {
        super.onResume()
        val manager = appUpdateManager ?: return
        try {
            manager.appUpdateInfo.addOnSuccessListener { appUpdateInfo ->
                val availability = appUpdateInfo.updateAvailability()
                val installStatus = appUpdateInfo.installStatus()
                
                Log.d(TAG, "onResume: Availability: $availability, InstallStatus: $installStatus")

                // Handle Immediate Update stalling
                if (availability == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS) {
                    Log.i(TAG, "Resuming immediate update flow")
                    manager.startUpdateFlowForResult(
                        appUpdateInfo,
                        AppUpdateType.IMMEDIATE,
                        this,
                        updateRequestCode
                    )
                }
                // Handle Flexible Update already downloaded
                if (installStatus == InstallStatus.DOWNLOADED) {
                    Log.i(TAG, "Flexible update already downloaded. Prompting completion.")
                    showUpdateCompletedToast()
                }
            }.addOnFailureListener { e ->
                if (e is InstallException && e.errorCode == -6) {
                    Log.d(TAG, "onResume: Update not allowed due to device state (-6).")
                } else {
                    Log.e(TAG, "onResume: Failed to get appUpdateInfo", e)
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Exception in onResume update check: ${e.message}", e)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            appUpdateManager?.unregisterListener(installStateUpdatedListener)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to unregister installStateUpdatedListener: ${e.message}", e)
        }
        try {
            SoundUtils.shutdown()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to shutdown SoundUtils: ${e.message}", e)
        }
    }

    @Deprecated("Use ActivityResultLauncher instead")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: android.content.Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == updateRequestCode) {
            if (resultCode != RESULT_OK) {
                // If the update is cancelled or fails, 
                // you can request to start the update again.
                checkForUpdate()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        HomeScreen(onCategoryClick = {})
    }
}
