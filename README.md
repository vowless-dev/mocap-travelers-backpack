# Mocap Plus - Traveler's Backpack

Makes backpacks from [Traveler's Backpack](https://modrinth.com/mod/travelersbackpack) show up in mocap recordings. Actors put them on and take them off like the recorded player.

**How to use it**
1. Install [Mocap Plus](https://modrinth.com/mod/mocap-plus), Traveler's Backpack and this addon
2. Record with `/mocap record <name>` and stop with `/mocap stop`
3. Play it with `/mocap play <name>`

Only the server needs this addon. Recordings from before you installed it need to be redone.

## Building

Put the Mocap Plus and Traveler's Backpack jars (and what it needs) in `libs/fabric` and `libs/neoforge` and run `gradlew build`. Each Minecraft version is on its own branch.
