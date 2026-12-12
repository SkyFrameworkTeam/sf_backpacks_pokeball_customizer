# Design — Sophisticated Backpacks: Pokéball Customizer

This file only contains what is recorded in the code and in my project notes. Sections marked TODO are for me to write.

## Why this mod exists (the problem it solves on my server)

TODO(Javi): explain what was missing on your server and why you wanted it.

## Key design decisions

- Portable Capsule Station reusing CapsuleContainer/CapsuleSlot from Cobblemon Firework Capsules 2.1.3 (2.2.0 needs Cobblemon 1.8).

## Permissions

No commands. TODO(Javi): describe any other permission rules (owner checks, claims, config).

## Naming and versioning

- Naming: every SkyFramework mod starts with `sf_` (project folder, mod id and jar name). Rule set on 2026-10-28.
- Versioning: every real build (`build`/`jar`/`remapJar`) bumps the patch number of `mod_version` in `gradle.properties` before compiling, so every jar has a unique version.
- Jar names follow `sf_<id>-<loader>-<minecraft>-<version>.jar` in the newer mods.

## More detailed notes

- [NOTAS.md](NOTAS.md) (working notes, in Spanish)
- [README.md](README.md)
