# DataFixerAPI
A library that allows mods to make their own data fixers, inspired by Quilt's DFU API.

I mainly made this because I got really, really, really annoyed by people making their mod updates not
automatically make their content work after updates, which *usually* broke plenty of modded Minecraft worlds.

Steal this, JiJ it, I don't care, just please, for your users' sanity, ***use it***.

## Usage

```kts
repositories {
    maven {
        name = "devOS Releases"
        uri = url("https://mvn.devos.one/releases")
    }
}

dependencies {
    val datafixerapiVersion = "1.0.0" // I recommend watching Modrinth/CurseForge for the actual versions.
    val minecraftVersion = "26.3" // Align this with the version matrix below based on your own Minecraft version.

    // Depending on common? (Mojmap-only, no love for the Yarn users)
    implementation("xyz.bluspring.datafixerapi:datafixerapi-common:$datafixerapiVersion+$minecraftVersion:dev") // why we are suffixed with -dev, I don't know.

    // Fabric?
    implementation("xyz.bluspring.datafixerapi:datafixerapi-fabric:$datafixerapiVersion+$minecraftVersion")

    // NeoForge?
    implementation("xyz.bluspring.datafixerapi:datafixerapi-neoforge:$datafixerapiVersion+$minecraftVersion")
}
```

| Library Minecraft Version | Supported Minecraft Versions |
|---------------------------|------------------------------|
| 1.20.1                    | 1.20 - 1.20.4              |
| 1.21.1                    | 1.20.5 - 1.21.5                |
| 1.21.8                    | 1.21.6 - 1.21.11              |
| 26.1.2                    | 26.1 - 26.2                |
| 26.3                    | 26.3 - Latest                |

For now, there isn't any documentation, but all that you need to get started is in the `xyz.bluspring.datafixerapi.api` package,
and you register new datafixers via the `DataFixerApi` class.

Any documentation into DFU itself, I would recommend running here:
- https://github.com/tiffanybemishprojects/DocumentedDFU / https://tiffanybemishprojects.github.io/DocumentedDFU/
- https://kvverti.github.io/Documented-DataFixerUpper/snapshot/overview-summary.html

## Forge support?
I'ma keep it real with you dawg, I ain't supporting Forge.
I tried. Mixins aren't getting remapped and I'm not gonna bother spending
the extra time of brain power to fix that. Feel free to PR, it shouldn't take long.
Unless it does. It's Forge, after all.
