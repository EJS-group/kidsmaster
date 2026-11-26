# Keep Coroutines
-keepnames class kotlinx.coroutines.InternalStacktraceAgentsKt { *; }
-keepclassmembers class kotlinx.coroutines.** { *; }

# Keep Compose & Material3
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# Keep Coil Image Loader
-keep class coil.** { *; }
-dontwarn coil.**

# Keep Google Play Mobile Ads (AdMob)
-keep class com.google.android.gms.ads.** { *; }
-dontwarn com.google.android.gms.ads.**
-keep class com.google.ads.** { *; }
-dontwarn com.google.ads.**
-keep class com.google.android.gms.internal.ads.** { *; }
-dontwarn com.google.android.gms.internal.ads.**

# Keep Google Play In-App Updates SDK
-keep class com.google.android.play.core.** { *; }
-dontwarn com.google.android.play.core.**

# Keep app package models & utility objects
-keep class com.kids.kidap.** { *; }
