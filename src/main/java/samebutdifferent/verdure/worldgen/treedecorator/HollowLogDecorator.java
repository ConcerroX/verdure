package samebutdifferent.verdure.worldgen.treedecorator;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.storage.loot.LootTable;
import samebutdifferent.verdure.Verdure;
import samebutdifferent.verdure.block.HollowLogBlock;
import samebutdifferent.verdure.registry.VerdureBlocks;
import samebutdifferent.verdure.registry.VerdureTreeDecoratorTypes;

public class HollowLogDecorator extends TreeDecorator {
    public static final MapCodec<HollowLogDecorator> CODEC = MapCodec.unit(HollowLogDecorator::new);
    public static final HollowLogDecorator INSTANCE = new HollowLogDecorator();

    @Override
    protected TreeDecoratorType<?> type() {
        return VerdureTreeDecoratorTypes.HOLLOW_LOG.get();
    }

    @Override
    public void place(Context context) {
        BlockPos pos = context.logs().get(2);
        Direction direction = Direction.from2DDataValue(context.random().nextInt(4));

        context.setBlock(pos, VerdureBlocks.HOLLOW_LOG.get().defaultBlockState().setValue(HollowLogBlock.FACING, direction));

        RandomizableContainer.setBlockEntityLootTable((BlockGetter) context.level(), context.random(), pos, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(Verdure.MOD_ID, "chests/hollow_log")));
    }
}
