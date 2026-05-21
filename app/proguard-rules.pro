# Add project-specific ProGuard rules here.

# CleverTap
-keep class com.clevertap.android.sdk.** { *; }
-dontwarn com.clevertap.android.sdk.**

# Firebase / FCM
-keep class com.google.firebase.** { *; }
-dontwarn com.google.firebase.**
