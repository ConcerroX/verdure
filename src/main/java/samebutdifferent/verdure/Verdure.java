package samebutdifferent.verdure;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import samebutdifferent.verdure.registry.*;

@Mod(Verdure.MOD_ID)
public class Verdure {
    public static final String MOD_ID = "verdure";
    public static final Logger LOGGER = LogManager.getLogger();

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = CREATIVE_MODE_TABS.register(MOD_ID, () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + MOD_ID))
            .icon(() -> new ItemStack(VerdureBlocks.CLOVER.get()))
            .displayItems((parameters, output) -> VerdureItems.ITEMS.getEntries().forEach(item -> output.accept(item.get())))
            .build());

    public Verdure(IEventBus bus) {
        ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.COMMON, VerdureConfig.COMMON_CONFIG);

        CREATIVE_MODE_TABS.register(bus);
        VerdureBlocks.BLOCKS.register(bus);
        VerdureItems.ITEMS.register(bus);
        VerdureBlockEntityTypes.BLOCK_ENTITY_TYPES.register(bus);
        VerdureFeatures.FEATURES.register(bus);
        VerdureTreeDecoratorTypes.TREE_DECORATOR_TYPES.register(bus);
        VerdureBiomeModifiers.BIOME_MODIFIER_SERIALIZERS.register(bus);
    }
}
