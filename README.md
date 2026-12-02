# MekaTinkers

**MekaTinkers** is an addon for **Minecraft Java Edition 1.20.1** that brings Mekanism materials into the customizable tool and weapon system of Tinkers' Construct.

The project focuses on material compatibility: instead of adding a set of fixed weapons, it lets players use Mekanism alloys and HDPE when building Tinkers' tools and weapons from interchangeable parts.

> **Development status:** Early prototype. Material definitions and data files are included, but the project has not yet been confirmed through a successful build and in-game test. Features and balance values may change.

## Current features

- **Infused Alloy** material for Tinkers' Construct parts, with the Ductile trait on its head stat.
- **Reinforced Alloy** material for Tinkers' Construct parts, with the Heavy trait on its head stat.
- **Atomic Alloy** material for higher-tier parts.
- **HDPE** material for selected handle, binding, grip, and bowstring parts.
- Material recipes that register the corresponding Mekanism items as Tinkers' Construct materials.
- Material stats for supported melee and ranged part types, allowing players to build customized tools and weapons using the existing Tinkers' Construct system.
- A GitHub Actions workflow that builds the project and makes the compiled JAR available as a workflow artifact for maintainers and testing.

## Planned direction

MekaTinkers is intended to grow beyond basic material compatibility. Future development may include Mekanism-inspired weapon modifiers, energy storage, and powered attacks using Forge Energy. These features are **not implemented in the current prototype**.

## Compatibility

The project targets the following environment:

| Component | Target version |
| --- | --- |
| Minecraft Java Edition | 1.20.1 |
| Minecraft Forge | 47.4.28 or newer 47.x release |
| Java | 17 |
| Mekanism | 10.4.16.80 |
| Tinkers' Construct | 3.11.2.166 |
| Mantle | 1.11.104 |

Mekanism, Tinkers' Construct, Mantle, and Forge are required at runtime. Their files are not bundled inside the MekaTinkers JAR. Use versions compatible with Minecraft 1.20.1.

## Installation

Download the latest MekaTinkers release from the project's [GitHub Releases](../../releases) page. Choose the JAR file attached to the release; do not download the source-code ZIP files unless you intend to inspect or build the project yourself.

Place the downloaded MekaTinkers JAR in the Minecraft `mods` folder alongside compatible installations of Minecraft Forge, Mekanism, Mantle, and Tinkers' Construct. All required dependencies must be installed separately. The client and server should use matching mod versions.

## Building from source

This section is intended for developers and contributors. A Java 17 JDK and Gradle 8.8 are required. From the project root, run:

```bash
gradle build --no-daemon
```

The compiled mod JAR is placed in `build/libs/`.

The included GitHub Actions workflow runs on pushes, pull requests, and manual dispatches. A successful workflow run provides a `MekaTinkers-1.20.1` artifact for testing. Official player downloads are distributed separately through [GitHub Releases](../../releases).

## Balance and feedback

The current material stats are initial tuning values, not a final balance benchmark. Weapon performance depends on the parts and modifiers selected, so balance should be evaluated in-game against other materials available in the modpack. In particular, higher-tier alloys are not intended to be the strongest choice in every stat at once.

Bug reports, compatibility reports, and balance feedback are welcome through the project's issue tracker.

## License

MekaTinkers is distributed under the MIT License. See [`LICENSE`](LICENSE) for details.
