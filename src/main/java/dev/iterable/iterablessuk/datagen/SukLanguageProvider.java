package dev.iterable.iterablessuk.datagen;

import dev.iterable.iterablessuk.IterableSUK;
import dev.iterable.iterablessuk.item.SukItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class SukLanguageProvider extends LanguageProvider {

    public SukLanguageProvider(PackOutput packOutput) {
        super(packOutput, IterableSUK.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addItem(SukItems.GOLD_COIN, "Gold coin");
    }
}
