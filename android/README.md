# قشرة أندرويد — فهرس

مشروع Gradle اللي بيبني ملفات APK للتطبيق. نسختين: lib1 (`com.jard.books`) وlib2 (`com.jard.books2`).

## صفحة التطبيق

`app/src/main/assets/index.html` مش مخزّن في الريبو. قبل البناء انسخه من جذر الريبو:

```
cp ../3-3-fehras-pc.html app/src/main/assets/index.html
```

ده نفس الملف اللي بيتنشر على الموقع، ورقم الإصدار اللي جواه (`V39.code` و`V39.ver`) هو الرقم اللي بيبان للمستخدم في التطبيق. الأصل دايمًا هو ملف الموقع اللي في الريبو، ومفيش نسخة تانية تتعدّل لوحدها.

## التوقيع

مفتاح التوقيع (`jard.keystore`) مش مخزّن في الريبو. مساره في `app/build.gradle` بياخده من متغيّر البيئة `FEHRAS_KEYSTORE`، ولو مش متعرّف بيرجع للمسار الافتراضي `/downloads/tc/jard.keystore`. في `app/build.gradle` مكان كلمتي سر المتجر والمفتاح مكتوب `REPLACE_ME`، لازم يتحطوا قبل البناء. بصمة الشهادة المتوقعة: `B3:38:63:52:ED:9A:91:D5:9A:27:A7:C4:03:AB:7F:FE:60:6E:79:F0:AD:AD:9A:16:44:55:70:C4:00:68:FA:64`.

## البناء
محتاج Android SDK. لو مش في المسار الافتراضي، حدد `ANDROID_HOME`، أو اعمل `local.properties` فيه `sdk.dir=<مسار الـSDK>` (الملف ده مش مخزّن في الريبو لأنه خاص بكل جهاز).

```
./gradlew assembleLib1Release assembleLib2Release
```

المخرجات في `app/build/outputs/apk/lib1/release` و`app/build/outputs/apk/lib2/release`.

رقم الإصدار في `app/build.gradle` (`versionCode` و`versionName`)، والحد الأدنى أندرويد 10 (`minSdk 29`). الـwrapper مثبّت على Gradle 8.13.
