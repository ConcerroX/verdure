package samebutdifferent.verdure.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import samebutdifferent.verdure.registry.VerdureConfig;
import samebutdifferent.verdure.registry.VerdureConfiguredFeatures;

@Mixin(TreeGrower.class)
public class DarkOakTreeGrowerMixin {

    @ModifyReturnValue(method = "getConfiguredMegaFeature", at = @At("RETURN"))
    private ResourceKey<ConfiguredFeature<?, ?>> verdure$darkOakHumus(ResourceKey<ConfiguredFeature<?, ?>> original, RandomSource random) {
        if ((Object) this == TreeGrower.DARK_OAK && VerdureConfig.GENERATE_DARK_OAK_HUMUS.get()) {
            return VerdureConfiguredFeatures.DARK_OAK_NO_LEAVES;
        }
        return original;
    }
}
