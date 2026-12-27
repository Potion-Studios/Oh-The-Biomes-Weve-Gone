# 2.7.0 - Winters & Wonders Update
NEW BIOMES
- Added Eroded Borealis, Palisade Grove (with palisade trees, paths and farmland), Tuscany Plains and Asphodel Meadow

NEW MOB: BIZZAR
- Added the Bizzar, spawns in Eroded Borealis, can be tamed with Berries
  -Right-clicking a Bizzar with Dye will Dye it's coat
  -If the Bizzar has LOS of a hostile mob, it will summon a blizzard that deals frost damage to nearby enemies
  -Bizzars are not targeted by hostile mobs and can be a safe option to bring with you on adventures!
  -Bizzars cannot be bred

MOB TWEAKS: Man O' War & Oddions
-Overhauled Man O' War animations, hitbox and AI to be more aligned for future update
- Minimum Oddion spawns increased

NEW STRUCTURES
- Added the Lonely Cabin (with the "A Lonely Cabin" advancement) and the Eroded Fortress (with passive Stray spawns)
- Added explorer maps for both, plus explorer maps in several loot pools

FROSTED AMBER
- Added Frosted Amber blocks, clumps, brick sets, pillar and bottle, with new advancements

NEW ITEMS, BLOCKS AND PLANTS
- Added the Vetal, a new fruit found in the Palisade Grove
- Added the Frosted Fir wood set, fir branches, and hanging fir cones
- Added Ironwood cherries and glow cherries, with Ironwood vines in Ironwood Gour Plateaus
- Added Frosted Grasses, Frosted Fairy Slippers, Asphodel flowers, Blue Rose, Tuscany Cypress trees and Olive Moss
- Added Bog Podzol, Dacite Podzol and White Dacite Podzol spread with bone meal
- Added Bird Nests to most forest trees (compostable and flammable)
- Added hanging palisade leaves

BIOME AND TREE CHANGES
- Reworked Asphodel Meadow and revamped Sakura Grove
- Added autumnal oak and spruce, podzol, coarse dirt and bog peat across several forest biomes; removed spruce from Maple Taiga
- Added brown, orange and red birch to several biomes; bone mealing 2x2 yellow birch grows larger woodland birch
- Added Osiria Rose to Sakura Grove and Overgrowth Woodlands, Blue Rose to Rose Fields, and sparse prairie grass to Tuscany Plains
- New surface rules for Firecracker Chaparral and several other biomes

WORLD GENERATION
- Rebalanced tree density, biome spawns and various features
- Revamped arches, borealis spikes and black ice spikes; added a rare borealis ice freeze layer
- More windswept and stone boulders; less common Basalt Barrera

VISUALS AND AUDIO
- Revamped Birch, Cika, Oak, Spruce, Yucca and Zelkova foliage
- Reworked Hydrangea, Jacaranda, flower patch, shrub and flowering tiny lily pad assets
- Added falling leaf, butterfly, bird, pollen and glint particles
- New music for Palisade Grove, Eroded Borealis and Crimson Tundra

QUALITY OF LIFE
- More items are compostable
- Reduced sound file sizes by 65%
- Revamped villager trades
- Updated Brazilian Portuguese localization and language files
- Improved Man O' War hitbox, animations and movement

BUG FIXES
- Blueberry bushes, berry bushes and White Puffballs no longer deal damage
- Fixed Ebony and large Spruce tree structures
- Fixed block tags

# 2.6.4
- Fix Pumpkin Warden popping in and out of burrow at dawn/dusk
- Fix Surface Rules bleeding underground and replacing bedrock with BWG Blocks
- Make Windswept, Cracked, and Quicksand Sand Blocks Smeltable into Glass

# 2.6.3
- Update schedule tick signature.

# 2.6.2
- Fix Accidental Removal of Config Check for NeoForge Biome Modifiers

# 2.6.1
- Make all BushBlocks Compostable
- Fix Salem Meeting Point 2 referencing biomeswevegone:village/common/cats instead of minecraft:village/common/cats
- Fix Husk Spawning in Frosted Coniferous Forest
- Add Recipe for Black Ice

# 2.6.0 – Config Changes
- Move worldgeneration config to json from json5 to match all other configs
- Correctly update missing keys in json configs
- Automatically migrate legacy config files to the new format (Will be removed in 2.7.0)
- Add more comments to better clarify things to users in config files
- Allow Fine Grained Vanilla Biome Features to be disabled on NeoForge
- Add Green Apple to Horse Food Item Tag
- Update Recipes that use Eggs to use #c:eggs Tag

# 2.5.5
- Add Polish (pl_pl) Translations (Credits: kierohere)
- Allow Trial Chambers Structures to spawn in/under BWG Biomes
- Fix Incorrect English Language key for Granny Smith Advancement
- Add the ability to disable Features added to Vanilla Biomes on NeoForge
- Fix Boulders being placed into trees
- Fix Surface Rules issues with the Mojave Desert, Rainbow Beach, and Windswept Desert

# 2.5.4
- Add PathBlockType to Desert Plants.  (Forge/NeoForge Only)
- Make Barrel Cactus give Cactus Damage when collided with

# 2.5.3
- Fix Baby Villagers not being able to be turned into Pumpkin Wardens (Fabric)
- Adjust some Language Keys for Skyris Vale Biome
- Compatibility with Autumnity – When present, our Medium Pumpkin Feature is replaced with their Pumpkin Feature (NeoForge)
- Add PathBlockType to BlueBerry Bush.  (Forge/NeoForge Only)

# 2.5.2
- Add Compatibility with BucketLib and UnderGarden Dynamic Bucket
- Fix BWG Chest Boats changing to Aspen type on server reload

# 2.5.1
- Fix BWG Mushroom Blocks missing Mineable with Axe Tag
- Update French (fr_fr) Translations (Credits: Brandcraf06)

# 2.5.0 – Breaking Changes
- Please read -> The major change in this update is the renaming of the registry name of skyrise_vale to skyris_vale to fix a typo.
  This change is "breaking", all skyrise_vale will show up as plains if you look in the F3 menu, however the biome will still look correct, the only difference is the name shown in F3 and /locate will not find it.
  All new chunks/new worlds will have the correct skyris_vale biome name.
    The other breaking change is the removal of the villager upgrade command, this was planned to be removed in 2.5.0, this command is rarely used and not really necessary for 99.9% of players.
- Fix Skyris Vale having incorrect Registered Name (skyrise_vale -> skyris_vale) 
- Remove Villager Upgrade Command
- Fix Pumpkin Warden Picks up Items tag not loading on Forge
- Update Tree Configured Features to use Builders
- Slight Performance Improvement during generation of most Trees
- Add Iron Golems to Red Rock, Salem, Swamp Villages
- Add More Processing for Red Rock Town Center 2 and 3 and all Swamp Town Centers

# 2.4.8
- Fix missing Chicken Pool and Missing Pool warnings in Pumpkin Patch Village
- Add some Missing Block and Item Tags
- Fix Witch Hazel Blossom and Branch not being compostable and flammable
- Witch Hazel Branch to Stick Recipe, allow branch to be used as furnace fuel

# 2.4.7
- Add Pale Pumpkin Seeds to Chicken and Parrot Food
- Add Blueberries to Fox Food
- Add Cacti to Camel Food
- Allow Other Modded Carved pumpkins to be used to change villagers into Pumpkin Wardens (Using Tag)
- Allow placing BWG Saplings on all FarmLand Blocks
- Allow planting BushBlock on all FarmLand Blocks (Fabric Only)
- Update Ukrainian (uk_ua) Translations (Credits: unroman)

# 2.4.6
- Add Vietnamese (vi_vn) Translations (Credits: Celyne)
- Fix Pale Mud Series missing Mineable Tags
- Add Wood Blewit to Enderman Holdable BlockTag
- Add BWG Ice to Geode invalid BlockTag
- Add BWG Lily Pads and Sakura Petal Blocks to Inside Step Sound BlockTag
- Add Pale Mud to Mangrove logs and roots can grow through BlockTag
- Fix Replaceable Tag
- Fix Oddions Not spawning 

# 2.4.5
- Use c:chests/wooden Item tag for BWG Chest Boats
- Fix bonemeal not using up when bonemealing grass blocks on NeoForge
- Fix incompatibility with Slayer's Beasts, remove duplicate feature from Coniferous Forest(s)
- Fix Tall Beach and Prairie Grass dropping two tall grass instead of normal grass
- Fix sniffer dropping all bwg loot instead of just one (Forge/NeoForge Only)

# 2.4.4
- Fix White Puffball not growing over time
- Fix Misc and Mob Spawn Configs not generating sometimes

# 2.4.3
- Release Pumpkin Warden from Pumpkin Burrow when broken by TNT, Creeper, or Wither
- Ignore more info for Pumpkin Burrow Storage
- Fix Enter Pumpkin Burrow Crash
- Fix Pumpkin Wardens not going to their burrows when they are broken and replaced with the warden inside them
- Fix Pumpkin Warden Teleporting to the Pumpkin Burrow when it is broken and replaced with the warden inside it

# 2.4.2
- Fix Forgotten Village Terminators
- Fix Pumpkin Burrow not releasing Warden on break

# 2.4.1
- Update Chinese (Simplified) Translations (zh_cn) (Credits: Crown-Fairy) for Village Update
- Fix a bunch of Missing Recipes
- Remove Polish and Tiled Red Rock from Red Rock Bricks Tags
- Fix Maple Trapdoor and Door Render Type
- Fix Naming error in Dacite Tiles

# 2.4.0 The Village Update -> https://github.com/Potion-Studios/Oh-The-Biomes-Weve-Gone/discussions/279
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
  - Normal Dacite Cracked, Chiseled, Cracked and Mossy Variants
  - New Polished and Tiled Red Rock Sets
  - New Pumpkin Burrow Block
  - New Wreath Blocks
- Require NeoForge 21.1.173 or newer
- Require Forge 52.0.47 or newer
- Add Support for Fabric Permissions API & Luckperms (For Commands)

# 2.3.13
- Fix Missing or Non-Existent Pool error village/pumpkin_patch/streetsa
- Update Russian (ru_ru) Translations (Credits: rfin0)
- Update Forgotten, Salem, and Skyis Village Lamps files

# 2.3.12
- Replace awt Color with FastColor in BWGItems.java (Fixes some issues with loading the mod on certain server software)
  - Remove awt from BiomesWeveGoneClient.java
- Add BWG Pumpkins to Common Pumpkin Tags
- Add Sandy Farmland to NeoForge Villager Farmland Tags to allow villagers to plant on it
- Require Oh The Trees You'll Grow 5.0.10 or newer (Fixes Trunk Bug)

# 2.3.11
- Require Oh The Trees You'll Grow 5.0.9 or newer
- Fix NeoForge Logo not showing up in Mod Menu
- Overhauls to the following (These changes are made to better match vanilla):
  - Composting
    - All Cattail Thatch Blocks are now compostable
    - All Cooked Fruits have a 75% chance to be compostable
    - All Pies have a 100% chance to be compostable
    - All Fruits(Including Spores, Caps and Bulbs) have a 65% chance to be compostable
    - All Mushroom blocks have a 85% chance to be compostable
    - BlueBerries have a 30% chance to be compostable (Matches Vanilla Sweet Berries)
    - Spirit Roots have a 30% chance to be compostable
    - Sakura Petal Blocks have a 30% chance to be compostable
    - Pitcher Plants Match Vanilla Pitcher Plants at 85% chance
  - Flammability
    - Now Flammable:
      - All Cattail Thatch Blocks
      - Sakura Petal Blocks
      - Spirit Roots
      - Jacaranda Bushes
      - Shrub
      - Leaf Pile
      - Clover and Flower Patches
      - Hydrangea Hedges and Bushes
      - Skyris Vines
  - Furnace Fuel
    - New Fuels:
      - Cattail Thatch Blocks
      - Spirit Roots
      - Crafting Tables
      - Bookshelves
      - Forager Table

# 2.3.10 (Forge/NeoForge Only)
- Fix Lush Grass Block, Overgrown Stone and Dacite Missing Cutout Render type

# 2.3.9
- Improve Many Block and Item Model files

# 2.3.8
- Fix Flower Dye Recipes
- Add BlueBerries to Blue Dye Recipe
- Improve a bunch of flowers hitboxes
- Update French (fr_fr) Translations (Credits: Brandcraf06)
- Add Missing Music Disc Description key to Language Files
- Improve Oddion and Pumpkin Warden dimension update logic

# 2.3.7
- Add Right-Clicking on Baby Villager With Weakness Potion with a Carved Pumpkin to turn them into a Pumpkin Warden
- Remove BWGItemTags for Dye Conversions, Replace with Explicit Recipes (Like Vanilla)
- Fix Tall Flowers only making 1 dye instead of 2

# 2.3.6
- Fix Vine like blocks not being compostable on Forge
- Sync biomeswevegone:temperate tag to c:is_temperate/overworld
- Match all BWG Biomes to Climate Tags Based on Temperature
- Full Serene Seasons Compatability
- Fix ManOWar Air Supply being different when spawned in on land
  - Normal Conditions ManOWar will die on land after 5 minutes
  - If the biome is marked as a dry biome the ManOWar will die sooner (random between 1 and 5 minutes)

# 2.3.5
- Make Soul Fruit Blindness Effect configurable
- Add Misc and Mob Spawn Config Reload Commands
- Update Many TreeGrowers to better match the tree they are growing
  - This includes making trees with large bases require 2x2 saplings  

# 2.3.4
- Give all BWG Entities Eye Heights
- Increase Oddion Hitbox Size
- Decrease Pumpkin Warden Hitbox Size
- Move Oddion to Entity Type Creature
  - This Change should fix large amounts of Oddions spawning in the same areas 
  - If you are experiencing issues with lots of Oddions we suggest killing off the ones in the area and letting the new ones spawn in with the new changes
- Move ManOWar to Entity Type Water Creature
- Update Hitbox Size when pose changes for Oddion and Pumpkin warden
- Decrease ManOWar Spawn Weight and Minimum Group Size

# 2.3.3
- Add ModMenu Support (Fabric) 
- Fix Oddion Despawning 
- Give ManOWar Custom Persistence
- Make Poison Ivy and Skyris Vine copy Vanilla Vine Properties
- Remove Replacement Recipe for Vanilla Crafting Table
- Fix Oddion Crop interactions being incorrect
- Add WTHIT Support for BWG Saplings, StemBlocks, and Oddion Crop
- Fix Chest Boat Recipes being incorrect 
- Improve ManOWar Color Selection Logic
- Fix pumpkin warden farming goals

# 2.3.2
- Remove Milk from Allium Oddion Soup Recipe, Change Nutrition value from 9 to 8
- Add BWG Sand Blocks and Mushrooms to Enderman Holdable BlockTag
- Add BlueBerry Bush to Fall Damage Resetting BlockTag
- Add BWG SandStone, Red Rock, Dacite, and Packed Ice Variants to Overworld Carver Replaceables
- Add Soul Fruit to Piglin Repellents ItemTag
- Add Palo Verde Logs Tag to Logs that Burn Tag
- Add Red Rock Bricks Block and Item Tags
- Add Glow Cane Block Tag
- Add Glow Bottle Block and Item Tags
- Fix Incorrect Chiseled Red Rock Bricks Recipe
- Fix Red Wool from Rose Petal Block Recipe having path typo

# 2.3.1
- Add Missing Spanish (Chile) Language Keys
- Add Missing Spirit Roots LootTable/Drops
- BoneMealing The Hydrange Hedge block will now Drop Hydrangea Hedges
- Fix BWG Planks not being shown to craft specific wood set crafting tables
- BoneMealing Grass Block/Lush Grass Block/Overgrown Stone/Dacite will now grow not just grass but any flower from that biomes flower pool
- Make Tall Allium and Allium Flower Bush make Magenta Dye to match Vanilla
- Add Built-in Support for Repurposed Structures (Adds Forager Houses to Villages) (NeoForge & Fabric) (Credits: TelepathicGrunt)
- Add Pale Pumpkin to Pale Pumpkin Seeds Recipe

# 2.3.0 -> Major Internal Changes and Refactors
- Add Spanish (Chile) Translations (es_cl) (Credits: Ganbare-Lucifer)
- Generalize Particle, Block and Item Color Registrations
- Finish and Tweak German Translations (de_de) (Credits: ieguana)
- Fix StemBlock/AttachedStemBlock/PitcherCropBlock not being placeable on BWG Farmland (Fabric Only)
- Refactor Entity Renderers into client package and renderer/entity subpackage
- Refactor BWGSounds class from client package into sounds subpackage
- Remove unneeded super calls in block based Mixins
- Fix Cattail Sprout not being consumed when placed on a Campfire
- Decrease Cypress, and Palo Verde Tree File Sizes
- Refactor Platform FarmLandBlock to have Platform Name
- Move Config Classes to Config Package
- Correct BWG Pitcher Plant Item Models
- Slight Change to FruitBlockProcessor#finalizeProcessing to be more Efficient
- Add Config to Enable/Disable Spawning of Oddion and Man O War
- Add Storage Block Tags (Allium and Rose Petal Blocks) (#c name space)
- Fix BWG trades on NeoForge
- Add BWG Items to Wandering Trader Trades
- New BWG Trades Config with Wandering Trader Options, and Option to disable Forager Trades
- Add BWG Villager Types with Custom Skins and adjusted Trades for each type

# 2.2.5
- Make Pale Pumpkin Set Compostable
- Make GlowCane Shoots Compostable
- Make Cattail Sprouts Compostable
- Fix Animals not spawning in BWG Biomes due to missing block tags
- Add Goats to Howling Peaks
- Add Armadillos to Araucaria, Baobab Savannas, Ironwood Gour and Red Rock Valley
- Add Russian Translations (ru_ru) (Credits: j-tap)

# 2.2.4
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

# 2.2.3
- Add Apple Fruit Decorator to Orchard Trees
- Make AttachedToLeavesDecorators private
- Fix Fruit Blocks not Generating on Fruit Leaves
- Update Ukrainian Language File
- Remove Bonemeal interactions between Fruit Leaves and Fruit Block
- Make Fruit Leaves only valid bonemeal targets when there is air below the block
- Make it so Flowering Leaves can't be bonemealed if placed by player
- Give BWGFruitBlock a Codec

# 2.2.2
- Remove unneeded BWGPumpkin Class
- Use Simpler Code for ManOWar Texture Location
- Fix Soul Torch Recipe with Soul Fruit overwriting Vanilla Recipe
- Decrease Yucca and Baobab Tree NBTTemplates File Size
- Rename Baobab tree files to match the tree name

# 2.2.1
- Match Pale jack o’lantern Light Level to Soul Fruit block light level
- Fix Fruit Block/Leaves Crash
- Decrease Bush nbt template file size
- Remove some Duplicate Language Keys from German Language File
- Prevent Enderman from Angering when player is wearing Pale Carved Pumpkin
- Allow Vanishing Enchantment on Pale Carved Pumpkin

# 2.2.0 SpookTober Update -> https://github.com/Potion-Studios/Oh-The-Biomes-Weve-Gone/discussions/149
New Features:
- Add Spirit Wood Set
- Add Pale Mud, Packed, and Bricks
- Add Fluorescent Cattails
- Add GlowCane and Glowcane powder
- Add Soul Fruit, Glow Bottles, Pale Pumpkins
- Add Pale Pumpkin Warden Variant
- Add Pale Bog Biome
- Add Bog Trial Structure

Fixes, Improvements and Other Changes:
- Optimize Crag Garden and Basalt Barrera Generation
- Move from using ID in Fruitblock for Leaves to using Supplier of the Leaves Block
- Increase Pumpkin Generation in Pumpkin Valley Biome
- Update German Language Translations
- Add Pixie Club Music Disc to Forgotten Village House and Temple Chest Pools

# 2.1.5
- Fix and Add Missing Mossy Red Rock and Mossy Stone Recipes
- Add Missing Foragers Table Recipe
- Use Common Dyes Tags for Colored Sand Recipes
- Add Stripped Woods and Logs to new Tags (Added in NeoForge 21.1.71 and Fabric API 0.106.0)
- Override getShadowRadius in Entity Renderers instead of using render method
- Make Entity Model Classes Package-Private, remove pointless override of getAnimation Method
- Move PoseStack Scaling into preRender Method
- Decrease Pumpkin Warden Shadow Radius
- Fix Incompatibility with William Wythers' Overhauled Overworld/Expanded Ecosphere
  - Remove SeaGrass Normal from Lush Stacks as SeaGrass Warm is the same feature but more common 

# 2.1.4 (Forge Only)
- Require Forge 52.0.20 as a minimum due to the addition of new Forge tags and implementation of Common Tags
- Remove unneeded Forge Specific Mixin json
- Remove NeoForge Tags and other Data from Forge Jar

# 2.1.3 (Fabric & Forge Only)
- Fix BWG Hanging Signs Crashing When placed

# 2.1.2
- Fix Peat Fuel having wrong burn value on NeoForge
- Decrease Mushroom Canopy and Trunk File Sizes
- Add Pies to new #c:pie tag
- Remove Extra Patch Grass Badlands from Bayou
- Fix being able to have more than 1 bwg boat in a stack
- Adjust Boat with Chest Lang to match Vanilla conventions
- Fix Overgrown Stone and Dacite not spreading

# 2.1.1-Beta (NeoForge Only)
- Move NeoForge Compostables and Fuels to Datamap
- Fixes Compostables not working on NeoForge

# 2.1.0-Beta
- Fix incompat with William Wythers' Expanded Ecosphere
- Fix Sakura Grove Order Cycle crash (Fixes Incompats with Cliff Tree)
- Fix BWG Ice missing from Mineable with Pickaxe Tag
- Add BWG Logs to Overworld Natural Logs Block Tag
- Fix Forge Block and Item Tags being in wrong directory
- Add Quicksand Damage type to NeoForge IS_ENVIRONMENT Damage Type Tag
- Fix JukeBox Song having wrong language key
- Add BWG Food to Common Food Item Tag
- Add Oddion Bulb to Crops tags
- Add Lush Farmland to NeoForge Villager Farmland Tags to allow villagers to plant on it

# 2.0.4-Beta
- Revert Fix Incompatibility with Slayers Beasts. -> Causes incompat with Terralith

# 2.0.3-Beta
- Fix BWG Chest Boats not Saving Data
- Fix Incompatibility with Slayers Beasts
- Return ResourceKey<CreativeModeTab> for our tabs
- Remove unused Tree NBTS, Refactor White Mangrove trees into folder

# 2.0.2-Beta
- Fix Colored Sand Recipes using colored sand instead of normal sand
- Update Skyris Village Forage, and Small Houses to non-legacy, add Custom Structure Processors
- Update Skyris Village Large Farm to non-legacy, decrease file size, improve crop randomization
- Update Skyris Village Animal Pen to non-legacy, add Animals

# 2.0.1-Beta
- Fix Missing Recipes for Doors, Trapdoors, Slabs, Stairs, Buttons, Pressure Plates, Signs and Fences
- Fix Oddion Foods Saturation Values

# 2.0.0-Beta
- Update to 1.21.1, Java 21
- Add NeoForge Support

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
- Update Skyris Mason, Weaponsmith, Fletcher House and Armorer to non-legacy
- Use Processor on Skyris Mason, Skyris Fletcher House
- Remove Duplicate Skyris Butcher Shop Entry from Template Pool
- Update Chinese Language File (ZH_CN)
- Add Block and Item Tags for Alliums, Roses, Tulips, Amaranth, Sages and Daffodils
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