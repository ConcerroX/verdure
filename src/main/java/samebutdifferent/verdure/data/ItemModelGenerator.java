package samebutdifferent.verdure.data;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import samebutdifferent.verdure.Verdure;

public class ItemModelGenerator extends ItemModelProvider {
    public ItemModelGenerator(PackOutput generator, ExistingFileHelper existingFileHelper) {
        super(generator, Verdure.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
    }

    private void ofBlock(DeferredHolder<?, ?> block) {
        withExistingParent(id(block), modLoc("block/" + id(block)));
    }

    private ItemModelBuilder generated(DeferredHolder<?, ?> item) {
        return getBuilder(id(item)).parent(getExistingFile(mcLoc("item/generated"))).texture("layer0", "item/" + id(item));
    }

    private ItemModelBuilder blockToItemGenerated(DeferredHolder<?, ?> block) {
        return getBuilder(id(block)).parent(getExistingFile(mcLoc("item/generated"))).texture("layer0", "block/" + id(block));
    }

    private ItemModelBuilder fence(DeferredHolder<?, ?> fence, DeferredHolder<?, ?> planks) {
        return getBuilder(id(fence)).parent(getExistingFile(mcLoc("block/fence_inventory"))).texture("texture", "block/" + id(planks));
    }

    private void trapdoor(DeferredHolder<?, ?> trapdoor) {
        withExistingParent(id(trapdoor), modLoc("block/" + id(trapdoor) + "_bottom"));
    }

    private static String id(DeferredHolder<?, ?> holder) {
        return holder.getId().getPath();
    }
}
