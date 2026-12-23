package net.potionstudios.biomeswevegone.neoforge.datagen.generators;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.potionstudios.biomeswevegone.BiomesWeveGone;
import net.potionstudios.biomeswevegone.tags.*;
import net.potionstudios.biomeswevegone.world.damagesource.BWGDamageTypes;
import net.potionstudios.biomeswevegone.world.entity.BWGEntityType;
import net.potionstudios.biomeswevegone.world.entity.ai.village.poi.BWGPoiTypes;
import net.potionstudios.biomeswevegone.world.item.BWGItems;
import net.potionstudios.biomeswevegone.world.level.block.BWGBlocks;
import net.potionstudios.biomeswevegone.world.level.block.plants.vegetation.GlowCaneBlock;
import net.potionstudios.biomeswevegone.world.level.block.sand.BWGSandSet;
import net.potionstudios.biomeswevegone.world.level.block.wood.AmberFirConeBlock;
import net.potionstudios.biomeswevegone.world.level.block.wood.BWGConeBlock;
import net.potionstudios.biomeswevegone.world.level.block.wood.BWGWood;
import net.potionstudios.biomeswevegone.world.level.block.wood.BWGWoodSet;
import net.potionstudios.biomeswevegone.world.level.levelgen.biome.BWGBiomes;
import net.potionstudios.biomeswevegone.world.level.levelgen.structure.BWGStructures;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sereneseasons.init.ModTags;

import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * Used to generate tags for blocks and items.
 * @author Joseph T. McQuigg
 */
public class TagsGenerator {

    public static void init(DataGenerator generator, boolean run, PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper helper) {
        BlockTagGenerator BlockTags = generator.addProvider(run, new BlockTagGenerator(output, lookupProvider, helper));
        generator.addProvider(run, new ItemTagGenerator(output, lookupProvider, BlockTags, helper));
        generator.addProvider(run, new BiomeTagGenerator(output, lookupProvider, helper));
        generator.addProvider(run, new StructureTagGenerator(output, lookupProvider, helper));
        generator.addProvider(run, new EntityTypeTagGenerator(output, lookupProvider, helper));
        generator.addProvider(run, new PoiTagGenerator(output, lookupProvider, helper));
        generator.addProvider(run, new DamageTypeTagGenerator(output, lookupProvider, helper));
        generator.addProvider(run, new EnchantmentTagGenerator(output, lookupProvider, helper));
    }

    private static void sortTagsAlphabeticallyAndRemoveDuplicateTagEntries(Map<?, TagBuilder> tags) {
        for (TagBuilder value : tags.values()) {
            List<TagEntry> builderEntries = value.entries;

            Set<TagEntry> noDuplicates = new HashSet<>(builderEntries);
            builderEntries.clear();
            builderEntries.addAll(noDuplicates);
            builderEntries.sort(Comparator.comparing(TagEntry::toString));
        }
    }


    /**
     * Used to generate tags for blocks.
     * @see BlockTagsProvider
     */
    @SuppressWarnings("DataFlowIssue")
    private static class BlockTagGenerator extends BlockTagsProvider {
        private BlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, BiomesWeveGone.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider provider) {
            BWGBlocks.BLOCKS.forEach(block -> easyBlockTags(block.get()));
            BWGWoodSet.woodsets().forEach(set -> {
                tag(BlockTags.PLANKS).add(set.planks());
                tag(BlockTags.WOODEN_SLABS).add(set.slab());
                tag(BlockTags.WOODEN_STAIRS).add(set.stairs());
                tag(BlockTags.WOODEN_BUTTONS).add(set.button());
                tag(BlockTags.WOODEN_PRESSURE_PLATES).add(set.pressurePlate());
                tag(BlockTags.WOODEN_TRAPDOORS).add(set.trapdoor());
                tag(BlockTags.WOODEN_DOORS).add(set.door());
                tag(BlockTags.WOODEN_FENCES).add(set.fence());
                tag(Tags.Blocks.FENCES_WOODEN).add(set.fence());
                tag(BlockTags.FENCE_GATES).add(set.fenceGate());
                tag(Tags.Blocks.FENCE_GATES_WOODEN).add(set.fenceGate());
                tag(BlockTags.STANDING_SIGNS).add(set.sign());
                tag(BlockTags.WALL_SIGNS).add(set.wallSign());
                tag(BlockTags.CEILING_HANGING_SIGNS).add(set.hangingSign());
                tag(BlockTags.WALL_HANGING_SIGNS).add(set.wallHangingSign());
                tag(Tags.Blocks.BOOKSHELVES).add(set.bookshelf());
                tag(BlockTags.ENCHANTMENT_POWER_PROVIDER).add(set.bookshelf());
                tag(set.logBlockTag()).add(set.logstem(), set.wood(), set.strippedLogStem(), set.strippedWood());
                tag(Tags.Blocks.STRIPPED_LOGS).add(set.strippedLogStem());
                tag(Tags.Blocks.STRIPPED_WOODS).add(set.strippedWood());
                tag(BlockTags.OVERWORLD_NATURAL_LOGS).add(set.logstem());
                tag(BlockTags.LOGS).addTag(set.logBlockTag());
                tag(BlockTags.LOGS_THAT_BURN).addTag(set.logBlockTag());
                tag(Tags.Blocks.PLAYER_WORKSTATIONS_CRAFTING_TABLES).add(set.craftingTable());
            });

            tag(BWGBlockTags.PALO_VERDE_LOGS).add(BWGWood.PALO_VERDE_LOG.get(), BWGWood.STRIPPED_PALO_VERDE_LOG.get(), BWGWood.PALO_VERDE_WOOD.get(), BWGWood.STRIPPED_PALO_VERDE_WOOD.get());
            tag(BlockTags.LOGS).addTag(BWGBlockTags.PALO_VERDE_LOGS);
            tag(BlockTags.LOGS_THAT_BURN).addTag(BWGBlockTags.PALO_VERDE_LOGS);

            BWGWood.WOOD.forEach(blocks -> {
                if (blocks.get() instanceof FlowerPotBlock)
                    tag(BlockTags.FLOWER_POTS).add(blocks.get());
                else if (blocks.get() instanceof SaplingBlock)
                    tag(BlockTags.SAPLINGS).add(blocks.get());
                else if (blocks.get() instanceof LeavesBlock) {
                    tag(BlockTags.MINEABLE_WITH_HOE).add(blocks.get());
                    tag(BlockTags.LEAVES).add(blocks.get());
                } else if (blocks.get() instanceof BWGConeBlock || blocks.get() instanceof AmberFirConeBlock)
                    tag(BWGBlockTags.CONES).add(blocks.get());
                else tag(BlockTags.MINEABLE_WITH_AXE).add(blocks.get());
            });
            BWGSandSet.getSandSets().forEach(set -> {
                tag(set.getSandstoneBlocksTag()).add(set.getSandstone(), set.getChiseledSandstone(), set.getCutSandstone(), set.getSmoothSandstone());
                tag(set.getSandstoneSlabsTag()).add(set.getSandstoneSlab(), set.getSmoothSandstoneSlab(), set.getCutSandstoneSlab());
                tag(set.getSandstoneStairsTag()).add(set.getSandstoneStairs(), set.getSmoothSandstoneStairs());
                tag(set.getSandBlockTag()).add(set.getSand());
                tag(Tags.Blocks.SANDSTONE_BLOCKS).addTag(set.getSandstoneBlocksTag());
                tag(Tags.Blocks.SANDS).addTag(set.getSandBlockTag());
                tag(Tags.Blocks.SANDSTONE_SLABS).addTag(set.getSandstoneSlabsTag());
                tag(Tags.Blocks.SANDSTONE_STAIRS).addTag(set.getSandstoneStairsTag());
            });
            tag(BWGBlockTags.TALL_ALLIUMS).add(BWGBlocks.TALL_ALLIUM.get(), BWGBlocks.TALL_PINK_ALLIUM.get(), BWGBlocks.TALL_WHITE_ALLIUM.get());
            tag(BWGBlockTags.SHORT_ALLIUMS).add(Blocks.ALLIUM, BWGBlocks.PINK_ALLIUM.get(), BWGBlocks.WHITE_ALLIUM.get());
            tag(BWGBlockTags.ALLIUM_FLOWER_BUSHES).add(BWGBlocks.ALLIUM_FLOWER_BUSH.get(), BWGBlocks.PINK_ALLIUM_FLOWER_BUSH.get(), BWGBlocks.WHITE_ALLIUM_FLOWER_BUSH.get());
            tag(BWGBlockTags.ALLIUMS).addTag(BWGBlockTags.TALL_ALLIUMS).addTag(BWGBlockTags.SHORT_ALLIUMS).addTag(BWGBlockTags.ALLIUM_FLOWER_BUSHES);
            tag(BWGBlockTags.ROSES).add(BWGBlocks.ROSE.get(), BWGBlocks.OSIRIA_ROSE.get(), BWGBlocks.BLACK_ROSE.get(), BWGBlocks.CYAN_ROSE.get(), BWGBlocks.BLUE_ROSE.get(), BWGBlocks.WINTER_ROSE.get());
            tag(BWGBlockTags.TULIPS).add(Blocks.ORANGE_TULIP, Blocks.PINK_TULIP, Blocks.RED_TULIP, Blocks.WHITE_TULIP, BWGBlocks.CYAN_TULIP.get(), BWGBlocks.GREEN_TULIP.get(), BWGBlocks.MAGENTA_TULIP.get(), BWGBlocks.PURPLE_TULIP.get(), BWGBlocks.YELLOW_TULIP.get());
            tag(BWGBlockTags.AMARANTH).add(BWGBlocks.AMARANTH.get(), BWGBlocks.CYAN_AMARANTH.get(), BWGBlocks.MAGENTA_AMARANTH.get(), BWGBlocks.ORANGE_AMARANTH.get(), BWGBlocks.PURPLE_AMARANTH.get());
            tag(BWGBlockTags.SAGES).add(BWGBlocks.BLUE_SAGE.get(), BWGBlocks.PURPLE_SAGE.get(), BWGBlocks.WHITE_SAGE.get());
            tag(BWGBlockTags.DAFFODILS).add(BWGBlocks.DAFFODIL.get(), BWGBlocks.PINK_DAFFODIL.get(), BWGBlocks.YELLOW_DAFFODIL.get());
            tag(BlockTags.SMALL_FLOWERS).addTag(BWGBlockTags.SHORT_ALLIUMS).addTag(BWGBlockTags.ROSES).addTag(BWGBlockTags.TULIPS).addTag(BWGBlockTags.AMARANTH).addTag(BWGBlockTags.SAGES).addTag(BWGBlockTags.DAFFODILS)
                    .add(BWGBlocks.PINK_ANEMONE.get(), BWGBlocks.WHITE_ANEMONE.get(), BWGBlocks.ALPINE_BELLFLOWER.get(), BWGBlocks.LAZARUS_BELLFLOWER.get(), BWGBlocks.PEACH_LEATHER_FLOWER.get(),
                            BWGBlocks.VIOLET_LEATHER_FLOWER.get(),BWGBlocks.WHITE_ASPHODEL.get(),BWGBlocks.YELLOW_ASPHODEL.get(),BWGBlocks.PINK_ASPHODEL.get(), BWGBlocks.ANGELICA.get(), BWGBlocks.BEGONIA.get(), BWGBlocks.BISTORT.get(), BWGBlocks.CALIFORNIA_POPPY.get(), BWGBlocks.CROCUS.get(),
                            BWGBlocks.FAIRY_SLIPPER.get(), BWGBlocks.FROSTED_FAIRY_SLIPPER.get(), BWGBlocks.GUZMANIA.get(), BWGBlocks.INCAN_LILY.get(), BWGBlocks.IRIS.get(), BWGBlocks.KOVAN_FLOWER.get(), BWGBlocks.KOVAN_FLOWER.get(), BWGBlocks.LOLLIPOP_FLOWER.get(),
                            BWGBlocks.ORANGE_DAISY.get(), BWGBlocks.PROTEA_FLOWER.get(), BWGBlocks.PROTEA_FLOWER.get(), BWGBlocks.SILVER_VASE_FLOWER.get(), BWGBlocks.RICHEA.get(), BWGBlocks.SNOWDROPS.get(),
                            BWGBlocks.WINTER_CYCLAMEN.get(), BWGBlocks.WINTER_SCILLA.get());
            tag(BlockTags.FLOWERS).add(BWGBlocks.FLOWER_PATCH.get(), BWGBlocks.WHITE_SAKURA_PETALS.get(), BWGBlocks.YELLOW_SAKURA_PETALS.get(), BWGBlocks.FLOWERING_BARREL_CACTUS.get(), BWGBlocks.FLOWERING_TINY_LILY_PADS.get(),
                    BWGBlocks.FLOWERING_JACARANDA_BUSH.get(), BWGBlocks.FLOWERING_INDIGO_JACARANDA_BUSH.get(), BWGWood.FLOWERING_PALO_VERDE_LEAVES.get(), BWGWood.FLOWERING_SKYRIS_LEAVES.get(), BWGWood.FLOWERING_IRONWOOD_LEAVES.get(),
                    BWGWood.FLOWERING_INDIGO_JACARANDA_LEAVES.get(), BWGWood.FLOWERING_JACARANDA_LEAVES.get(), BWGWood.FLOWERING_YUCCA_LEAVES.get(), BWGWood.FLOWERING_ORCHARD_LEAVES.get(), BWGWood.FLOWERING_PALISADE_LEAVES.get(), BWGWood.FLOWERING_BAOBAB_LEAVES.get());

            tag(BWGBlockTags.RED_ROCK_BRICKS).add(BWGBlocks.RED_ROCK_BRICKS_SET.getBase(), BWGBlocks.MOSSY_RED_ROCK_BRICKS_SET.getBase(), BWGBlocks.CRACKED_RED_ROCK_BRICKS_SET.getBase(), BWGBlocks.CHISELED_RED_ROCK_BRICKS_SET.getBase());
            tag(BWGBlockTags.DACITE_BRICKS).add(BWGBlocks.DACITE_BRICKS_SET.getBase(), BWGBlocks.MOSSY_DACITE_BRICKS_SET.getBase(), BWGBlocks.CRACKED_DACITE_BRICKS_SET.getBase(), BWGBlocks.CHISELED_DACITE_BRICKS_SET.getBase());
            tag(BWGBlockTags.WHITE_DACITE_BRICKS).add(BWGBlocks.WHITE_DACITE_BRICKS_SET.getBase(), BWGBlocks.MOSSY_WHITE_DACITE_BRICKS_SET.getBase(), BWGBlocks.CRACKED_WHITE_DACITE_BRICKS_SET.getBase(), BWGBlocks.CHISELED_WHITE_DACITE_BRICKS_SET.getBase());
            tag(BWGBlockTags.FROSTED_AMBER_BRICKS).add(BWGBlocks.FROSTED_AMBER_BRICKS_SET.getBase(), BWGBlocks.CHISELED_FROSTED_AMBER_BRICKS_SET.getBase());
            tag(BWGBlockTags.GLOW_BOTTLE).add(BWGBlocks.BLUE_GLOW_BOTTLE.get(), BWGBlocks.GREEN_GLOW_BOTTLE.get(), BWGBlocks.RED_GLOW_BOTTLE.get(), BWGBlocks.YELLOW_GLOW_BOTTLE.get());

            tag(BWGBlockTags.DACITE_REPLACEABLE).add(BWGBlocks.DACITE_SET.getBase());
            tag(BWGBlockTags.WHITE_DACITE_REPLACEABLE).add(BWGBlocks.WHITE_DACITE_SET.getBase());
            tag(BWGBlockTags.BOG_PODZOL_REPLACEABLE).add(Blocks.DIRT);

            tag(BWGBlockTags.BLACK_ICE).add(BWGBlocks.BLACK_ICE.get(), BWGBlocks.PACKED_BLACK_ICE.get());
            tag(BWGBlockTags.BOREALIS_ICE).add(BWGBlocks.BOREALIS_ICE.get(), BWGBlocks.PACKED_BOREALIS_ICE.get());
            tag(BlockTags.SNOW_LAYER_CANNOT_SURVIVE_ON).addTag(BWGBlockTags.BLACK_ICE).addTag(BWGBlockTags.BOREALIS_ICE);
            tag(BlockTags.ICE).addTag(BWGBlockTags.BLACK_ICE).addTag(BWGBlockTags.BOREALIS_ICE);
            tag(BlockTags.WOOL_CARPETS).add(BWGBlocks.CATTAIL_THATCH_CARPET.get());
            tag(BlockTags.MUSHROOM_GROW_BLOCK).add(BWGBlocks.PODZOL_DACITE.get(),BWGBlocks.BOG_PODZOL.get(), BWGBlocks.WHITE_PODZOL_DACITE.get());
            tag(BWGBlockTags.SNOWY_PLANT_PLACEABLE).add(Blocks.SNOW_BLOCK, Blocks.POWDER_SNOW).addTag(BlockTags.DIRT);
            tag(BWGBlockTags.BWG_MUSHROOM_PLACEABLE).addTag(BlockTags.MUSHROOM_GROW_BLOCK).addTag(BlockTags.BASE_STONE_OVERWORLD).addTag(BlockTags.DIRT);
            tag(BWGBlockTags.HYDRANGEA_BUSH_PLACEABLE).addTag(BlockTags.DIRT);
            tag(BlockTags.DIRT).add(BWGBlocks.LUSH_GRASS_BLOCK.get(),BWGBlocks.PALISADE_GRASS_BLOCK.get(), BWGBlocks.OLIVE_MOSS_BLOCK.get(), BWGBlocks.SANDY_DIRT.get(), BWGBlocks.PALE_MUD.get(), BWGBlocks.LUSH_DIRT.get(),BWGBlocks.PALISADE_DIRT.get(),BWGBlocks.BOG_PODZOL.get(), BWGBlocks.PEAT.get(), BWGBlocks.OVERGROWN_DACITE.get(), BWGBlocks.WHITE_OVERGROWN_DACITE.get(), BWGBlocks.OVERGROWN_STONE.get(), BWGBlocks.PODZOL_DACITE.get(), BWGBlocks.WHITE_PODZOL_DACITE.get());
            tag(BlockTags.CLIMBABLE).add(BWGBlocks.SKYRIS_VINE.get()).add(BWGBlocks.POISON_IVY.get()).add(BWGBlocks.OLIVE_MOSS_SPROUTS.get());
            tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                    .add(BWGBlocks.OVERGROWN_DACITE.get(), BWGBlocks.WHITE_OVERGROWN_DACITE.get(), BWGBlocks.OVERGROWN_STONE.get(), BWGBlocks.PODZOL_DACITE.get(), BWGBlocks.WHITE_PODZOL_DACITE.get(), BWGBlocks.MOSSY_STONE_SET.getBase(), BWGBlocks.LUSH_DIRT.get(),BWGBlocks.BOG_PODZOL.get(), BWGBlocks.SANDY_DIRT.get(), BWGBlocks.PEAT.get(),
                            BWGBlocks.RED_ROCK_SET.getBase(), BWGBlocks.DACITE_SET.getBase(), BWGBlocks.WHITE_DACITE_SET.getBase(), BWGBlocks.ROCKY_STONE_SET.getBase(), BWGBlocks.PACKED_BLACK_ICE.get(), BWGBlocks.PACKED_BOREALIS_ICE.get(),
                            BWGBlocks.WINDSWEPT_SAND_SET.getSandstone(), BWGBlocks.BLACK_SAND_SET.getSandstone(), BWGBlocks.WHITE_SAND_SET.getSandstone(), BWGBlocks.BLUE_SAND_SET.getSandstone(), BWGBlocks.PURPLE_SAND_SET.getSandstone(), BWGBlocks.PINK_SAND_SET.getSandstone());
            tag(BlockTags.CROPS).add(BWGBlocks.ODDION_CROP.get(), BWGBlocks.PALE_PUMPKIN_STEM.get());
            tag(BlockTags.LOGS).add(BWGWood.SPIRIT_ROOTS.get());
            tag(BlockTags.LOGS_THAT_BURN).add(BWGWood.SPIRIT_ROOTS.get());
            tag(BlockTags.BEE_GROWABLES).add(BWGBlocks.BLUEBERRY_BUSH.get());
            tag(BlockTags.SNIFFER_DIGGABLE_BLOCK).add(BWGBlocks.LUSH_DIRT_PATH.get(), BWGBlocks.SANDY_DIRT.get(), BWGBlocks.SANDY_DIRT_PATH.get(), BWGBlocks.LUSH_DIRT.get(), BWGBlocks.LUSH_GRASS_BLOCK.get(), BWGBlocks.PALISADE_DIRT.get(), BWGBlocks.PALISADE_GRASS_BLOCK.get(), BWGBlocks.PEAT.get(), BWGBlocks.BOG_PODZOL.get());
            tag(BlockTags.SNIFFER_EGG_HATCH_BOOST).add(BWGBlocks.LUSH_GRASS_BLOCK.get());
            tag(BlockTags.MAINTAINS_FARMLAND).add(BWGBlocks.ODDION_CROP.get(), BWGBlocks.ATTACHED_PALE_PUMPKIN_STEM.get(), BWGBlocks.PALE_PUMPKIN_STEM.get());
            tag(BlockTags.MINEABLE_WITH_HOE).add(BWGBlocks.ALLIUM_PETAL_BLOCK.get(), BWGBlocks.PINK_ALLIUM_PETAL_BLOCK.get(), BWGBlocks.WHITE_ALLIUM_PETAL_BLOCK.get(), BWGBlocks.ROSE_PETAL_BLOCK.get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).addTag(BWGBlockTags.BLACK_ICE).addTag(BWGBlockTags.BOREALIS_ICE).addTag(BWGBlockTags.GLOW_BOTTLE);
            tag(BlockTags.SAND).add(BWGBlocks.SANDY_DIRT.get(), BWGBlocks.CRACKED_SAND.get());
            tag(Tags.Blocks.BUDDING_BLOCKS).add(BWGWood.IMBUED_BLUE_ENCHANTED_WOOD.get(), BWGWood.IMBUED_GREEN_ENCHANTED_WOOD.get());
            tag(Tags.Blocks.VILLAGER_JOB_SITES).add(BWGBlocks.FORAGERS_TABLE.get());
            tag(Tags.Blocks.VILLAGER_FARMLANDS).add(BWGBlocks.LUSH_FARMLAND.get(), BWGBlocks.PALISADE_FARMLAND.get(),BWGBlocks.SANDY_FARMLAND.get());
            tag(BlockTags.ENDERMAN_HOLDABLE).add(BWGBlocks.PALE_PUMPKIN.get(), BWGBlocks.CARVED_PALE_PUMPKIN.get(),
                    BWGBlocks.WINDSWEPT_SAND_SET.getSand(), BWGBlocks.BLACK_SAND_SET.getSand(), BWGBlocks.WHITE_SAND_SET.getSand(), BWGBlocks.BLUE_SAND_SET.getSand(), BWGBlocks.PURPLE_SAND_SET.getSand(), BWGBlocks.PINK_SAND_SET.getSand(),
                    BWGBlocks.GREEN_MUSHROOM.get(), BWGBlocks.WEEPING_MILKCAP.get(), BWGBlocks.WOOD_BLEWIT.get());
            tag(BlockTags.SWORD_EFFICIENT).add(BWGBlocks.PALE_PUMPKIN.get(), BWGBlocks.CARVED_PALE_PUMPKIN.get(), BWGBlocks.ATTACHED_PALE_PUMPKIN_STEM.get(), BWGBlocks.PALE_JACK_O_LANTERN.get());
            tag(BlockTags.FALL_DAMAGE_RESETTING).add(BWGBlocks.BLUEBERRY_BUSH.get());
            tag(BlockTags.INSIDE_STEP_SOUND_BLOCKS).add(BWGBlocks.FLOWERING_TINY_LILY_PADS.get(), BWGBlocks.TINY_LILY_PADS.get(), BWGBlocks.WHITE_SAKURA_PETALS.get(), BWGBlocks.YELLOW_SAKURA_PETALS.get());
            tag(BlockTags.GEODE_INVALID_BLOCKS).add(BWGBlocks.BLACK_ICE.get(), BWGBlocks.PACKED_BLACK_ICE.get(), BWGBlocks.BOREALIS_ICE.get(), BWGBlocks.PACKED_BOREALIS_ICE.get());
            tag(Tags.Blocks.PUMPKINS_NORMAL).add(BWGBlocks.PALE_PUMPKIN.get());
            tag(Tags.Blocks.PUMPKINS_CARVED).add(BWGBlocks.CARVED_PALE_PUMPKIN.get());
            tag(Tags.Blocks.PUMPKINS_JACK_O_LANTERNS).add(BWGBlocks.PALE_JACK_O_LANTERN.get());
            tag(BlockTags.REPLACEABLE_BY_TREES).add(BWGBlocks.BLUE_ROSE_BUSH.get(), BWGBlocks.MAGENTA_PITCHER_PLANT.get(), BWGBlocks.CYAN_PITCHER_PLANT.get(), BWGBlocks.SHRUB.get(), BWGBlocks.SKYRIS_VINE.get());

            tag(BWGBlockTags.STORAGE_BLOCKS_ALLIUM).add(BWGBlocks.ALLIUM_PETAL_BLOCK.get());
            tag(BWGBlockTags.STORAGE_BLOCKS_PINK_ALLIUM).add(BWGBlocks.PINK_ALLIUM_PETAL_BLOCK.get());
            tag(BWGBlockTags.STORAGE_BLOCKS_WHITE_ALLIUM).add(BWGBlocks.WHITE_ALLIUM_PETAL_BLOCK.get());
            tag(BWGBlockTags.STORAGE_BLOCKS_ROSE).add(BWGBlocks.ROSE_PETAL_BLOCK.get());
            tag(Tags.Blocks.STORAGE_BLOCKS).addTag(BWGBlockTags.STORAGE_BLOCKS_ALLIUM).addTag(BWGBlockTags.STORAGE_BLOCKS_PINK_ALLIUM).addTag(BWGBlockTags.STORAGE_BLOCKS_WHITE_ALLIUM).addTag(BWGBlockTags.STORAGE_BLOCKS_ROSE);
            // Entity Integration Tags
            tag(BlockTags.ANIMALS_SPAWNABLE_ON).add(BWGBlocks.PALISADE_DIRT.get(),BWGBlocks.PALISADE_GRASS_BLOCK.get(),BWGBlocks.LUSH_GRASS_BLOCK.get(), BWGBlocks.LUSH_DIRT.get(), BWGBlocks.PODZOL_DACITE.get(), BWGBlocks.WHITE_PODZOL_DACITE.get(), BWGBlocks.OVERGROWN_STONE.get(), BWGBlocks.OVERGROWN_DACITE.get(), BWGBlocks.WHITE_OVERGROWN_DACITE.get(), BWGBlocks.BOG_PODZOL.get(), BWGBlocks.PEAT.get());
            tag(BlockTags.FROGS_SPAWNABLE_ON).add(BWGBlocks.PALISADE_GRASS_BLOCK.get(),BWGBlocks.LUSH_GRASS_BLOCK.get(), BWGBlocks.PALE_MUD.get(), BWGWood.SPIRIT_ROOTS.get());
            tag(BlockTags.PARROTS_SPAWNABLE_ON).add(BWGBlocks.PALISADE_GRASS_BLOCK.get(),BWGBlocks.LUSH_GRASS_BLOCK.get());
            tag(BlockTags.POLAR_BEARS_SPAWNABLE_ON_ALTERNATE).add(BWGBlocks.BLACK_ICE.get(), BWGBlocks.BOREALIS_ICE.get());
            tag(BlockTags.RABBITS_SPAWNABLE_ON).add(BWGBlocks.LUSH_GRASS_BLOCK.get(), BWGBlocks.PALISADE_GRASS_BLOCK.get(), BWGBlocks.RED_ROCK_SET.getBase());
            tag(BlockTags.FOXES_SPAWNABLE_ON).add(BWGBlocks.PALISADE_GRASS_BLOCK.get(),BWGBlocks.LUSH_GRASS_BLOCK.get(),BWGBlocks.BOG_PODZOL.get(), BWGBlocks.PODZOL_DACITE.get(), BWGBlocks.WHITE_PODZOL_DACITE.get());
            tag(BlockTags.WOLVES_SPAWNABLE_ON).add(BWGBlocks.PALISADE_GRASS_BLOCK.get(),BWGBlocks.LUSH_GRASS_BLOCK.get(),BWGBlocks.BOG_PODZOL.get(), BWGBlocks.PODZOL_DACITE.get(), BWGBlocks.WHITE_PODZOL_DACITE.get());
            tag(BWGBlockTags.BIZZAR_SPAWNABLE_ON).addTag(BWGBlockTags.BOREALIS_ICE).addTag(BlockTags.DIRT).add(Blocks.SNOW_BLOCK);

            tag(BlockTags.FROG_PREFER_JUMP_TO).add(BWGBlocks.FLOWERING_TINY_LILY_PADS.get(), BWGBlocks.TINY_LILY_PADS.get());
            tag(BlockTags.SNAPS_GOAT_HORN).add(BWGBlocks.PACKED_BLACK_ICE.get(), BWGBlocks.PACKED_BOREALIS_ICE.get());

            tag(BWGBlockTags.OAK_SAPLINGS).add(BWGWood.BROWN_OAK_SAPLING.get(), BWGWood.ORANGE_OAK_SAPLING.get(), BWGWood.RED_OAK_SAPLING.get());
            tag(BWGBlockTags.SPRUCE_SAPLINGS).add(BWGWood.BLUE_SPRUCE_SAPLING.get(), BWGWood.RED_SPRUCE_SAPLING.get(), BWGWood.YELLOW_SPRUCE_SAPLING.get(), BWGWood.ORANGE_SPRUCE_SAPLING.get());
            tag(BWGBlockTags.BIRCH_SAPLINGS).add(BWGWood.YELLOW_BIRCH_SAPLING.get(), BWGWood.ORANGE_BIRCH_SAPLING.get(), BWGWood.RED_BIRCH_SAPLING.get(), BWGWood.BROWN_BIRCH_SAPLING.get());

            IntrinsicHolderTagsProvider.IntrinsicTagAppender<Block> intrinsicTagAppender = this.tag(BlockTags.REPLACEABLE);
            provider.lookupOrThrow(Registries.BLOCK)
                    .filterElements(block -> block.defaultBlockState().canBeReplaced())
                    .filterElements(block -> block.getDescriptionId().contains(BiomesWeveGone.MOD_ID))
                    .listElementIds()
                    .forEach(intrinsicTagAppender::add);

            tag(BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH).add(BWGBlocks.PALE_MUD.get());
            tag(BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH).add(BWGBlocks.PALE_MUD.get());
            //Serene Seasons
            tag(ModTags.Blocks.YEAR_ROUND_CROPS).add(BWGBlocks.GREEN_MUSHROOM.get(), BWGBlocks.WEEPING_MILKCAP.get(), BWGBlocks.WOOD_BLEWIT.get(), BWGWood.ASPEN.sapling().get(), BWGWood.TUSCANY_CYPRESS_SAPLING.get(), BWGWood.RED_MAPLE_SAPLING.get())
                    .addTag(BWGBlockTags.OAK_SAPLINGS);
            tag(ModTags.Blocks.AUTUMN_CROPS).add(BWGBlocks.PALE_PUMPKIN_STEM.get(), BWGWood.CYPRESS.sapling().get(), BWGWood.EBONY.sapling().get(), BWGWood.FIR.sapling().get(), BWGWood.HOLLY.sapling().get(), BWGWood.JACARANDA.sapling().get(), BWGWood.INDIGO_JACARANDA_SAPLING.get(), BWGWood.MAPLE.sapling().get(), BWGWood.SILVER_MAPLE_SAPLING.get(), BWGWood.PINE.sapling().get(),
                            BWGWood.WILLOW.sapling().get(), BWGWood.WITCH_HAZEL.sapling().get(), BWGWood.ZELKOVA.sapling().get(), BWGWood.BROWN_ZELKOVA_SAPLING.get(), BWGWood.IRONWOOD.sapling().get(), BWGWood.SKYRIS.sapling().get(), BWGWood.CIKA.sapling().get(), BWGWood.ORCHARD_SAPLING.get(), BWGWood.YUCCA_SAPLING.get())
                    .addTag(BWGBlockTags.SPRUCE_SAPLINGS).addTag(BWGBlockTags.BIRCH_SAPLINGS);
            tag(ModTags.Blocks.SPRING_CROPS).add(BWGBlocks.ODDION_CROP.get(), BWGBlocks.BLUEBERRY_BUSH.get(), BWGWood.YELLOW_SAKURA_SAPLING.get(), BWGWood.WHITE_SAKURA_SAPLING.get(), BWGWood.CYPRESS.sapling().get(), BWGWood.FIR.sapling().get(), BWGWood.EBONY.sapling().get(), BWGWood.HOLLY.sapling().get(),
                            BWGWood.JACARANDA.sapling().get(), BWGWood.INDIGO_JACARANDA_SAPLING.get(), BWGWood.PALISADE.sapling().get(), BWGWood.MAHOGANY.sapling().get(), BWGWood.MAPLE.sapling().get(), BWGWood.SILVER_MAPLE_SAPLING.get(), BWGWood.PALM.sapling().get(), BWGWood.PINE.sapling().get(), BWGWood.REDWOOD.sapling().get(), BWGWood.WHITE_MANGROVE.sapling().get(), BWGWood.WILLOW.sapling().get(),
                            BWGWood.WITCH_HAZEL.sapling().get(), BWGWood.ZELKOVA.sapling().get(), BWGWood.BROWN_ZELKOVA_SAPLING.get(), BWGWood.IRONWOOD.sapling().get(), BWGWood.RAINBOW_EUCALYPTUS.sapling().get(), BWGWood.ARAUCARIA_SAPLING.get(), BWGWood.ORCHARD_SAPLING.get(), BWGWood.YUCCA_SAPLING.get(), BWGWood.SPIRIT.sapling().get())
                    .addTag(BWGBlockTags.GLOWCANE).addTag(BWGBlockTags.SPRUCE_SAPLINGS).addTag(BWGBlockTags.BIRCH_SAPLINGS);
            tag(ModTags.Blocks.SUMMER_CROPS).add(BWGBlocks.ODDION_CROP.get(), BWGBlocks.BLUEBERRY_BUSH.get(), BWGWood.BAOBAB.sapling().get(), BWGWood.JACARANDA.sapling().get(), BWGWood.INDIGO_JACARANDA_SAPLING.get(), BWGWood.MAHOGANY.sapling().get(), BWGWood.PALM.sapling().get(), BWGWood.REDWOOD.sapling().get(), BWGWood.WHITE_MANGROVE.sapling().get(),
                            BWGWood.PALO_VERDE_SAPLING.get(), BWGWood.RAINBOW_EUCALYPTUS.sapling().get(), BWGWood.PALISADE.sapling().get(), BWGWood.GREEN_ENCHANTED.sapling().get(), BWGWood.BLUE_ENCHANTED.sapling().get(), BWGWood.ARAUCARIA_SAPLING.get(), BWGWood.ORCHARD_SAPLING.get(), BWGWood.YUCCA_SAPLING.get(), BWGWood.SPIRIT.sapling().get())
                    .addTag(BWGBlockTags.GLOWCANE);
            tag(ModTags.Blocks.WINTER_CROPS).add(BWGWood.SKYRIS.sapling().get()).addTag(BWGBlockTags.SPRUCE_SAPLINGS);

            sortTagsAlphabeticallyAndRemoveDuplicateTagEntries(this.builders);
        }

        private void easyBlockTags(Block object) {
            if (object instanceof SlabBlock) tag(BlockTags.SLABS).add(object);
            else if (object instanceof StairBlock) tag(BlockTags.STAIRS).add(object);
            else if (object instanceof WallBlock) tag(BlockTags.WALLS).add(object);
            else if (object instanceof ColoredFallingBlock) tag(BlockTags.SAND).add(object);
            //else if (object instanceof FlowerBlock) tag(BlockTags.SMALL_FLOWERS).add(object);
            else if (object instanceof TallFlowerBlock) tag(BlockTags.TALL_FLOWERS).add(object);
            else if (object instanceof LeavesBlock) tag(BlockTags.LEAVES).add(object);
            else if (object instanceof CampfireBlock) tag(BlockTags.CAMPFIRES).add(object);
            else if (object instanceof FlowerPotBlock) tag(BlockTags.FLOWER_POTS).add(object);
            else if (object instanceof GlowCaneBlock) tag(BWGBlockTags.GLOWCANE).add(object);
            SoundType type = object.defaultBlockState().getSoundType();
            if (type == SoundType.STONE || type == SoundType.DEEPSLATE || type == SoundType.MUD_BRICKS || type == SoundType.PACKED_MUD)
                tag(BlockTags.MINEABLE_WITH_PICKAXE).add(object);
            else if (type == SoundType.WOOD || type == SoundType.SWEET_BERRY_BUSH || type == SoundType.STEM)
                tag(BlockTags.MINEABLE_WITH_AXE).add(object);
            else if (type == SoundType.GRAVEL || type == SoundType.SAND || type == SoundType.SNOW || type == SoundType.GRASS || type == SoundType.MUD)
                if (object instanceof LeavesBlock) tag(BlockTags.MINEABLE_WITH_HOE).add(object);
                else tag(BlockTags.MINEABLE_WITH_SHOVEL).add(object);
        }
    }

    /**
     * Used to generate tags for items.
     * @see ItemTagsProvider
     */
    private static class ItemTagGenerator extends ItemTagsProvider {

        private ItemTagGenerator(PackOutput arg, CompletableFuture<HolderLookup.Provider> completableFuture, BlockTagGenerator blockTagGenerator, @Nullable ExistingFileHelper existingFileHelper) {
            super(arg, completableFuture, blockTagGenerator.contentsGetter(), BiomesWeveGone.MOD_ID, existingFileHelper);
        }

        @SuppressWarnings("DataFlowIssue")
        @Override
        protected void addTags(HolderLookup.@NotNull Provider provider) {
            BWGWoodSet.woodsets().forEach(set -> {
                copy(set.logBlockTag(), set.logItemTag());
                tag(ItemTags.BOATS).add(set.boatItem().get());
                tag(ItemTags.CHEST_BOATS).add(set.chestBoatItem().get());
            });
            copy(BlockTags.SLABS, ItemTags.SLABS);
            copy(BlockTags.STAIRS, ItemTags.STAIRS);
            copy(BlockTags.WALLS, ItemTags.WALLS);
            //copy(BlockTags.BUTTONS, ItemTags.BUTTONS);
            copy(BlockTags.PLANKS, ItemTags.PLANKS);
            copy(BlockTags.WOODEN_SLABS, ItemTags.WOODEN_SLABS);
            copy(BlockTags.WOODEN_STAIRS, ItemTags.WOODEN_STAIRS);
            copy(BlockTags.WOODEN_BUTTONS, ItemTags.WOODEN_BUTTONS);
            copy(BlockTags.WOODEN_PRESSURE_PLATES, ItemTags.WOODEN_PRESSURE_PLATES);
            copy(BlockTags.WOODEN_TRAPDOORS, ItemTags.WOODEN_TRAPDOORS);
            copy(BlockTags.WOODEN_DOORS, ItemTags.WOODEN_DOORS);
            copy(BlockTags.WOODEN_FENCES, ItemTags.WOODEN_FENCES);
            copy(Tags.Blocks.FENCES_WOODEN, Tags.Items.FENCES_WOODEN);
            copy(BlockTags.FENCE_GATES, ItemTags.FENCE_GATES);
            copy(Tags.Blocks.FENCE_GATES_WOODEN, Tags.Items.FENCE_GATES_WOODEN);
            copy(BlockTags.STANDING_SIGNS, ItemTags.SIGNS);
            copy(BlockTags.CEILING_HANGING_SIGNS, ItemTags.HANGING_SIGNS);
            copy(Tags.Blocks.BOOKSHELVES, Tags.Items.BOOKSHELVES);
            copy(BlockTags.LOGS, ItemTags.LOGS);
            copy(BlockTags.LOGS_THAT_BURN, ItemTags.LOGS_THAT_BURN);
            copy(Tags.Blocks.STRIPPED_LOGS, Tags.Items.STRIPPED_LOGS);
            copy(Tags.Blocks.STRIPPED_WOODS, Tags.Items.STRIPPED_WOODS);
            copy(Tags.Blocks.PLAYER_WORKSTATIONS_CRAFTING_TABLES, Tags.Items.PLAYER_WORKSTATIONS_CRAFTING_TABLES);
            copy(BlockTags.SAND, ItemTags.SAND);
            copy(BWGBlockTags.ALLIUM_FLOWER_BUSHES, BWGItemTags.ALLIUM_FLOWER_BUSHES);
            copy(BWGBlockTags.SHORT_ALLIUMS, BWGItemTags.SHORT_ALLIUMS);
            copy(BWGBlockTags.TALL_ALLIUMS, BWGItemTags.TALL_ALLIUMS);
            copy(BWGBlockTags.ALLIUMS, BWGItemTags.ALLIUMS);
            copy(BWGBlockTags.ROSES, BWGItemTags.ROSES);
            copy(BWGBlockTags.TULIPS, BWGItemTags.TULIPS);
            copy(BWGBlockTags.AMARANTH, BWGItemTags.AMARANTH);
            copy(BWGBlockTags.SAGES, BWGItemTags.SAGES);
            copy(BWGBlockTags.DAFFODILS, BWGItemTags.DAFFODILS);
            copy(BWGBlockTags.STORAGE_BLOCKS_ALLIUM, BWGItemTags.STORAGE_BLOCKS_ALLIUM);
            copy(BWGBlockTags.STORAGE_BLOCKS_PINK_ALLIUM, BWGItemTags.STORAGE_BLOCKS_PINK_ALLIUM);
            copy(BWGBlockTags.STORAGE_BLOCKS_WHITE_ALLIUM, BWGItemTags.STORAGE_BLOCKS_WHITE_ALLIUM);
            copy(BWGBlockTags.STORAGE_BLOCKS_ROSE, BWGItemTags.STORAGE_BLOCKS_ROSE);
            copy(Tags.Blocks.STORAGE_BLOCKS, Tags.Items.STORAGE_BLOCKS);
            copy(BlockTags.FLOWERS, ItemTags.FLOWERS);
            copy(BlockTags.SMALL_FLOWERS, ItemTags.SMALL_FLOWERS);
            copy(BlockTags.TALL_FLOWERS, ItemTags.TALL_FLOWERS);
            copy(BlockTags.SAPLINGS, ItemTags.SAPLINGS);
            copy(BlockTags.LEAVES, ItemTags.LEAVES);
            copy(BlockTags.WOOL_CARPETS, ItemTags.WOOL_CARPETS);
            copy(BWGBlockTags.RED_ROCK_BRICKS, BWGItemTags.RED_ROCK_BRICKS);
            copy(BWGBlockTags.DACITE_BRICKS, BWGItemTags.DACITE_BRICKS);

            copy(BWGBlockTags.DACITE_REPLACEABLE, BWGItemTags.DACITE_REPLACEABLE);
            copy(BWGBlockTags.WHITE_DACITE_REPLACEABLE, BWGItemTags.WHITE_DACITE_REPLACEABLE);
            copy(BWGBlockTags.BOG_PODZOL_REPLACEABLE, BWGItemTags.BOG_PODZOL_REPLACEABLE);

            copy(BWGBlockTags.WHITE_DACITE_BRICKS, BWGItemTags.WHITE_DACITE_BRICKS);
            copy(BWGBlockTags.FROSTED_AMBER_BRICKS, BWGItemTags.FROSTED_AMBER_BRICKS);
            copy(BWGBlockTags.GLOW_BOTTLE, BWGItemTags.GLOW_BOTTLE);

            BWGSandSet.getSandSets().forEach(set -> {
                copy(set.getSandstoneBlocksTag(), set.getSandstoneBlocksItemTag());
                copy(set.getSandBlockTag(), set.getSandItemTag());
                copy(set.getSandstoneSlabsTag(), set.getSandstoneSlabsItemTag());
                copy(set.getSandstoneStairsTag(), set.getSandstoneStairsItemTag());
            });
            copy(Tags.Blocks.SANDSTONE_BLOCKS, Tags.Items.SANDSTONE_BLOCKS);
            copy(Tags.Blocks.SANDS, Tags.Items.SANDS);
            copy(BWGBlockTags.BLACK_ICE, BWGItemTags.BLACK_ICE);
            copy(BWGBlockTags.BOREALIS_ICE, BWGItemTags.BOREALIS_ICE);
            copy(Tags.Blocks.BUDDING_BLOCKS, Tags.Items.BUDDING_BLOCKS);
            copy(Tags.Blocks.VILLAGER_JOB_SITES, Tags.Items.VILLAGER_JOB_SITES);
            copy(Tags.Blocks.PUMPKINS_NORMAL, Tags.Items.PUMPKINS_NORMAL);
            copy(Tags.Blocks.PUMPKINS_CARVED, Tags.Items.PUMPKINS_CARVED);
            copy(Tags.Blocks.PUMPKINS_JACK_O_LANTERNS, Tags.Items.PUMPKINS_JACK_O_LANTERNS);

            copy(BWGBlockTags.OAK_SAPLINGS, BWGItemTags.OAK_SAPLINGS);
            copy(BWGBlockTags.SPRUCE_SAPLINGS, BWGItemTags.SPRUCE_SAPLINGS);
            copy(BWGBlockTags.BIRCH_SAPLINGS, BWGItemTags.BIRCH_SAPLINGS);
            copy(BWGBlockTags.CONES, BWGItemTags.CONES);

            tag(BWGItemTags.GLOWCANE_POWDER).add(BWGItems.BLUE_GLOWCANE_POWDER.get(), BWGItems.GREEN_GLOWCANE_POWDER.get(), BWGItems.RED_GLOWCANE_POWDER.get(), BWGItems.YELLOW_GLOWCANE_POWDER.get());
            tag(BWGItemTags.GLOWCANE_SHOOT).add(BWGItems.BLUE_GLOWCANE_SHOOT.get(), BWGItems.GREEN_GLOWCANE_SHOOT.get(), BWGItems.RED_GLOWCANE_SHOOT.get(), BWGItems.YELLOW_GLOWCANE_SHOOT.get());
            copy(BWGBlockTags.PALO_VERDE_LOGS, BWGItemTags.PALO_VERDE_LOGS);
            tag(BWGItemTags.SHEARS).addOptionalTag(Tags.Items.TOOLS_SHEAR);
            tag(Tags.Items.MUSIC_DISCS).add(BWGItems.MUSIC_DISC_PIXIE_CLUB.get()).add(BWGItems.MUSIC_DISC_BETTER_DAYS.get());
            tag(ItemTags.STONE_CRAFTING_MATERIALS).add(BWGBlocks.ROCKY_STONE_SET.getBase().asItem());
            tag(ItemTags.VILLAGER_PLANTABLE_SEEDS).add(BWGItems.ODDION_BULB.get());
            tag(Tags.Items.MUSHROOMS).add(BWGBlocks.GREEN_MUSHROOM.get().asItem(), BWGBlocks.WEEPING_MILKCAP.get().asItem(), BWGBlocks.WOOD_BLEWIT.get().asItem(), BWGBlocks.SHELF_FUNGI.get().asItem());
            tag(Tags.Items.BUCKETS_ENTITY_WATER).add(BWGItems.MAN_O_WAR_BUCKET.get());
            tag(Tags.Items.CROPS).add(BWGItems.ODDION_BULB.get());
            tag(Tags.Items.FOODS_FRUIT).add(BWGItems.GREEN_APPLE.get(), BWGItems.BAOBAB_FRUIT.get(), BWGItems.YUCCA_FRUIT.get(), BWGItems.SOUL_FRUIT.get(), BWGItems.IRONWOOD_GLOW_CHERRIES.get());
            tag(Tags.Items.FOODS_BERRY).add(BWGItems.BLUEBERRIES.get());
            tag(Tags.Items.FOODS_SOUP).add(BWGItems.ALLIUM_ODDION_SOUP.get(), BWGItems.WHITE_PUFFBALL_STEW.get());
            tag(Tags.Items.FOODS_PIE).add(BWGItems.GREEN_APPLE_PIE.get(), BWGItems.BLUEBERRY_PIE.get());
            tag(Tags.Items.FOODS).add(BWGItems.COOKED_ODDION_BULB.get(), BWGItems.COOKED_WHITE_PUFFBALL_CAP.get(), BWGItems.COOKED_YUCCA_FRUIT.get(), BWGItems.ALOE_VERA_JUICE.get());
            tag(Tags.Items.SEEDS_PUMPKIN).add(BWGItems.PALE_PUMPKIN_SEEDS.get());
            tag(ItemTags.CHICKEN_FOOD).add(BWGItems.PALE_PUMPKIN_SEEDS.get());
            tag(ItemTags.PARROT_FOOD).add(BWGItems.PALE_PUMPKIN_SEEDS.get());
            tag(ItemTags.FOX_FOOD).add(BWGItems.BLUEBERRIES.get());
            tag(ItemTags.CAMEL_FOOD).add(BWGBlocks.MINI_CACTUS.getItem(), BWGBlocks.BARREL_CACTUS.get().asItem(), BWGBlocks.CARVED_BARREL_CACTUS.get().asItem(),
                    BWGBlocks.FLOWERING_BARREL_CACTUS.get().asItem(), BWGBlocks.PRICKLY_PEAR_CACTUS.getItem(), BWGBlocks.GOLDEN_SPINED_CACTUS.getItem());
            tag(ItemTags.HORSE_FOOD).add(BWGItems.GREEN_APPLE.get());
            tag(BWGItemTags.BIZZAR_FOOD).addTag(Tags.Items.FOODS_BERRY);
            tag(Tags.Items.CROPS_PUMPKIN).add(BWGBlocks.PALE_PUMPKIN.get().asItem());
            tag(ItemTags.EQUIPPABLE_ENCHANTABLE).add(BWGBlocks.CARVED_PALE_PUMPKIN.get().asItem());
            tag(ItemTags.VANISHING_ENCHANTABLE).add(BWGBlocks.CARVED_PALE_PUMPKIN.get().asItem());
            tag(ItemTags.PIGLIN_REPELLENTS).add(BWGItems.SOUL_FRUIT.get());
            tag(ItemTags.SMELTS_TO_GLASS).add(BWGBlocks.WINDSWEPT_SAND_SET.getSand().asItem(), BWGBlocks.CRACKED_SAND.get().asItem(), BWGBlocks.CRACKED_RED_SAND.get().asItem(), BWGBlocks.QUICKSAND.get().asItem(), BWGBlocks.RED_QUICKSAND.get().asItem());
            tag(BWGItemTags.WREATHS).add(BWGItems.WREATH.get(), BWGItems.HOLLY_WREATH.get(), BWGItems.MUSHROOM_WREATH.get(), BWGItems.ODDION_WREATH.get(), BWGItems.PETAL_WREATH.get(), BWGItems.ROSY_WREATH.get(), BWGItems.WINTER_ROSY_WREATH.get());

            // Dye Recipes
            tag(BWGItemTags.MAKES_BLACK_DYE).add(BWGBlocks.BLACK_ROSE.getItem());
            tag(BWGItemTags.MAKES_BLUE_DYE).add(BWGBlocks.BLUE_ROSE.getItem(), BWGBlocks.BLUE_SAGE.getItem(), BWGBlocks.VIOLET_LEATHER_FLOWER.getItem(), BWGItems.BLUEBERRIES.get(), BWGItems.BLUE_GLOWCANE_POWDER.get());
            tag(BWGItemTags.MAKES_CYAN_DYE).add(BWGBlocks.CYAN_AMARANTH.getItem(), BWGBlocks.CYAN_ROSE.getItem(), BWGBlocks.CYAN_TULIP.getItem(), BWGBlocks.WINTER_CYCLAMEN.getItem());
            tag(BWGItemTags.MAKES_GREEN_DYE).add(BWGBlocks.GOLDEN_SPINED_CACTUS.getItem(), BWGBlocks.MINI_CACTUS.getItem(), BWGBlocks.PRICKLY_PEAR_CACTUS.getItem(), BWGBlocks.HORSEWEED.getItem(), BWGBlocks.WINTER_SUCCULENT.getItem(), BWGItems.GREEN_GLOWCANE_POWDER.get());
            tag(BWGItemTags.MAKES_LIGHT_BLUE_DYE).add(BWGBlocks.WINTER_SCILLA.getItem());
            tag(BWGItemTags.MAKES_LIME_DYE).add(BWGBlocks.GREEN_TULIP.getItem());
            tag(BWGItemTags.MAKES_MAGENTA_DYE).add(BWGBlocks.MAGENTA_AMARANTH.getItem(), BWGBlocks.MAGENTA_TULIP.getItem(), BWGBlocks.LAZARUS_BELLFLOWER.getItem(), BWGBlocks.PROTEA_FLOWER.getItem(), BWGBlocks.FAIRY_SLIPPER.getItem(), BWGBlocks.INCAN_LILY.getItem());
            tag(BWGItemTags.MAKES_ORANGE_DYE).add(BWGBlocks.ORANGE_AMARANTH.getItem(), BWGBlocks.ORANGE_DAISY.getItem(), BWGBlocks.CALIFORNIA_POPPY.getItem(), BWGBlocks.GUZMANIA.getItem());
            tag(BWGItemTags.MAKES_PINK_DYE).add(BWGBlocks.OSIRIA_ROSE.getItem(), BWGBlocks.PINK_ASPHODEL.getItem(), BWGBlocks.SILVER_VASE_FLOWER.getItem(), BWGBlocks.DAFFODIL.getItem(), BWGBlocks.PEACH_LEATHER_FLOWER.getItem(), BWGBlocks.PINK_ALLIUM.getItem(), BWGBlocks.PINK_ALLIUM_FLOWER_BUSH.getItem(), BWGBlocks.PINK_DAFFODIL.getItem(), BWGBlocks.PINK_ANEMONE.getItem(), BWGBlocks.RICHEA.getItem());
            tag(BWGItemTags.MAKES_PURPLE_DYE).add(BWGBlocks.ALLIUM_FLOWER_BUSH.getItem(), BWGBlocks.ALPINE_BELLFLOWER.getItem(), BWGBlocks.IRIS.getItem(), BWGBlocks.PURPLE_SAGE.getItem(), BWGBlocks.PURPLE_TULIP.getItem(), BWGBlocks.PURPLE_AMARANTH.getItem(), BWGBlocks.CROCUS.getItem());
            tag(BWGItemTags.MAKES_RED_DYE).add(BWGBlocks.AMARANTH.getItem(), BWGBlocks.BEGONIA.getItem(), BWGBlocks.KOVAN_FLOWER.getItem(), BWGBlocks.ROSE.getItem(), BWGItems.RED_GLOWCANE_POWDER.get());
            tag(BWGItemTags.MAKES_WHITE_DYE).add(BWGBlocks.WHITE_ALLIUM.getItem(), BWGBlocks.WHITE_ASPHODEL.getItem(),BWGBlocks.FROSTED_FAIRY_SLIPPER.getItem(), BWGBlocks.WHITE_ALLIUM_FLOWER_BUSH.getItem(), BWGBlocks.WHITE_ANEMONE.getItem(), BWGBlocks.WHITE_SAGE.getItem(), BWGBlocks.WINTER_ROSE.getItem(), BWGBlocks.SNOWDROPS.getItem(), BWGBlocks.ANGELICA.getItem(), BWGBlocks.BISTORT.getItem());
            tag(BWGItemTags.MAKES_YELLOW_DYE).add(BWGBlocks.YELLOW_DAFFODIL.getItem(), BWGBlocks.YELLOW_ASPHODEL.getItem(), BWGBlocks.YELLOW_TULIP.getItem(), BWGBlocks.LOLLIPOP_FLOWER.getItem(), BWGBlocks.FIRECRACKER_FLOWER_BUSH.getItem(), BWGItems.YELLOW_GLOWCANE_POWDER.get());

            tag(BWGItemTags.MAKES_2_BLUE_DYE).add(BWGBlocks.DELPHINIUM.get().asItem(), BWGBlocks.BLUE_ROSE_BUSH.get().asItem());
            tag(BWGItemTags.MAKES_2_CYAN_DYE).add(BWGBlocks.FOXGLOVE.get().asItem());
            tag(BWGItemTags.MAKES_2_PINK_DYE).add(BWGBlocks.TALL_PINK_ALLIUM.get().asItem(), BWGBlocks.TALL_PINK_ASPHODEL.get().asItem(),BWGBlocks.JAPANESE_ORCHID.get().asItem());
            tag(BWGItemTags.MAKES_2_PURPLE_DYE).add(BWGBlocks.TALL_ALLIUM.get().asItem());
            tag(BWGItemTags.MAKES_2_WHITE_DYE).add(BWGBlocks.TALL_WHITE_ALLIUM.get().asItem(), BWGBlocks.TALL_WHITE_ASPHODEL.get().asItem());
            tag(BWGItemTags.MAKES_2_YELLOW_DYE).add(BWGBlocks.TALL_YELLOW_ASPHODEL.get().asItem());

            //Pumpkin Warden
            tag(BWGItemTags.PUMPKIN_WARDEN_PICKS_UP).add(Items.PUMPKIN_PIE).addOptionalTag(Tags.Items.EGGS).addOptionalTag(Tags.Items.PUMPKINS).addOptionalTag(ResourceLocation.fromNamespaceAndPath("forge", "eggs"));
            tag(BWGItemTags.CARVED_PUMPKINS).addTag(Tags.Items.PUMPKINS_CARVED).add(Items.CARVED_PUMPKIN);

            //Serene Seasons
            tag(ModTags.Items.YEAR_ROUND_CROPS).add(BWGBlocks.GREEN_MUSHROOM.get().asItem(), BWGBlocks.WEEPING_MILKCAP.get().asItem(), BWGBlocks.WOOD_BLEWIT.get().asItem(), BWGWood.ASPEN.sapling().get().asItem(), BWGWood.TUSCANY_CYPRESS_SAPLING.get().asItem(), BWGWood.RED_MAPLE_SAPLING.get().asItem()).addTag(BWGItemTags.OAK_SAPLINGS);
            tag(ModTags.Items.AUTUMN_CROPS).add(BWGItems.PALE_PUMPKIN_SEEDS.get(), BWGWood.CYPRESS.sapling().get().asItem(), BWGWood.EBONY.sapling().get().asItem(), BWGWood.FIR.sapling().get().asItem(), BWGWood.HOLLY.sapling().get().asItem(), BWGWood.JACARANDA.sapling().get().asItem(), BWGWood.INDIGO_JACARANDA_SAPLING.get().asItem(), BWGWood.MAPLE.sapling().get().asItem(), BWGWood.SILVER_MAPLE_SAPLING.get().asItem(), BWGWood.PINE.sapling().get().asItem(),
                    BWGWood.WILLOW.sapling().get().asItem(), BWGWood.WITCH_HAZEL.sapling().get().asItem(), BWGWood.ZELKOVA.sapling().get().asItem(), BWGWood.BROWN_ZELKOVA_SAPLING.get().asItem(), BWGWood.IRONWOOD.sapling().get().asItem(), BWGWood.SKYRIS.sapling().get().asItem(), BWGWood.CIKA.sapling().get().asItem(), BWGWood.ORCHARD_SAPLING.get().asItem(), BWGWood.YUCCA_SAPLING.get().asItem()).addTag(BWGItemTags.BIRCH_SAPLINGS).addTag(BWGItemTags.SPRUCE_SAPLINGS);
            tag(ModTags.Items.SPRING_CROPS).add(BWGItems.ODDION_BULB.get(), BWGWood.YELLOW_SAKURA_SAPLING.get().asItem(), BWGWood.WHITE_SAKURA_SAPLING.get().asItem(), BWGWood.CYPRESS.sapling().get().asItem(), BWGWood.FIR.sapling().get().asItem(), BWGWood.EBONY.sapling().get().asItem(), BWGWood.HOLLY.sapling().get().asItem(),
                    BWGWood.JACARANDA.sapling().get().asItem(), BWGWood.INDIGO_JACARANDA_SAPLING.get().asItem(), BWGWood.MAHOGANY.sapling().get().asItem(), BWGWood.MAPLE.sapling().get().asItem(), BWGWood.SILVER_MAPLE_SAPLING.get().asItem(), BWGWood.PALM.sapling().get().asItem(), BWGWood.PINE.sapling().get().asItem(), BWGWood.REDWOOD.sapling().get().asItem(), BWGWood.WHITE_MANGROVE.sapling().get().asItem(), BWGWood.WILLOW.sapling().get().asItem(),
                    BWGWood.WITCH_HAZEL.sapling().get().asItem(), BWGWood.ZELKOVA.sapling().get().asItem(), BWGWood.BROWN_ZELKOVA_SAPLING.get().asItem(), BWGWood.IRONWOOD.sapling().get().asItem(), BWGWood.RAINBOW_EUCALYPTUS.sapling().get().asItem(), BWGWood.ARAUCARIA_SAPLING.get().asItem(), BWGWood.ORCHARD_SAPLING.get().asItem(), BWGWood.YUCCA_SAPLING.get().asItem(), BWGWood.SPIRIT.sapling().get().asItem()).addTag(BWGItemTags.GLOWCANE_SHOOT).addTag(BWGItemTags.BIRCH_SAPLINGS).addTag(BWGItemTags.SPRUCE_SAPLINGS);
            tag(ModTags.Items.SUMMER_CROPS).add(BWGItems.ODDION_BULB.get(), BWGItems.BLUEBERRIES.get(), BWGWood.BAOBAB.sapling().get().asItem(), BWGWood.JACARANDA.sapling().get().asItem(), BWGWood.INDIGO_JACARANDA_SAPLING.get().asItem(), BWGWood.MAHOGANY.sapling().get().asItem(), BWGWood.PALM.sapling().get().asItem(), BWGWood.REDWOOD.sapling().get().asItem(), BWGWood.WHITE_MANGROVE.sapling().get().asItem(),
                    BWGWood.PALO_VERDE_SAPLING.get().asItem(), BWGWood.RAINBOW_EUCALYPTUS.sapling().get().asItem(), BWGWood.GREEN_ENCHANTED.sapling().get().asItem(), BWGWood.BLUE_ENCHANTED.sapling().get().asItem(), BWGWood.ARAUCARIA_SAPLING.get().asItem(), BWGWood.ORCHARD_SAPLING.get().asItem(), BWGWood.YUCCA_SAPLING.get().asItem(), BWGWood.SPIRIT.sapling().get().asItem()).addTag(BWGItemTags.GLOWCANE_SHOOT);
            tag(ModTags.Items.WINTER_CROPS).add(BWGWood.SKYRIS.sapling().get().asItem()).addTag(BWGItemTags.SPRUCE_SAPLINGS);

            sortTagsAlphabeticallyAndRemoveDuplicateTagEntries(this.builders);
        }
    }


    private static class BiomeTagGenerator extends BiomeTagsProvider {
        private BiomeTagGenerator(PackOutput arg, CompletableFuture<HolderLookup.Provider> completableFuture, @Nullable ExistingFileHelper existingFileHelper) {
            super(arg, completableFuture, BiomesWeveGone.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider provider) {
            BWGBiomes.BIOME_FACTORIES.keySet().stream().sorted().toList().forEach(biome -> {
                tag(BWGBiomeTags.OVERWORLD).add(biome);
                float temperature = provider.asGetterLookup().lookupOrThrow(Registries.BIOME).getOrThrow(biome).value().getBaseTemperature();
                if (temperature > 0.8F) tag(BWGBiomeTags.HOT).add(biome);
                else if (temperature < 0.5F) tag(BWGBiomeTags.COLD).add(biome);
                else tag(BWGBiomeTags.TEMPERATE).add(biome);
            });
            BWGBiomes.BIOMES_BY_TAG.forEach((tag, biome) -> tag(tag).add(biome));

            tag(BiomeTags.IS_OVERWORLD).addTag(BWGBiomeTags.OVERWORLD);

            tag(Tags.Biomes.IS_HOT_OVERWORLD).addTag(BWGBiomeTags.HOT);
            tag(Tags.Biomes.IS_COLD_OVERWORLD).addTag(BWGBiomeTags.COLD);
            tag(Tags.Biomes.IS_TEMPERATE_OVERWORLD).addTag(BWGBiomeTags.TEMPERATE);
            tag(Tags.Biomes.IS_WET_OVERWORLD).addTag(BWGBiomeTags.WET);
            tag(Tags.Biomes.IS_DRY_OVERWORLD).addTag(BWGBiomeTags.DRY);
            tag(Tags.Biomes.IS_SPARSE_VEGETATION_OVERWORLD).addTag(BWGBiomeTags.SPARSE);
            tag(Tags.Biomes.IS_DENSE_VEGETATION_OVERWORLD).addTag(BWGBiomeTags.DENSE);

            tag(Tags.Biomes.IS_PLAINS).addTag(BWGBiomeTags.PLAINS);
            tag(BiomeTags.IS_FOREST).addTag(BWGBiomeTags.FOREST);
            tag(BiomeTags.IS_TAIGA).addTag(BWGBiomeTags.TAIGA);
            tag(Tags.Biomes.IS_DESERT).addTag(BWGBiomeTags.DESERT);
            tag(BiomeTags.IS_SAVANNA).addTag(BWGBiomeTags.SAVANNA);
            tag(BiomeTags.IS_JUNGLE).addTag(BWGBiomeTags.JUNGLE);
            tag(BiomeTags.IS_MOUNTAIN).addTag(BWGBiomeTags.MOUNTAIN);
            tag(Tags.Biomes.IS_MOUNTAIN).addTag(BWGBiomeTags.MOUNTAIN);
            tag(BiomeTags.IS_BEACH).addTag(BWGBiomeTags.BEACH);
            tag(BiomeTags.IS_BADLANDS).addTag(BWGBiomeTags.BADLANDS);
            tag(Tags.Biomes.IS_MOUNTAIN_SLOPE).addTag(BWGBiomeTags.SLOPE);
            tag(Tags.Biomes.IS_MOUNTAIN_PEAK).addTag(BWGBiomeTags.PEAK);
            tag(Tags.Biomes.IS_SWAMP).addTag(BWGBiomeTags.SWAMP);
            tag(Tags.Biomes.IS_SANDY).addTag(BWGBiomeTags.SANDY);
            tag(Tags.Biomes.IS_WINDSWEPT).addTag(BWGBiomeTags.WINDSWEPT);
            tag(Tags.Biomes.IS_SNOWY).addTag(BWGBiomeTags.SNOWY);
            tag(Tags.Biomes.IS_ICY).addTag(BWGBiomeTags.ICY);
            tag(Tags.Biomes.IS_FLORAL).addTag(BWGBiomeTags.FLORAL);
            tag(Tags.Biomes.IS_DEAD).addTag(BWGBiomeTags.DEAD);
            tag(BiomeTags.IS_OCEAN).addTag(BWGBiomeTags.OCEAN);
            tag(Tags.Biomes.IS_CONIFEROUS_TREE).addTag(BWGBiomeTags.CONIFEROUS);
            tag(Tags.Biomes.IS_WASTELAND).addTag(BWGBiomeTags.WASTELAND);
            tag(Tags.Biomes.IS_MAGICAL).addTag(BWGBiomeTags.MAGICAL);

            tag(BWGBiomeTags.WET).addTag(BWGBiomeTags.SWAMP).addTag(BWGBiomeTags.BEACH);
            tag(BWGBiomeTags.DENSE).addTag(BWGBiomeTags.FOREST).addTag(BWGBiomeTags.JUNGLE).addTag(BWGBiomeTags.SWAMP);
            tag(BWGBiomeTags.DRY).addTag(BWGBiomeTags.DESERT);

            /*
             * Structure Location Biome Tags
             */
            tag(BiomeTags.HAS_SWAMP_HUT).addTag(BWGBiomeTags.SWAMP);
            tag(BiomeTags.HAS_JUNGLE_TEMPLE).addTag(BWGBiomeTags.JUNGLE);
            tag(BiomeTags.HAS_RUINED_PORTAL_OCEAN).addTag(BWGBiomeTags.OCEAN);
            tag(BiomeTags.HAS_SHIPWRECK).addTag(BWGBiomeTags.OCEAN);
            tag(BiomeTags.HAS_OCEAN_RUIN_WARM).addTag(BWGBiomeTags.OCEAN);
            tag(BiomeTags.HAS_VILLAGE_SAVANNA).addTag(BWGBiomeTags.SAVANNA);
            tag(BiomeTags.HAS_PILLAGER_OUTPOST).addTag(BWGBiomeTags.SAVANNA);
            tag(BiomeTags.HAS_TRIAL_CHAMBERS).addTag(BWGBiomeTags.OVERWORLD);

            // Serene Seasons Support
            tag(ModTags.Biomes.TROPICAL_BIOMES)
                    .addTag(BWGBiomeTags.DESERT).addTag(BWGBiomeTags.JUNGLE);
            tag(ModTags.Biomes.INFERTILE_BIOMES)
                    .add(BWGBiomes.DEAD_SEA);
            tag(ModTags.Biomes.BLACKLISTED_BIOMES)
                    .addTag(BWGBiomeTags.OCEAN);
            sortTagsAlphabeticallyAndRemoveDuplicateTagEntries(this.builders);
        }
    }

    private static class StructureTagGenerator extends StructureTagsProvider {

        private StructureTagGenerator(PackOutput arg, CompletableFuture<HolderLookup.Provider> completableFuture, @Nullable ExistingFileHelper existingFileHelper) {
            super(arg, completableFuture, BiomesWeveGone.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider provider) {
            tag(BWGStructureTags.PRAIRIE_HOUSES).add(BWGStructures.PRAIRIE_HOUSE).add(BWGStructures.ABANDONED_PRAIRIE_HOUSE);
            tag(BWGStructureTags.ASPEN_MANORS).add(BWGStructures.ASPEN_MANOR_1).add(BWGStructures.ASPEN_MANOR_2);
            tag(BWGStructureTags.VILLAGE)
                    .add(BWGStructures.FORGOTTEN_VILLAGE)
                    .add(BWGStructures.SKYRIS_VILLAGE)
                    .add(BWGStructures.SALEM_VILLAGE)
                    .add(BWGStructures.RED_ROCK_VILLAGE)
                    .add(BWGStructures.PUMPKIN_PATCH_VILLAGE);
            tag(StructureTags.VILLAGE).addTag(BWGStructureTags.VILLAGE);
            tag(BWGStructureTags.BOG_TRIALS).add(BWGStructures.BOG_TRIAL);
            tag(BWGStructureTags.LONELY_CABIN).add(BWGStructures.LONELY_CABIN);
            tag(BWGStructureTags.ERODED_FORTRESS).add(BWGStructures.ERODED_FORTRESS);
        }
    }

    private static class EntityTypeTagGenerator extends EntityTypeTagsProvider {

        private EntityTypeTagGenerator(PackOutput arg, CompletableFuture<HolderLookup.Provider> completableFuture, @Nullable ExistingFileHelper existingFileHelper) {
            super(arg, completableFuture, BiomesWeveGone.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider provider) {
            tag(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES).add(BWGEntityType.BIZZAR.get());
            tag(EntityTypeTags.CAN_BREATHE_UNDER_WATER).add(BWGEntityType.MAN_O_WAR.get());
            tag(EntityTypeTags.AQUATIC).add(BWGEntityType.MAN_O_WAR.get());
            tag(Tags.EntityTypes.BOATS).add(BWGEntityType.BWG_BOAT.get(), BWGEntityType.BWG_CHEST_BOAT.get());
            tag(BWGEntityTypeTags.ATTACKS_PUMPKIN_WARDEN).add(EntityType.DROWNED, EntityType.EVOKER, EntityType.HUSK, EntityType.ILLUSIONER, EntityType.PILLAGER, EntityType.RAVAGER,
                    EntityType.VEX, EntityType.VINDICATOR, EntityType.ZOGLIN, EntityType.ZOMBIE, EntityType.ZOMBIE_VILLAGER);
        }
    }

    private static class PoiTagGenerator extends PoiTypeTagsProvider {

        private PoiTagGenerator(PackOutput arg, CompletableFuture<HolderLookup.Provider> completableFuture, @Nullable ExistingFileHelper existingFileHelper) {
            super(arg, completableFuture, BiomesWeveGone.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider provider) {
            tag(PoiTypeTags.ACQUIRABLE_JOB_SITE).add(BWGPoiTypes.FORAGER);
            tag(PoiTypeTags.VILLAGE).add(BWGPoiTypes.PUMPKIN_BURROW);
        }
    }

    private static class DamageTypeTagGenerator extends DamageTypeTagsProvider {

        private DamageTypeTagGenerator(PackOutput arg, CompletableFuture<HolderLookup.Provider> completableFuture, @Nullable ExistingFileHelper existingFileHelper) {
            super(arg, completableFuture, BiomesWeveGone.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider provider) {
            tag(DamageTypeTags.BYPASSES_ARMOR).add(BWGDamageTypes.IN_QUICKSAND);
            tag(Tags.DamageTypes.IS_ENVIRONMENT).add(BWGDamageTypes.IN_QUICKSAND);
            tag(DamageTypeTags.IS_EXPLOSION).add(BWGDamageTypes.CATTAIL_EXPLOSION);
        }
    }

    private static class EnchantmentTagGenerator extends EnchantmentTagsProvider {

        private EnchantmentTagGenerator(PackOutput arg, CompletableFuture<HolderLookup.Provider> completableFuture, @Nullable ExistingFileHelper existingFileHelper) {
            super(arg, completableFuture, BiomesWeveGone.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider provider) {
            tag(BWGEnchantmentTags.PREVENTS_PUMPKIN_WARDENS_SPAWNS_WHEN_MINING).add(Enchantments.SILK_TOUCH);
        }
    }
}
