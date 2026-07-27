# Sightless Inventory Fix

Client-side Fabric addon for Sightless 1.0.0 on Minecraft 1.20.1.

When `/sightless toggle` turns Sightless off, unknown inventory items and their
tooltips immediately render normally. Turning Sightless back on restores its
original identification mechanic and learned-item state.

Requires Sightless and Fabric API.

## Building

Run `./gradlew build`. Sightless itself is only required when running the game.
