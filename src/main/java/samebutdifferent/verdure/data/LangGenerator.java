package samebutdifferent.verdure.data;

import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import samebutdifferent.verdure.Verdure;
import samebutdifferent.verdure.registry.VerdureItems;

import java.util.function.Supplier;
import java.util.Locale;

public class LangGenerator extends LanguageProvider {
    public LangGenerator(PackOutput gen, String locale) {
        super(gen, Verdure.MOD_ID, locale);
    }

    @Override
    protected void addTranslations() {
        add("itemGroup." + Verdure.MOD_ID, "Verdure");
        for (DeferredHolder<Item, ? extends Item> item : VerdureItems.ITEMS.getEntries()) {
            addItem(item, formatId(item));
        }
    }

    private String formatId(DeferredHolder<?, ?> object) {
        String path = object.getId().getPath().replace("_", " ");
        StringBuilder result = new StringBuilder();
        for (String word : path.split(" ")) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
            }
        }
        return result.toString().trim();
    }

    public void addEntitySoundEvents(String key, String name, String ambientSoundWord) {
        add(Verdure.MOD_ID + ".subtitles." + key + ".ambient", name + " " + ambientSoundWord);
        add(Verdure.MOD_ID + ".subtitles." + key + ".death", name + " dies");
        add(Verdure.MOD_ID + ".subtitles." + key + ".hurt", name + " hurts");
    }

    public void addSoundEvent(Supplier<? extends SoundEvent> key, String subtitle) {
        add(Verdure.MOD_ID + ".subtitles." + key.get().getLocation().getPath(), subtitle);
    }
}
