# FakeEconomy

A client-side visual economy simulator for Minecraft 1.21.11 + Fabric.

## Features
- Open the settings screen with **Right Shift**.
- Toggle fake money on or off.
- Set a custom local amount.
- Toggle fake `/pay` simulation. When enabled, matching `/pay <player> <amount>` commands are cancelled on the client and shown as local-only feedback instead of being sent to the server.

## Important
This mod does not edit server data, change real balances, or perform payments. Fake `/pay` is only a local simulation. If the fake-pay toggle is off, `/pay` is left untouched and may be handled by the server.

## Build
Use Java 21 and Gradle 9.2.1 or newer, then run `gradle build`. GitHub Actions also builds the mod on every push to `main`; the JAR is uploaded as a workflow artifact.
