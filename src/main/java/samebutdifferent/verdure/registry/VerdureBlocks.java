package samebutdifferent.verdure.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SnowyDirtBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import samebutdifferent.verdure.Verdure;
import samebutdifferent.verdure.block.*;

import java.util.function.Supplier;

public class VerdureBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(BuiltInRegistries.BLOCK, Verdure.MOD_ID);
    public static final DeferredRegister<Item> ITEMS = VerdureItems.ITEMS;

    public static final DeferredHolder<Block, Block> PEBBLES = registerBlock("pebbles", () -> new PebblesBlock(BlockBehaviour.Properties.of().noOcclusion().sound(SoundType.STONE).instabreak().noCollission()));
    public static final DeferredHolder<Block, Block> ROCK = registerBlock("rock", () -> new RockBlock(BlockBehaviour.Properties.of().noOcclusion().sound(SoundType.STONE).instabreak().noCollission()));
    public static final DeferredHolder<Block, Block> CLOVER = registerBlock("clover", () -> new CloverBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TALL_GRASS)));
    public static final DeferredHolder<Block, Block> SMOOTH_DIRT = registerBlock("smooth_dirt", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT)));
    public static final DeferredHolder<Block, Block> BROWN_MUSHROOM_SHELF = BLOCKS.register("brown_mushroom_shelf", () -> new MushroomShelfBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).noCollission().instabreak().sound(SoundType.GRASS).lightLevel((state) -> 1)));
    public static final DeferredHolder<Block, Block> RED_MUSHROOM_SHELF = BLOCKS.register("red_mushroom_shelf", () -> new MushroomShelfBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).noCollission().instabreak().sound(SoundType.GRASS)));
    public static final DeferredHolder<Block, Block> DAISIES = registerBlock("daisies", () -> new DaisiesBlock(BlockBehaviour.Properties.of().replaceable().noCollission().instabreak().sound(SoundType.GRASS)));
    public static final DeferredHolder<Block, Block> BLUE_DAISIES = registerBlock("blue_daisies", () -> new DaisiesBlock(BlockBehaviour.Properties.ofFullCopy(DAISIES.get())));
    public static final DeferredHolder<Block, Block> PINK_DAISIES = registerBlock("pink_daisies", () -> new DaisiesBlock(BlockBehaviour.Properties.ofFullCopy(DAISIES.get())));
    public static final DeferredHolder<Block, Block> WILDFLOWERS = registerBlock("wildflowers", () -> new DaisiesBlock(BlockBehaviour.Properties.ofFullCopy(DAISIES.get())));
    public static final DeferredHolder<Block, Block> SLATE = registerBlock("slate", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.DEEPSLATE)));
    public static final DeferredHolder<Block, Block> DRIED_MUD = registerBlock("dried_mud", () -> new DriedMudBlock(BlockBehaviour.Properties.of().strength(0.8F).sound(SoundType.GRAVEL)));
    public static final DeferredHolder<Block, Block> HOLLOW_LOG = registerBlock("hollow_log", () -> new HollowLogBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0F).sound(SoundType.WOOD)));
    public static final DeferredHolder<Block, Block> HANGING_MOSS = registerBlock("hanging_moss", () -> new HangingMossBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).replaceable().noCollission().instabreak().sound(SoundType.MOSS).offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final DeferredHolder<Block, Block> TALL_HANGING_MOSS = BLOCKS.register("tall_hanging_moss", () -> new TallHangingMossBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).replaceable().noCollission().instabreak().sound(SoundType.MOSS).offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final DeferredHolder<Block, Block> HUMUS = registerBlock("humus", () -> new SnowyDirtBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).strength(0.5F).sound(SoundType.GRAVEL)));
    public static final DeferredHolder<Block, Block> FALLEN_OAK_LEAVES = registerBlock("fallen_oak_leaves", () -> new FallenLeavesBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.GRASS).noOcclusion()));
    public static final DeferredHolder<Block, Block> FALLEN_BIRCH_LEAVES = registerBlock("fallen_birch_leaves", () -> new FallenLeavesBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.GRASS).noOcclusion()));
    public static final DeferredHolder<Block, Block> FALLEN_SPRUCE_LEAVES = registerBlock("fallen_spruce_leaves", () -> new FallenLeavesBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.GRASS).noOcclusion()));
    public static final DeferredHolder<Block, Block> FALLEN_JUNGLE_LEAVES = registerBlock("fallen_jungle_leaves", () -> new FallenLeavesBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.GRASS).noOcclusion()));
    public static final DeferredHolder<Block, Block> FALLEN_ACACIA_LEAVES = registerBlock("fallen_acacia_leaves", () -> new FallenLeavesBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.GRASS).noOcclusion()));
    public static final DeferredHolder<Block, Block> FALLEN_DARK_OAK_LEAVES = registerBlock("fallen_dark_oak_leaves", () -> new FallenLeavesBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.GRASS).noOcclusion()));
    public static final DeferredHolder<Block, Block> OAK_BRANCH = registerBlock("oak_branch", () -> new BranchBlock(Blocks.OAK_LOG, VerdureBlocks.FALLEN_OAK_LEAVES.get(), BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).noCollission().noOcclusion().strength(1.0F).sound(SoundType.WOOD)));
    public static final DeferredHolder<Block, Block> BIRCH_BRANCH = registerBlock("birch_branch", () -> new BranchBlock(Blocks.BIRCH_LOG, VerdureBlocks.FALLEN_BIRCH_LEAVES.get(), BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).noCollission().noOcclusion().strength(1.0F).sound(SoundType.WOOD)));
    public static final DeferredHolder<Block, Block> WALL_ROOTS = BLOCKS.register("wall_roots", () -> new WallRootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HANGING_ROOTS)));

    private static <T extends Block> DeferredHolder<Block, Block> registerBlock(String name, Supplier<T> block) {
        DeferredHolder<Block, Block> toReturn = VerdureBlocks.BLOCKS.register(name, block);
        ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }
}
