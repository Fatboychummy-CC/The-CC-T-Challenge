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
- [x] Turtles chunkload themselves magically.
- [ ] Turtle Enchantment!
    - Turtles roll their own random enchantments upon enchanting.
    - Each time a turtle enchants a tool, it has a chance to:
      1. Break the tool.
      2. Enchant the tool with a weak effect.
      3. Enchant the tool with a strong effect.
    - Turtles gain experience every time they enchant a tool. They have ten levels they can go through. Breaking a tool does not yield experience.
    - The experience level of the turtle decides how powerful of an enchantment a weak and strong enchantment is, and the **maximum amount of times a single item can be enchanted by a turtle**.
        - Level 1: 75% break, 24% weak, 1% strong. Limit 1.
        - Level 2: 66% break, 31% weak, 3% strong. Limit 1.
        - Level 3: 60% break, 35% weak, 5% strong. Limit 1.
        - Level 4: 50% break, 42% weak, 8% strong. Limit 1.
        - Level 5: 40% break, 50% weak, 10% strong. Limit 2.
        - Level 6: 33% break, 50% weak, 17% strong. Limit 2.
        - Level 7: 30% break, 50% weak, 20% strong. Limit 2.
        - Level 8: 25% break, 50% weak, 25% strong. Limit 2.
        - Level 9: 20% break, 40% weak, 40% strong. Limit 3.
        - Level 10: 5% break, 20% weak, 75% strong. Limit 3.
        - Armor works the same as above, but the enchant limit is *doubled* for every level. (1-4 is 2, 5-8 is 4, 9-10 is 6). Getting your turtle enchanter up and running will help your survivability immensely, considering you cannot attack mobs.
    - In the beginning, turtle enchantments are weak, they can only apply one to an item, and the item has a high chance of breaking.
    - Later, the turtle can apply up to 3 enchantments to an item.
    - It is probably a good idea to get the turtle a *lot* of wooden tools. Should you be able to supply the turtle with enough tools, strong enchantments are just a time challenge.
    - **Tool enchantability has no effect on turtle enchantment**.
    - Enchantments are rolled then attempted to be added to the tool.
      - If you roll Fortune I three times, it will level up to Fortune II, but the last Fortune I will not apply, as it is not powerful enough to upgrade Fortune II to Fortune III.
      - If you roll Fortune I twice, and Fortune II as your last enchant, it will upgrade to Fortune III.
      - Similarly, rolling Fortune II then Fortune I two times should upgrade to Fortune III (not sure how I'll keep track of this in the items themselves).
    - Rather than rolling from the global enchantment pool for a given item like vanilla enchantment does, turtles can only apply enchantments that will actually be useful to them (i.e: no efficiency enchantments on pickaxes! Turtles break things instantly anyways).
- [ ] Tractor Beam???
    - Holds an entity in place for up to... idk, 5 seconds or something?
    - Probably useful against the dragon.
- [x] Emergency tools?
    - Starting out can be rough, especially the first night. You probably won't have
      any sort of defense against mobs yet, so we give a few items to help:
       1. A sword that bypasses challenge restrictions:
          - The sword has 2 durability.
          - The sword cannot be repaired.
          - It instakills anything it hits.
          - It has unbreaking I.
            - You can kill 4 mobs on average with it, but you should not rely on it!
          - **The sword cannot be used against the Ender Dragon, any Nether mobs, or**
            **Endermen. There are more limits, but too lazy to type them rn**
       2. A single totem of undying, your last stand.
       3. Two pieces of bread, your only food. Get started on that fast.
- [ ] Steal from Plethora (or roll our own):
  - [ ] Entity sensor
  - [ ] Block scanner
  - [ ] Ranged attack (frickin lazarrrr)
- [ ] Chunk Scanner
    - Finding the nether fortress (and bastion if we want turtles to trade) will be a
      pain in the arse with a turtle. 
    - Chunk scanner will return a random selection of blocks in the chunk it scans
    - The chunk scanner has a range of 3 chunks.
- [ ] VILLAGERS
    - Players should not be able to interact with these nerds.
    - [ ] Block: Villager Catcher
        - Allows computers to interact/trade with villagers.
        - infinite money glitch
    - dont forget the fucking wandering trader
- [ ] more???

## Setup

For setup instructions, please see the [Fabric Documentation page](https://docs.fabricmc.net/develop/getting-started/creating-a-project#setting-up) related to the IDE that you are using.

pretty much git clone the thing and then do whatever with it, if you're smart you'll understand it.

## License

This project is licensed under the MIT license.