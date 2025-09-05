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


############################################################
# ProGuard Configuration Rules for the HealthTick App
#
# These rules prevent ProGuard/R8 from Re-Engineering or removing
# critical classes, interfaces, and data models that are required
# at runtime for reflection, dependency injection, or serialization.
############################################################


############################################################
# 1. Keep the Fake class
############################################################
# Purpose:
#   - Ensures the `Fake` class is NOT obfuscated or stripped during
#     code shrinking.
# Use Case:
#   - Required when the class is used via reflection, testing, or
#     as a marker for debugging or internal operations.
############################################################
-keep class chaitnya.healthtick.progaurd.Fake


############################################################
# 2. Keep all classes implementing FakeInterface
############################################################
# Purpose:
#   - Preserves all classes that implement `FakeInterface`.
# Use Case:
#   - When reflection or runtime polymorphism is used to dynamically
#     load classes implementing a common interface.
#   - Prevents R8 from removing or renaming these classes.
############################################################
-keep class * implements chaitnya.healthtick.progaurd.FakeInterface


############################################################
# 3. Keep all classes inside the `model` package
############################################################
# Purpose:
#   - Preserves all classes, methods, and fields in the `model` package.
# Use Case:
#   - Necessary for libraries like:
#       - Gson
#       - Moshi
#       - Firebase
#       - Kotlin Serialization
#   - These libraries rely on exact field names for proper
#     serialization/deserialization.
############################################################
-keep class chaitnya.healthtick.progaurd.model.** { *; }


############################################################
# 4. Keep all public members of MainActivity
############################################################
# Purpose:
#   - Keeps `MainActivity` and its public members intact.
# Use Case:
#   - Activities declared in the AndroidManifest must not be renamed,
#     or the Android system won't be able to load them.
#   - Public lifecycle methods (onCreate, onResume, etc.) and intent
#     handlers must remain unchanged.
############################################################
-keep class chaitnya.healthtick.progaurd.MainActivity { public *; }
