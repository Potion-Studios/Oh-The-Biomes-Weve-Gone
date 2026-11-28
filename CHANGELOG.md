# 1.8.3
- Fix Pumpkin Warden popping in and out of burrow at dawn/dusk
- Fix Surface Rules bleeding underground and replacing bedrock with BWG Blocks
- Make Windswept, Cracked, and Quicksand Sand Blocks Smeltable into Glass
- Guard against Asking for biomes before we have biomes

# 1.8.2
- Update schedule tick signature.

# 1.8.1
- Make all BushBlocks Compostable
- Fix Salem Meeting Point 2 referencing biomeswevegone:village/common/cats instead of minecraft:village/common/cats
- Fix Husk Spawning in Frosted Coniferous Forest
- Add Recipe for Black Ice

# 1.8.0 – Config Changes
- Move worldgeneration config to JSON from json5 to match all other configs
- Correctly update missing keys in JSON configs
- Automatically migrate legacy config files to the new format (Will be removed in 1.9.0)
- Add more comments to better clarify things to users in config files
- Allow Horses to Eat Green Apples
- Update Recipes that use Eggs to allow the use of #forge:eggs Tag
- Amplified Audio for Pixel Club
- Update Language Files

# 1.7.5
- Fix Incorrect English Language key for Granny Smith Advancement
- Fix Boulders being placed into trees
- Fix Surface Rules issues with the Mojave Desert, Rainbow Beach, and Windswept Desert
- Fix Missing Swamp Village Loot tables
- Add Polish (pl_pl) Translations (Credits: kierohere)

# 1.7.4
- Add PathBlockType to Desert Plants.  (Forge Only)
- Make Barrel Cactus give Cactus Damage when collided with

# 1.7.3
- Fix Baby Villagers not being able to be turned into Pumpkin Wardens (Fabric)
- Adjust some Language Keys for Skyris Vale Biome
- Compatibility with Autumnity – When present, our Medium Pumpkin Feature is replaced with their Pumpkin Feature (Forge)
- Add PathBlockType to BlueBerry Bush.  (Forge Only)

# 1.7.2
- Fix BWG Chest Boats changing to Aspen type on server reload
- Fix Mixins Failing to load on Forge

# 1.7.1
- Fix BWG Mushroom Blocks missing Mineable with Axe Tag
- Update French (fr_fr) Translations (Credits: Brandcraf06)
- Add Forgotten Nostalgia Advancement
- Fix Mixin Apply Error (Forge Only)

# 1.7.0 – Breaking Changes
- Please read -> The major change in this update is the renaming of the registry name of skyrise_vale to skyris_vale to fix a typo. This change is "breaking", all skyrise_vale will show up as plains if you look in the F3 menu, however the biome will still look correct, the only difference is the name shown in F3 and /locate will not find it. All new chunks/new worlds will have the correct skyris_vale biome name. The other breaking change is the removal of the villager upgrade command, this was planned to be removed in 2.5.0, this command is rarely used and not really necessary for 99.9% of players.
- Fix Skyris Vale having incorrect Registered Name (skyrise_vale -> skyris_vale)
- Remove Villager Upgrade Command
- Update Tree Configured Features to use Builders
- Slight Performance Improvement during generation of most Trees
- Add Iron Golems to Red Rock, Salem, Swamp Villages
- Add More Processing for Red Rock Town Center 2 and 3 and all Swamp Town Centers
- Fix Leaves causing suffocation when player is inside them

# 1.6.6
- Fix Witch Hazel Blossom and Branch not being compostable and flammable
- Witch Hazel Branch to Stick Recipe, allow branch to be used as furnace fuel
- Fix missing Chicken Pool and Missing Pool warnings in Pumpkin Patch Village

# 1.6.5
- Fix Vanilla Additions Config not working (Fabric Only)
- Add Blueberries to Fox Food
- Allow placing BWG Saplings on all FarmLand Blocks
- Allow planting BushBlock on all FarmLand Blocks (Fabric Only)
- Update Ukrainian (uk_ua) Translations (Credits: unroman)

# 1.6.4
- Add Wood Blewit to Enderman Holdable BlockTag
- Add BWG Ice to Geode invalid BlockTag
- Add BWG Lily Pads and Sakura Petal Blocks to Inside Step Sound BlockTag
- Fix Replaceable Tag
- Fix Oddions Not spawning

# 1.6.3
- Fix incompatibility with Slayer's Beasts, remove duplicate feature from Coniferous Forest(s)
- Fix Tall Beach and Prairie Grass dropping two tall grass instead of normal grass
- Fix sniffer dropping all bwg loot instead of just one (Forge Only)
- Add Vietnamese (vi_vn) Translations (Credits: Celyne)

# 1.6.2
- Fix White Puffball not growing over time
- Fix Misc and Mob Spawn Configs not generating sometimes

# 1.6.1
- Add Wreaths to Compostable Blocks
- Fix Overgrown White Dacite not taking Biome Color
- Add Wreaths to Forager Trades
- Add White Dacite to Mason Level 4 Trades

# 1.6.0 The Village Update → https://github.com/Potion-Studios/Oh-The-Biomes-Weve-Gone/discussions/279
- This is a major update not all changes are listed here, please check the discussion for more details
- New Biomes
  - Cypress Wetlands
  - Red Rock Peaks
- Biome Revamps
  - Pumpkin Valley
  - Red Rock Valley
- Structures
  - New Swamp Village
  - Skyis Village Reworked with White Dacite
  - Red Rock Village Updated Look
  - Pumpkin Patch Village Completely Reworked
  - Add Custom Biomes We've gone Villager Types to each of our Villages
- Pumpkin Warden
  - Reworked AI system to be closer to Villagers
- New Time Traveler Advancement
- New Better Days Music Disc
- Blocks
  - New White Dacite Sets
  - Normal Dacite Cracked, Chiseled, Cracked, and Mossy Variants
  - New Polished and Tiled Red Rock Sets
  - New Pumpkin Burrow Block
  - New Wreath Blocks
- Require Forge 47.4.0 or newer, drop support for 1.20.1 NeoForge

# 1.5.11
- Fix Missing or Non-Existent Pool error village/pumpkin_patch/streetsa
- Update Russian (ru_ru) Translations (Credits: rfin0)
- Update Forgotten, Salem, and Skyis Village Lamps files

# 1.5.10
- Replace awt Color with FastColor in BWGItems.java (Fixes some issues with loading the mod on certain server software)
  - Replace awt Color in BiomesWeveGoneClient.java 
- Require Oh The Trees You'll Grow 1.3.8 or newer (Fixes Trunk Bug)

# 1.5.9
- Require Oh The Trees You'll Grow 1.3.7 or newer
- Give BWG Swamp Biomes, Swamp Villager Type Spawns
- Overhauls to the following (These changes are made to better match vanilla):
  - Composting
    - All Cattail Thatch Blocks are now compostable
    - All Cooked Fruits have a 75% chance to be compostable
    - All Pies have a 100% chance to be compostable
    - All Fruits(Including Spores, Caps, and Bulbs) have a 65% chance to be compostable
    - All Mushroom blocks have a 85% chance to be compostable
    - BlueBerries have a 30% chance to be compostable (Matches Vanilla Sweet Berries)
    - Sakura Petal Blocks have a 30% chance to be compostable
    - Pitcher Plants Match Vanilla Pitcher Plants at 85% chance
  - Flammability
    - Now Flammable:
      - All Cattail Thatch Blocks
      - Sakura Petal Blocks
      - Jacaranda Bushes
      - Shrub
      - Leaf Pile
      - Clover and Flower Patches
      - Hydrangea Hedges and Bushes
      - Skyris Vines
  - Furnace Fuel
    - New Fuels:
      - Cattail Thatch Blocks
      - Crafting Tables
      - Bookshelves
      - Forager Table

# 1.5.8
- Fix Flower Dye Recipes
- Add BlueBerries to Blue Dye Recipe
- Improve a bunch of flowers hitboxes
- Update French (fr_fr) Translations (Credits: Brandcraf06)
- Improve Oddion and Pumpkin Warden dimension update logic

# 1.5.7
- Add Right-Clicking on Baby Villager With Weakness Potion with a Carved Pumpkin to turn them into a Pumpkin Warden
- Remove BWGItemTags for Dye Conversions, Replace with Explicit Recipes (Like Vanilla)
- Fix Tall Flowers only making 1 dye instead of 2

# 1.5.6
- Fix Vine like blocks not being compostable on Forge
- Fix ManOWar Air Supply being different when spawned in on land
  - Normal Conditions ManOWar will die on land after 5 minutes
  - If the biome is marked as a dry biome the ManOWar will die sooner (random between 1 and 5 minutes) (BWG Biomes Only)
- Full Serene Seasons Compatability (Version 9.1.0.1 or newer)

# 1.5.5
- Add Crafting Table Block and Item Tags
- Update Many TreeGrowers to better match the tree they are growing
  - This includes making trees with large bases require 2x2 saplings
- Mob Spawn Config Reload Command

# 1.5.4
- Increase Oddion Hitbox Size
- Decrease Pumpkin Warden Hitbox Size
- Move Oddion to Entity Type Creature
  -This Change should fix large amounts of Oddions spawning in the same areas
- Move ManOWar to Entity Type Water Creature

# 1.5.3
- Add ModMenu Support (Fabric)
- Fix Oddion Despawning
- Make Poison Ivy and Skyris Vine copy Vanilla Vine Properties
- Remove Replacement Recipe for Vanilla Crafting Table
- Give ManOWar Custom Persistence
- Fix Chest Boat Recipes being incorrect
- Improve ManOWar Color Selection Logic
- Add WTHIT Support for BWG Saplings, StemBlocks, and Oddion Crop
- Fix Oddion Crop interactions being incorrect
- Fix Repurposed Structures Compat not working

# 1.5.2
- Remove Milk from Allium Oddion Soup Recipe, Change Nutrition value from 9 to 8
- Add BWG Sand Blocks and Mushrooms to Enderman Holdable BlockTag
- Add BlueBerry Bush to Fall Damage Resetting BlockTag
- Add BWG SandStone, Red Rock, Dacite, and Packed Ice Variants to Overworld Carver Replaceables
- Add Palo Verde Logs Tag to Logs that Burn Tag
- Add Red Rock Bricks Block and Item Tags
- Fix Incorrect Chiseled Red Rock Bricks Recipe
- Fix Red Wool from Rose Petal Block Recipe having path typo

# 1.5.1
- Make Tall Allium and Allium Flower Bush make Magenta Dye to match Vanilla
- BoneMealing The Hydrange Hedge block will now Drop Hydrangea Hedges
- BoneMealing Grass Block/Lush Grass Block/Overgrown Stone/Dacite will now grow not just grass but any flower from that biomes flower pool
- Add Built-in Support for Repurposed Structures (Adds Forager Houses to Villages) (Credits: TelepathicGrunt)
- Fix BWG Planks not being shown to craft specific wood set crafting tables

# 1.5.0 -> Major Internal Changes and Refactors
- Add Spanish (Chile) Translations (es_cl) (Credits: Ganbare-Lucifer) (#172)
- Generalize Particle, Block, and Item Color Registrations
- Fix StemBlock/AttachedStemBlock/PitcherCropBlock not being placeable on BWG Farmland (Fabric Only)
- Finish and Tweak German Translations (de_de) (Credits: ieguana)
- Refactor Entity Renderers into client package and renderer/entity subpackage
- Refactor BWGSounds class from client package into sounds subpackage
- Remove unneeded super calls in block based Mixins
- Fix Cattail Sprout not being consumed when placed on a Campfire
- Decrease Cypress, and Palo Verde Tree File Sizes
- Refactor Platform FarmLandBlock to have Platform Name
- Move Config Classes to Config Package
- Correct BWG Pitcher Plant Item Models
- Slight Change to FruitBlockProcessor#finalizeProcessing to be more Efficient
- Use SpawnPlacementRegisterEvent on Forge to Register Entity Spawn Placements
- Add Config to Enable/Disable Spawning of Oddion and Man O War
- Add BWG Items to Wandering Trader Trades
- New BWG Trades Config with Wandering Trader Options, and Option to disable Forager Trades

# 1.4.4
- Add Russian Translations (ru_ru) (Credits: j-tap)
- Make Cattail Sprout Compostable
- Fix Animals not spawning in BWG Biomes due to missing block tags
- Add Goats to Howling Peaks

# 1.4.3
- Fix White Mangrove Trees Canopies Floating above trunks
- Decrease White Mangrove Tree File Sizes and Rename
- Update Simplified Chinese (zh_cn) Translations (Credits: Crown-Fairy)
- Bonemealing Grass Blocks in Allium Shrubland gives chance of any color Alliums and Allium Bushes to grow
- Add Japanese Translations (ja_jp) (Credits: Abbage230)
- Decrease Giant Allium File Sizes
- Fix Howling Peaks spawning in Desert Peak Region
- Add Snow Drops to Eroded Borealis, and Howling Peaks
- Add Winter Cyclamen to Howling Peaks
- Add Protea to Fragment Jungle
- Hitting Fruit Blocks with a Projectile will now cause the block to break with the fruit dropping if it is fully grown
- Fix Incompatibily with Organics Mod
- Clicking on Fruit Leaves with Fruit Item in creative will now place the fruit block below the leaves (Assuming there is air below)
- Clicking on Fruit with Fruit Item in creative will now Age the Fruit Block

# 1.4.2
- Add Apple Fruit Decorator to Orchard Trees
- Fix Fruit Blocks not Generating on Fruit Leaves
- Decrease Yucca Tree NBTTemplates File Size
- Remove Bonemeal interactions between Fruit Leaves and Fruit Block
- Make Fruit Leaves only valid bonemeal targets when there is air below the block
- Make it so Flowering Leaves can't be bonemealed if placed by player
- Update Ukrainian Language File
- Decrease Baobab Tree NBTTemplates File Size and update names

# 1.4.1
- Remove Unused Code
- Update German Language File (DE_DE)
- Decrease Bush nbt template file size
- Fix fruit block supplier null crash

# 1.4.0
- Add Pixie Club Music Disc to Forgotten Village House and Temple Chest Pools
- Add Forgotten Fae Advancement
- Move from using ID in Fruitblock for Leaves to using Supplier of the Leaves Block
- Increase Pumpkin Generation in Pumpkin Valley Biome
- New FireFly Particle Logic

# 1.3.3
- Make Entity Model Classes Package-Private, remove pointless override of getAnimation Method
- Decrease Pumpkin Warden Shadow Radius
- Fix Incompatibility with William Wythers' Overhauled Overworld/Expanded Ecosphere
  - Remove SeaGrass Normal from Lush Stacks as SeaGrass Warm is the same feature but more common 

# 1.3.2
- Fix and Add Missing Mossy Red Rock and Mossy Stone Recipes
- Add Missing Foragers Table Recipe

# 1.3.1
- Decrease Mushroom Canopy File Sizes
- Remove Extra Patch Grass Badlands from Bayou
- Fix being able to have more than 1 bwg boat in a stack
- Adjust Boat with Chest Lang to match Vanilla conventions
- Fix Overgrown Stone and Dacite not spreading

# 1.3.0
- Fix incompat with William Wythers' Expanded Ecosphere
- Fix Sakura Grove Order Cycle crash (Fixes Incompats with Cliff Tree)
- Fix BWG Ice missing from Mineable with Pickaxe Tag
- Add BWG Logs to Overworld Natural Logs Block Tag
- Add Oddion Bulb to Forge Crops Item Tag

# 1.2.5
- Revert Fix Incompatibility with Slayers Beasts. -> Causes incompat with Terralith

# 1.2.4
- Fix BWG Chest Boats not Saving Data
- Fix Incompatibility with Slayers Beasts
- Remove unused Tree NBTS, Refactor White Mangrove trees into folder
- Return ResourceKey<CreativeModeTab> for our tabs

# 1.2.3
- Fix Oddion Foods Saturation Values
- Fix Colored Sand Recipes using colored sand instead of normal sand
- Update Skyris Village Forage, and Small Houses to non-legacy, add Custom Structure Processors
- Update Skyris Village Large Farm to non-legacy, decrease file size, improve crop randomization
- Update Skyris Village Animal Pen to non-legacy, add Animals

# 1.2.2-Beta
- Use Fabric API for Point Of Interest Type Registration to fix Forager not getting job on Fabric
- Fix Sheep not being able to Eat off of Lush Grass
- Fix Cattail exploding on Campfire when campfire isn't lit
- Add Recipes for Colored Sand

# 1.2.1-Beta
- Fix Oddion Foods having wrong Nutrition Values
- Remove need for Explicit BlockPredicate Registration Method
- Update Custom Structure Processor Registration
- Require TYG 1.3.1 - Fixes Trees piercing surface
- Fix Some surface Rule issues in specific cases
- Require CorgiLib 4.0.3.2

# 1.2.0-Beta
- Update/Add To French Language File (FR_FR)
- Fix Dacite Variants not dropping cobbled dacite when minned and overgrown stone not dropping cobblestone
- Give Sakura Leaves Cherry sound on break
- Fix tall flowers not being able to be used to craft dyes
- Add Forager Trades and Config
- Add Vanilla Trades and Disable Option
- Fix WhitePuffBall age not being reset when picked, Don't call super.use on ages less than 1
- Fix WhitePuffBall growth being incorrect
- Call GameEvent#Shear on successful FireCracker Leaves and Hydrangea Hedge Shears
- Update WTHIT Plugin to new Format 
- Implement FruitBlockProcessor for Skyris Village TownCenters

# 1.1.2-Beta
- Set getBucketItemStack in ManOWar.java to correct Item
- Update Skyris Mason, Weaponsmith, Fletcher House, and Armorer to non-legacy
- Use Processor on Skyris Mason, Skyris Fletcher House
- Remove Duplicate Skyris Butcher Shop Entry from Template Pool
- Update Chinese Language File (ZH_CN)
- Add Block and Item Tags for Alliums, Roses, Tulips, Amaranth, Sages, and Daffodils
- Remove Winter Succulent and HorseWeed from small flowers tag
- Add Flowering Leaves and Flowering Bushes to Minecraft FlowerTag

# 1.1.1-Beta
- Remove a bunch of unneeded stuff
- Remove End Sand
- Fix Flower Patch Item being dull
- Add Wooden Fence Gates to Forge Wooden Fence Gates Tag
- Add Icy BiomeTag
- Remove Crimson Tundra, Frosted Taiga, and Frosted Coniferous Forest from Snowy BiomeTag
- Add Other Types of Flowers to Vanilla Flower Tag
- Fix Tillables not working on Forge
- Use Sided Success on Bush like blocks at end of use method
- Call GameEvent#BLOCK_CHANGE on Bush like blocks when they are updated
- Fix swamp biome disabling/enabling
- Update Required CorgiLib Version to 4.0.3.0
- Fix Snowy plants generating on top of non-full snow blocks.

# 1.1.0-Beta
- Fix some leaves having incorrect drops and not dropping leaves when sheared
- Make Tall Prairie Grass only placeable on BlockTag Dirt to be the same as normal prairie grass
- Make All VineBlocks Compostable and Climbable
- Move All leaves into Wood Class/Creative Tab
- Fix Holly Berry Leaves Drops
- Fix Grass Generating in caves in Allium Shrubland
- Adjust Just Like Grandma's Lang to say both pies
- Make Stairs and Slabs Tags for BWG SandStone Sets and add to Respected Fabric Tags
- Make BWG Desert Plants, Leaf Piles, Flower and Clover patches Compostable
- Add Imbued wood to Fabric Budding Blocks Tags
- Add all BWG Biomes to Minecraft IS_OVERWORLD tag and fabric IN_OVERWORLD tag
- Fix the disabling of some biomes not working
- Fix Cattail Drops
- Change the way we do Biome Modifiers to use biomes and not tags to prevent accidentally adding our features to non-vanilla biomes
- Fix Incompatibilities with Excessive Building, Blooming Biosphere, and Slayer's Beasts
- Update Oh The Trees You'll Grow to 1.3.0 (Required)
- Fix Winter Flowers not being compostable
- Add BWG Flower Default/Warm Feature Equivalents to Vanilla Biomes
- Make Vanilla Additions configurable on Fabric (Not available on forge due to it being in json and not in code)
- Give Horseweed correct box shape
- Add Oddion Bulb to Villager Plantable Seeds ItemTag
- Add Mushrooms to Forge Mushroom ItemTag
- Add a bunch of BiomeTags

# 1.0.6-Beta
- Fix Skyris Hanging Sign Textures being swapped
- Fix Blue Enchanted Sapling Crashing on place
- Changes to Fruit Leaves
  - Pass Supplier of BWGFruitBlock to BWGFruitLeavesBlock instead of supplier of blockstate
  - Prevent Bonemealing when leaves are placed by players/decayable/Persistence Value
    - Reason for this is fruit should only really be growing when the leaves are attached to a tree
- Fix Fruit Leaves Crash
- Fix Yucca Trees not being growable on sand tagged blocks
- Add Cracked Sand and Sandy Dirt to Sand Block and item tags
- Make Cypress Saplings use 2 by 2
- Fix Yucca Leaves Models
- Add Light to Fairy Slipper
- Make all BWG flowers have No Occlusion 

# 1.0.5-Beta
- Workaround for a crash involving fruit leaves decay (No Drops)
- Change in how decaying leaves drop there fruit
- Change PrairieGrassMixin.java to use Inject to be more compatible with other mods

# 1.0.4-Beta
- Use Chunk Seeded Random for Crag Gardens Extensions
- Fix Palo Verde Logs and Wood not having drops
- Fix Orchard Trees requiring 2x2
- Fix Incompatibility with Nature's Spirit

# 1.0.3-Beta
- Fix Lush Farmland and grass not having loottables
- Fix sandy farmland not having a loottable
- Remove Vanilla Igloos from Shattered Glacier
- Fix a bunch of Leaves drops
- Remove Extra ModPlatform Classes, Add getConfigPath to PlatformHandler
- Custom Mushroom Sizes
- Add Huge Mushroom growers to mushrooms blocks
- Add Hanging Sign Recipes
- Make advancements not all Challenges

# 1.0.2-Beta
- Fix Golden Apple from Green Apple Recipe overriding Vanilla Recipe
- Fix Jacaranda Bushes Missing Collision
- Move Platform based things to AutoService
- Fix Wood Leaves being in Axe Mineable instead of Hoe Mineable
- Fix Fruitblocks not dropping when the leaf above them decays
- Fix palm saplings requiring 2x2 and dirt and not sand
- Fix Firecracker Leaves dropping fir saplings
- Remove the need for PrairieGrassMixin.java on Forge Side by using BoneMealEvent

# 1.0.1-Beta
- Allow BoneMealing Allium Flower Bushes into Tall Alliums
- Fix Crashing when going near fruit blocks on Fabric
- Fix Podzol Floors in Cakes under Sakura Grove
- Fix incompatibility with William Wythers' Overhauled Overworld
- Add BWG Logs to Logs That Burn Tag
- Fix a bunch of incorrect rendertypes around Plant like blocks
- Remove Surface Lava Pools from Forest like biomes
- Fix ores not genning in Eroded Borealis
- BoneMealing Tall Alliums Makes Giant Alliums
- Increase rate of Pumpkin in Pumpkin Valley

# 1.0.0-Beta
- Initial release