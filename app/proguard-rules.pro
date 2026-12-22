# Add project specific ProGuard rules here.

# Keep Kotlin metadata for reflection-free Hilt DI
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ComponentSupplier { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper { *; }
-keepclasseswithmembers class * {
    @dagger.hilt.android.lifecycle.HiltViewModel <init>(...);
}

# kotlinx.serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.devilai.app.**$$serializer { *; }
-keepclassmembers class com.devilai.app.** {
    *** Companion;
}

# OkHttp / Retrofit (never expose RetrofitLoggingInterceptor secrets)
-assumenosideeffects class okhttp3.internal.platform.Platform {
    public *** info(...);
}
-assumenosideeffects class okhttp3.internal.platform.AndroidPlatform {
    public *** log(...);
}

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-dontwarn androidx.room.paging.**

# AndroidX
-keep class androidx.** { *; }
-keep interface androidx.** { *; }

# Keep actual API interfaces
-keep,allowobfuscation,allowshrinking interface * {
    @retrofit2.http.* <methods>;
}
