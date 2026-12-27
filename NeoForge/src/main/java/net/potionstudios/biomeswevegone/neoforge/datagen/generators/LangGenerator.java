package net.potionstudios.biomeswevegone.neoforge.datagen.generators;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.potionstudios.biomeswevegone.BiomesWeveGone;
import net.potionstudios.biomeswevegone.world.entity.BWGEntityType;
import net.potionstudios.biomeswevegone.world.item.BWGCreativeTabs;
import net.potionstudios.biomeswevegone.world.item.BWGItems;
import net.potionstudios.biomeswevegone.world.item.jukebox.BWGJukeBoxSongs;
import net.potionstudios.biomeswevegone.world.item.boat.BWGBoatItem;
import net.potionstudios.biomeswevegone.world.level.block.BWGBlocks;
import net.potionstudios.biomeswevegone.world.level.block.wood.BWGWood;
import net.potionstudios.biomeswevegone.world.level.levelgen.biome.BWGBiomes;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

/**
 * This class is used to generate the language file for the mod.
 * @see LanguageProvider
 * @author Joseph T. McQuigg
 */
public class LangGenerator extends LanguageProvider {
    public LangGenerator(PackOutput output, String locale) {
        super(output, BiomesWeveGone.MOD_ID, locale);
    }

    @Override
    protected void addTranslations() {
        add("itemGroup." + BWGCreativeTabs.CREATIVE_TAB.location().toLanguageKey(), "Biomes We've Gone");
        add("itemGroup." + BWGCreativeTabs.WOOD_TAB.location().toLanguageKey(), "Biomes We've Gone Wood");
        BWGBlocks.BLOCKS.forEach(block -> add(block.get(), getBlockName(block)));
        BWGItems.ITEMS.forEach(item -> add(item.get(), getItemName(item)));
        add(BWGItems.MUSIC_DISC_PIXIE_CLUB.get(), "Music Disc");
        add("item." + BiomesWeveGone.MOD_ID + ".music_disc_pixie_club.desc", "AOCAWOL - Pixie Club");
        add("jukebox_song." + BWGJukeBoxSongs.PIXIE_CLUB.location().toLanguageKey(), "AOCAWOL - Pixie Club");
        add(BWGItems.MUSIC_DISC_BETTER_DAYS.get(), "Music Disc");
        add("item." + BiomesWeveGone.MOD_ID + ".music_disc_better_days.desc", "AOCAWOL - Better Days");
        add("jukebox_song." + BWGJukeBoxSongs.BETTER_DAYS.location().toLanguageKey(), "AOCAWOL - Better Days");
        BWGWood.WOOD_BLOCK_ITEMS.forEach(wood -> {
            if (!(wood.get() instanceof BWGBoatItem boatItem) || !boatItem.hasChest())
                add(wood.get(), getItemName(wood));
            else add(wood.get(), getItemName(wood).replace("Chest ", "") + " with Chest");
        });
        BWGWood.WOOD.stream().filter(wood -> wood.get() instanceof FlowerPotBlock).forEach(wood -> add(wood.get(), getBlockName(wood)));
        add(BWGEntityType.MAN_O_WAR.get(), "Man O' War");
        add(BWGEntityType.PUMPKIN_WARDEN.get(), "Pumpkin Warden");
        add(BWGEntityType.ODDION.get(), "Oddion");
        add(BWGEntityType.BIZZAR.get(), "Bizzar");
        add(BWGEntityType.BWG_BOAT.get(), "Boat");
        add(BWGEntityType.BWG_CHEST_BOAT.get(), "Boat with Chest");
        add(BWGEntityType.FROST_AMBER_BOTTLE.get(), "Frost Amber Bottle");
        BWGBiomes.BIOME_FACTORIES.forEach((key, factory) -> add("biome." + BiomesWeveGone.MOD_ID + "." + key.location().getPath(), getBiomeName(key)));

        add(advancement("title.root"), "Oh The Biomes We've Gone");
        add(advancement("description.root"), "Launch a world with the Oh The Biomes We've Gone");
        add(advancement("adventure.root.title"), "Adventure");
        add(advancement("adventure.root.description"), "The root of all things BWG adventure");
        add(advancement("adventure.oh_the_biomes_weve_gone.title"), "Oh The Biomes We've Gone");
        add(advancement("adventure.oh_the_biomes_weve_gone.description"), "Explore all of the BWG biomes");
        add(advancement("adventure.inside_quicksand.title"), "I'm Sinking?");
        add(advancement("adventure.inside_quicksand.description"), "Fall into quicksand");
        add(advancement("adventure.little_house_on_the_prairie.title"), "Little House on the Prairie");
        add(advancement("adventure.little_house_on_the_prairie.description"), "Find all the Prairie houses");
        add(advancement("adventure.a_lonely_cabin.title"), "A Lonely Cabin");
        add(advancement("adventure.a_lonely_cabin.description"), "Discover a Lonely Cabin");
        add(advancement("adventure.frozen_ruins.title"), "Frozen Ruins");
        add(advancement("adventure.frozen_ruins.description"), "Discover an Eroded Fortress");
        add(advancement("adventure.frost_amber.title"), "Pretty But Dangerous");
        add(advancement("adventure.frost_amber.description"), "Obtain a Frost Amber Bottle");
        add(advancement("adventure.true_traveler.title"), "True Traveler");
        add(advancement("adventure.true_traveler.description"), "Find all the inhabited BWG Villages");
        add(advancement("adventure.forgotten_fae.title"), "Forgotten Fae");
        add(advancement("adventure.forgotten_fae.description"), "Find a Pixie Club Music Disc");
        add(advancement("adventure.pale_in_comparison.title"), "Pale in Comparison");
        add(advancement("adventure.pale_in_comparison.description"), "So you’ve found a Pale Bog..");
        add(advancement("adventure.witches_road.title"), "Down The Witches Road");
        add(advancement("adventure.witches_road.description"), "In the Pale Bog lies a different kind of challenge.");
        add(advancement("husbandry.root.title"), "Husbandry");
        add(advancement("husbandry.root.description"), "The root of all things BWG husbandry");
        add(advancement("husbandry.granny_smith.title"), "Granny Smith?");
        add(advancement("husbandry.granny_smith.description"), "Obtain a Green Apple from the Skyris Vale");
        add(advancement("husbandry.forager.title"), "Forager");
        add(advancement("husbandry.forager.description"), "Obtain White Puffball Caps");
        add(advancement("husbandry.berrily_alive.title"), "Berrily Alive");
        add(advancement("husbandry.berrily_alive.description"), "Obtain Blueberries");
        add(advancement("husbandry.just_like_grandmas.title"), "Just Like Grandma's");
        add(advancement("husbandry.just_like_grandmas.description"), "Craft both of the BWG pies.");
        add(advancement("husbandry.johnny_appleseed.title"), "Johnny Appleseed");
        add(advancement("husbandry.johnny_appleseed.description"), "Find All 3 Apples");
        add(advancement("husbandry.hot_diggity_not_dog.title"), "Hot Diggity Not Dog");
        add(advancement("husbandry.hot_diggity_not_dog.description"), "Cook a Cattail on a campfire, you might wanna back away...");
        add(advancement("husbandry.forgotten_nostalgia.title"), "Forgotten Nostalgia");
        add(advancement("husbandry.forgotten_nostalgia.description"), "Reminds them of a childhood they never got..");


        add("entity.minecraft.villager.biomeswevegone.forager", "Forager");
        add("entity.minecraft.villager.forager", "Forager");

        add("subtitles.entity.oddion_ambient", "Oddion purrs");
        add("subtitles.entity.oddion_hurt", "Oddion hurts");
        add("subtitles.entity.oddion_death", "Oddion dies");
        add("subtitles.entity.oddion_happy", "Oddion happy purrs");

        add("subtitles.entity.bizzar_ambient", "Bizzar oinks");
        add("subtitles.entity.bizzar_ambient2", "Bizzar oinks");
        add("subtitles.entity.bizzar_hurt", "Bizzar hurts");
        add("subtitles.entity.bizzar_death", "Bizzar dies");
        add("subtitles.entity.bizzar_blizzard_start", "Bizzar blizzard starts");
        add("subtitles.entity.bizzar_blizzard", "Bizzar blizzard");

        add("subtitles.block.soul_fruit_wail", "Soul Fruit wails");

        add(death("inQuicksand"), "%s tried to swim in the desert");
        add(death("cattailExplosion"), "%s got too curious and put a cattail in a campfire");

        add("filled_map.bog_trial", "Bog Trial Explorer Map");
        add("filled_map.lonely_cabin", "Lonely Cabin Explorer Map");
        add("filled_map.eroded_fortress", "Eroded Fortress Explorer Map");
        add("filled_map.aspen_manor", "Aspen Manor Explorer Map");

        add("biomeswevegone.commands.reload.success", "Successfully reloaded all configs");
        add("biomeswevegone.commands.reload.misc.success", "Successfully reloaded misc config");
        add("biomeswevegone.commands.reload.spawn.success", "Successfully reloaded Mob Spawn config");

        add("tooltip.waila.hatch_chance", "Hatch Chance: %s");
    }

    private static String advancement(String key) {
        return "advancements." + BiomesWeveGone.MOD_ID + "." + key;
    }

    private static String death(String key) {
        return "death.attack." + BiomesWeveGone.MOD_ID + "." + key;
    }


    private String getBlockName(Supplier<? extends Block> item) {
        return getId((BuiltInRegistries.BLOCK.getKey(item.get()).getPath()));
    }

    private String getItemName(Supplier<? extends ItemLike> item) {
        return getId(BuiltInRegistries.ITEM.getKey(item.get().asItem()).getPath());
    }

    private String getBiomeName(ResourceKey<Biome> biome) {
        return getId(biome.location().getPath());
    }

    @NotNull
    private String getId(String name) {
        name = name.substring(name.indexOf(":") + 1);  //Removes Mod Tag from front of name
        name = name.replace('_', ' ');
        name = name.substring(0, 1).toUpperCase() + name.substring(1);
        for (int i = 0; i < name.length(); i++)
            if (name.charAt(i) == ' ')
                name = name.substring(0, i + 1) + name.substring(i + 1, i + 2).toUpperCase() + name.substring(i + 2);
        return name;
    }
}
