package dev.iterable.iterablessuk.datagen;

import dev.iterable.iterablessuk.IterableSUK;
import dev.iterable.iterablessuk.item.SukItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class SukItemModelProvider extends ItemModelProvider {
    public SukItemModelProvider(PackOutput out, ExistingFileHelper efh) {
        super(out, IterableSUK.MODID, efh);
    }

    @Override
    protected void registerModels() {
        SukItems.ITEMS.getEntries().stream()
                .filter(e -> !(e.get() instanceof BlockItem))
                .forEach(e -> basicItem(e.get()));
    }
}
