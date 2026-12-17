package samebutdifferent.verdure.worldgen.treedecorator;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import samebutdifferent.verdure.registry.VerdureConfig;
import samebutdifferent.verdure.registry.VerdureTreeDecoratorTypes;

import java.util.List;

public class FallenLeavesDecorator extends TreeDecorator {
    public static final MapCodec<FallenLeavesDecorator> CODEC = BlockState.CODEC.fieldOf("fallen_leaves").xmap(FallenLeavesDecorator::new, (decorator) -> decorator.state);
    private final BlockState state;

    public FallenLeavesDecorator(BlockState state) {
        this.state = state;
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return VerdureTreeDecoratorTypes.FALLEN_LEAVES.get();
    }

    @Override
    public void place(Context context) {
        List<BlockPos> pLeafPositions = context.leaves();
        if (!pLeafPositions.isEmpty() && context.random().nextFloat() <= VerdureConfig.FALLEN_LEAVES_CHANCE.get()) {
            List<BlockPos> lowestLeafPositions = pLeafPositions.stream().filter(blockPos -> blockPos.getY() == pLeafPositions.get(0).getY()).toList();
            for (BlockPos pos : lowestLeafPositions) {
                BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
                mutable.set(pos.below());
                while (context.level().isStateAtPosition(mutable.below(), blockState -> !blockState.isSolid())) {
                    mutable.move(Direction.DOWN);
                }
                if (context.isAir(mutable)) {
                    if (context.random().nextBoolean()) {
                        context.setBlock(mutable, state);
                    }
                }
            }
        }
    }
}
