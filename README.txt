SHGL ANDROID APP — BUILD STARTER (NOT AN APK YET)

This is a starter Android Studio project for the SHGL demo app.
It is NOT a compiled APK. It contains no real backend, user registration,
OTP, parcel database, live tracking, official shipping rates, payments,
push/SMS/WhatsApp notifications, or Skycargo integration.

BUILD AN APK USING GITHUB (NO ANDROID STUDIO REQUIRED ON YOUR PHONE):
1. On a computer, create/sign in to a GitHub account.
2. Create a new repository named SHGL-Android.
3. Upload the contents of this ZIP into the repository (not the ZIP file itself).
4. Open the Actions tab and allow workflows if GitHub asks.
5. Select "Build SHGL Android APK" and tap "Run workflow".
6. When it finishes successfully, open the run and download the
   "SHGL-debug-apk" artifact. Extract it to get app-debug.apk.
7. Send app-debug.apk to your Android phone, open it, and allow installation
   from that source when Android asks.

IMPORTANT:
- The debug APK is for testing, not public Play Store release.
- A production app needs a secure backend, admin dashboard, OTP/SMS provider,
  privacy/terms, tested parcel workflows, verified shipping rates, and written
  agreement with the freight/warehouse partner before customers use it.
- Never enter real customer passwords or sensitive data in this demo.
- The company name, customer ID and sample screens are provisional branding.
