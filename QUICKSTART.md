# Schnellstart-Anleitung

## 1. Projekt bauen

```bash
./gradlew buildPlugin
```

Dies erstellt die `.oxt`-Datei unter `build/distributions/LibreOfficeHelloWorld-1.0.0.oxt`

## 2. Plugin installieren

```bash
./gradlew reinstallExtension
```

Oder verwende das Schnellstart-Script:
```bash
./quickstart.sh
```

## 3. LibreOffice starten

Starte LibreOffice Writer normal:
```bash
libreoffice --writer
```

Das Plugin findest du im Menü unter "Hello World Plugin" → "Show Hello World"

## 4. Debugging

### Debugger vorbereiten

In VS Code:
1. Öffne die Debug-Ansicht (Strg+Shift+D)
2. Wähle "Debug LibreOffice Plugin"
3. Starte mit F5

### LibreOffice im Debug-Modus starten

```bash
./gradlew debugLibreOffice
```

Dies:
- Baut das Plugin neu
- Installiert es in LibreOffice
- Startet LibreOffice mit aktiviertem Debug-Port 5005
- Wartet auf Debugger-Verbindung

### Breakpoints setzen

1. Öffne [src/main/java/com/example/libreoffice/HelloWorldAddon.java](src/main/java/com/example/libreoffice/HelloWorldAddon.java)
2. Setze einen Breakpoint in der `trigger()` oder `showMessageBox()` Methode
3. In LibreOffice: Menü → "Hello World Plugin" → "Show Hello World"

## Verfügbare Gradle Tasks

| Task | Beschreibung |
|------|--------------|
| `./gradlew buildPlugin` | Baut die .oxt Datei |
| `./gradlew installExtension` | Installiert das Plugin |
| `./gradlew uninstallExtension` | Deinstalliert das Plugin |
| `./gradlew reinstallExtension` | Deinstalliert und installiert neu |
| `./gradlew debugLibreOffice` | Startet LibreOffice im Debug-Modus |
| `./gradlew clean` | Räumt Build-Verzeichnis auf |

## Problembehandlung

### "LibreOffice SDK nicht gefunden"

Die JAR-Pfade in [build.gradle](build.gradle) müssen eventuell angepasst werden:

```bash
# Finde die LibreOffice JAR-Dateien
find /usr -name "ridl.jar" 2>/dev/null
find /usr/lib/libreoffice -name "*.jar"
```

Typische Pfade:
- `/usr/lib/libreoffice/program/classes/`
- `/opt/libreoffice*/program/classes/`

### "unopkg nicht gefunden"

Stelle sicher, dass LibreOffice installiert ist:
```bash
which unopkg
which libreoffice
```

### Plugin erscheint nicht im Menü

1. Überprüfe die Installation:
   ```bash
   unopkg list
   ```

2. Deinstalliere manuell:
   ```bash
   unopkg remove com.example.libreoffice.HelloWorldAddon
   ```

3. Installiere neu:
   ```bash
   ./gradlew reinstallExtension
   ```

### Debugger verbindet nicht

1. Prüfe ob Port 5005 frei ist:
   ```bash
   netstat -tuln | grep 5005
   ```

2. Starte LibreOffice Debug erneut:
   ```bash
   ./gradlew debugLibreOffice
   ```
