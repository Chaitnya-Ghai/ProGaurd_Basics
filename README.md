# ProGuard Learning Repository

This repository is dedicated to **learning and experimenting with ProGuard and R8**, 
the code shrinking and obfuscation tools used in Android development.

ProGuard and R8 help:
- Reduce APK size by removing unused code (shrinking)
- Make reverse engineering harder by renaming classes, methods, and variables (obfuscation)
- Optimize bytecode for better performance

---

## 📚 What I Learned Today

ProGuard/R8 is used to:
- Shrink the code by removing unused classes, methods, and fields
- Obfuscate names to make reverse engineering harder
- Optimize the bytecode for performance

This repository contains examples of creating rules to **keep specific classes and interfaces** from being obfuscated or removed during code shrinking.

---

## 🛠 Rules Implemented
1. Keep MainActivity and all its public members
```pro
-keep class chaitnya.healthtick.progaurd.MainActivity { public *; }

Purpose:
Ensures the Android system can always find MainActivity as defined in the manifest.
Use Case:
Activities are entry points of your app and must not be obfuscated or removed. This preserves all public lifecycle methods like onCreate(), onResume(), etc.
```

2. Keep all classes in the model package
```
-keep class chaitnya.healthtick.progaurd.model.** { *; }

Purpose:
Prevents obfuscation of all classes, methods, and fields inside the model package.
Use Case:
Required when using serialization libraries like Gson, Moshi, or Firebase, which rely on exact field names for proper JSON mapping.
```
3. Keep all classes implementing FakeInterface
```
-keep class * implements chaitnya.healthtick.progaurd.FakeInterface

Purpose:
Preserves all classes that implement FakeInterface so they are not removed or renamed.
Use Case:
Useful when using reflection or runtime logic that dynamically accesses all implementations of FakeInterface.
```
4. Keep the Fake class
```
-keep class chaitnya.healthtick.progaurd.Fake

Purpose:
Ensures the class is not stripped or renamed during code shrinking.
Use Case:
Helpful for testing, debugging, or classes accessed via reflection at runtime.
```
---
## 🔍 Verification

After building a release APK:

- Check the `mapping.txt` at:

```text
app/build/outputs/mapping/release/mapping.txt
```
If the class is kept correctly, you will see:
```
chaitnya.healthtick.progaurd.Fake -> chaitnya.healthtick.progaurd.Fake:
```
If it’s obfuscated, it will have a different name:
```
chaitnya.healthtick.progaurd.Fake -> X0.a:
```
---
### Screenshots

| Screenshot 1 | Screenshot 2 |
|--------------|--------------|
| <img width="250" src="https://github.com/user-attachments/assets/6f28b040-c6fc-43ec-bc2c-3343e710d6b5" /> | <img width="250" src="https://github.com/user-attachments/assets/7cff0a38-07c0-4c1d-8460-11d68edf73a8" /> |
