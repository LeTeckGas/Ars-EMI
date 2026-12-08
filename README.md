# Ars EMI

Native [EMI](https://modrinth.com/mod/emi) recipe views for [Ars Nouveau](https://modrinth.com/mod/ars-nouveau)
addons on NeoForge 1.21.1.

Ars Nouveau itself already supports EMI. Some of its addons only ship JEI categories, so without JEI
their recipes are missing in EMI. Ars EMI adds them back as native EMI views that match the look of
Ars Nouveau's own EMI pages:

| Addon | What you get in EMI |
|---|---|
| [Ars Additions](https://modrinth.com/mod/ars-additions) | **Charm Recharging**: which charms the Imbuement Chamber refills and how much source each charge costs.<br>**Locate Structure**: which augment items around the ritual find which structure, and the resulting Wayfinder. |
| [Ars Elemental](https://modrinth.com/mod/ars-elemental) | **Spellbook Upgrade**: the Enchanting Apparatus recipe that makes a spellbook indestructible. Ars Nouveau's EMI plugin skips it because it has no fixed result.<br>**Spell Horn sounds**: one crafting recipe per goat horn sound instead of a single generic one, so you can see which horn gives which sound. |

Every integration is optional and only loads when its addon is installed. If JEI is installed
alongside EMI, the imported JEI copies of these categories are hidden so nothing shows up twice.

Other Ars addons (Ars Creo, Ars Technica, Ars Elemancy, Ars Controle, Ars Delight, …) only use recipe
types of Ars Nouveau or other mods that already have EMI support, so they need nothing extra.

## Installation

Drop the jar into your `mods` folder next to Ars Nouveau and EMI. It is a client side mod in
practice, but it is safe to install on servers as well.

## Requirements

| | Version |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.x |
| Ars Nouveau | 5.x |
| EMI | 1.1.x |
| Ars Additions / Ars Elemental | optional; tested with 21.3.0 / 0.7.12.1 |

## Building

Ars Nouveau and its addons are not on a public maven for these versions. Put these jars into
`libs/` first (the folder is git-ignored):

- `ars_nouveau-1.21.1-5.14.0.jar`
- `ars_additions-1.21.1-21.3.0.jar`
- `ars_elemental-1.21.1-0.7.12.1.jar`
- `geckolib-neoforge-1.21.1-4.9.6.jar`

```
./gradlew build
```

The jar ends up in `build/libs/`.

To try it in a dev client, put the same mods plus Curios into `run/mods/` and run `./gradlew runClient`.
`./gradlew runScreenshotTest` starts a client, opens every Ars EMI category, saves a screenshot of each
to `run/screenshots/arsemi/` and quits.

## License

GPL-3.0-or-later. The recipe views are adapted from the JEI integrations of Ars Additions (LGPL-3.0)
and Ars Elemental (README and mod metadata say LGPL-3.0, the repository's LICENSE file is GPL-3.0),
so the whole mod uses the GPL to be compatible with both; see `THIRD_PARTY_NOTICES.md`.
Textures, models and translations of these mods are not copied: they are loaded at runtime from the
installed mods themselves.
