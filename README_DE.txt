PvP Item Scale – Minecraft 1.21.11 / Fabric
============================================

STATUS
------
Dies ist ein Quellcode-Projekt, keine bereits kompilierte oder getestete JAR.
Der Build wurde in dieser Umgebung nicht ausgeführt. Die Render-Mixin-Integration
muss deshalb auf einem lokalen 1.21.11-Fabric-Profil getestet werden.

FUNKTIONEN
----------
- Rechts-Shift öffnet das eigene Item-Scale-GUI.
- Alle im Spiel registrierten Items sind in der Liste auswählbar.
- Skalierung pro Item-ID von 25 % bis 200 %.
- Änderungen werden automatisch in config/pvp-item-scale.properties gespeichert.
- Die Änderung betrifft nur die Ich-Perspektive (First-Person), nicht andere Spieler.
- Linke und rechte Hand verwenden denselben Item-Wert.

VORAUSSETZUNGEN
---------------
- Minecraft Java Edition 1.21.11
- Java/JDK 21
- Fabric Loader 0.18.1 oder neuer
- Gradle installiert
- Netzwerkzugriff für den ersten Gradle-Build auf Fabric/Mojang/Maven-Repositorys

BUILD UNTER WINDOWS
-------------------
1. ZIP entpacken.
2. Im Projektordner build.bat starten.
3. Beim ersten Build lädt Gradle die Minecraft-/Fabric-Abhängigkeiten.
4. Bei Erfolg liegt die Mod unter:
   dist/PvP-Item-Scale-1.21.11.jar

Alternativ im Projektordner:
   gradle clean build

Die erzeugte Mod-JAR liegt danach in build/libs.

INSTALLATION
------------
Die JAR in den mods-Ordner des verwendeten Fabric-Profils legen.
Bei NoRisk funktioniert das nur, wenn die konkrete NoRisk-Installation externe
Fabric-Client-Mods dieser Version unterstützt. Das ist hier nicht verifiziert.
Vorher eine Sicherung des Profils anlegen.

BEDIENUNG
---------
- Rechts-Shift: GUI öffnen
- Links: Item auswählen
- Schieberegler oder +/-: Größe ändern
- RESET: ausgewähltes Item auf 100 % setzen
- ESC: GUI schließen

TECHNISCHE GRENZEN
------------------
- Reine lokale Darstellung; andere Spieler sehen die Skalierung nicht.
- Keine Änderung an Hitboxen, Reichweite, Schaden, Angriffsgeschwindigkeit
  oder Spielmechanik.
- Skalierung betrifft nur First-Person-Item-Rendering.
- Die Darstellung in Inventar, Hotbar, Third-Person und auf dem Boden bleibt
  unverändert.
- Kompatibilität mit anderen Mods, die HeldItemRenderer verändern, ist nicht
  garantiert.
- Eine erfolgreiche Kompilierung und Laufzeitprüfung steht noch aus.

FEHLERBEHEBUNG
--------------
Wenn Gradle einen Fehler meldet, bitte den vollständigen Build-Log ab dem ersten
"Could not resolve" oder "error:" sichern. Bei einem Netzwerkfehler müssen die
benötigten offiziellen Maven-/Minecraft-Hosts erreichbar sein.
