# Multi Language Search

Search Minecraft items using names from multiple languages.

If your game is in Portuguese, searching `stone` can still find **Pedra**. If your game is in English, searching `pedra` can still find **Stone**.

## Features

- Multi-language item search.
- Works with vanilla and modded items.
- Supports Creative Inventory search.
- Supports JEI search.
- Supports REI search.
- Client-side only.

## How It Works

Multi Language Search reads loaded `assets/*/lang/*.json` files from Minecraft, resource packs, and mods.

It indexes item and block names from those language files and adds them to search systems, so one item can be found by names from different languages.

## Examples

- `stone` finds **Pedra**
- `pedra` finds **Stone**
- `diamond` finds **Diamante**
- `diamante` finds **Diamond**

## Compatibility

This version targets:

- Minecraft `26.2`
- Fabric Loader `0.19.3+`
- Fabric API `0.157.0+26.2`

Optional integrations:

- JEI
- REI

JEI and REI are not required. If they are installed, Multi Language Search adds extra search terms for them.

## Requirements

- Fabric Loader
- Fabric API
- Java 25

## Installation

1. Install Fabric Loader.
2. Install Fabric API.
3. Put the mod `.jar` in your `mods` folder.
4. Start Minecraft.

## Build From Source

```bash
./gradlew build
```

On Windows:

```bat
gradlew.bat build
```

The built jar will be in:

```text
build/libs/
```

## Notes

This mod does not translate Minecraft's UI.

It only improves item searching by adding names from other loaded languages.

## License

MIT License.

Made by Arthur Dallagnelo.
