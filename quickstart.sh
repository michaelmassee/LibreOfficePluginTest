#!/bin/bash

# Schnellstart-Script für LibreOffice Plugin Entwicklung

echo "=== LibreOffice Plugin Build & Install ==="
echo ""

# Plugin bauen
echo "1. Baue Plugin..."
./gradlew buildPlugin

if [ $? -eq 0 ]; then
    echo "✓ Build erfolgreich!"
    echo ""
    
    # Plugin installieren
    echo "2. Installiere Plugin in LibreOffice..."
    ./gradlew reinstallExtension
    
    if [ $? -eq 0 ]; then
        echo "✓ Plugin installiert!"
        echo ""
        echo "Du kannst jetzt LibreOffice starten und das Plugin unter"
        echo "'Hello World Plugin' im Menü finden."
        echo ""
        echo "Zum Debuggen verwende: ./gradlew debugLibreOffice"
    else
        echo "✗ Installation fehlgeschlagen"
        exit 1
    fi
else
    echo "✗ Build fehlgeschlagen"
    exit 1
fi
