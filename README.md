# LibreOffice Hello World Plugin

Ein einfaches Beispiel-Plugin für LibreOffice, entwickelt mit Java 25 und Gradle.

## Voraussetzungen

- Java 25 (SDKMAN Installation unter `/home/massee/.sdkman/candidates/java/25-tem`)
- LibreOffice installiert
- Gradle (wird durch Gradle Wrapper bereitgestellt)

## Projekt-Struktur

```
LibreOfficePluginTest/
├── build.gradle              # Gradle Build-Konfiguration
├── settings.gradle           # Gradle Projekt-Einstellungen
├── gradle.properties         # Java 25 Konfiguration
└── src/
    └── main/
        ├── java/
        │   └── com/example/libreoffice/
        │       └── HelloWorldAddon.java    # Plugin-Hauptklasse
        └── resources/
            ├── META-INF/
            │   └── manifest.xml            # OXT Manifest
            ├── HelloWorldAddon.components  # UNO Komponenten-Registrierung
            ├── description.xml             # Extension-Beschreibung
            ├── description-en.txt
            ├── description-de.txt
            ├── Addons.xcu                  # Menu/Toolbar Integration
            └── ProtocolHandler.xcu         # Protocol Handler
```

## Gradle Tasks

### Plugin bauen
```bash
./gradlew buildPlugin
```
Erstellt die `.oxt` Datei unter `build/distributions/`

### Plugin installieren
```bash
./gradlew installExtension
```
Installiert das Plugin in LibreOffice

### Plugin deinstallieren
```bash
./gradlew uninstallExtension
```
Entfernt das Plugin aus LibreOffice

### Plugin neu installieren
```bash
./gradlew reinstallExtension
```
Deinstalliert und installiert das Plugin neu (nützlich während der Entwicklung)

### LibreOffice im Debug-Modus starten
```bash
./gradlew debugLibreOffice
```
Startet LibreOffice mit aktiviertem Debug-Port 5005.
Das Plugin wird automatisch neu installiert vor dem Start.

## Debugging

1. Starte LibreOffice im Debug-Modus:
   ```bash
   ./gradlew debugLibreOffice
   ```

2. In VS Code oder IntelliJ IDEA:
   - Erstelle eine Remote-Debug-Konfiguration
   - Host: `localhost`
   - Port: `5005`
   - Verbinde den Debugger

3. Setze Breakpoints in `HelloWorldAddon.java`

4. In LibreOffice: Menü → "Hello World Plugin" → "Show Hello World"

## Plugin verwenden

Nach der Installation findest du das Plugin in LibreOffice:
- **Menü**: Ein neuer Menüpunkt "Hello World Plugin" mit Untermenü "Show Hello World"
- **Funktion**: Zeigt eine Info-Box mit einer Hello World Nachricht an

## Entwicklung

Das Plugin demonstriert:
- UNO-Komponenten-Registrierung
- Integration ins LibreOffice-Menü
- Message-Box-Anzeige
- Gradle-basiertes Build-System
- Debug-Unterstützung

## Anpassungen

Um das Plugin zu erweitern:
1. Bearbeite `HelloWorldAddon.java` für neue Funktionen
2. Aktualisiere `Addons.xcu` für neue Menüeinträge
3. Baue und installiere neu mit `./gradlew reinstallExtension`

## Weitere Informationen

- [LibreOffice SDK Documentation](https://api.libreoffice.org/)
- [LibreOffice Extensions Development](https://wiki.documentfoundation.org/Documentation/DevGuide)
