# Cape Over Elytra

Cape Over Elytra is a lightweight client-side Fabric mod that lets you choose how your cape behaves while an elytra is equipped. You can keep your cape visible at all times with `Cape Over Elytra`, or use `Cape Unless Flying` to show the cape normally and let the elytra render while you are fall-flying. It is made for players who want better cape visibility without changing gameplay or requiring anything on the server.

## Features

- Two client modes: `Cape Over Elytra` and `Cape Unless Flying`
- Keeps the cape visible while wearing an elytra, with optional elytra rendering while flying
- Supports an optional Mod Menu config screen when Mod Menu is installed
- Client-side only, so servers do not need to install it
- Simple visual-only change with no gameplay impact
- Tested on Minecraft capes and OptiFine capes
- Built for the Fabric 26.1.2 toolchain and Java 25

## Installation

1. Download the latest release jar
2. Place the `.jar` file in your `mods` folder
3. Requires Fabric Loader and Fabric API
4. Install Mod Menu if you want an in-game config button
5. Launch the game with the matching Minecraft version for this release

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
