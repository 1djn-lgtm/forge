# One Companion — NeoForge 1.21.1

A small Minecraft mod that adds one humanoid companion using the included 64×64 skin texture.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.268
- Java 21 (needed to build the mod)

## In-game

1. Find **Companion Spawn Egg** in the Spawn Eggs creative tab, or run `/summon onecompanion:companion`.
2. Give the companion **sweet berries** to tame her (one berry per attempt).
3. Right-click the tamed companion with an empty hand to switch between **wait** and **follow**.
4. Feed **cooked chicken** or **cooked beef** to restore health.
5. She fights hostile mobs that hurt you, targets you attack, and mobs that attack her.

The companion has 28 health and 6 attack damage. She does not spawn naturally and cannot breed.

## Build

Install JDK 21 and Gradle 9.2.1, then run:

```bash
gradle --no-daemon build
```

The compiled mod is written to `build/libs/onecompanion-1.0.0.jar`.

Every push to `main` also triggers the GitHub Actions build. Download the `OneCompanion-NeoForge-1.21.1` artifact from the Actions run.

## Skin

The texture is stored at:
`src/main/resources/assets/onecompanion/textures/entity/companion.png`

It is an approximate 64×64 texture based on the visual reference supplied in the conversation. Replace it with the original 64×64 skin PNG for an exact match.
