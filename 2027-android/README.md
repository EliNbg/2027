# 2027 · Dein Jahr

Eine gemeinsame Produktbasis für die Android-App und die Web-App.

## Aktueller Stand
- Dark UI mit responsivem Layout und dezenten Animationen
- Übersicht mit Tagesziel, Jahresfortschritt und Streak
- Jahresplan mit 12 Monatszielen und abh akbaren Aufgaben
- Sparziel, Einzahlungen und Finanz-Check
- Eigene Aufgaben
- JSON-Backup zum Exportieren und Importieren
- Web-App als installierbare PWA mit Offline-Shell
- Android-App lädt dieselbe Oberfläche aus den App-Assets

## Website veröffentlichen
Der Workflow `.github/workflows/deploy-pages.yml` veröffentlicht den Inhalt aus `website/` auf GitHub Pages. Im Repository unter **Settings → Pages** als Build source **GitHub Actions** auswählen. Danach erscheint die Website-URL in der Pages-Ansicht und im Workflow-Lauf.

## Android APK
Der Workflow `.github/workflows/build-apk.yml` baut bei jedem Push auf `main` eine Debug-APK. Das Artefakt heißt `2027-debug-apk`.

## Cloud-Synchronisierung: noch einzurichten
Die aktuelle Version speichert lokal im Browser bzw. auf dem Gerät. Eine echte Synchronisierung zwischen Android und Website benötigt ein Firebase-Projekt:
1. Firebase-Projekt anlegen und eine Web-App registrieren.
2. Google als Anmeldemethode in Firebase Authentication aktivieren.
3. Cloud Firestore aktivieren.
4. Die Firebase-Webkonfiguration in die App integrieren.
5. Firestore-Sicherheitsregeln so setzen, dass jeder Nutzer ausschließlich sein eigenes Benutzer-Dokument lesen und schreiben kann.

Keine Service-Account-Schlüssel oder privaten OAuth-Secrets in dieses öffentliche Repository committen. Die Firebase-Clientkonfiguration ist für öffentliche Client-Apps vorgesehen; die Sicherheit muss über Authentifizierung und Firestore-Regeln erfolgen.

## Daten
Bis Firebase eingerichtet ist, bleiben Daten lokal. Regelmäßig ein JSON-Backup exportieren, wenn wichtige Einträge vorhanden sind.
