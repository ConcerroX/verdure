package samebutdifferent.verdure.worldgen.treedecorator;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import samebutdifferent.verdure.registry.VerdureConfig;
import samebutdifferent.verdure.registry.VerdureTreeDecoratorTypes;

import java.util.List;

public class BranchDecorator extends TreeDecorator {
    public static final MapCodec<BranchDecorator> CODEC = BlockState.CODEC.fieldOf("branch").xmap(BranchDecorator::new, (decorator) -> decorator.state);
    private final BlockState state;

    public BranchDecorator(BlockState state) {
        this.state = state;
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return VerdureTreeDecoratorTypes.BRANCH.get();
    }

    @Override
    public void place(Context context) {
        List<BlockPos> pLeafPositions = context.leaves();
        List<BlockPos> pLogPositions = context.logs();
        if (!pLeafPositions.isEmpty() && VerdureConfig.GENERATE_TREE_BRANCHES.get()) {
            int lowestLeafY = pLeafPositions.get(0).getY();
            List<BlockPos> exposedLogs = pLogPositions.stream().filter(blockPos -> blockPos.getY() < lowestLeafY).toList();
            Direction zRand = context.random().nextBoolean() ? Direction.NORTH : Direction.SOUTH;
            Direction xRand = context.random().nextBoolean() ? Direction.EAST : Direction.WEST;
            if (exposedLogs.size() > 2) {
                BlockPos posFirst = exposedLogs.get(exposedLogs.size() - 1);
                if (context.isAir(posFirst.relative(xRand))) {
                    context.setBlock(posFirst.relative(xRand), this.state.setValue(HorizontalDirectionalBlock.FACING, xRand));
                }
                if (exposedLogs.size() > 3) {
                    BlockPos posSecond = exposedLogs.get(exposedLogs.size() - 2);
                    if (context.isAir(posSecond.relative(zRand))) {
                        context.setBlock(posSecond.relative(zRand), this.state.setValue(HorizontalDirectionalBlock.FACING, zRand));
                    }
                }
            }
        }
    }
}
