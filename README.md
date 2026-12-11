# 3t6v Invisibility Boost (Minecraft 1.21.11)

Client-side Fabric mod source project.

## What it does
- When a living entity has the Invisibility effect, the client adds three extra `ENTITY_EFFECT` particles around it on each client tick.
- It does not change potion duration, amplifier, gameplay attributes, or the particle spawning logic for other potion effects.
- The extra particles use the vanilla invisibility effect tint (`#7F8392`).

## Build
1. Install Java 21 and Gradle 8.14.3 or newer compatible with Fabric Loom 1.13.6.
2. Open this folder as a Gradle project in IntelliJ IDEA, or run `gradle build` from this folder.
3. The compiled mod will be in `build/libs/`.
4. Put the remapped JAR into `.minecraft/mods` alongside Fabric Loader.

This project has not been compiled or tested in-game in this environment. The build requires downloading Minecraft/Fabric dependencies.
