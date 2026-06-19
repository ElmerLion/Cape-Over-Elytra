# Cape Over Elytra

A client-side Fabric mod that hides the rendered elytra model so your cape stays visible while the elytra is equipped.

## Features

- Keeps your cape visible when an elytra is equipped
- Lightweight client-side behavior with no gameplay changes
- Built for the Fabric 26.1.2 toolchain and Java 25

## Installation

1. Download the latest release jar
2. Place the `.jar` file in your `mods` folder
3. Requires Fabric Loader and Fabric API
4. Launch the game with the matching Minecraft version for this release

## Requirements

- Minecraft 26.1.2
- Fabric Loader 0.19.3+
- Fabric API 0.151.0+26.1.2
- Java 25

## Building from Source

```bash
./gradlew build
```

## License

MIT License

## Compatibility

- Client-side only; servers do not need it installed
- Tested against vanilla cape rendering behavior
- Mods that fully replace vanilla cape rendering may need dedicated compatibility work
- This branch targets the current `26.1.2` renderer/toolchain; backports to older Minecraft lines should live on separate branches

## Credits

- Author: ElmerLion
- Credits: ElmerLion
