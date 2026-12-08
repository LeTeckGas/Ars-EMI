# Ars EMI

Adds **native EMI support** for [Ars Nouveau](https://www.curseforge.com/minecraft/mc-mods/ars-nouveau) addons
that only ship a JEI plugin. Ars Nouveau itself already supports EMI, but **Ars Additions** and
**Ars Elemental** don't, so if you play with EMI *without* JEI, some of their recipes are missing.
This mod fixes that.

## Features

The missing recipes are shown in EMI, in the same style as Ars Nouveau's own EMI pages:

### Ars Additions
- **Charm Recharging** – which charms the Imbuement Chamber refills and how much source each charge costs
- **Locate Structure** – which items around the ritual tablet find which structure, and the Wayfinder you get

### Ars Elemental
- **Spellbook Upgrade** – the Enchanting Apparatus recipe that makes your spellbook indestructible
  (Ars Nouveau's EMI plugin skips it because it has no fixed result)
- **Spell Horn sounds** – one crafting recipe per goat horn sound instead of a single generic one,
  so you see which horn gives which sound

Each addon is optional. Install Ars EMI with one or both of them.

Recipes are read from the game itself, so datapacks and scripts that add charm or structure recipes
are included automatically.

## Requirements

| Mod | Version |
|---|---|
| NeoForge | 1.21.1 (21.1.x) |
| [EMI](https://www.curseforge.com/minecraft/mc-mods/emi) | 1.1.x |
| [Ars Nouveau](https://www.curseforge.com/minecraft/mc-mods/ars-nouveau) | 5.x |
| Ars Additions | optional |
| Ars Elemental | optional |

**Client-side.** You don't need it on the server, but installing it there does no harm.

## FAQ

**I also have JEI installed. Will I see recipes twice?**
No. When JEI is installed, the JEI copies of these categories are hidden, so EMI shows only the native version.

**What about Ars Creo, Ars Technica, Ars Elemancy and the other addons?**
They only use recipe types from Ars Nouveau or other mods that already support EMI, so their
recipes show up without this mod.

## Credits

- Ars Nouveau by **baileyholl** (LGPL-3.0)
- Ars Additions by **Jarva** (LGPL-3.0) and Ars Elemental by **Alexthw46**: the recipe views are adapted from their JEI plugins
- EMI by **Emi** (MIT)
- This mod is not affiliated with or endorsed by any of them.

## License

GPL-3.0-or-later
