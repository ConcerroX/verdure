package samebutdifferent.verdure.worldgen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.DiskFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.DiskConfiguration;

public class DitheredDiskFeature extends DiskFeature {
    public DitheredDiskFeature(Codec<DiskConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<DiskConfiguration> pContext) {
        DiskConfiguration config = pContext.config();
        BlockPos origin;
        WorldGenLevel level = pContext.level();
        RandomSource random = pContext.random();
        boolean shouldPlace = false;

        for(origin = pContext.origin(); level.isEmptyBlock(origin) && origin.getY() > level.getMinBuildHeight() + 2; origin = origin.below()) {
        }

        if (!config.target().test(level, origin)) {
            return false;
        }

        int yOrigin = origin.getY();
        int yUpper = yOrigin + config.halfHeight();
        int yLower = yOrigin - config.halfHeight() - 1;
        int radius = config.radius().sample(random);

        for(int i = origin.getX() - radius; i <= origin.getX() + radius; ++i) {
            for(int j = origin.getZ() - radius; j <= origin.getZ() + radius; ++j) {
                int x = i - origin.getX();
                int z = j - origin.getZ();
                if (x * x + z * z <= radius * radius) {
                    for(int k = yUpper; k >= yLower; --k) {
                        BlockPos pos = new BlockPos(i, k, j);
                        if (k > yLower && config.target().test(level, pos)) {
                            boolean edge = i >= origin.getX() + radius - 2 || j >= origin.getZ() + radius - 2 || i <= origin.getX() - radius + 2 || j <= origin.getZ() - radius + 2;
                            if (!edge || level.getRandom().nextBoolean()) {
                                BlockState state = config.stateProvider().getState(level, random, pos);
                                level.setBlock(pos, state, 2);
                                this.markAboveForPostProcessing(level, pos);
                                shouldPlace = true;
                            }
                        }
                    }
                }
            }
        }
        return shouldPlace;
    }
}
