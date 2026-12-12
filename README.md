# Wülfs Proving Grounds

Test blocks, floors, walls, overlays and props for the [Wülfs Client](https://github.com/NightmarishWolf/wulfs-client) Sprite Editor.

Draw a sprite in the client and put it on one of these test pieces. You see how it looks in game while you draw.

## Install
Install **Wülfs Proving Grounds** from the in-game mod browser. You can also download `wulfs-proving-grounds.jar` from [Releases](../../releases) and put it in your mods folder.

It's a normal content mod and works without the client. It's only useful with the client's Sprite Editor, though.

**Turn it off before playing online.** Servers only let you join when your content mods match theirs. That's why these test pieces live in a separate mod instead of inside the client.

## Building
You need JDK 17 or newer, and curl.

```
./build.sh
```

This downloads the official Mindustry jar for the game build in `GAME_BUILD` and writes `out/wulfs-proving-grounds-<version>.jar`.

To release, set the version in `mod.hjson` and push a matching tag, such as `v0.1.0`. GitHub Actions builds the jar and publishes the release.

## License
GPL-3.0.
