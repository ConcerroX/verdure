package samebutdifferent.verdure.registry;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.TreePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.ThreeLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.*;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedBlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AlterGroundDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.CocoaDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TrunkVineDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.DarkOakTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import samebutdifferent.verdure.Verdure;
import samebutdifferent.verdure.worldgen.treedecorator.BranchDecorator;
import samebutdifferent.verdure.worldgen.treedecorator.DaisiesDecorator;
import samebutdifferent.verdure.worldgen.treedecorator.FallenLeavesDecorator;
import samebutdifferent.verdure.worldgen.treedecorator.HollowLogDecorator;

import java.util.List;
import java.util.OptionalInt;

public class VerdureConfiguredFeatures {
    // MISC OVERWORLD FEATURES
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_STONE = key("boulder_stone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_DIORITE = key("boulder_diorite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_GRANITE = key("boulder_granite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_ANDESITE = key("boulder_andesite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_SLATE = key("boulder_slate");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMOOTH_DIRT_PATCH = key("smooth_dirt_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMOOTH_DIRT_PATCH_SWAMP = key("smooth_dirt_patch_swamp");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HUMUS_PATCH = key("humus_patch");

    // VEGETATION FEATURES
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_CLOVER = key("patch_clover");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PEBBLES = key("pebbles");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ROCK = key("rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_DAISIES = key("patch_daisies");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_DAISIES_BLUE = key("patch_daisies_blue");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_DAISIES_PINK = key("patch_daisies_pink");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_WILDFLOWERS = key("patch_wildflowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_LOG = key("fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MUSHROOM_SHELF = key("mushroom_shelf");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIRCH_AND_OAK = key("trees_birch_and_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DARK_FOREST_VEGETATION = key("dark_forest_vegetation");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_TAIGA = key("trees_taiga");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_SAVANNA = key("trees_savanna");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BIRCH_TALL = key("birch_tall");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_JUNGLE = key("trees_jungle");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_SPARSE_JUNGLE = key("trees_sparse_jungle");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_FLOWER_FOREST = key("trees_flower_forest");

    // CAVE FEATURES
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERGROUND_MUSHROOM_SHELF = key("underground_mushroom_shelf");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HANGING_MOSS = key("hanging_moss");

    // TREE FEATURES
    public static final ResourceKey<ConfiguredFeature<?, ?>> OAK_DAISIES = key("oak_daisies");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BIRCH_DAISIES = key("birch_daisies");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OAK_HOLLOW = key("oak_hollow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_OAK_HOLLOW = key("fancy_oak_hollow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OAK = key("oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BIRCH = key("birch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SUPER_BIRCH = key("super_birch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DARK_OAK = key("dark_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DARK_OAK_NO_LEAVES = key("dark_oak_no_leaves");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SPRUCE = key("spruce");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINE = key("pine");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ACACIA = key("acacia");
    public static final ResourceKey<ConfiguredFeature<?, ?>> JUNGLE_TREE = key("jungle_tree");

    private static ResourceKey<ConfiguredFeature<?, ?>> key(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(Verdure.MOD_ID, name));
    }

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        context.register(BOULDER_STONE, new ConfiguredFeature<>(Feature.FOREST_ROCK, new BlockStateConfiguration(Blocks.STONE.defaultBlockState())));
        context.register(BOULDER_DIORITE, new ConfiguredFeature<>(Feature.FOREST_ROCK, new BlockStateConfiguration(Blocks.DIORITE.defaultBlockState())));
        context.register(BOULDER_GRANITE, new ConfiguredFeature<>(Feature.FOREST_ROCK, new BlockStateConfiguration(Blocks.GRANITE.defaultBlockState())));
        context.register(BOULDER_ANDESITE, new ConfiguredFeature<>(Feature.FOREST_ROCK, new BlockStateConfiguration(Blocks.ANDESITE.defaultBlockState())));
        context.register(BOULDER_SLATE, new ConfiguredFeature<>(Feature.FOREST_ROCK, new BlockStateConfiguration(VerdureBlocks.SLATE.get().defaultBlockState())));
        context.register(SMOOTH_DIRT_PATCH, new ConfiguredFeature<>(VerdureFeatures.DITHERED_DISK.get(), new DiskConfiguration(ruleBased(VerdureBlocks.SMOOTH_DIRT.get().defaultBlockState()), diskTarget(), UniformInt.of(4, 6), 1)));
        context.register(SMOOTH_DIRT_PATCH_SWAMP, new ConfiguredFeature<>(VerdureFeatures.DITHERED_DISK.get(), new DiskConfiguration(ruleBased(VerdureBlocks.SMOOTH_DIRT.get().defaultBlockState()), diskTarget(), UniformInt.of(5, 8), 1)));
        context.register(HUMUS_PATCH, new ConfiguredFeature<>(VerdureFeatures.DITHERED_DISK.get(), new DiskConfiguration(ruleBased(VerdureBlocks.HUMUS.get().defaultBlockState()), diskTarget(), UniformInt.of(5, 8), 1)));

        context.register(PATCH_CLOVER, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(64, 5, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(VerdureBlocks.CLOVER.get()))))));
        context.register(PEBBLES, new ConfiguredFeature<>(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(VerdureBlocks.PEBBLES.get()))));
        context.register(ROCK, new ConfiguredFeature<>(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(VerdureBlocks.ROCK.get()))));
        context.register(PATCH_DAISIES, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(48, 2, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(VerdureBlocks.DAISIES.get().defaultBlockState().setValue(MultifaceBlock.getFaceProperty(Direction.DOWN), true)))))));
        context.register(PATCH_DAISIES_BLUE, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(48, 2, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(VerdureBlocks.BLUE_DAISIES.get().defaultBlockState().setValue(MultifaceBlock.getFaceProperty(Direction.DOWN), true)))))));
        context.register(PATCH_DAISIES_PINK, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(48, 2, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(VerdureBlocks.PINK_DAISIES.get().defaultBlockState().setValue(MultifaceBlock.getFaceProperty(Direction.DOWN), true)))))));
        context.register(PATCH_WILDFLOWERS, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(48, 2, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(VerdureBlocks.WILDFLOWERS.get().defaultBlockState().setValue(MultifaceBlock.getFaceProperty(Direction.DOWN), true)))))));
        context.register(FALLEN_LOG, new ConfiguredFeature<>(VerdureFeatures.FALLEN_LOG.get(), FeatureConfiguration.NONE));
        context.register(MUSHROOM_SHELF, new ConfiguredFeature<>(VerdureFeatures.MUSHROOM_SHELF.get(), FeatureConfiguration.NONE));
        context.register(TREES_BIRCH_AND_OAK, new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(placedFeatures.getOrThrow(VerdurePlacedFeatures.BIRCH_CHECKED), 0.2F),
                new WeightedPlacedFeature(placedFeatures.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002), 0.1F)), placedFeatures.getOrThrow(VerdurePlacedFeatures.OAK_CHECKED))));
        context.register(DARK_FOREST_VEGETATION, new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(placedFeatures.getOrThrow(TreePlacements.FANCY_OAK_CHECKED), 0.025F),
                new WeightedPlacedFeature(placedFeatures.getOrThrow(VerdurePlacedFeatures.DARK_OAK_CHECKED), 0.6666667F),
                new WeightedPlacedFeature(placedFeatures.getOrThrow(VerdurePlacedFeatures.BIRCH_CHECKED), 0.2F)), placedFeatures.getOrThrow(VerdurePlacedFeatures.OAK_CHECKED))));
        context.register(TREES_TAIGA, new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(placedFeatures.getOrThrow(VerdurePlacedFeatures.PINE_CHECKED), 0.33333334F)), placedFeatures.getOrThrow(VerdurePlacedFeatures.SPRUCE_CHECKED))));
        context.register(TREES_SAVANNA, new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(placedFeatures.getOrThrow(VerdurePlacedFeatures.ACACIA_CHECKED), 0.8F)), placedFeatures.getOrThrow(VerdurePlacedFeatures.OAK_CHECKED))));
        context.register(BIRCH_TALL, new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(placedFeatures.getOrThrow(VerdurePlacedFeatures.SUPER_BIRCH_CHECKED), 0.5F)), placedFeatures.getOrThrow(VerdurePlacedFeatures.BIRCH_CHECKED))));
        context.register(TREES_JUNGLE, new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(placedFeatures.getOrThrow(TreePlacements.FANCY_OAK_CHECKED), 0.1F),
                new WeightedPlacedFeature(placedFeatures.getOrThrow(TreePlacements.JUNGLE_BUSH), 0.5F),
                new WeightedPlacedFeature(placedFeatures.getOrThrow(TreePlacements.MEGA_JUNGLE_TREE_CHECKED), 0.33333334F)), placedFeatures.getOrThrow(VerdurePlacedFeatures.JUNGLE_TREE_CHECKED))));
        context.register(TREES_SPARSE_JUNGLE, new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(placedFeatures.getOrThrow(TreePlacements.FANCY_OAK_CHECKED), 0.1F),
                new WeightedPlacedFeature(placedFeatures.getOrThrow(TreePlacements.JUNGLE_BUSH), 0.5F)), placedFeatures.getOrThrow(VerdurePlacedFeatures.JUNGLE_TREE_CHECKED))));
        context.register(TREES_FLOWER_FOREST, new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(placedFeatures.getOrThrow(VerdurePlacedFeatures.BIRCH_CHECKED), 0.2F),
                new WeightedPlacedFeature(placedFeatures.getOrThrow(TreePlacements.FANCY_OAK_BEES_002), 0.1F)), placedFeatures.getOrThrow(VerdurePlacedFeatures.OAK_CHECKED))));

        context.register(UNDERGROUND_MUSHROOM_SHELF, new ConfiguredFeature<>(VerdureFeatures.UNDERGROUND_MUSHROOM_SHELF.get(), FeatureConfiguration.NONE));
        context.register(HANGING_MOSS, new ConfiguredFeature<>(VerdureFeatures.HANGING_MOSS.get(), new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(VerdureBlocks.HANGING_MOSS.get().defaultBlockState(), 1).add(VerdureBlocks.TALL_HANGING_MOSS.get().defaultBlockState(), 1)))));

        context.register(OAK_DAISIES, new ConfiguredFeature<>(Feature.TREE, createStraightBlobTree(Blocks.OAK_LOG, Blocks.OAK_LEAVES, 4, 2, 0, 2).ignoreVines().decorators(List.of(new DaisiesDecorator())).build()));
        context.register(BIRCH_DAISIES, new ConfiguredFeature<>(Feature.TREE, createStraightBlobTree(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, 5, 2, 0, 2).ignoreVines().decorators(List.of(new DaisiesDecorator())).build()));
        context.register(OAK_HOLLOW, new ConfiguredFeature<>(Feature.TREE, createStraightBlobTree(Blocks.OAK_LOG, Blocks.OAK_LEAVES, 5, 1, 0, 2).ignoreVines().decorators(List.of(new HollowLogDecorator())).build()));
        context.register(FANCY_OAK_HOLLOW, new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG), new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.simple(Blocks.OAK_LEAVES), new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4), new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))).ignoreVines().decorators(List.of(new HollowLogDecorator())).build()));
        context.register(OAK, new ConfiguredFeature<>(Feature.TREE, createStraightBlobTree(Blocks.OAK_LOG, Blocks.OAK_LEAVES, 4, 2, 0, 2).ignoreVines().decorators(List.of(new BranchDecorator(VerdureBlocks.OAK_BRANCH.get().defaultBlockState()), new FallenLeavesDecorator(VerdureBlocks.FALLEN_OAK_LEAVES.get().defaultBlockState()))).build()));
        context.register(BIRCH, new ConfiguredFeature<>(Feature.TREE, createStraightBlobTree(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, 5, 2, 0, 2).ignoreVines().decorators(List.of(new BranchDecorator(VerdureBlocks.BIRCH_BRANCH.get().defaultBlockState()), new FallenLeavesDecorator(VerdureBlocks.FALLEN_BIRCH_LEAVES.get().defaultBlockState()))).build()));
        context.register(SUPER_BIRCH, new ConfiguredFeature<>(Feature.TREE, createStraightBlobTree(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, 5, 2, 6, 2).ignoreVines().decorators(List.of(new BranchDecorator(VerdureBlocks.BIRCH_BRANCH.get().defaultBlockState()), new FallenLeavesDecorator(VerdureBlocks.FALLEN_BIRCH_LEAVES.get().defaultBlockState()))).build()));
        context.register(DARK_OAK, new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.DARK_OAK_LOG), new DarkOakTrunkPlacer(6, 2, 1), BlockStateProvider.simple(Blocks.DARK_OAK_LEAVES), new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)), new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty())).ignoreVines().decorators(List.of(new FallenLeavesDecorator(VerdureBlocks.FALLEN_DARK_OAK_LEAVES.get().defaultBlockState()), new AlterGroundDecorator(BlockStateProvider.simple(VerdureBlocks.HUMUS.get())))).build()));
        context.register(DARK_OAK_NO_LEAVES, new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.DARK_OAK_LOG), new DarkOakTrunkPlacer(6, 2, 1), BlockStateProvider.simple(Blocks.DARK_OAK_LEAVES), new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)), new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty())).ignoreVines().decorators(List.of(new FallenLeavesDecorator(VerdureBlocks.FALLEN_DARK_OAK_LEAVES.get().defaultBlockState()), new AlterGroundDecorator(BlockStateProvider.simple(VerdureBlocks.HUMUS.get())))).build()));
        context.register(SPRUCE, new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.SPRUCE_LOG), new StraightTrunkPlacer(5, 2, 1), BlockStateProvider.simple(Blocks.SPRUCE_LEAVES), new SpruceFoliagePlacer(UniformInt.of(2, 3), UniformInt.of(0, 2), UniformInt.of(1, 2)), new TwoLayersFeatureSize(2, 0, 2)).ignoreVines().decorators(List.of(new FallenLeavesDecorator(VerdureBlocks.FALLEN_SPRUCE_LEAVES.get().defaultBlockState()))).build()));
        context.register(PINE, new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.SPRUCE_LOG), new StraightTrunkPlacer(6, 4, 0), BlockStateProvider.simple(Blocks.SPRUCE_LEAVES), new PineFoliagePlacer(ConstantInt.of(1), ConstantInt.of(1), UniformInt.of(3, 4)), new TwoLayersFeatureSize(2, 0, 2)).ignoreVines().decorators(List.of(new FallenLeavesDecorator(VerdureBlocks.FALLEN_SPRUCE_LEAVES.get().defaultBlockState()))).build()));
        context.register(ACACIA, new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.ACACIA_LOG), new ForkingTrunkPlacer(5, 2, 2), BlockStateProvider.simple(Blocks.ACACIA_LEAVES), new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)), new TwoLayersFeatureSize(1, 0, 2)).ignoreVines().decorators(List.of(new FallenLeavesDecorator(VerdureBlocks.FALLEN_ACACIA_LEAVES.get().defaultBlockState()))).build()));
        context.register(JUNGLE_TREE, new ConfiguredFeature<>(Feature.TREE, createStraightBlobTree(Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, 4, 8, 0, 2).decorators(ImmutableList.of(new CocoaDecorator(0.2F), TrunkVineDecorator.INSTANCE, new LeaveVineDecorator(0.25F), new FallenLeavesDecorator(VerdureBlocks.FALLEN_JUNGLE_LEAVES.get().defaultBlockState()))).ignoreVines().build()));
    }

    private static RuleBasedBlockStateProvider ruleBased(BlockState state) {
        return new RuleBasedBlockStateProvider(BlockStateProvider.simple(state), List.of());
    }

    private static BlockPredicate diskTarget() {
        return BlockPredicate.matchesBlocks(List.of(Blocks.DIRT, Blocks.GRASS_BLOCK, Blocks.PODZOL, Blocks.COARSE_DIRT, Blocks.MYCELIUM));
    }

    private static TreeConfiguration.TreeConfigurationBuilder createStraightBlobTree(Block logBlock, Block leavesBlock, int baseTrunkHeight, int heightRandA, int heightRandB, int foliageRadius) {
        return new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(logBlock), new StraightTrunkPlacer(baseTrunkHeight, heightRandA, heightRandB), BlockStateProvider.simple(leavesBlock), new BlobFoliagePlacer(ConstantInt.of(foliageRadius), ConstantInt.of(0), 3), new TwoLayersFeatureSize(1, 0, 1));
    }
}
