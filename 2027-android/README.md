# 2027 – Android-Projekt

Offline-first Android-App für Jahresplanung, Tagesziele, Checklisten, Sparfortschritt und tägliche Zitate. Daten werden lokal im WebView gespeichert (localStorage); es gibt keine Anmeldung und keine Netzwerkabhängigkeit.

## APK bauen
1. Android Studio installieren und dieses Projekt (`2027-android`) öffnen.
2. Gradle-Synchronisierung zulassen (Android Gradle Plugin 8.7.3, Kotlin 2.0.21; JDK 17 oder neuer).
3. `Build > Build Bundle(s) / APK(s) > Build APK(s)` auswählen.
4. Die APK liegt danach unter `app/build/outputs/apk/debug/app-debug.apk`.

Dieses Paket enthält den vollständigen Quellcode, aber keine fertig kompilierte APK. In der aktuellen Build-Umgebung ist kein Android SDK/Gradle installiert.
