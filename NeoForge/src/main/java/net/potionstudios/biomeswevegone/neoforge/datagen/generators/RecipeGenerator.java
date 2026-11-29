package net.potionstudios.biomeswevegone.neoforge.datagen.generators;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.Tags;
import net.potionstudios.biomeswevegone.BiomesWeveGone;
import net.potionstudios.biomeswevegone.tags.BWGItemTags;
import net.potionstudios.biomeswevegone.world.item.BWGItems;
import net.potionstudios.biomeswevegone.world.level.block.BWGBlocks;
import net.potionstudios.biomeswevegone.world.level.block.sand.BWGSandSet;
import net.potionstudios.biomeswevegone.world.level.block.set.BWGBlockSet;
import net.potionstudios.biomeswevegone.world.level.block.wood.BWGWood;
import net.potionstudios.biomeswevegone.world.level.block.wood.BWGWoodSet;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Generates recipes for the mod.
 * @see RecipeProvider
 * @author Joseph T. McQuigg
 */
public class RecipeGenerator extends RecipeProvider {

    private RecipeGenerator(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        HolderLookup.RegistryLookup<Item> itemRegistry = registries.lookupOrThrow(Registries.ITEM);
        BWGWoodSet.woodsets().forEach(set -> {
            planksFromLog(set.planks(), set.logItemTag(), 4);
            woodFromLogs(set.wood(), set.logstem());
            woodFromLogs(set.strippedWood(), set.strippedLogStem());
            set.makeFamily();

            generateRecipes(set.family(), FeatureFlags.REGISTRY.allFlags());
            ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, set.bookshelf())
                    .define('#', set.planks())
                    .define('X', Items.BOOK)
                    .pattern("###")
                    .pattern("XXX")
                    .pattern("###")
                    .group("planks")
                    .unlockedBy(getHasName(set.planks()), has(set.planks()))
                    .save(output);
            ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, set.craftingTable())
                    .define('#', set.planks())
                    .pattern("##")
                    .pattern("##")
                    .group("planks")
                    .unlockedBy(getHasName(set.planks()), has(set.planks()))
                    .save(output);
            hangingSign(set.hangingSignItem(), set.strippedLogStem());
            woodenBoat(set.boatItem().get(), set.planks());
            ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.TRANSPORTATION, set.chestBoatItem().get()).requires(Tags.Items.CHESTS_WOODEN).requires(set.boatItem().get()).group("chest_boat").unlockedBy("has_boat", has(ItemTags.BOATS)).save(output);
        });

        woodFromLogs(BWGWood.PALO_VERDE_WOOD.get(), BWGWood.PALO_VERDE_LOG.get());
        woodFromLogs(BWGWood.STRIPPED_PALO_VERDE_WOOD.get(), BWGWood.STRIPPED_PALO_VERDE_LOG.get());

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.MISC, Items.BIRCH_HANGING_SIGN, 6)
        .define('#', Ingredient.of(BWGWood.STRIPPED_PALO_VERDE_LOG.get(), Items.STRIPPED_BIRCH_LOG))
        .define('X', Items.IRON_CHAIN)
        .pattern("X X")
        .pattern("###")
        .pattern("###")
        .group("hanging_sign")
        .unlockedBy(getHasName(Items.STRIPPED_BIRCH_LOG), has(Items.STRIPPED_BIRCH_LOG))
        .unlockedBy(getHasName(BWGWood.STRIPPED_PALO_VERDE_LOG.get()), has(BWGWood.STRIPPED_PALO_VERDE_LOG.get()))
        .save(output, BiomesWeveGone.key(Registries.RECIPE, "birch_hanging_sign_from_palo_verde_logs"));

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.MISC, Items.BIRCH_SHELF, 6)
        .define('#', Ingredient.of(BWGWood.STRIPPED_PALO_VERDE_LOG.get(), Items.STRIPPED_BIRCH_LOG))
        .pattern("###")
        .pattern("   ")
        .pattern("###")
        .group("shelf")
        .unlockedBy(getHasName(Items.STRIPPED_BIRCH_LOG), has(Items.STRIPPED_BIRCH_LOG))
        .unlockedBy(getHasName(BWGWood.STRIPPED_PALO_VERDE_LOG.get()), has(BWGWood.STRIPPED_PALO_VERDE_LOG.get()))
        .save(output, BiomesWeveGone.key(Registries.RECIPE, "birch_shelf_from_palo_verde_logs"));

        BWGSandSet.getSandSets().forEach(set -> {
            generateRecipes(set.getSmoothSandStoneFamily(), FeatureFlagSet.of(FeatureFlags.VANILLA));
            generateRecipes(set.getCutSandStoneFamily(), FeatureFlagSet.of(FeatureFlags.VANILLA));
        });

        BWGBlockSet.getBlockSets().forEach(set -> {
            generateRecipes(set.getBlockFamily(), FeatureFlagSet.of());
            if (set.getBase().defaultBlockState().getSoundType() == SoundType.STONE || set.getBase().defaultBlockState().getSoundType() == SoundType.NETHERRACK || set.getBase().defaultBlockState().getSoundType() == SoundType.MUD_BRICKS)
                generateFamilyStoneCutterRecipes(set);
        });

        BWGSandSet.getSandSets().forEach(set -> {
            twoByTwoPacker(RecipeCategory.BUILDING_BLOCKS, set.getSandstone(), set.getSand());
            chiseled(RecipeCategory.BUILDING_BLOCKS, set.getChiseledSandstone(), set.getSandstoneSlab());
            slabBuilder(RecipeCategory.BUILDING_BLOCKS, set.getSandstoneSlab(), Ingredient.of(set.getSandstone(), set.getChiseledSandstone()))
                    .unlockedBy(getHasName(set.getSandstone()), has(set.getSandstone()))
                    .unlockedBy(getHasName(set.getChiseledSandstone()), has(set.getChiseledSandstone()))
                    .save(output);
            stairBuilder(set.getSandstoneStairs(), Ingredient.of(set.getSandstone(), set.getChiseledSandstone(), set.getCutSandstone()))
                    .unlockedBy(getHasName(set.getSandstone()), has(set.getSandstone()))
                    .unlockedBy(getHasName(set.getChiseledSandstone()), has(set.getChiseledSandstone()))
                    .unlockedBy(getHasName(set.getCutSandstone()), has(set.getCutSandstone()))
                    .save(output);
            cut(RecipeCategory.BUILDING_BLOCKS, set.getCutSandstone(), set.getSandstone());
            wall(RecipeCategory.DECORATIONS, set.getSandstoneWall(), set.getSandstone());
            stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getCutSandstone(), set.getSandstone());
            stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getSandstoneSlab(), set.getSandstone(), 2);
            stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getCutSandstoneSlab(), set.getSandstone(), 2);
            stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getCutSandstoneSlab(), set.getCutSandstone(), 2);
            stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getSandstoneStairs(), set.getSandstone());
            stonecutterResultFromBase(RecipeCategory.DECORATIONS, set.getSandstoneWall(), set.getSandstone());
            stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getChiseledSandstone(), set.getSandstone());
            stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getSmoothSandstoneSlab(), set.getSandstone(), 2);
            stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getSmoothSandstoneStairs(), set.getSandstone());
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(set.getSandstone()), RecipeCategory.BUILDING_BLOCKS, set.getSmoothSandstone().asItem(), 0.1F, 200)
                    .unlockedBy(getHasName(set.getSandstone()), has(set.getSandstone()))
                    .save(output);
        });

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.REDSTONE, Items.TNT)
        .define('#', ItemTags.SAND)
        .define('*', Items.GUNPOWDER)
        .pattern("*#*")
        .pattern("#*#")
        .pattern("*#*")
        .unlockedBy(getHasName(Items.GUNPOWDER), has(Items.GUNPOWDER))
        .save(output, BiomesWeveGone.key(Registries.RECIPE, "tnt_from_bwg_sand"));

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(BWGItems.YUCCA_FRUIT.get()), RecipeCategory.FOOD, BWGItems.COOKED_YUCCA_FRUIT.get(), 0.35F, 200)
                .unlockedBy(getHasName(BWGItems.YUCCA_FRUIT.get()), has(BWGItems.YUCCA_FRUIT.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "cooked_yucca_fruit_from_smelting"));

        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(BWGItems.YUCCA_FRUIT.get()), RecipeCategory.FOOD, BWGItems.COOKED_YUCCA_FRUIT.get(), 0.35F, 600)
                .unlockedBy(getHasName(BWGItems.YUCCA_FRUIT.get()), has(BWGItems.YUCCA_FRUIT.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "cooked_yucca_fruit_from_camfire"));

        SimpleCookingRecipeBuilder.smoking(Ingredient.of(BWGItems.YUCCA_FRUIT.get()), RecipeCategory.FOOD, BWGItems.COOKED_YUCCA_FRUIT.get(), 0.35F, 100)
                .unlockedBy(getHasName(BWGItems.YUCCA_FRUIT.get()), has(BWGItems.YUCCA_FRUIT.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "cooked_yucca_fruit_from_smoker"));

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(BWGItems.ODDION_BULB.get()), RecipeCategory.FOOD, BWGItems.COOKED_ODDION_BULB.get(), 0.35F, 200)
                .unlockedBy(getHasName(BWGItems.ODDION_BULB.get()), has(BWGItems.ODDION_BULB.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "cooked_oddion_bulb_from_smelting"));

        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(BWGItems.ODDION_BULB.get()), RecipeCategory.FOOD, BWGItems.COOKED_ODDION_BULB.get(), 0.35F, 600)
                .unlockedBy(getHasName(BWGItems.ODDION_BULB.get()), has(BWGItems.ODDION_BULB.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "cooked_oddion_bulb_from_campfire"));

        SimpleCookingRecipeBuilder.smoking(Ingredient.of(BWGItems.ODDION_BULB.get()), RecipeCategory.FOOD, BWGItems.COOKED_ODDION_BULB.get(), 0.35F, 100)
                .unlockedBy(getHasName(BWGItems.ODDION_BULB.get()), has(BWGItems.ODDION_BULB.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "cooked_oddion_bulb_from_smoker"));

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.FOOD, BWGItems.ALLIUM_ODDION_SOUP.get())
                .define('#', BWGItems.COOKED_ODDION_BULB.get())
                .define('X', Items.BOWL)
                .pattern("##")
                .pattern("X ")
                .unlockedBy(getHasName(BWGItems.COOKED_ODDION_BULB.get()), has(BWGItems.COOKED_ODDION_BULB.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.FOOD, BWGItems.BLOOMING_ODDION.get())
                .define('#', Tags.Items.EGGS)
                .define('X', Items.WHEAT)
                .define('Y', BWGItems.COOKED_ODDION_BULB.get())
                .pattern("X#X")
                .pattern(" Y ")
                .unlockedBy(getHasName(BWGItems.COOKED_ODDION_BULB.get()), has(BWGItems.COOKED_ODDION_BULB.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BREWING, BWGItems.ALOE_VERA_JUICE.get(), 4)
                .requires(BWGBlocks.ALOE_VERA.get())
                .requires(Items.GLASS_BOTTLE, 4)
                .unlockedBy(getHasName(BWGBlocks.ALOE_VERA.get()), has(BWGBlocks.ALOE_VERA.get()))
                .save(output);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(BWGItems.WHITE_PUFFBALL_CAP.get()), RecipeCategory.FOOD, BWGItems.COOKED_WHITE_PUFFBALL_CAP.get(), 0.35F, 200)
                .unlockedBy(getHasName(BWGItems.WHITE_PUFFBALL_CAP.get()), has(BWGItems.WHITE_PUFFBALL_CAP.get()))
                .save(output);

        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(BWGItems.WHITE_PUFFBALL_CAP.get()), RecipeCategory.FOOD, BWGItems.COOKED_WHITE_PUFFBALL_CAP.get(), 0.35F, 600)
                .unlockedBy(getHasName(BWGItems.WHITE_PUFFBALL_CAP.get()), has(BWGItems.WHITE_PUFFBALL_CAP.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "cooked_white_puffball_cap_from_campfire"));

        SimpleCookingRecipeBuilder.smoking(Ingredient.of(BWGItems.WHITE_PUFFBALL_CAP.get()), RecipeCategory.FOOD, BWGItems.COOKED_WHITE_PUFFBALL_CAP.get(), 0.35F, 100)
                .unlockedBy(getHasName(BWGItems.WHITE_PUFFBALL_CAP.get()), has(BWGItems.WHITE_PUFFBALL_CAP.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "cooked_white_puffball_cap_from_smoker"));

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.FOOD, BWGItems.WHITE_PUFFBALL_STEW.get())
                .requires(Items.BOWL)
                .requires(BWGItems.COOKED_WHITE_PUFFBALL_CAP.get(), 2)
                .unlockedBy(getHasName(BWGItems.COOKED_WHITE_PUFFBALL_CAP.get()), has(BWGItems.COOKED_WHITE_PUFFBALL_CAP.get()))
                .save(output);

        threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.PACKED_BLACK_ICE.get(), BWGBlocks.BLACK_ICE.get());
        threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.PACKED_BOREALIS_ICE.get(), BWGBlocks.BOREALIS_ICE.get());

        twoByTwoPackertoFourWithStoneCutting(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.RED_ROCK_BRICKS_SET.getBase(), BWGBlocks.RED_ROCK_SET.getBase());
        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.MOSSY_RED_ROCK_BRICKS_SET.getBase())
                .requires(BWGBlocks.RED_ROCK_BRICKS_SET.getBase())
                .requires(Items.VINE)
                .group("mossy_red_rock_bricks")
                .unlockedBy(getHasName(Items.VINE), has(Items.VINE))
                .save(output, getConversionRecipeName(BWGBlocks.MOSSY_RED_ROCK_BRICKS_SET.getBase(), Items.VINE));
        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.MOSSY_RED_ROCK_BRICKS_SET.getBase())
                .requires(BWGBlocks.RED_ROCK_BRICKS_SET.getBase())
                .requires(Items.MOSS_BLOCK)
                .group("mossy_red_rock_bricks")
                .unlockedBy(getHasName(Items.MOSS_BLOCK), has(Items.MOSS_BLOCK))
                .save(output, getConversionRecipeName(BWGBlocks.MOSSY_RED_ROCK_BRICKS_SET.getBase(), Items.MOSS_BLOCK));
        chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CHISELED_RED_ROCK_BRICKS_SET.getBase(), Ingredient.of(BWGBlocks.RED_ROCK_BRICKS_SET.getSlab()))
                .unlockedBy("has_tag", has(BWGItemTags.RED_ROCK_BRICKS))
                .save(output);
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(BWGBlocks.RED_ROCK_BRICKS_SET.getBase()), RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CRACKED_RED_ROCK_BRICKS_SET.getBase(), 0.35F, 200)
                .unlockedBy("has_tag", has(BWGItemTags.RED_ROCK_BRICKS))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "cracked_red_rock_bricks_from_smelting"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(BWGBlocks.RED_ROCK_SET.getBase()), RecipeCategory.BUILDING_BLOCKS, BWGBlocks.POLISHED_RED_ROCK_SET.getBase(), 0.35F, 200)
                .unlockedBy(getHasName(BWGBlocks.RED_ROCK_SET.getBase()), has(BWGBlocks.RED_ROCK_SET.getBase()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "polished_red_rock_from_smelting"));
        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.RED_ROCK_TILES_SET.getBase())
                .define('#', BWGBlocks.POLISHED_RED_ROCK_SET.getBase())
                .define('X', BWGBlocks.POLISHED_RED_ROCK_SET.getBase())
                .pattern("#")
                .pattern("X")
                .unlockedBy(getHasName(BWGBlocks.POLISHED_RED_ROCK_SET.getBase()), has(BWGBlocks.POLISHED_RED_ROCK_SET.getBase()))
                .save(output);
        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.ROCKY_STONE_SET.getBase(), 2)
                .requires(Items.COBBLESTONE)
                .requires(Items.STONE)
                .unlockedBy(getHasName(Items.COBBLESTONE), has(Items.COBBLESTONE))
                .unlockedBy(getHasName(Items.STONE), has(Items.STONE))
                .save(output);
        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.MOSSY_STONE_SET.getBase())
                .requires(Items.STONE)
                .requires(Items.VINE)
                .group("mossy_stone")
                .unlockedBy(getHasName(Items.VINE), has(Items.VINE))
                .save(output, getConversionRecipeName(BWGBlocks.MOSSY_STONE_SET.getBase(), Items.VINE));
        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.MOSSY_STONE_SET.getBase())
                .requires(Items.STONE)
                .requires(Items.MOSS_BLOCK)
                .group("mossy_stone")
                .unlockedBy(getHasName(Items.MOSS_BLOCK), has(Items.MOSS_BLOCK))
                .save(output, getConversionRecipeName(BWGBlocks.MOSSY_STONE_SET.getBase(), Items.MOSS_BLOCK));


        smeltingResultFromBase(BWGBlocks.DACITE_SET.getBase(), BWGBlocks.DACITE_COBBLESTONE_SET.getBase());
        twoByTwoPackertoFourWithStoneCutting(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.DACITE_BRICKS_SET.getBase(), BWGBlocks.DACITE_SET.getBase());
        twoByTwoPackertoFourWithStoneCutting(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.DACITE_TILES_SET.getBase(), BWGBlocks.DACITE_BRICKS_SET.getBase());
        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.DACITE_PILLAR.get())
                .define('#', BWGBlocks.DACITE_SET.getBase())
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(BWGBlocks.DACITE_SET.getBase()), has(BWGBlocks.DACITE_SET.getBase()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.MOSSY_DACITE_BRICKS_SET.getBase())
                .requires(BWGBlocks.DACITE_BRICKS_SET.getBase())
                .requires(Items.VINE)
                .group("mossy_dacite_bricks")
                .unlockedBy(getHasName(Items.VINE), has(Items.VINE))
                .save(output, getConversionRecipeName(BWGBlocks.MOSSY_DACITE_BRICKS_SET.getBase(), Items.VINE));
        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.MOSSY_DACITE_BRICKS_SET.getBase())
                .requires(BWGBlocks.DACITE_BRICKS_SET.getBase())
                .requires(Items.MOSS_BLOCK)
                .group("mossy_dacite_bricks")
                .unlockedBy(getHasName(Items.MOSS_BLOCK), has(Items.MOSS_BLOCK))
                .save(output, getConversionRecipeName(BWGBlocks.MOSSY_DACITE_BRICKS_SET.getBase(), Items.MOSS_BLOCK));
        chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CHISELED_DACITE_BRICKS_SET.getBase(), Ingredient.of(BWGBlocks.DACITE_BRICKS_SET.getSlab()))
                .unlockedBy("has_tag", has(BWGItemTags.DACITE_BRICKS))
                .save(output);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CHISELED_DACITE_BRICKS_SET.getBase(), BWGBlocks.DACITE_SET.getSlab());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CHISELED_DACITE_BRICKS_SET.getBase(), BWGBlocks.DACITE_BRICKS_SET.getBase());
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(BWGBlocks.DACITE_BRICKS_SET.getBase()), RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CRACKED_DACITE_BRICKS_SET.getBase(), 0.1F, 200)
                .unlockedBy(getHasName(BWGBlocks.DACITE_BRICKS_SET.getBase()), has(BWGBlocks.DACITE_BRICKS_SET.getBase()))
                .save(output);

        smeltingResultFromBase(BWGBlocks.WHITE_DACITE_SET.getBase(), BWGBlocks.WHITE_DACITE_COBBLESTONE_SET.getBase());
        twoByTwoPackertoFourWithStoneCutting(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.WHITE_DACITE_BRICKS_SET.getBase(), BWGBlocks.WHITE_DACITE_SET.getBase());
        twoByTwoPackertoFourWithStoneCutting(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.WHITE_DACITE_TILES_SET.getBase(), BWGBlocks.WHITE_DACITE_BRICKS_SET.getBase());
        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.WHITE_DACITE_PILLAR.get())
                .define('#', BWGBlocks.WHITE_DACITE_SET.getBase())
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(BWGBlocks.WHITE_DACITE_SET.getBase()), has(BWGBlocks.WHITE_DACITE_SET.getBase()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.MOSSY_WHITE_DACITE_BRICKS_SET.getBase())
                .requires(BWGBlocks.WHITE_DACITE_BRICKS_SET.getBase())
                .requires(Items.VINE)
                .group("mossy_white_dacite_bricks")
                .unlockedBy(getHasName(Items.VINE), has(Items.VINE))
                .save(output, getConversionRecipeName(BWGBlocks.MOSSY_WHITE_DACITE_BRICKS_SET.getBase(), Items.VINE));
        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.MOSSY_WHITE_DACITE_BRICKS_SET.getBase())
                .requires(BWGBlocks.WHITE_DACITE_BRICKS_SET.getBase())
                .requires(Items.MOSS_BLOCK)
                .group("mossy_white_dacite_bricks")
                .unlockedBy(getHasName(Items.MOSS_BLOCK), has(Items.MOSS_BLOCK))
                .save(output, getConversionRecipeName(BWGBlocks.MOSSY_WHITE_DACITE_BRICKS_SET.getBase(), Items.MOSS_BLOCK));
        chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CHISELED_WHITE_DACITE_BRICKS_SET.getBase(), Ingredient.of(BWGBlocks.WHITE_DACITE_BRICKS_SET.getSlab()))
                .unlockedBy("has_tag", has(BWGItemTags.WHITE_DACITE_BRICKS))
                .save(output);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CHISELED_WHITE_DACITE_BRICKS_SET.getBase(), BWGBlocks.WHITE_DACITE_SET.getSlab());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CHISELED_WHITE_DACITE_BRICKS_SET.getBase(), BWGBlocks.WHITE_DACITE_BRICKS_SET.getBase());
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(BWGBlocks.WHITE_DACITE_BRICKS_SET.getBase()), RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CRACKED_WHITE_DACITE_BRICKS_SET.getBase(), 0.1F, 200)
                .unlockedBy(getHasName(BWGBlocks.WHITE_DACITE_BRICKS_SET.getBase()), has(BWGBlocks.WHITE_DACITE_BRICKS_SET.getBase()))
                .save(output);


        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.WINDSWEPT_SANDSTONE_PILLAR.get())
                .define('X', BWGBlocks.WINDSWEPT_SAND_SET.getSandstone())
                .pattern("X")
                .pattern("X")
                .unlockedBy(getHasName(BWGBlocks.WINDSWEPT_SAND_SET.getSandstone()), has(BWGBlocks.WINDSWEPT_SAND_SET.getSandstone()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.FOOD, Items.GOLDEN_APPLE)
                .define('#', Items.GOLD_INGOT)
                .define('X', BWGItems.GREEN_APPLE.get())
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "golden_apple_from_green_apple"));

        sandToGlass(BWGBlocks.BLACK_SAND_SET, Items.BLACK_STAINED_GLASS);
        sandToGlass(BWGBlocks.BLUE_SAND_SET, Items.BLUE_STAINED_GLASS);
        sandToGlass(BWGBlocks.PINK_SAND_SET, Items.PINK_STAINED_GLASS);
        sandToGlass(BWGBlocks.PURPLE_SAND_SET, Items.PURPLE_STAINED_GLASS);
        sandToGlass(BWGBlocks.WHITE_SAND_SET, Items.WHITE_STAINED_GLASS);
	    dyeAbleRecipe(output, BWGBlocks.BLACK_SAND_SET.getSand(), Items.SAND, Tags.Items.DYES_BLACK);
	    dyeAbleRecipe(output, BWGBlocks.BLUE_SAND_SET.getSand(), Items.SAND, Tags.Items.DYES_BLUE);
	    dyeAbleRecipe(output, BWGBlocks.PINK_SAND_SET.getSand(), Items.SAND, Tags.Items.DYES_PINK);
	    dyeAbleRecipe(output, BWGBlocks.PURPLE_SAND_SET.getSand(), Items.SAND, Tags.Items.DYES_PURPLE);
	    dyeAbleRecipe(output, BWGBlocks.WHITE_SAND_SET.getSand(), Items.SAND, Tags.Items.DYES_WHITE);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.FOOD, BWGItems.GREEN_APPLE_PIE.get())
                .requires(BWGItems.GREEN_APPLE.get())
                .requires(Items.SUGAR)
                .requires(Tags.Items.EGGS)
                .unlockedBy(getHasName(BWGItems.GREEN_APPLE.get()), has(BWGItems.GREEN_APPLE.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.FOOD, BWGItems.BLUEBERRY_PIE.get())
                .requires(BWGItems.BLUEBERRIES.get())
                .requires(Items.SUGAR)
                .requires(Tags.Items.EGGS)
                .unlockedBy(getHasName(BWGItems.BLUEBERRIES.get()), has(BWGItems.BLUEBERRIES.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.MISC, BWGBlocks.CATTAIL_THATCH.get(), 4)
                .define('#', BWGItems.CATTAIL_SPROUT.get())
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(BWGItems.CATTAIL_SPROUT.get()), has(BWGItems.CATTAIL_SPROUT.get()))
                .save(output);

        slab(RecipeCategory.BUILDING_BLOCKS, BWGBlocks.CATTAIL_THATCH_SLAB.get(), BWGBlocks.CATTAIL_THATCH.get());
        stairBuilder(BWGBlocks.CATTAIL_THATCH_STAIRS.get(), Ingredient.of(BWGBlocks.CATTAIL_THATCH.get()))
                .unlockedBy(getHasName(BWGBlocks.CATTAIL_THATCH.get()), has(BWGBlocks.CATTAIL_THATCH.get()))
                .save(output);
        carpet(BWGBlocks.CATTAIL_THATCH_CARPET.get(), BWGBlocks.CATTAIL_THATCH.get());

        nineBlockStorageRecipes(RecipeCategory.DECORATIONS, Items.ALLIUM, RecipeCategory.DECORATIONS, BWGBlocks.ALLIUM_PETAL_BLOCK.get());
        nineBlockStorageRecipes(RecipeCategory.DECORATIONS, BWGBlocks.PINK_ALLIUM.getItem(), RecipeCategory.DECORATIONS, BWGBlocks.PINK_ALLIUM_PETAL_BLOCK.get());
        nineBlockStorageRecipes(RecipeCategory.DECORATIONS, BWGBlocks.WHITE_ALLIUM.getItem(), RecipeCategory.DECORATIONS, BWGBlocks.WHITE_ALLIUM_PETAL_BLOCK.get());
        nineBlockStorageRecipes(RecipeCategory.DECORATIONS, BWGBlocks.ROSE.getItem(), RecipeCategory.DECORATIONS, BWGBlocks.ROSE_PETAL_BLOCK.get());

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.DECORATIONS, Items.PURPLE_WOOL)
                .requires(BWGBlocks.ALLIUM_PETAL_BLOCK.get(), 9)
                .unlockedBy(getHasName(BWGBlocks.ALLIUM_PETAL_BLOCK.get()), has(BWGBlocks.ALLIUM_PETAL_BLOCK.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "purple_wool_from_allium_petal_block"));

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.DECORATIONS, Items.WHITE_WOOL)
                .requires(BWGBlocks.WHITE_ALLIUM_PETAL_BLOCK.get(), 9)
                .unlockedBy(getHasName(BWGBlocks.WHITE_ALLIUM_PETAL_BLOCK.get()), has(BWGBlocks.WHITE_ALLIUM_PETAL_BLOCK.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "white_wool_from_white_allium_petal_block"));

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.DECORATIONS, Items.PINK_WOOL)
                .requires(BWGBlocks.PINK_ALLIUM_PETAL_BLOCK.get(), 9)
                .unlockedBy(getHasName(BWGBlocks.PINK_ALLIUM_PETAL_BLOCK.get()), has(BWGBlocks.PINK_ALLIUM_PETAL_BLOCK.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "pink_wool_from_pink_allium_petal_block"));

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.DECORATIONS, Items.RED_WOOL)
                .requires(BWGBlocks.ROSE_PETAL_BLOCK.get(), 9)
                .unlockedBy(getHasName(BWGBlocks.ROSE_PETAL_BLOCK.get()), has(BWGBlocks.ROSE_PETAL_BLOCK.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "red_wool_from_rose_petal_block"));

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, Items.SANDSTONE)
                .define('#', Ingredient.of(Items.SAND, BWGBlocks.CRACKED_SAND.get(), BWGBlocks.QUICKSAND.get(), BWGBlocks.SANDY_DIRT.get()))
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(Items.SAND), has(Items.SAND))
                .unlockedBy(getHasName(BWGBlocks.CRACKED_SAND.get()), has(BWGBlocks.CRACKED_SAND.get()))
                .unlockedBy(getHasName(BWGBlocks.QUICKSAND.get()), has(BWGBlocks.QUICKSAND.get()))
                .unlockedBy(getHasName(BWGBlocks.SANDY_DIRT.get()), has(BWGBlocks.SANDY_DIRT.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "sandstone_from_bwg_sand"));

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, Items.RED_SANDSTONE)
                .define('#', Ingredient.of(Items.RED_SAND, BWGBlocks.CRACKED_RED_SAND.get(), BWGBlocks.RED_QUICKSAND.get()))
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(Items.RED_SAND), has(Items.RED_SAND))
                .unlockedBy(getHasName(BWGBlocks.CRACKED_RED_SAND.get()), has(BWGBlocks.CRACKED_RED_SAND.get()))
                .unlockedBy(getHasName(BWGBlocks.RED_QUICKSAND.get()), has(BWGBlocks.RED_QUICKSAND.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "red_sandstone_from_bwg_sand"));

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.SANDY_DIRT.get(), 4)
                .requires(Ingredient.of(Items.SAND, BWGBlocks.CRACKED_SAND.get(), BWGBlocks.QUICKSAND.get()))
                .requires(Ingredient.of(Items.SAND, BWGBlocks.CRACKED_SAND.get(), BWGBlocks.QUICKSAND.get()))
                .requires(Items.DIRT, 2)
                .unlockedBy(getHasName(Items.SAND), has(Items.SAND))
                .unlockedBy(getHasName(BWGBlocks.CRACKED_SAND.get()), has(BWGBlocks.CRACKED_SAND.get()))
                .unlockedBy(getHasName(BWGBlocks.QUICKSAND.get()), has(BWGBlocks.QUICKSAND.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, BWGBlocks.FORAGERS_TABLE.get())
                .define('X', ItemTags.PLANKS)
                .define('#', Tags.Items.MUSHROOMS)
                .pattern("##")
                .pattern("XX")
                .unlockedBy("has_mushrooms", has(Tags.Items.MUSHROOMS))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.PACKED_PALE_MUD.get())
                .requires(BWGBlocks.PALE_MUD.get())
                .requires(Items.WHEAT)
                .unlockedBy(getHasName(BWGBlocks.PALE_MUD.get()), has(BWGBlocks.PALE_MUD.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.PALE_MUD_BRICKS_SET.getBase(), 4)
                .define('#', BWGBlocks.PACKED_PALE_MUD.get())
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(BWGBlocks.PACKED_PALE_MUD.get()), has(BWGBlocks.PACKED_PALE_MUD.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.MISC, BWGItems.BLUE_GLOWCANE_POWDER.get(), 3)
                .requires(BWGItems.BLUE_GLOWCANE_SHOOT.get())
                .unlockedBy(getHasName(BWGItems.BLUE_GLOWCANE_SHOOT.get()), has(BWGItems.BLUE_GLOWCANE_SHOOT.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.MISC, BWGItems.GREEN_GLOWCANE_POWDER.get(), 3)
                .requires(BWGItems.GREEN_GLOWCANE_SHOOT.get())
                .unlockedBy(getHasName(BWGItems.GREEN_GLOWCANE_SHOOT.get()), has(BWGItems.GREEN_GLOWCANE_SHOOT.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.MISC, BWGItems.RED_GLOWCANE_POWDER.get(), 3)
                .requires(BWGItems.RED_GLOWCANE_SHOOT.get())
                .unlockedBy(getHasName(BWGItems.RED_GLOWCANE_SHOOT.get()), has(BWGItems.RED_GLOWCANE_SHOOT.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.MISC, BWGItems.YELLOW_GLOWCANE_POWDER.get(), 3)
                .requires(BWGItems.YELLOW_GLOWCANE_SHOOT.get())
                .unlockedBy(getHasName(BWGItems.YELLOW_GLOWCANE_SHOOT.get()), has(BWGItems.YELLOW_GLOWCANE_SHOOT.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.DECORATIONS, BWGBlocks.BLUE_GLOW_BOTTLE.get())
                .requires(BWGItems.BLUE_GLOWCANE_POWDER.get(), 4)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy(getHasName(BWGItems.BLUE_GLOWCANE_POWDER.get()), has(BWGItems.BLUE_GLOWCANE_POWDER.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.DECORATIONS, BWGBlocks.GREEN_GLOW_BOTTLE.get())
                .requires(BWGItems.GREEN_GLOWCANE_POWDER.get(), 4)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy(getHasName(BWGItems.GREEN_GLOWCANE_POWDER.get()), has(BWGItems.GREEN_GLOWCANE_POWDER.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.DECORATIONS, BWGBlocks.RED_GLOW_BOTTLE.get())
                .requires(BWGItems.RED_GLOWCANE_POWDER.get(), 4)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy(getHasName(BWGItems.RED_GLOWCANE_POWDER.get()), has(BWGItems.RED_GLOWCANE_POWDER.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.DECORATIONS, BWGBlocks.YELLOW_GLOW_BOTTLE.get())
                .requires(BWGItems.YELLOW_GLOWCANE_POWDER.get(), 4)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy(getHasName(BWGItems.YELLOW_GLOWCANE_POWDER.get()), has(BWGItems.YELLOW_GLOWCANE_POWDER.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.FOOD, Items.PUMPKIN_PIE)
                .requires(BWGBlocks.PALE_PUMPKIN.get())
                .requires(Items.SUGAR)
                .requires(Tags.Items.EGGS)
                .unlockedBy(getHasName(BWGBlocks.CARVED_PALE_PUMPKIN.get()), has(BWGBlocks.CARVED_PALE_PUMPKIN.get()))
                .unlockedBy(getHasName(BWGBlocks.PALE_PUMPKIN.get()), has(BWGBlocks.PALE_PUMPKIN.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "pumpkin_pie"));

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.PALE_JACK_O_LANTERN.get())
                .define('A', BWGBlocks.CARVED_PALE_PUMPKIN.get())
                .define('B', Items.SOUL_TORCH)
                .pattern("A")
                .pattern("B")
                .unlockedBy(getHasName(BWGBlocks.CARVED_PALE_PUMPKIN.get()), has(BWGBlocks.CARVED_PALE_PUMPKIN.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "pale_jack_o_lantern_from_soul_torch"));

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.PALE_JACK_O_LANTERN.get())
                .define('A', BWGBlocks.CARVED_PALE_PUMPKIN.get())
                .define('B', BWGItems.SOUL_FRUIT.get())
                .pattern("A")
                .pattern("B")
                .unlockedBy(getHasName(BWGBlocks.CARVED_PALE_PUMPKIN.get()), has(BWGBlocks.CARVED_PALE_PUMPKIN.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "pale_jack_o_lantern_from_soul_fruit"));

        ShapelessRecipeBuilder.shapeless(itemRegistry, RecipeCategory.MISC, BWGItems.PALE_PUMPKIN_SEEDS.get(), 4).requires(BWGBlocks.PALE_PUMPKIN.get()).unlockedBy(getHasName(BWGBlocks.PALE_PUMPKIN.get()), has(BWGBlocks.PALE_PUMPKIN.get())).save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, Blocks.SOUL_TORCH, 4)
                .define('X', Ingredient.of(Items.COAL, Items.CHARCOAL))
                .define('#', Items.STICK)
                .define('S', BWGItems.SOUL_FRUIT.get())
                .pattern("X")
                .pattern("#")
                .pattern("S")
                .unlockedBy(getHasName(BWGItems.SOUL_FRUIT.get()), has(BWGItems.SOUL_FRUIT.get()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, "soul_torch_from_soul_fruit"));

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.PALE_MUD.get(), 8)
                .define('X', BWGItems.SOUL_FRUIT.get())
                .define('#', Items.MUD)
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .unlockedBy(getHasName(BWGItems.SOUL_FRUIT.get()), has(BWGItems.SOUL_FRUIT.get()))
                .save(output);

        oneToOneConversionRecipe(output, itemRegistry, Items.BLACK_DYE, BWGItemTags.MAKES_BLACK_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.BLUE_DYE, BWGItemTags.MAKES_BLUE_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.CYAN_DYE, BWGItemTags.MAKES_CYAN_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.GREEN_DYE, BWGItemTags.MAKES_GREEN_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.LIGHT_BLUE_DYE, BWGItemTags.MAKES_LIGHT_BLUE_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.LIME_DYE, BWGItemTags.MAKES_LIME_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.MAGENTA_DYE, BWGItemTags.MAKES_MAGENTA_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.ORANGE_DYE, BWGItemTags.MAKES_ORANGE_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.PINK_DYE, BWGItemTags.MAKES_PINK_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.PURPLE_DYE, BWGItemTags.MAKES_PURPLE_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.RED_DYE, BWGItemTags.MAKES_RED_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.WHITE_DYE, BWGItemTags.MAKES_WHITE_DYE);
        oneToOneConversionRecipe(output, itemRegistry, Items.YELLOW_DYE, BWGItemTags.MAKES_YELLOW_DYE);

        oneToTwoConversionRecipe(output, itemRegistry, Items.BLUE_DYE, BWGItemTags.MAKES_2_BLUE_DYE);
        oneToTwoConversionRecipe(output, itemRegistry, Items.CYAN_DYE, BWGItemTags.MAKES_2_CYAN_DYE);
        oneToTwoConversionRecipe(output, itemRegistry, Items.PINK_DYE, BWGItemTags.MAKES_2_PINK_DYE);
        oneToTwoConversionRecipe(output, itemRegistry, Items.PURPLE_DYE, BWGItemTags.MAKES_2_PURPLE_DYE);
        oneToTwoConversionRecipe(output, itemRegistry, Items.WHITE_DYE, BWGItemTags.MAKES_2_WHITE_DYE);


        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, BWGItems.WREATH.get())
                .define('#', ItemTags.LEAVES)
                .pattern(" # ")
                .pattern("# #")
                .pattern(" # ")
                .unlockedBy("has_leaves", has(ItemTags.LEAVES))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, BWGItems.HOLLY_WREATH.get())
                .define('#', Items.SWEET_BERRIES)
                .define('X', BWGItems.WREATH.get())
                .pattern(" # ")
                .pattern("#X#")
                .pattern(" # ")
                .unlockedBy(getHasName(BWGItems.WREATH.get()), has(BWGItems.WREATH.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, BWGItems.ODDION_WREATH.get())
                .define('#', BWGItems.ODDION_BULB.get())
                .define('X', BWGItems.WREATH.get())
                .pattern(" # ")
                .pattern("#X#")
                .pattern(" # ")
                .unlockedBy(getHasName(BWGItems.WREATH.get()), has(BWGItems.WREATH.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, BWGItems.MUSHROOM_WREATH.get())
                .define('#', Tags.Items.MUSHROOMS)
                .define('X', BWGItems.WREATH.get())
                .pattern(" # ")
                .pattern("#X#")
                .pattern(" # ")
                .unlockedBy(getHasName(BWGItems.WREATH.get()), has(BWGItems.WREATH.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, BWGItems.ROSY_WREATH.get())
                .define('#', BWGBlocks.ROSE.getItem())
                .define('X', BWGBlocks.OSIRIA_ROSE.getItem())
                .define('Y', BWGItems.WREATH.get())
                .pattern(" # ")
                .pattern("XYX")
                .pattern(" # ")
                .unlockedBy(getHasName(BWGItems.WREATH.get()), has(BWGItems.WREATH.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, BWGItems.PETAL_WREATH.get())
                .define('#', Items.PINK_PETALS)
                .define('X', BWGBlocks.WHITE_SAKURA_PETALS.get())
                .define('Y', BWGBlocks.YELLOW_SAKURA_PETALS.get())
                .define('Z', BWGItems.WREATH.get())
                .pattern(" X ")
                .pattern("YZY")
                .pattern(" # ")
                .unlockedBy(getHasName(BWGItems.WREATH.get()), has(BWGItems.WREATH.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.DECORATIONS, BWGItems.WINTER_ROSY_WREATH.get())
                .define('#', BWGBlocks.WINTER_ROSE.getItem())
                .define('X', BWGBlocks.BLACK_ROSE.getItem())
                .define('Y', BWGItems.WREATH.get())
                .pattern(" # ")
                .pattern("XYX")
                .pattern(" # ")
                .unlockedBy(getHasName(BWGItems.WREATH.get()), has(BWGItems.WREATH.get()))
                .save(output);

        oneToOneConversionRecipe(Items.STICK, BWGBlocks.WITCH_HAZEL_BRANCH.get(), "sticks");

        ShapedRecipeBuilder.shaped(itemRegistry, RecipeCategory.BUILDING_BLOCKS, BWGBlocks.BLACK_ICE.get(), 8)
                .define('#', Ingredient.of(Items.ICE, Items.BLUE_ICE))
                .define('X', Tags.Items.DYES_BLACK)
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .unlockedBy(getHasName(Items.ICE), has(Items.ICE))
                .save(output);
    }

    private void oneToOneConversionRecipe(RecipeOutput finishedRecipeConsumer, HolderLookup.RegistryLookup<Item> lookup, ItemLike result, TagKey<Item> ingredient) {
        ShapelessRecipeBuilder.shapeless(lookup, RecipeCategory.MISC, result, 1).requires(ingredient).group(getItemName(result)).unlockedBy("has_dye_tag", has(ingredient)).save(finishedRecipeConsumer, getItemName(result) + "_from_bwg_dye_tag");
    }

    private void oneToTwoConversionRecipe(RecipeOutput finishedRecipeConsumer, HolderLookup.RegistryLookup<Item> lookup, ItemLike result, TagKey<Item> ingredient) {
        ShapelessRecipeBuilder.shapeless(lookup, RecipeCategory.MISC, result, 2).requires(ingredient).group(getItemName(result)).unlockedBy("has_2_dye_tag", has(ingredient)).save(finishedRecipeConsumer, getItemName(result) + "_from_bwg_2_dye_tag");
    }

    private void sandToGlass(BWGSandSet set, Item glass) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(set.getSand()), RecipeCategory.BUILDING_BLOCKS, glass, 0.1F, 200)
                .unlockedBy(getHasName(set.getSand()), has(set.getSand()))
                .save(output, BiomesWeveGone.key(Registries.RECIPE, getHasName(glass).replace("has_", "") + "_from_" + getHasName(set.getSand()).replace("has_", "")));
    }

    private void generateFamilyStoneCutterRecipes(BWGBlockSet set) {
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getSlab(), set.getBase(),2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, set.getStairs(), set.getBase());
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, set.getWall(), set.getBase());
    }

    private void twoByTwoPackertoFourWithStoneCutting(RecipeCategory category, ItemLike packed, ItemLike unpacked) {
        ShapedRecipeBuilder.shaped(registries.lookupOrThrow(Registries.ITEM), category, packed, 4)
                .define('#', unpacked)
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(unpacked), has(unpacked))
                .save(output);
        stonecutterResultFromBase(category, packed, unpacked);
    }

	private void dyeAbleRecipe(RecipeOutput finishedRecipeConsumer, ItemLike item, ItemLike ingredient, TagKey<Item> dye) {
		ShapedRecipeBuilder.shaped(registries.lookupOrThrow(Registries.ITEM), RecipeCategory.BUILDING_BLOCKS, item, 8)
				.define('#', dye)
				.define('X', ingredient)
				.pattern("XXX")
				.pattern("X#X")
				.pattern("XXX")
				.unlockedBy(getHasName(ingredient), has(ingredient))
				.save(finishedRecipeConsumer);
	}

    public static class RecipeGeneratorRunner extends RecipeProvider.Runner {
        public RecipeGeneratorRunner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.@NotNull Provider registries, @NotNull RecipeOutput output) {
            return new RecipeGenerator(registries, output);
        }

        @Override
        public @NotNull String getName() {
            return BiomesWeveGone.MOD_ID;
        }
    }
}
