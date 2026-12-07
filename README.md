# Lololowka: Raya Prime (NeoForge 1.21.1)

## Get the jar (pick one)

**A) GitHub (no local setup)** - easiest
1. Create a GitHub repo and push this folder.
2. Open the **Actions** tab -> *Build* -> download the `lololowka-mod-jar` artifact.
3. Upload that jar to Modrinth.

**B) Locally** - install JDK 21 and Gradle 8.10+, then:
```
gradle build
```
The jar is `build/libs/lololowka_mod-1.0.0.jar`.

## Publish on Modrinth
1. modrinth.com -> Create a project -> *Mod*.
2. Paste `modrinth/MODRINTH_PAGE.md` as the description; use `modrinth/icon.png` as the icon.
3. Create a version: upload the jar, loader **NeoForge**, game version **1.21.1**, Java 21.
4. Optional auto-publish: set your project id in `.github/workflows/publish-modrinth.yml`,
   add a `MODRINTH_TOKEN` repo secret, then publish a GitHub Release.

## Tuning
- Glow chance: `ModEvents.GLOW_CHANCE`
- Shop stock/prices: `ShopCatalog`
- Tier upgrade costs: `PmManager.UPGRADE_COST`
