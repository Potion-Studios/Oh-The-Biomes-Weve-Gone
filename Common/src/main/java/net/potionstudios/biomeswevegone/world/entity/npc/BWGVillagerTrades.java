package net.potionstudios.biomeswevegone.world.entity.npc;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.potionstudios.biomeswevegone.config.configs.BWGTradesConfig;
import net.potionstudios.biomeswevegone.tags.BWGStructureTags;
import net.potionstudios.biomeswevegone.world.item.BWGItems;
import net.potionstudios.biomeswevegone.world.level.block.BWGBlocks;
import net.potionstudios.biomeswevegone.world.level.block.sand.BWGSandSet;
import net.potionstudios.biomeswevegone.world.level.block.wood.BWGWood;
import net.potionstudios.biomeswevegone.world.level.saveddata.maps.BWGMapDecorationTypes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BWGVillagerTrades {

    public static final Map<VillagerProfession, Int2ObjectMap<List<VillagerTrades.ItemListing>>> TRADES = new HashMap<>();

    public static void makeTrades() {
        if (BWGTradesConfig.INSTANCE.villagerTrades.allowBWGForagerTrades.value())
            TRADES.put(BWGVillagerProfessions.FORAGER.get(), toIntMap(ImmutableMap.of(
                    1, ImmutableList.of(
                            createEmeraldForItemsOffer(Items.RED_MUSHROOM, 4, 12, 2),
                            createEmeraldForItemsOffer(Items.BROWN_MUSHROOM, 4, 12, 2),
                            createEmeraldForItemsOffer(BWGBlocks.GREEN_MUSHROOM.get(), 3, 12, 2),
                            createEmeraldForItemsOffer(BWGBlocks.IRONWOOD_GLOW_CHERRIES.get(), 5, 12, 2),
                            createItemsForEmeraldsOffer(BWGBlocks.HANGING_PALISADE_LEAVES.get(), 4, 8, 4, 2, 0.05f)
                            ),
                    2, ImmutableList.of(
                            createEmeraldForItemsOffer(BWGBlocks.WOOD_BLEWIT.get(), 4, 12, 3),
                            createEmeraldForItemsOffer(BWGItems.VETAL.get(), 4, 12, 3),
                            createItemsForEmeraldsOffer(BWGItems.WHITE_PUFFBALL_SPORES.get(), 4, 3, 4, 2, 0.05f),
                            createItemsForEmeraldsOffer(BWGItems.WREATH.get(), 1, 2, 8, 2, 0.05f)
                    ),
                    3, ImmutableList.of(
                            createEmeraldForItemsOffer(BWGItems.WHITE_PUFFBALL_CAP.get(), 8, 12, 4),
                            createItemsForEmeraldsOffer(BWGItems.HOLLY_WREATH.get(), 2, 1, 8, 2, 0.05f),
                            createItemsForEmeraldsOffer(BWGItems.ROSY_WREATH.get(), 2, 1, 8, 2, 0.05f),
                            createItemsForEmeraldsOffer(BWGItems.PETAL_WREATH.get(), 2, 1, 8, 2, 0.05f)
                    ),
                    4, ImmutableList.of(
                            createItemsForEmeraldsOffer(BWGBlocks.WITCH_HAZEL_BRANCH.get(), 4, 9, 4, 3, 0.05f),
                            createItemsForEmeraldsOffer(BWGBlocks.WITCH_HAZEL_BLOSSOM.get(), 10, 1, 10, 3, 0.05f)
                    ),
                    5, ImmutableList.of(
                            createItemsForEmeraldsOffer(BWGBlocks.FLUORESCENT_CATTAIL_SPROUT.get(), 4, 3, 4, 4, 0.05f),
                            createEmeraldForItemsOffer(Items.SWEET_BERRIES, 16, 4, 2),
                            createEmeraldForItemsOffer(BWGItems.BLUEBERRIES.get(), 16, 4, 2),
                            createEmeraldForItemsOffer(BWGItems.SOUL_FRUIT.get(), 16, 4, 6)
                            )
            )));
        TRADES.put(VillagerProfession.FISHERMAN, toIntMap(ImmutableMap.of(
                5, ImmutableList.of(
                    new VillagerTrades.EmeraldsForVillagerTypeItem(1, 12, 30, ImmutableMap.<VillagerType, Item>builder().put(BWGVillagerTypes.SKYRIS.get(), BWGWood.SKYRIS.boatItem().get()).put(BWGVillagerTypes.SALEM.get(), BWGWood.WITCH_HAZEL.boatItem().get()).build())
                )
        )));
        if (!BWGTradesConfig.INSTANCE.villagerTrades.enableBWGVanillaProfessionTradeAdditions.value()) return;
        TRADES.put(VillagerProfession.BUTCHER, toIntMap(ImmutableMap.of(
                2, ImmutableList.of(
                        createItemsForEmeraldsOffer(BWGItems.BLOOMING_ODDION.get(), 4, 3, 8, 3, 0.05f)
                        ),
                4, ImmutableList.of(
                        createItemsForEmeraldsOffer(BWGItems.MAN_O_WAR_BUCKET.get(), 16, 1, 4, 6, 0.05f)
                )
        )));
        TRADES.put(VillagerProfession.CLERIC, toIntMap(ImmutableMap.of(
                1, ImmutableList.of(
                        createEmeraldForItemsOffer(BWGItems.ALOE_VERA_JUICE.get(), 8, 12, 2)
                ),
                2, ImmutableList.of(
                        createEmeraldForItemsOffer(BWGItems.FROST_AMBER_BOTTLE.get(), 8, 12, 3)
                )
        )));
        TRADES.put(VillagerProfession.FARMER, toIntMap(ImmutableMap.of(
                1, ImmutableList.of(
                        createEmeraldForItemsOffer(BWGItems.CATTAIL_SPROUT.get(), 16, 12, 2),
                        createEmeraldForItemsOffer(BWGItems.ODDION_BULB.get(), 16, 12, 2)
                ),
                2, ImmutableList.of(
                        createEmeraldForItemsOffer(BWGItems.BAOBAB_FRUIT.get(), 8, 12, 2),
                        createEmeraldForItemsOffer(BWGItems.GREEN_APPLE.get(), 16, 12, 2),
                        createEmeraldForItemsOffer(BWGBlocks.ALOE_VERA.get(), 16, 12, 2)
                ),
                3, ImmutableList.of(
                        createEmeraldForItemsOffer(BWGItems.YUCCA_FRUIT.get(), 8, 12, 2),
                        createEmeraldForItemsOffer(BWGBlocks.PALE_PUMPKIN.get(), 8, 12, 2)
                )
        )));
        TRADES.put(VillagerProfession.MASON, toIntMap(ImmutableMap.of(
                3, ImmutableList.of(
                        createEmeraldForItemsOffer(BWGBlocks.ROCKY_STONE_SET.getBase(), 16, 12, 20),
                        createItemsForEmeraldsOffer(BWGBlocks.ROCKY_STONE_SET.getBase(), 1, 8, 12, 10, 0.05f),
                        createEmeraldForItemsOffer(BWGBlocks.MOSSY_STONE_SET.getBase(), 16, 12, 20),
                        createItemsForEmeraldsOffer(BWGBlocks.MOSSY_STONE_SET.getBase(), 1, 8, 12, 10, 0.05f)
                ),
                4, ImmutableList.of(
                        createEmeraldForItemsOffer(BWGBlocks.DACITE_SET.getBase(), 16, 12, 30),
                        createItemsForEmeraldsOffer(BWGBlocks.DACITE_SET.getBase(), 1, 8, 12, 15, 0.05f),
                        createEmeraldForItemsOffer(BWGBlocks.WHITE_DACITE_SET.getBase(), 16, 12, 30),
                        createItemsForEmeraldsOffer(BWGBlocks.WHITE_DACITE_SET.getBase(), 1, 8, 12, 15, 0.05f),
                        createEmeraldForItemsOffer(BWGBlocks.RED_ROCK_SET.getBase(), 16, 12, 30),
                        createItemsForEmeraldsOffer(BWGBlocks.RED_ROCK_SET.getBase(), 1, 8, 12, 15, 0.05f)
                )
        )));
        TRADES.put(VillagerProfession.CARTOGRAPHER, toIntMap(ImmutableMap.of(
                2, ImmutableList.of(
                        new VillagerTrades.TreasureMapForEmeralds(12, BWGStructureTags.LONELY_CABIN, "filled_map.lonely_cabin", BWGMapDecorationTypes.LONELY_CABIN.get(), 12, 10),
                        new VillagerTrades.TreasureMapForEmeralds(12, BWGStructureTags.ERODED_FORTRESS, "filled_map.eroded_fortress", BWGMapDecorationTypes.ERODED_FORTRESS.get(), 12, 10)
                ),
                3, ImmutableList.of(
                        new VillagerTrades.TreasureMapForEmeralds(
                                12, BWGStructureTags.BOG_TRIALS, "filled_map.bog_trial", BWGMapDecorationTypes.BOG_TRIAL.get(), 12, 10
                        )
                )
        )));
    }

    public static final Int2ObjectMap<List<VillagerTrades.ItemListing>> WANDERING_TRADER_TRADES = new Int2ObjectOpenHashMap<>();

    public static void makeWanderingTrades() {
        List<VillagerTrades.ItemListing> level1Items = new ArrayList<>();
        BWGWood.WOOD.stream().filter(item -> item.get() instanceof SaplingBlock).forEach(item ->
                level1Items.add(createItemsForEmeraldsOffer(item.get(), 5, 1, 8, 1, 0.05f)));
        BWGSandSet.getSandSets().forEach(bwgSandSet -> level1Items.add(
                createItemsForEmeraldsOffer(bwgSandSet.getSand(), 1, 8, 8, 1, 0.05f)));
        BWGBlocks.BLOCKS.stream().filter(block -> block.get() instanceof FlowerBlock).forEach(block ->
                level1Items.add(createItemsForEmeraldsOffer(block.get(), 1, 1, 13, 1, 0.05f)));
        level1Items.add(createItemsForEmeraldsOffer(BWGItems.TINY_LILY_PADS.get(), 1, 2, 5, 1, 0.05f));
        level1Items.add(createItemsForEmeraldsOffer(BWGItems.FLOWERING_TINY_LILY_PADS.get(), 1, 2, 5, 1, 0.05f));
        level1Items.add(createItemsForEmeraldsOffer(BWGBlocks.WEEPING_MILKCAP.get(), 1, 1, 12, 1, 0.05f));
        level1Items.add(createItemsForEmeraldsOffer(BWGBlocks.GREEN_MUSHROOM.get(), 1, 1, 12, 1, 0.05f));
        level1Items.add(createItemsForEmeraldsOffer(BWGBlocks.WOOD_BLEWIT.get(), 1, 1, 12, 1, 0.05f));
        WANDERING_TRADER_TRADES.put(1, level1Items);
    }

    private static VillagerTrades.ItemListing createEmeraldForItemsOffer(ItemLike item, int cost, int maxUses, int villagerXp) {
        return new VillagerTrades.EmeraldForItems(item.asItem(), cost, maxUses, villagerXp);
    }

    private static VillagerTrades.ItemListing createItemsForEmeraldsOffer(ItemLike item, int emeraldCost, int numberOfItems, int maxUses, int villagerXp, float priceMultiplier) {
        return new VillagerTrades.ItemsForEmeralds(item.asItem(), emeraldCost, numberOfItems, maxUses, villagerXp, priceMultiplier);
    }

    private static Int2ObjectMap<List<VillagerTrades.ItemListing>> toIntMap(ImmutableMap<Integer, List<VillagerTrades.ItemListing>> map) {
        return new Int2ObjectOpenHashMap<>(map);
    }
}
