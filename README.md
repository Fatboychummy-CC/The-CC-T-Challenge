# The CC:Tweaked Challenge

Hello nerds, the CC:Tweaked challenge is a challenge (duh) to beat Minecraft using only ComputerCraft. There's a lot of ways to go about this, but I have decided to implement it as a mod.

Reason being, you really cannot just beat MC with just CC:T. There are loads of things that turtles cannot do, that, well, they need to be able to do to beat the game.

## Features

- [x] Turtles can move through portals.
- [x] Players are heavily restricted in the actions they can take.
    - There is a lot of cleanup to do with this still.
- [x] Turtle fuel and fuel usage rework (minor-ish?)
    - Turtle fuel is used for progression.
    - It costs 10,000 fuel to teleport to the Nether and back.
      - You are required to get an advanced turtle to get to the nether.
    - It costs 100,000 fuel to teleport to the End.
      - To be real, the Nether has infinite lava, so you have an insane fuel source from there anyways. 100k fuel will be nothing at that point.
    - Fuel limits likely will be set via config in the modpack, when completed.
      - Basic turtles have 7,500 fuel limit.
      - Advanced turtles have a 200,000 fuel limit.
- [x] Turtles don't get absolutely railed by the ender dragon when it touches them naughtily
    - Possibly did it? I just added turtles to the tag `BlockTags.DRAGON_IMMUNE`. still need to test.
- [x] All tools are usable by the turtles by default, and they break!
- [x] A turtle spawns on world creation.
    - [x] The first turtle starts with a wooden axe and crafting table.
- [ ] Turtles chunkload themselves magically.
- [ ] more???

## Setup

For setup instructions, please see the [Fabric Documentation page](https://docs.fabricmc.net/develop/getting-started/creating-a-project#setting-up) related to the IDE that you are using.

pretty much git clone the thing and then do whatever with it, if you're smart you'll understand it.

## License

This project is licensed under the MIT license.