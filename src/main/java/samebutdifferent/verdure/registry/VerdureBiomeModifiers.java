package samebutdifferent.verdure.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeGenerationSettingsBuilder;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import samebutdifferent.verdure.Verdure;

import java.util.function.BooleanSupplier;

public class VerdureBiomeModifiers {
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, Verdure.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends BiomeModifier>, MapCodec<ConfigRemoveFeaturesBiomeModifier>> CONFIG_REMOVE_FEATURES =
            BIOME_MODIFIER_SERIALIZERS.register("config_remove_features", () -> RecordCodecBuilder.mapCodec(builder -> builder.group(
                    Biome.LIST_CODEC.fieldOf("biomes").forGetter(ConfigRemoveFeaturesBiomeModifier::biomes),
                    PlacedFeature.LIST_CODEC.fieldOf("features").forGetter(ConfigRemoveFeaturesBiomeModifier::features),
                    Codec.STRING.fieldOf("config").forGetter(ConfigRemoveFeaturesBiomeModifier::config)
            ).apply(builder, ConfigRemoveFeaturesBiomeModifier::new)));

    public static final DeferredHolder<MapCodec<? extends BiomeModifier>, MapCodec<ConfigAddFeaturesBiomeModifier>> CONFIG_ADD_FEATURES =
            BIOME_MODIFIER_SERIALIZERS.register("config_add_features", () -> RecordCodecBuilder.mapCodec(builder -> builder.group(
                    Biome.LIST_CODEC.fieldOf("biomes").forGetter(ConfigAddFeaturesBiomeModifier::biomes),
                    PlacedFeature.LIST_CODEC.fieldOf("features").forGetter(ConfigAddFeaturesBiomeModifier::features),
                    GenerationStep.Decoration.CODEC.fieldOf("step").forGetter(ConfigAddFeaturesBiomeModifier::step),
                    Codec.STRING.fieldOf("config").forGetter(ConfigAddFeaturesBiomeModifier::config)
            ).apply(builder, ConfigAddFeaturesBiomeModifier::new)));

    public record ConfigRemoveFeaturesBiomeModifier(HolderSet<Biome> biomes, HolderSet<PlacedFeature> features, String config) implements BiomeModifier {
        @Override
        public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
            if (phase == Phase.REMOVE && this.biomes.contains(biome) && configValue(this.config)) {
                BiomeGenerationSettingsBuilder generationSettings = builder.getGenerationSettings();
                for (GenerationStep.Decoration step : GenerationStep.Decoration.values()) {
                    generationSettings.getFeatures(step).removeIf(this.features::contains);
                }
            }
        }

        @Override
        public MapCodec<? extends BiomeModifier> codec() {
            return CONFIG_REMOVE_FEATURES.get();
        }
    }

    public record ConfigAddFeaturesBiomeModifier(HolderSet<Biome> biomes, HolderSet<PlacedFeature> features, GenerationStep.Decoration step, String config) implements BiomeModifier {
        @Override
        public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
            if (phase == Phase.ADD && this.biomes.contains(biome) && configValue(this.config)) {
                BiomeGenerationSettingsBuilder generationSettings = builder.getGenerationSettings();
                this.features.forEach(holder -> generationSettings.addFeature(this.step, holder));
            }
        }

        @Override
        public MapCodec<? extends BiomeModifier> codec() {
            return CONFIG_ADD_FEATURES.get();
        }
    }

    private static boolean configValue(String config) {
        BooleanSupplier supplier = switch (config) {
            case "generateBoulder" -> () -> VerdureConfig.GENERATE_BOULDER.get();
            case "generateSmoothDirtPatch" -> () -> VerdureConfig.GENERATE_SMOOTH_DIRT_PATCH.get();
            case "generateHumusPatch" -> () -> VerdureConfig.GENERATE_HUMUS_PATCH.get();
            case "generateCloverPatch" -> () -> VerdureConfig.GENERATE_CLOVER_PATCH.get();
            case "generateDaisiesPatch" -> () -> VerdureConfig.GENERATE_DAISIES_PATCH.get();
            case "generatePebbles" -> () -> VerdureConfig.GENERATE_PEBBLES.get();
            case "generateRock" -> () -> VerdureConfig.GENERATE_ROCK.get();
            case "generateFallenLog" -> () -> VerdureConfig.GENERATE_FALLEN_LOG.get();
            case "generateOakDaisies" -> () -> VerdureConfig.GENERATE_DAISY_TREE.get();
            case "generateOakHollow" -> () -> VerdureConfig.GENERATE_OAK_HOLLOW.get();
            case "generateFallenLogNether" -> () -> VerdureConfig.GENERATE_FALLEN_LOG_NETHER.get();
            case "generateMushroomShelfSurface" -> () -> VerdureConfig.GENERATE_MUSHROOM_SHELF_SURFACE.get();
            case "generateMushroomShelfUndergroundMin" -> () -> VerdureConfig.GENERATE_MUSHROOM_SHELF_UNDERGROUND.get();
            case "generateHangingMoss" -> () -> VerdureConfig.GENERATE_HANGING_MOSS.get();
            case "generateTreeRoots" -> () -> VerdureConfig.GENERATE_TREE_ROOTS.get();
            case "generateTreeBranches" -> () -> VerdureConfig.GENERATE_TREE_BRANCHES.get();
            case "fallenLeavesChance" -> () -> VerdureConfig.FALLEN_LEAVES_CHANCE.get() > 0;
            case "generateDarkOakHumus" -> () -> VerdureConfig.GENERATE_DARK_OAK_HUMUS.get();
            case "replaceTrees" -> () -> VerdureConfig.GENERATE_TREE_BRANCHES.get() || VerdureConfig.FALLEN_LEAVES_CHANCE.get() > 0;
            default -> () -> true;
        };
        try {
            return supplier.getAsBoolean();
        } catch (IllegalStateException notLoaded) {
            return false;
        }
    }
}
