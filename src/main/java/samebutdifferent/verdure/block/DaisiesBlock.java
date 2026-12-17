package samebutdifferent.verdure.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.MultifaceSpreader;

public class DaisiesBlock extends MultifaceBlock {
    public static final MapCodec<DaisiesBlock> CODEC = simpleCodec(DaisiesBlock::new);
    private final MultifaceSpreader spreader = new MultifaceSpreader(this);

    public DaisiesBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends MultifaceBlock> codec() {
        return CODEC;
    }

    @Override
    public MultifaceSpreader getSpreader() {
        return this.spreader;
    }
}
