package samebutdifferent.verdure.data;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import samebutdifferent.verdure.Verdure;

@EventBusSubscriber(modid = Verdure.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        event.getGenerator().addProvider(true, new WorldgenProvider(event.getGenerator().getPackOutput(), event.getLookupProvider()));
//        event.getGenerator().addProvider(true, new BlockstateGenerator(event.getGenerator().getPackOutput(), event.getExistingFileHelper()));
//        event.getGenerator().addProvider(true, new ItemModelGenerator(event.getGenerator().getPackOutput(), event.getExistingFileHelper()));
//        event.getGenerator().addProvider(true, new LangGenerator(event.getGenerator().getPackOutput(), "en_us"));
//        event.getGenerator().addProvider(true, new BlockTagGenerator(event.getGenerator().getPackOutput(), event.getLookupProvider(), event.getExistingFileHelper()));
//        event.getGenerator().addProvider(true, new RecipeGenerator(event.getGenerator().getPackOutput(), event.getLookupProvider()));
//        event.getGenerator().addProvider(true, new LootTableGenerator(event.getGenerator().getPackOutput(), event.getLookupProvider()));
    }
}
