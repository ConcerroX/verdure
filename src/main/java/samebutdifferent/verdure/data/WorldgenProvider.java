package samebutdifferent.verdure.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import samebutdifferent.verdure.Verdure;
import samebutdifferent.verdure.registry.VerdureConfiguredFeatures;
import samebutdifferent.verdure.registry.VerdurePlacedFeatures;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class WorldgenProvider extends DatapackBuiltinEntriesProvider {
    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, VerdureConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, VerdurePlacedFeatures::bootstrap);

    public WorldgenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(Verdure.MOD_ID));
    }
}
