package com.kids.kidap

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

@Composable
fun BannerAdView(adUnitId: String = "ca-app-pub-3940256099942544/6300978111") {
    val isInEditMode = LocalInspectionMode.current
    AndroidView(
        modifier = Modifier.fillMaxWidth(),
        factory = { context ->
            try {
                AdView(context).apply {
                    setAdSize(AdSize.BANNER)
                    this.adUnitId = adUnitId
                    if (!isInEditMode) {
                        loadAd(AdRequest.Builder().build())
                    }
                }
            } catch (e: Exception) {
                android.widget.FrameLayout(context)
            }
        }
    )
}
