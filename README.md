# MC Hacks

Offener Utility-/Hack-Client (Fabric-Mod) für Minecraft Java **26.2**, gedacht für unseren eigenen Server.
Kein Anticheat-Bypass, keine Tarnung.

## Module

| Modul | Taste | Was es macht |
|---|---|---|
| Fullbright | G | Alles taghell |
| Fly | H | Fliegen wie im Kreativmodus (Leertaste doppelt tippen). Server braucht `allow-flight=true` |
| X-Ray | J | Nur Erze, Truhen, Spawner und Lava sichtbar |
| ESP | K | Spieler und Mobs leuchten durch Wände |

Tasten lassen sich unter *Optionen → Steuerung → Tastenbelegung → MC Hacks* ändern.
Aktive Module stehen oben links im Bild.

## Bauen

Voraussetzung: JDK 25.

```powershell
.\gradlew.bat build
```

Die fertige Datei liegt in `build/libs/mchacks-<version>.jar`.

## Installieren

1. [Fabric Loader](https://fabricmc.net/use/) für Minecraft 26.2 installieren.
2. `mchacks-<version>.jar` und die passende [Fabric API](https://modrinth.com/mod/fabric-api) (26.2) in `%APPDATA%\.minecraft\mods` legen.
3. Im Launcher das Fabric-Profil starten.

## Entwickeln

```powershell
.\gradlew.bat runClient
```

startet ein Test-Minecraft mit dem Mod.
