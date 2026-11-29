package gg.codie.spritecaster.texturepacks;

import gg.codie.spritecaster.SpriteAtlas;
import gg.codie.spritecaster.SpriteAtlasBuilder;
import gg.codie.spritecaster.resourcepacks.ResourcePackStack;
import gg.codie.spritecaster.resources.textures.ResourcePackTexture;
import gg.codie.spritecaster.utils.BufferedImageUtils;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Beta173TexturePackBuilder extends AbstractTexturePackBuilder {
    SpriteAtlas terrainAtlas;
    SpriteAtlas itemAtlas;
    SpriteAtlas particleAtlas;
    SpriteAtlas paintingsAtlas;

    protected SpriteAtlas createTerrain() {
        // Old versions animate tiles by writing 16 x 16 pixels into this atlas, so tiles can't be smaller.
        return new SpriteAtlasBuilder()
                .setMinimumSpriteSize(16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.GRASS_TOP), 1, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.STONE), 1, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.DIRT), 1, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.GRASS_SIDE), 1, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOODEN_PLANKS), 1, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.STONE_SLAB_SIDE), 1, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.STONE_SLAB_TOP), 1, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BRICKS), 1, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.TNT_SIDE), 1, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.TNT_TOP), 1, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.TNT_BOTTOM), 1, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.COBWEB), 1, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.RED_FLOWER), 1, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.YELLOW_FLOWER), 1, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SAPLING), 1, 16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.COBBLESTONE), 2, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BEDROCK), 2, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SAND), 2, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.GRAVEL), 2, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LOG_SIDE), 2, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LOG_TOP), 2, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BLOCK_OF_IRON), 2, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BLOCK_OF_GOLD), 2, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BLOCK_OF_DIAMOND), 2, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CHEST_TOP), 2, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CHEST_SIDE), 2, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CHEST_FRONT), 2, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.RED_MUSHROOM), 2, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BROWN_MUSHROOM), 2, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.ORE_GOLD), 3, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.ORE_IRON), 3, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.ORE_COAL), 3, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BOOKSHELF), 3, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.MOSSY_COBBLESTONE), 3, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.OBSIDIAN), 3, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.GRASS_SIDE_OVERLAY), 3, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.TALL_GRASS), 3, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.GRASS_TOP_SNOWY), 3, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.DOUBLE_CHEST_FRONT_LEFT), 3, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.DOUBLE_CHEST_FRONT_RIGHT), 3, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CRAFTING_TABLE_TOP), 3, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.FURNACE_FRONT), 3, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.FURNACE_SIDE), 3, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.DISPENSER_FRONT), 3, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SPONGE), 4, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.GLASS), 4, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.ORE_DIAMOND), 4, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.ORE_REDSTONE), 4, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LEAVES_FANCY), 4, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LEAVES_FAST), 4, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.DEADBUSH), 4, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.FERN), 4, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.DOUBLE_CHEST_BACK_LEFT), 4, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.DOUBLE_CHEST_BACK_RIGHT), 4, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CRAFTING_TABLE_SIDE_SCISSORS), 4, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CRAFTING_TABLE_SIDE_SAW), 4, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.FURNACE_BURNING), 4, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.FURNACE_TOP), 4, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SPRUCE_SAPLING), 4, 16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_WHITE), 5, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.MOB_SPAWNER), 5, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SNOW), 5, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.ICE), 5, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.GRASS_SIDE_SNOWY), 5, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CACTUS_TOP), 5, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CACTUS_SIDE), 5, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CACTUS_BOTTOM), 5, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CLAY), 5, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SUGAR_CANE_BLOCK), 5, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.NOTEBLOCK), 5, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.JUKEBOX_TOP), 5, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BIRCH_SAPLING), 5, 16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.TORCH), 6, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOODEN_DOOR_TOP), 6, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.IRON_DOOR_TOP), 6, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LADDER), 6, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.TRAPDOOR), 6, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.FARMLAND_WET), 6, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.FARMLAND_DRY), 6, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WHEAT_0), 6, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WHEAT_1), 6, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WHEAT_2), 6, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WHEAT_3), 6, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WHEAT_4), 6, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WHEAT_5), 6, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WHEAT_6), 6, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WHEAT_7), 6, 16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LEVER), 7, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOODEN_DOOR_BOTTOM), 7, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.IRON_DOOR_BOTTOM), 7, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.REDSTONE_TORCH_ON), 7, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.PUMPKIN_TOP), 7, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.NETHERRACK), 7, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SOUL_SAND), 7, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.GLOWSTONE), 7, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.PISTON_HEAD_STICKY), 7, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.PISTON_HEAD), 7, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.PISTON_SIDE), 7, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.PISTON_BACK), 7, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.PISTON_FRONT), 7, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.RAIL_CORNER), 8, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_BLACK), 8, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_DARK_GREY), 8, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.REDSTONE_TORCH_OFF), 8, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LOG_SPRUCE), 8, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LOG_BIRCH), 8, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.PUMPKIN_SIDE), 8, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.PUMPKIN_FRONT), 8, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.PUMPKIN_FRONT_LIT), 8, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CAKE_TOP), 8, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CAKE_SIDE), 8, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CAKE_SIDE_EATEN), 8, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.CAKE_BOTTOM), 8, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.RAIL), 9, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_RED), 9, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_PINK), 9, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.REDSTONE_REPEATER_OFF), 9, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LEAVES_FANCY_SPRUCE), 9, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.LEAVES_FAST_SPRUCE), 9, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BED_LOWER_TOP), 9, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BED_UPPER_TOP), 9, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BLOCK_OF_LAPIS), 10, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_DARK_GREEN), 10, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_LIME), 10, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.REDSTONE_REPEATER_ON), 10, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BED_FRONT), 10, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BED_LOWER_SIDE), 10, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BED_UPPER_SIDE), 10, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BED_BACK), 10, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.ORE_LAPIS), 11, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_BROWN), 11, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_YELLOW), 11, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.RAIL_POWERED_OFF), 11, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.REDSTONE_CROSS), 11, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.REDSTONE_LINE), 11, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SANDSTONE_TOP), 12, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_DARK_BLUE), 12, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_LIGHT_BLUE), 12, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.RAIL_POWERED_ON), 12, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SANDSTONE_SIDE), 13, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_PURPLE), 13, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_MAGENTA), 13, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.RAIL_DETECTOR), 13, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.SANDSTONE_BOTTOM), 14, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_TEAL), 14, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_ORANGE), 14, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.WOOL_LIGHT_GREY), 15, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_0), 16, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_1), 16, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_2), 16, 3) // Electric Boogaloo
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_3), 16, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_4), 16, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_5), 16, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_6), 16, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_7), 16, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_8), 16, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Block.BREAKING_9), 16, 10)
                .build();
    }

    private SpriteAtlas createItems() {
        // Old versions animate tiles by writing 16 x 16 pixels into this atlas, so tiles can't be smaller.
        return new SpriteAtlasBuilder()
                .setMinimumSpriteSize(16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HELMET_CLOTH), 1, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HELMET_CHAIN), 1, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HELMET_IRON), 1, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HELMET_DIAMOND), 1, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HELMET_GOLD), 1, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.FLINT_AND_STEEL), 1, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.FLINT), 1, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.COAL), 1, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.STRING), 1, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.WHEAT_SEEDS), 1, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.APPLE), 1, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.GAPPLE), 1, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.EGG), 1, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SUGAR), 1, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SNOWBALL), 1, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HELMET_INVENTORY), 1, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.CHEST_CLOTH), 2, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.CHEST_CHAIN), 2, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.CHEST_IRON), 2, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.CHEST_DIAMOND), 2, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.CHEST_GOLD), 2, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOW), 2, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BRICK), 2, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.INGOT_IRON), 2, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.FEATHER), 2, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.WHEAT), 2, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.PAINTING), 2, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SUGAR_CANE), 2, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BONE), 2, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.CAKE), 2, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SLIMEBALL), 2, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.CHEST_INVENTORY), 2, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.LEGS_CLOTH), 3, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.LEGS_CHAIN), 3, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.LEGS_IRON), 3, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.LEGS_DIAMOND), 3, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.LEGS_GOLD), 3, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.ARROW), 3, 6)
//                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.QUIVER), 3, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.INGOT_GOLD), 3, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.GUNPOWDER), 3, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BREAD), 3, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SIGN), 3, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DOOR_WOODEN), 3, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DOOR_IRON), 3, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BED), 3, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.LEGS_INVENTORY), 3, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOOTS_CLOTH), 4, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOOTS_CHAIN), 4, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOOTS_IRON), 4, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOOTS_DIAMOND), 4, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOOTS_GOLD), 4, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.STICK), 4, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.COMPASS_BASE), 4, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DIAMOND), 4, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.REDSTONE), 4, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.CLAY_BALL), 4, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.PAPER), 4, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOOK), 4, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.MAP), 4, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOOTS_INVENTORY), 4, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SWORD_WOOD), 5, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SWORD_STONE), 5, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SWORD_IRON), 5, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SWORD_DIAMOND), 5, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SWORD_GOLD), 5, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.FISHING_ROD), 5, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.CLOCK_BASE), 5, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOWL), 5, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.MUSHROOM_SOUP), 5, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.GLOWSTONE_DUST), 5, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BUCKET), 5, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BUCKET_WATER), 5, 12)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BUCKET_LAVA), 5, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BUCKET_MILK), 5, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.INK_SAC), 5, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_GREY), 5, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SHOVEL_WOOD), 6, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SHOVEL_STONE), 6, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SHOVEL_IRON), 6, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SHOVEL_DIAMOND), 6, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SHOVEL_GOLD), 6, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.FISHING_ROD_THROWN), 6, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.REDSTONE_REPEATER), 6, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.PORKCHOP), 6, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.COOKED_PORKCHOP), 6, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.FISH), 6, 10)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.COOKED_FISH), 6, 11)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.COOKIE), 6, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SHEARS), 6, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_RED), 6, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_PINK), 6, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.PICKAXE_WOOD), 7, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.PICKAXE_STONE), 7, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.PICKAXE_IRON), 7, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.PICKAXE_DIAMOND), 7, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.PICKAXE_GOLD), 7, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.LEATHER), 7, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.SADDLE), 7, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_DARK_GREEN), 7, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_LIME), 7, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.AXE_WOODEN), 8, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.AXE_STONE), 8, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.AXE_IRON), 8, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.AXE_DIAMOND), 8, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.AXE_GOLD), 8, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_BROWN), 8, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_YELLOW), 8, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HOE_WOODEN), 9, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HOE_STONE), 9, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HOE_IRON), 9, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HOE_DIAMOND), 9, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.HOE_GOLD), 9, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.MINECART), 9, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BOAT), 9, 9)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_DARK_BLUE), 9, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_LIGHT_BLUE), 9, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.MINECART_CHEST), 10, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_PURPLE), 10, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_MAGENTA), 10, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.MINECART_FURNACE), 11, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_TEAL), 11, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_ORANGE), 11, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.DYE_LIGHT_GREY), 12, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.BONE_MEAL), 12, 16)

                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.RECORD_13), 16, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Item.RECORD_CAT), 16, 2)

                .build();

    }

    private SpriteAtlas createParticles() {
        return new SpriteAtlasBuilder()
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.GENERIC_0), 1, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.GENERIC_1), 1, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.GENERIC_2), 1, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.GENERIC_3), 1, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.GENERIC_4), 1, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.GENERIC_5), 1, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.GENERIC_6), 1, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.GENERIC_7), 1, 8)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.OLD_SPLASH_0), 2, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.OLD_SPLASH_1), 2, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.SPLASH_0), 2, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.SPLASH_1), 2, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.SPLASH_2), 2, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.SPLASH_3), 2, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.BUBBLE), 3, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.FISHING_HOOK), 3, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.FLAME), 4, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.LAVA), 4, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.NOTE), 5, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Particle.HEART), 6, 1)
                .build();
    }

    private SpriteAtlas createPaintings() {
        return new SpriteAtlasBuilder()
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.KEBAB), 1, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.AZTEC), 1, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.ALBAN), 1, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.AZTEC2), 1, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BOMB), 1, 5)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.PLANT), 1, 6)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.WASTELAND), 1, 7)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 1, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 1, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 1, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 1, 16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 2, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 2, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 2, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 2, 16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.POOL), 3, 1, 2, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.COURBET), 3, 3, 2, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.SEA), 3, 5, 2, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.SUNSET), 3, 7, 2, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.CREEBET), 3, 9, 2, 1)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 3, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 3, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 3, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 3, 16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 4, 13)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 4, 14)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 4, 15)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BACK), 4, 16)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.WANDERER), 5, 1, 1, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.GRAHAM), 5, 2, 1, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.SKELETON), 5, 13, 4, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.FIGHTERS), 7, 1, 4, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.DONKEY_KONG), 8, 13, 4, 3)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.MATCH), 9, 1, 2, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BUST), 9, 3, 2, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.STAGE), 9, 5, 2, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.VOID), 9, 7, 2, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.SKULL_AND_ROSES), 9, 9, 2, 2)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.POINTER), 13, 1, 4, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.PIGSCENE), 13, 5, 4, 4)
                .registerSprite(resourcePack.getTexture(ResourcePackTexture.Painting.BURNING_SKULL), 13, 9, 4, 4)
                .build();
    }

    private SpriteAtlas createCompass() {
        SpriteAtlasBuilder builder = new SpriteAtlasBuilder()
                .setColCount(1)
                .setRowCount(32);

        for (int i = 0; i < 32; i++) {
            builder.registerSprite(resourcePack.getTexture("assets/minecraft/textures/item/compass_" + String.format("%02d", i)  + ".png"), i + 1, 1);
        }

        return builder.build();
    }

    private SpriteAtlas createClock() {
        SpriteAtlasBuilder builder = new SpriteAtlasBuilder()
                .setColCount(1)
                .setRowCount(64);

        for (int i = 0; i < 64; i++) {
            builder.registerSprite(resourcePack.getTexture("assets/minecraft/textures/item/clock_" + String.format("%02d", i)  + ".png"), i + 1, 1);
        }

        return builder.build();
    }

    public Beta173TexturePackBuilder(ResourcePackStack resourcePack) {
        super(resourcePack);

        terrainAtlas = createTerrain();
        itemAtlas = createItems();
        particleAtlas = createParticles();
        paintingsAtlas = createPaintings();

        BufferedImage waterStill = resourcePack.getTexture(ResourcePackTexture.Block.WATER_STILL);

        BufferedImage terrain = terrainAtlas.getImage();
        BufferedImage items = itemAtlas.getImage();
        BufferedImage particles = particleAtlas.getImage();
        BufferedImage paintings = paintingsAtlas.getImage();
        // MCPatcher draws animation frames into terrain tiles, so they must match the terrain tile size.
        int tileSize = terrain.getWidth() / 16;

        addTexture(TexturePackTexture.TERRAIN, terrain);
        addTexture(TexturePackTexture.ITEMS, items);
        addTexture(TexturePackTexture.CLOCK, createClock().getImage());
        addTexture(TexturePackTexture.COMPASS, createCompass().getImage());
        
        addTexture(TexturePackTexture.SHADOW, resourcePack.getTexture(ResourcePackTexture.SHADOW));
        addTexture(TexturePackTexture.GUI_WIDGETS, resourcePack.getTexture(ResourcePackTexture.Gui.WIDGETS));
        addTexture(TexturePackTexture.GUI_INVENTORY, resourcePack.getTexture(ResourcePackTexture.Gui.INVENTORY));
        addTexture(TexturePackTexture.GUI_BACKGROUND, resourcePack.getTexture(ResourcePackTexture.Block.DIRT));
        addTexture(TexturePackTexture.FIRE_0, matchTileSize(resourcePack.getTexture(ResourcePackTexture.Block.FIRE_0), tileSize));
        addTexture(TexturePackTexture.FIRE_1, matchTileSize(resourcePack.getTexture(ResourcePackTexture.Block.FIRE_1), tileSize));
        addTexture(TexturePackTexture.WATER_STILL, matchTileSize(resourcePack.getTexture(ResourcePackTexture.Block.WATER_STILL), tileSize));
        addTexture(TexturePackTexture.WATER_FLOWING, matchTileSize(resourcePack.getTexture(ResourcePackTexture.Block.WATER_FLOWING), tileSize));
        addTexture(TexturePackTexture.LAVA_STILL, matchTileSize(resourcePack.getTexture(ResourcePackTexture.Block.LAVA_STILL), tileSize));
        addTexture(TexturePackTexture.LAVA_FLOWING, matchTileSize(resourcePack.getTexture(ResourcePackTexture.Block.LAVA_FLOWING), tileSize));
        addTexture(TexturePackTexture.PORTAL, matchTileSize(resourcePack.getTexture(ResourcePackTexture.Block.PORTAL), tileSize));
        addTexture(TexturePackTexture.GRASS_COLOR, colorMap(resourcePack.getTexture(ResourcePackTexture.GRASS_COLOR)));
        addTexture(TexturePackTexture.FOLIAGE_COLOR, colorMap(resourcePack.getTexture(ResourcePackTexture.FOLIAGE_COLOR)));
        addTexture(TexturePackTexture.FONT, font(resourcePack.getTexture(ResourcePackTexture.FONT)));
        addTexture(TexturePackTexture.CHAINMAIL_ARMOUR_LOWER, resourcePack.getTexture(ResourcePackTexture.Armour.CHAIN_LOWER));
        addTexture(TexturePackTexture.CHAINMAIL_ARMOUR_UPPER, resourcePack.getTexture(ResourcePackTexture.Armour.CHAIN_UPPER));
        addTexture(TexturePackTexture.CLOTH_ARMOUR_LOWER, resourcePack.getTexture(ResourcePackTexture.Armour.LEATHER_LOWER));
        addTexture(TexturePackTexture.CLOTH_ARMOUR_UPPER, resourcePack.getTexture(ResourcePackTexture.Armour.LEATHER_UPPER));
        addTexture(TexturePackTexture.DIAMOND_ARMOUR_LOWER, resourcePack.getTexture(ResourcePackTexture.Armour.DIAMOND_LOWER));
        addTexture(TexturePackTexture.DIAMOND_ARMOUR_UPPER, resourcePack.getTexture(ResourcePackTexture.Armour.DIAMOND_UPPER));
        addTexture(TexturePackTexture.GOLDEN_ARMOUR_UPPER, resourcePack.getTexture(ResourcePackTexture.Armour.GOLD_UPPER));
        addTexture(TexturePackTexture.GOLDEN_ARMOUR_LOWER, resourcePack.getTexture(ResourcePackTexture.Armour.GOLD_LOWER));
        addTexture(TexturePackTexture.IRON_ARMOUR_UPPER, resourcePack.getTexture(ResourcePackTexture.Armour.IRON_UPPER));
        addTexture(TexturePackTexture.IRON_ARMOUR_LOWER, resourcePack.getTexture(ResourcePackTexture.Armour.IRON_LOWER));
        addTexture(TexturePackTexture.CLOUDS, resourcePack.getTexture(ResourcePackTexture.ENVIRONMENT_CLOUDS));
        addTexture(TexturePackTexture.OLD_CLOUDS, resourcePack.getTexture(ResourcePackTexture.ENVIRONMENT_CLOUDS));
        addTexture(TexturePackTexture.RAIN, resourcePack.getTexture(ResourcePackTexture.ENVIRONMENT_RAIN));
        addTexture(TexturePackTexture.OLD_RAIN, resourcePack.getTexture(ResourcePackTexture.ENVIRONMENT_RAIN));
        addTexture(TexturePackTexture.SNOW, resourcePack.getTexture(ResourcePackTexture.ENVIRONMENT_SNOW));
        addTexture(TexturePackTexture.GUI_CONTAINER, guiBackground(ResourcePackTexture.Gui.CONTAINER, 176, 222));
        addTexture(TexturePackTexture.GUI_CRAFTING, guiBackground(ResourcePackTexture.Gui.CRAFTING, 176, 166));
        addTexture(TexturePackTexture.GUI_FURNACE, oldFurnace());
        addTexture(TexturePackTexture.GUI_LOGO, resourcePack.getTexture(ResourcePackTexture.Gui.LOGO));
//        addTexture(TexturePackTexture.GUI_PARTICLES, resourcePack.getTexture(ResourcePackTexture))
//        addTexture(TexturePackTexture.GUI_SLOT, resourcePack)
        addTexture(TexturePackTexture.MAP_BG, resourcePack.getTexture(ResourcePackTexture.MAP_BACKGROUND));
        addTexture(TexturePackTexture.MAP_ICONS, resourcePack.getTexture(ResourcePackTexture.MAP_ICONS));
        addTexture(TexturePackTexture.GUI_DISPENSER, guiBackground(ResourcePackTexture.Gui.TRAP, 176, 166));
        addTexture(TexturePackTexture.GUI_ICONS, flipArmourIcons(resourcePack.getTexture(ResourcePackTexture.Gui.ICONS)));
        addTexture(TexturePackTexture.UNKNOWN_PACK, resourcePack.getTexture(ResourcePackTexture.Gui.UNKNOWN_PACK));
        addTexture(TexturePackTexture.ITEM_ARROWS, resourcePack.getTexture(ResourcePackTexture.ITEM_ARROWS));
        addTexture(TexturePackTexture.ITEM_BOAT, oldBoat(resourcePack.getTexture(ResourcePackTexture.ITEM_BOAT)));
        addTexture(TexturePackTexture.ITEM_CART, resourcePack.getTexture(ResourcePackTexture.ITEM_CART));
        addTexture(TexturePackTexture.ITEM_SIGN, resourcePack.getTexture(ResourcePackTexture.ITEM_SIGN));
        addTexture(TexturePackTexture.PUMPKIN_BLUR, resourcePack.getTexture(ResourcePackTexture.PUMPKIN_BLUR));
        addTexture(TexturePackTexture.VIGNETTE, resourcePack.getTexture(ResourcePackTexture.VIGNETTE));
        addTexture(TexturePackTexture.WATER_BLUR, waterStill.getSubimage(0, 0, waterStill.getWidth(), waterStill.getWidth()));
        addTexture(TexturePackTexture.SHEEP, resourcePack.getTexture(ResourcePackTexture.Mob.SHEEP));
        addTexture(TexturePackTexture.CHICKEN, resourcePack.getTexture(ResourcePackTexture.Mob.CHICKEN));
        addTexture(TexturePackTexture.ZOMBIE, resourcePack.getTexture(ResourcePackTexture.Mob.ZOMBIE));
        addTexture(TexturePackTexture.WOLF, resourcePack.getTexture(ResourcePackTexture.Mob.WOLF));
        addTexture(TexturePackTexture.DOGGY, resourcePack.getTexture(ResourcePackTexture.Mob.DOGGY));
        addTexture(TexturePackTexture.WOLF_ANGRY, resourcePack.getTexture(ResourcePackTexture.Mob.WOLF_ANGRY));
        addTexture(TexturePackTexture.SQUID, resourcePack.getTexture(ResourcePackTexture.Mob.SQUID));
        addTexture(TexturePackTexture.SPIDER, resourcePack.getTexture(ResourcePackTexture.Mob.SPIDER));
        addTexture(TexturePackTexture.SPIDER_EYES, resourcePack.getTexture(ResourcePackTexture.Mob.SPIDER_EYES));
        addTexture(TexturePackTexture.SLIME, resourcePack.getTexture(ResourcePackTexture.Mob.SLIME));
        addTexture(TexturePackTexture.SKELETON, resourcePack.getTexture(ResourcePackTexture.Mob.SKELETON));
        addTexture(TexturePackTexture.PIGZOMBIE, resourcePack.getTexture(ResourcePackTexture.Mob.PIGZOMBIE));
        addTexture(TexturePackTexture.PIG, resourcePack.getTexture(ResourcePackTexture.Mob.PIG));
        addTexture(TexturePackTexture.PIG_SADDLE, resourcePack.getTexture(ResourcePackTexture.Mob.PIG_SADDLE));
        addTexture(TexturePackTexture.COW, resourcePack.getTexture(ResourcePackTexture.Mob.COW));
        addTexture(TexturePackTexture.CREEPER_CHARGE, resourcePack.getTexture(ResourcePackTexture.Mob.CREEPER_CHARGE));
        addTexture(TexturePackTexture.CREEPER, resourcePack.getTexture(ResourcePackTexture.Mob.CREEPER));
        addTexture(TexturePackTexture.GHAST_FIRE, resourcePack.getTexture(ResourcePackTexture.Mob.GHAST_FIRE));
        addTexture(TexturePackTexture.GHAST, resourcePack.getTexture(ResourcePackTexture.Mob.GHAST));

        addTexture(TexturePackTexture.SHEEP_FUR, resourcePack.getTexture(ResourcePackTexture.Mob.SHEEP_FUR));
        addTexture(TexturePackTexture.MCLOGO, resourcePack.getTexture(ResourcePackTexture.Gui.LOGO));
        addTexture(TexturePackTexture.MOON, resourcePack.getTexture(ResourcePackTexture.ENVIRONMENT_MOON_PHASES));
        addTexture(TexturePackTexture.SUN, resourcePack.getTexture(ResourcePackTexture.ENVIRONMENT_SUN));
        addTexture(TexturePackTexture.PARTICLES, particles);
        addTexture(TexturePackTexture.GUI_PARTICLES, particles);
        addTexture(TexturePackTexture.PAINTINGS, paintings);

        addTexture(TexturePackTexture.WATER, waterStill.getSubimage(0, 0, waterStill.getWidth(), waterStill.getWidth()));
        addTexture(TexturePackTexture.ROCK, resourcePack.getTexture(ResourcePackTexture.Block.STONE));
        addTexture(TexturePackTexture.GRASS, tintGrassGreen(resourcePack.getTexture(ResourcePackTexture.Block.GRASS_TOP)));
        addTexture(TexturePackTexture.DIRT, resourcePack.getTexture(ResourcePackTexture.Block.DIRT));

        addFile(TexturePackFile.WATER_FLOWING_MCMETA, resourcePack.getFile("assets/minecraft/textures/block/water_flow.png.mcmeta"));
        addFile(TexturePackFile.WATER_STILL_MCMETA, resourcePack.getFile("assets/minecraft/textures/block/water_still.png.mcmeta"));
        addFile(TexturePackFile.LAVA_FLOWING_MCMETA, resourcePack.getFile("assets/minecraft/textures/block/lava_flow.png.mcmeta"));
        addFile(TexturePackFile.LAVA_STILL_MCMETA, resourcePack.getFile("assets/minecraft/textures/block/lava_still.png.mcmeta"));
        addFile(TexturePackFile.PORTAL_MCMETA, resourcePack.getFile("assets/minecraft/textures/block/nether_portal.png.mcmeta"));
        addFile(TexturePackFile.FIRE_0, resourcePack.getFile("assets/minecraft/textures/block/fire_0.png.mcmeta"));
        addFile(TexturePackFile.FIRE_1, resourcePack.getFile("assets/minecraft/textures/block/fire_1.png.mcmeta"));
        addFile(TexturePackFile.GEAR_CLOCKWISE_MCMETA, resourcePack.getFile("assets/minecraft/spritecaster/block/gear_clockwise.png.mcmeta"));
        addFile(TexturePackFile.GEAR_COUNTER_CLOCKWISE_MCMETA, resourcePack.getFile("assets/minecraft/spritecaster/block/gear_counter_clockwise.png.mcmeta"));
    }

    // Old versions draw GUI backgrounds from a 256 x 256 texture, using only the top left usedWidth x usedHeight.
    // Some packs (Faithless, for example) draw bigger GUIs with core shaders, which old versions can't do. Their
    // textures would show cut off or stretched, so use the default texture instead.
    private BufferedImage guiBackground(ResourcePackTexture.Gui texture, int usedWidth, int usedHeight) {
        BufferedImage image = resourcePack.getTexture(texture);
        if (image == null || fitsOldGui(image, usedWidth, usedHeight)) return image;
        System.out.println("Using the default " + texture.name() + " texture: the pack's doesn't fit old versions' GUI.");
        return resourcePack.getDefaultTexture(texture);
    }

    // Old versions draw the furnace's flame from furnace.png at (176, 0) and its arrow at (176, 14). Since 1.20.2
    // they are separate sprites and that part of furnace.png is empty, so put them back.
    private BufferedImage oldFurnace() {
        BufferedImage furnace = resourcePack.getTexture(ResourcePackTexture.Gui.FURNACE);
        if (furnace == null) return null;
        boolean packFurnace = fitsOldGui(furnace, 200, 166);
        if (!packFurnace) {
            System.out.println("Using the default FURNACE texture: the pack's doesn't fit old versions' GUI.");
            furnace = resourcePack.getDefaultTexture(ResourcePackTexture.Gui.FURNACE);
            if (furnace == null) return null;
        }

        double scale = furnace.getWidth() / 256.0;
        int x = (int) Math.round(176 * scale);
        if (hasVisiblePixels(furnace, x, 0, (int) Math.round(24 * scale), (int) Math.round(31 * scale))) return furnace;

        // With the default furnace, use the default sprites too, so they match it.
        BufferedImage flame = furnaceSprite(ResourcePackTexture.Gui.FURNACE_LIT_PROGRESS, 14, 14, packFurnace);
        BufferedImage arrow = furnaceSprite(ResourcePackTexture.Gui.FURNACE_BURN_PROGRESS, 24, 16, packFurnace);
        Graphics2D g = furnace.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        if (flame != null) {
            g.drawImage(flame, x, 0, (int) Math.round(14 * scale), (int) Math.round(14 * scale), null);
        }
        if (arrow != null) {
            g.drawImage(arrow, x, (int) Math.round(14 * scale), (int) Math.round(24 * scale), (int) Math.round(16 * scale), null);
        }
        g.dispose();
        return furnace;
    }

    // The pack's sprite, or the default one if the pack has none or its sprite isn't width x height in shape
    // (an animation strip, for example).
    private BufferedImage furnaceSprite(ResourcePackTexture.Gui texture, int width, int height, boolean fromPack) {
        BufferedImage sprite = fromPack ? resourcePack.getTexture(texture) : null;
        if (sprite == null || sprite.getWidth() * height != sprite.getHeight() * width) {
            sprite = resourcePack.getDefaultTexture(texture);
        }
        return sprite;
    }

    private static boolean hasVisiblePixels(BufferedImage image, int x, int y, int width, int height) {
        for (int py = y; py < Math.min(y + height, image.getHeight()); py++) {
            for (int px = x; px < Math.min(x + width, image.getWidth()); px++) {
                if ((image.getRGB(px, py) >>> 24) != 0) return true;
            }
        }
        return false;
    }

    // Square, and the background ends at the edge of the area old versions draw: nothing visible in the column just
    // right of it or the row just below it. Other sprites elsewhere on the texture, like the recipe book button
    // older crafting tables have below the background, are fine.
    private static boolean fitsOldGui(BufferedImage image, int usedWidth, int usedHeight) {
        if (image.getWidth() != image.getHeight()) return false;
        double scale = image.getWidth() / 256.0;
        int right = (int) Math.round(usedWidth * scale);
        int below = (int) Math.round(usedHeight * scale);
        for (int y = 0; y < below && right < image.getWidth(); y++) {
            if ((image.getRGB(right, y) >>> 24) != 0) return false;
        }
        for (int x = 0; x < right && below < image.getHeight(); x++) {
            if ((image.getRGB(x, below) >>> 24) != 0) return false;
        }
        return true;
    }

    // Boats before 1.9 are a different model with a 64 x 32 texture: a 24 x 16 x 4 hull bottom, and one
    // 20 x 6 x 2 side whose texture all four sides share. Rebuild it from the faces of the modern 128 x 64 boat.
    private static BufferedImage oldBoat(BufferedImage boat) {
        if (boat == null) return null;
        // Positions are in pixels of the 128 x 64 vanilla boat texture.
        return BufferedImageUtils.atBaseResolution(boat, 128, in -> {
            int scale = in.getWidth() / 128;
            BufferedImage result = new BufferedImage(64 * scale, 32 * scale, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = result.createGraphics();
            // Bottom: modern 28 x 16 x 3 box at (0, 0) to old 24 x 16 x 4 box at (0, 8).
            copyBoxFaces(g, in, scale, new int[] { 0, 0, 28, 16, 3 }, new int[] { 0, 8, 24, 16, 4 });
            // Sides: modern 28 x 6 x 2 side at (0, 35) to old 20 x 6 x 2 side at (0, 0).
            copyBoxFaces(g, in, scale, new int[] { 0, 35, 28, 6, 2 }, new int[] { 0, 0, 20, 6, 2 });
            g.dispose();
            return result;
        });
    }

    // Copies each face of a box texture to the same face of another box texture. Boxes are { u, v, width, height, depth }.
    // Faces are cropped where the target is smaller, and stretched with nearest neighbour where it is bigger.
    private static void copyBoxFaces(Graphics2D g, BufferedImage from, int scale, int[] fromBox, int[] toBox) {
        int[][] fromFaces = boxFaces(fromBox);
        int[][] toFaces = boxFaces(toBox);
        for (int i = 0; i < fromFaces.length; i++) {
            int[] f = fromFaces[i];
            int[] t = toFaces[i];
            BufferedImage face = from.getSubimage(f[0] * scale, f[1] * scale, Math.min(f[2], t[2]) * scale, Math.min(f[3], t[3]) * scale);
            g.drawImage(BufferedImageUtils.resize(face, t[2] * scale, t[3] * scale), t[0] * scale, t[1] * scale, null);
        }
    }

    // Standard box texture layout: { x, y, width, height } of the top, bottom, left, front, right and back faces.
    private static int[][] boxFaces(int[] box) {
        int u = box[0], v = box[1], w = box[2], h = box[3], d = box[4];
        return new int[][] {
                { u + d, v, w, d }, { u + d + w, v, w, d },
                { u, v + d, d, h }, { u + d, v + d, w, h }, { u + d + w, v + d, d, h }, { u + 2 * d + w, v + d, w, h }
        };
    }

    // Old versions draw the armour bar on the right, filling it from right to left, while modern icons
    // are drawn for a bar that fills from left to right. Flip the half and full armour icons horizontally to match.
    private static BufferedImage flipArmourIcons(BufferedImage icons) {
        if (icons == null) return null;
        // Positions are in pixels of the 256 x 256 vanilla icons.png.
        return BufferedImageUtils.atBaseResolution(icons, 256, in -> {
            int scale = in.getWidth() / 256;
            BufferedImage result = new BufferedImage(in.getWidth(), in.getHeight(), BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = result.createGraphics();
            g.drawImage(in, 0, 0, null);
            g.setComposite(AlphaComposite.Src);
            for (int x : new int[] { 25, 34 }) { // half, full
                BufferedImage icon = in.getSubimage(x * scale, 9 * scale, 9 * scale, 9 * scale);
                g.drawImage(BufferedImageUtils.flipHorizontal(icon), x * scale, 9 * scale, null);
            }
            g.dispose();
            return result;
        });
    }

    // Old versions and MineOnline read the font as 8 x 8 pixel glyphs (or whole multiples of that),
    // so it has to be a square multiple of 128 pixels.
    private static BufferedImage font(BufferedImage font) {
        if (font == null) return null;
        int size = Math.max(128, (int) Math.ceil(Math.max(font.getWidth(), font.getHeight()) / 128.0) * 128);
        if (font.getWidth() == size && font.getHeight() == size) return font;
        return BufferedImageUtils.resize(font, size, size);
    }

    // Old versions look up biome colours in a fixed 256 x 256 table.
    private static BufferedImage colorMap(BufferedImage colorMap) {
        if (colorMap == null || (colorMap.getWidth() == 256 && colorMap.getHeight() == 256)) return colorMap;
        return BufferedImageUtils.resize(colorMap, 256, 256);
    }

    // Scales an animation strip so each square frame is tileSize wide, keeping the frame count.
    private static BufferedImage matchTileSize(BufferedImage strip, int tileSize) {
        if (strip == null || strip.getWidth() == tileSize) return strip;
        int frames = Math.max(1, strip.getHeight() / strip.getWidth());
        BufferedImage result = new BufferedImage(tileSize, tileSize * frames, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = result.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g.drawImage(strip, 0, 0, tileSize, tileSize * frames, 0, 0, strip.getWidth(), strip.getWidth() * frames, null);
        g.dispose();
        return result;
    }

    protected BufferedImage tintGrassGreen(BufferedImage master) {
        Color green = Color.decode("#97FF5B");
        if (resourcePack.getTexture(ResourcePackTexture.GRASS_COLOR) != null) {
            green = new Color(resourcePack.getTexture(ResourcePackTexture.GRASS_COLOR).getRGB(0, 0));
        }
        return BufferedImageUtils.tint(master, green);
    }

    @Override
    public String getMinecraftVersion() {
        return "b1.7.3";
    }
}
