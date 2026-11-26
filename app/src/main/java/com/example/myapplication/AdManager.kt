package com.kids.kidap

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

object AdManager {
    private const val TAG = "AdManager"

    // Test IDs
    private const val INTERSTITIAL_AD_UNIT_ID = "ca-app-pub-3940256099942544/1033173712"
    private const val REWARDED_AD_UNIT_ID = "ca-app-pub-3940256099942544/5224354917"

    private var interstitialAd: InterstitialAd? = null
    private var rewardedAd: RewardedAd? = null
    private var isLoadingInterstitialAd = false
    private var isLoadingRewardedAd = false

    fun loadInterstitialAd(context: Context) {
        if (interstitialAd != null || isLoadingInterstitialAd) return

        isLoadingInterstitialAd = true
        try {
            val adRequest = AdRequest.Builder().build()
            InterstitialAd.load(context, INTERSTITIAL_AD_UNIT_ID, adRequest,
                object : InterstitialAdLoadCallback() {
                    override fun onAdFailedToLoad(adError: LoadAdError) {
                        Log.d(TAG, "Interstitial failed to load: ${adError.message}")
                        interstitialAd = null
                        isLoadingInterstitialAd = false
                    }

                    override fun onAdLoaded(ad: InterstitialAd) {
                        Log.d(TAG, "Interstitial Ad was loaded.")
                        interstitialAd = ad
                        isLoadingInterstitialAd = false
                    }
                })
        } catch (e: Exception) {
            Log.e(TAG, "Exception loading Interstitial Ad: ${e.message}", e)
            interstitialAd = null
            isLoadingInterstitialAd = false
        }
    }

    fun showInterstitialAd(activity: Activity?, onAdClosed: () -> Unit) {
        if (activity == null || activity.isFinishing || activity.isDestroyed) {
            Log.d(TAG, "Activity unavailable to show interstitial ad.")
            onAdClosed()
            return
        }

        try {
            val ad = interstitialAd
            if (ad != null) {
                ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        Log.d(TAG, "Ad dismissed.")
                        interstitialAd = null
                        loadInterstitialAd(activity)
                        onAdClosed()
                    }

                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        Log.d(TAG, "Ad failed to show: ${adError.message}")
                        interstitialAd = null
                        onAdClosed()
                    }

                    override fun onAdShowedFullScreenContent() {
                        Log.d(TAG, "Ad showed fullscreen content.")
                    }
                }
                ad.show(activity)
            } else {
                Log.d(TAG, "The interstitial ad wasn't ready yet.")
                loadInterstitialAd(activity)
                onAdClosed()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Exception showing Interstitial Ad: ${e.message}", e)
            interstitialAd = null
            onAdClosed()
        }
    }

    fun loadRewardedAd(context: Context) {
        if (rewardedAd != null || isLoadingRewardedAd) return

        isLoadingRewardedAd = true
        try {
            val adRequest = AdRequest.Builder().build()
            RewardedAd.load(context, REWARDED_AD_UNIT_ID, adRequest,
                object : RewardedAdLoadCallback() {
                    override fun onAdFailedToLoad(adError: LoadAdError) {
                        Log.d(TAG, "Rewarded failed to load: ${adError.message}")
                        rewardedAd = null
                        isLoadingRewardedAd = false
                    }

                    override fun onAdLoaded(ad: RewardedAd) {
                        Log.d(TAG, "Rewarded Ad was loaded.")
                        rewardedAd = ad
                        isLoadingRewardedAd = false
                    }
                })
        } catch (e: Exception) {
            Log.e(TAG, "Exception loading Rewarded Ad: ${e.message}", e)
            rewardedAd = null
            isLoadingRewardedAd = false
        }
    }

    fun showRewardedAd(activity: Activity?, onRewardEarned: (Int) -> Unit) {
        if (activity == null || activity.isFinishing || activity.isDestroyed) {
            Log.d(TAG, "Activity unavailable to show rewarded ad.")
            return
        }

        try {
            val ad = rewardedAd
            if (ad != null) {
                ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        Log.d(TAG, "Rewarded Ad dismissed.")
                        rewardedAd = null
                        loadRewardedAd(activity)
                    }

                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        Log.d(TAG, "Rewarded Ad failed to show: ${adError.message}")
                        rewardedAd = null
                    }
                }
                ad.show(activity) { rewardItem ->
                    val rewardAmount = rewardItem.amount
                    val rewardType = rewardItem.type
                    Log.d(TAG, "User earned the reward: $rewardAmount $rewardType")
                    onRewardEarned(rewardAmount)
                }
            } else {
                Log.d(TAG, "The rewarded ad wasn't ready yet.")
                loadRewardedAd(activity)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Exception showing Rewarded Ad: ${e.message}", e)
            rewardedAd = null
        }
    }
}
