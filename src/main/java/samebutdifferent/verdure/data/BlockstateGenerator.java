package samebutdifferent.verdure.data;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;
import samebutdifferent.verdure.Verdure;

public class BlockstateGenerator extends BlockStateProvider {
    public BlockstateGenerator(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Verdure.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
    }

    private void crossModel(Block plant) {
        simpleBlock(plant, models().cross(BuiltInRegistries.BLOCK.getKey(plant).getPath(), modLoc("block/" + BuiltInRegistries.BLOCK.getKey(plant).getPath())));
    }
}
