# Keep model classes for serialization
-keep class com.ayushman.animeversepro.data.remote.dto.** { *; }
-keep class com.ayushman.animeversepro.domain.model.** { *; }
# Retrofit
-keepattributes Signature
-keepattributes Exceptions
-keepattributes *Annotation*
# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**
# Kotlinx Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
*** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
kotlinx.serialization.KSerializer serializer(...);
}
# Keep Serializers
-keep,includedescriptorclasses class com.ayushman.animeversepro.**$$serializer { *; }
-keepclassmembers class com.ayushman.animeversepro.** {
*** Companion;
}
-keepclasseswithmembers class com.ayushman.animeversepro.** {
kotlinx.serialization.KSerializer serializer(...);
}