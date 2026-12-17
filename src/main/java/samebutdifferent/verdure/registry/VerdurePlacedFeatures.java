package samebutdifferent.verdure.registry;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import samebutdifferent.verdure.Verdure;

import java.util.List;

import static net.minecraft.data.worldgen.placement.VegetationPlacements.treePlacement;

public class VerdurePlacedFeatures {
    // MISC OVERWORLD PLACEMENTS
    public static final ResourceKey<PlacedFeature> BOULDER_STONE = key("boulder_stone");
    public static final ResourceKey<PlacedFeature> BOULDER_DIORITE = key("boulder_diorite");
    public static final ResourceKey<PlacedFeature> BOULDER_GRANITE = key("boulder_granite");
    public static final ResourceKey<PlacedFeature> BOULDER_ANDESITE = key("boulder_andesite");
    public static final ResourceKey<PlacedFeature> BOULDER_SLATE = key("boulder_slate");
    public static final ResourceKey<PlacedFeature> SMOOTH_DIRT_PATCH = key("smooth_dirt_patch");
    public static final ResourceKey<PlacedFeature> SMOOTH_DIRT_PATCH_SWAMP = key("smooth_dirt_patch_swamp");
    public static final ResourceKey<PlacedFeature> HUMUS_PATCH = key("humus_patch");

    // VEGETATION PLACEMENTS
    public static final ResourceKey<PlacedFeature> PATCH_CLOVER = key("patch_clover");
    public static final ResourceKey<PlacedFeature> PEBBLES = key("pebbles");
    public static final ResourceKey<PlacedFeature> ROCK = key("rock");
    public static final ResourceKey<PlacedFeature> PATCH_DAISIES = key("patch_daisies");
    public static final ResourceKey<PlacedFeature> PATCH_DAISIES_BLUE = key("patch_daisies_blue");
    public static final ResourceKey<PlacedFeature> PATCH_DAISIES_PINK = key("patch_daisies_pink");
    public static final ResourceKey<PlacedFeature> PATCH_WILDFLOWERS = key("patch_wildflowers");
    public static final ResourceKey<PlacedFeature> FALLEN_LOG = key("fallen_log");
    public static final ResourceKey<PlacedFeature> FALLEN_LOG_SAVANNA = key("fallen_log_savanna");
    public static final ResourceKey<PlacedFeature> MUSHROOM_SHELF = key("mushroom_shelf");
    public static final ResourceKey<PlacedFeature> TREES_BIRCH_AND_OAK = key("trees_birch_and_oak");
    public static final ResourceKey<PlacedFeature> DARK_FOREST_VEGETATION = key("dark_forest_vegetation");
    public static final ResourceKey<PlacedFeature> TREES_TAIGA = key("trees_taiga");
    public static final ResourceKey<PlacedFeature> TREES_WINDSWEPT_SAVANNA = key("trees_windswept_savanna");
    public static final ResourceKey<PlacedFeature> TREES_SAVANNA = key("trees_savanna");
    public static final ResourceKey<PlacedFeature> BIRCH_TALL = key("birch_tall");
    public static final ResourceKey<PlacedFeature> TREES_BIRCH = key("trees_birch");
    public static final ResourceKey<PlacedFeature> TREES_JUNGLE = key("trees_jungle");
    public static final ResourceKey<PlacedFeature> TREES_SPARSE_JUNGLE = key("trees_sparse_jungle");
    public static final ResourceKey<PlacedFeature> TREES_FLOWER_FOREST = key("trees_flower_forest");

    // CAVE PLACEMENTS
    public static final ResourceKey<PlacedFeature> UNDERGROUND_MUSHROOM_SHELF = key("underground_mushroom_shelf");
    public static final ResourceKey<PlacedFeature> HANGING_MOSS = key("hanging_moss");

    // TREE PLACEMENTS
    public static final ResourceKey<PlacedFeature> OAK_DAISIES = key("oak_daisies");
    public static final ResourceKey<PlacedFeature> BIRCH_DAISIES = key("birch_daisies");
    public static final ResourceKey<PlacedFeature> OAK_HOLLOW = key("oak_hollow");
    public static final ResourceKey<PlacedFeature> FANCY_OAK_HOLLOW = key("fancy_oak_hollow");
    public static final ResourceKey<PlacedFeature> OAK_CHECKED = key("oak_checked");
    public static final ResourceKey<PlacedFeature> BIRCH_CHECKED = key("birch_checked");
    public static final ResourceKey<PlacedFeature> SUPER_BIRCH_CHECKED = key("super_birch_checked");
    public static final ResourceKey<PlacedFeature> DARK_OAK_CHECKED = key("dark_oak_checked");
    public static final ResourceKey<PlacedFeature> SPRUCE_CHECKED = key("spruce_checked");
    public static final ResourceKey<PlacedFeature> PINE_CHECKED = key("pine_checked");
    public static final ResourceKey<PlacedFeature> ACACIA_CHECKED = key("acacia_checked");
    public static final ResourceKey<PlacedFeature> JUNGLE_TREE_CHECKED = key("jungle_tree_checked");

    // NETHER PLACEMENTS
    public static final ResourceKey<PlacedFeature> FALLEN_LOG_NETHER = key("fallen_log_nether");

    private static ResourceKey<PlacedFeature> key(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(Verdure.MOD_ID, name));
    }

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> features = context.lookup(Registries.CONFIGURED_FEATURE);

        context.register(BOULDER_STONE, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.BOULDER_STONE), List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
        context.register(BOULDER_DIORITE, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.BOULDER_DIORITE), List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
        context.register(BOULDER_GRANITE, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.BOULDER_GRANITE), List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
        context.register(BOULDER_ANDESITE, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.BOULDER_ANDESITE), List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
        context.register(BOULDER_SLATE, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.BOULDER_SLATE), List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
        context.register(SMOOTH_DIRT_PATCH, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.SMOOTH_DIRT_PATCH), List.of(RarityFilter.onAverageOnceEvery(7), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
        context.register(SMOOTH_DIRT_PATCH_SWAMP, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.SMOOTH_DIRT_PATCH_SWAMP), List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
        context.register(HUMUS_PATCH, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.HUMUS_PATCH), List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));

        context.register(PATCH_CLOVER, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.PATCH_CLOVER), worldSurfaceSquaredWithRarityFilter(5)));
        context.register(PEBBLES, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.PEBBLES), List.of(RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(new BlockPos(0, -1, 0), List.of(Blocks.GRASS_BLOCK, Blocks.DIRT, Blocks.PODZOL, Blocks.COARSE_DIRT, VerdureBlocks.SMOOTH_DIRT.get(), Blocks.SAND))), BiomeFilter.biome())));
        context.register(ROCK, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.ROCK), List.of(RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(new BlockPos(0, -1, 0), List.of(Blocks.GRASS_BLOCK, Blocks.DIRT, Blocks.PODZOL, Blocks.COARSE_DIRT, VerdureBlocks.SMOOTH_DIRT.get(), Blocks.SAND))), BiomeFilter.biome())));
        context.register(PATCH_DAISIES, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.PATCH_DAISIES), worldSurfaceSquaredWithRarityFilter(14)));
        context.register(PATCH_DAISIES_BLUE, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.PATCH_DAISIES_BLUE), worldSurfaceSquaredWithRarityFilter(14)));
        context.register(PATCH_DAISIES_PINK, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.PATCH_DAISIES_PINK), worldSurfaceSquaredWithRarityFilter(14)));
        context.register(PATCH_WILDFLOWERS, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.PATCH_WILDFLOWERS), worldSurfaceSquaredWithRarityFilter(14)));
        context.register(FALLEN_LOG, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.FALLEN_LOG), worldSurfaceSquaredWithRarityFilter(7)));
        context.register(FALLEN_LOG_SAVANNA, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.FALLEN_LOG), worldSurfaceSquaredWithRarityFilter(11)));
        context.register(MUSHROOM_SHELF, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.MUSHROOM_SHELF), List.of(CountPlacement.of(256), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(64), VerticalAnchor.absolute(100)), BiomeFilter.biome())));
        context.register(TREES_BIRCH_AND_OAK, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.TREES_BIRCH_AND_OAK), treePlacement(PlacementUtils.countExtra(10, 0.1F, 1))));
        context.register(DARK_FOREST_VEGETATION, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.DARK_FOREST_VEGETATION), List.of(CountPlacement.of(16), InSquarePlacement.spread(), SurfaceWaterDepthFilter.forMaxDepth(0), PlacementUtils.HEIGHTMAP_OCEAN_FLOOR, BiomeFilter.biome())));
        context.register(TREES_TAIGA, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.TREES_TAIGA), treePlacement(PlacementUtils.countExtra(10, 0.1F, 1))));
        context.register(TREES_WINDSWEPT_SAVANNA, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.TREES_SAVANNA), treePlacement(PlacementUtils.countExtra(2, 0.1F, 1))));
        context.register(TREES_SAVANNA, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.TREES_SAVANNA), treePlacement(PlacementUtils.countExtra(1, 0.1F, 1))));
        context.register(BIRCH_TALL, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.BIRCH_TALL), treePlacement(PlacementUtils.countExtra(10, 0.1F, 1))));
        context.register(TREES_BIRCH, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.BIRCH), treePlacement(PlacementUtils.countExtra(10, 0.1F, 1), Blocks.BIRCH_SAPLING)));
        context.register(TREES_JUNGLE, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.TREES_JUNGLE), treePlacement(PlacementUtils.countExtra(50, 0.1F, 1))));
        context.register(TREES_SPARSE_JUNGLE, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.TREES_SPARSE_JUNGLE), treePlacement(PlacementUtils.countExtra(2, 0.1F, 1))));
        context.register(TREES_FLOWER_FOREST, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.TREES_FLOWER_FOREST), treePlacement(PlacementUtils.countExtra(6, 0.1F, 1))));

        context.register(UNDERGROUND_MUSHROOM_SHELF, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.UNDERGROUND_MUSHROOM_SHELF), List.of(CountPlacement.of(UniformInt.of(104, 157)), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, InSquarePlacement.spread(), SurfaceRelativeThresholdFilter.of(Heightmap.Types.OCEAN_FLOOR_WG, Integer.MIN_VALUE, -13), BiomeFilter.biome())));
        context.register(HANGING_MOSS, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.HANGING_MOSS), List.of(CountPlacement.of(128), InSquarePlacement.spread(), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, EnvironmentScanPlacement.scanningFor(Direction.UP, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_PREDICATE, 12), RandomOffsetPlacement.vertical(ConstantInt.of(-1)), BiomeFilter.biome())));

        context.register(OAK_DAISIES, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.OAK_DAISIES), List.of(RarityFilter.onAverageOnceEvery(13), InSquarePlacement.spread(), SurfaceWaterDepthFilter.forMaxDepth(0), PlacementUtils.HEIGHTMAP_OCEAN_FLOOR, BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(Blocks.OAK_SAPLING.defaultBlockState(), BlockPos.ZERO)), BiomeFilter.biome())));
        context.register(BIRCH_DAISIES, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.BIRCH_DAISIES), List.of(RarityFilter.onAverageOnceEvery(13), InSquarePlacement.spread(), SurfaceWaterDepthFilter.forMaxDepth(0), PlacementUtils.HEIGHTMAP_OCEAN_FLOOR, BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(Blocks.BIRCH_SAPLING.defaultBlockState(), BlockPos.ZERO)), BiomeFilter.biome())));
        context.register(OAK_HOLLOW, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.OAK_HOLLOW), List.of(RarityFilter.onAverageOnceEvery(10), InSquarePlacement.spread(), SurfaceWaterDepthFilter.forMaxDepth(0), PlacementUtils.HEIGHTMAP_OCEAN_FLOOR, BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(Blocks.OAK_SAPLING.defaultBlockState(), BlockPos.ZERO)), BiomeFilter.biome())));
        context.register(FANCY_OAK_HOLLOW, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.FANCY_OAK_HOLLOW), List.of(RarityFilter.onAverageOnceEvery(10), InSquarePlacement.spread(), SurfaceWaterDepthFilter.forMaxDepth(0), PlacementUtils.HEIGHTMAP_OCEAN_FLOOR, BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(Blocks.OAK_SAPLING.defaultBlockState(), BlockPos.ZERO)), BiomeFilter.biome())));
        context.register(OAK_CHECKED, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.OAK), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING))));
        context.register(BIRCH_CHECKED, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.BIRCH), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.BIRCH_SAPLING))));
        context.register(SUPER_BIRCH_CHECKED, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.SUPER_BIRCH), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.BIRCH_SAPLING))));
        context.register(DARK_OAK_CHECKED, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.DARK_OAK), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.DARK_OAK_SAPLING))));
        context.register(SPRUCE_CHECKED, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.SPRUCE), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.SPRUCE_SAPLING))));
        context.register(PINE_CHECKED, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.PINE), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.SPRUCE_SAPLING))));
        context.register(ACACIA_CHECKED, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.ACACIA), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.ACACIA_SAPLING))));
        context.register(JUNGLE_TREE_CHECKED, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.JUNGLE_TREE), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.JUNGLE_SAPLING))));

        context.register(FALLEN_LOG_NETHER, new PlacedFeature(features.getOrThrow(VerdureConfiguredFeatures.FALLEN_LOG), List.of(CountOnEveryLayerPlacement.of(3), BiomeFilter.biome())));
    }

    public static List<PlacementModifier> worldSurfaceSquaredWithRarityFilter(int chance) {
        return List.of(RarityFilter.onAverageOnceEvery(chance), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
    }
}
