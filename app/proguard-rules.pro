# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# Retrofit does reflection on generic parameters. InnerClasses is required to use Signature and
# EnclosingMethod is required to use InnerClasses.
-keepattributes Signature, InnerClasses, EnclosingMethod

# Retrofit does reflection on method and parameter annotations.
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations

# Retain service method parameters when optimizing.
-keepclassmembers,allowshrinking,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}

# Ignore annotation used for build tooling.
-dontwarn org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement

# Keep generic signature of Call, Response (R8 full mode strips signatures from non-kept items).
-keep,allowobfuscation interface retrofit2.Call
-keep,allowobfuscation interface retrofit2.Response

# With R8 full mode generic signatures are stripped for classes that are not
# kept. Suspend functions are wrapped in continuations that are not kept
# so the generic signatures are not preserved for them either.
# Use -keepnames if the classes are kept. Otherwise the wrapper classes
# will be renamed and the signature lost.
-keep,allowobfuscation class kotlin.coroutines.Continuation

# Room
-keep class * extends androidx.room.RoomDatabase
-keep class * extends androidx.room.Entity

# Hilt
-keep class * extends dagger.hilt.android.internal.AndroidInjector { *; }
-keep class * extends dagger.hilt.processor.internal.aggregatedroot.codegen.Root { *; }
-keep class * extends dagger.hilt.processor.internal.aliasof.codegen.Alias { *; }
-keep class * extends dagger.hilt.processor.internal.uninstallmodules.codegen.UninstallModules { *; }
-keep class * extends dagger.hilt.processor.internal.definecomponent.codegen.DefineComponent { *; }
-keep class * extends dagger.hilt.processor.internal.definecomponent.codegen.DefineComponentNoParent { *; }
-keep class * extends dagger.hilt.processor.internal.earlyentrypoint.codegen.EarlyEntryPoint { *; }

# Moshi
-keep class com.squareup.moshi.** { *; }
-keepnames class kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoaderImpl

# OkHttp
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }
-dontwarn okhttp3.**

# Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler
-keepclassmembers class kotlinx.coroutines.CoroutineExceptionHandler {
    public *;
}

# WorkManager
-keep class androidx.work.impl.WorkManagerInitializer { *; }
-keep class androidx.work.impl.background.systemalarm.SystemAlarmService { *; }
-keep class androidx.work.impl.background.systemalarm.ConstraintProxy { *; }
-keep class androidx.work.impl.background.systemalarm.ConstraintProxy$* { *; }
-keep class androidx.work.impl.background.systemjob.SystemJobService { *; }
-keep class androidx.work.impl.utils.ForceStopRunnable { *; }
-keep class androidx.work.impl.utils.ForceStopRunnable$* { *; }

-keep public class com.qweather.sdk.QWeather {
    public *;
}

-keep public class com.qweather.sdk.basic.**{ *; }
-keepclassmembers class com.qweather.sdk.basic** { *; }

-keep public class com.qweather.sdk.parameter.**{ *; }
-keepclassmembers class com.qweather.sdk.parameter** { *; }

-keep public class com.qweather.sdk.response.**{ *; }
-keepclassmembers class com.qweather.sdk.response** { *; }

-keep interface com.qweather.sdk.Callback{  *; }
-keep interface com.qweather.sdk.TokenGenerator{  *; }
-keep public class com.qweather.sdk.JWTGenerator {
    public *;
}