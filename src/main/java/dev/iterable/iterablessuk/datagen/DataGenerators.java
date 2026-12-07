package dev.iterable.iterablessuk.datagen;

import dev.iterable.iterablessuk.IterableSUK;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = IterableSUK.MODID)
public class DataGenerators {

    @SubscribeEvent
    public static void gather(GatherDataEvent event) {
        var gen = event.getGenerator();
        var out = gen.getPackOutput();

        gen.addProvider(event.includeClient(), new SukBlockStateProvider(out, event.getExistingFileHelper()));
        gen.addProvider(event.includeClient(), new SukItemModelProvider(out, event.getExistingFileHelper()));
        gen.addProvider(event.includeClient(), new SukLanguageProvider(out));

        gen.addProvider(event.includeServer(),
                new SukBlockTagProvider(out, event.getLookupProvider(), event.getExistingFileHelper()));
        gen.addProvider(event.includeServer(), new LootTableProvider(out, Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(SukBlockLootTables::new, LootContextParamSets.BLOCK)),
                event.getLookupProvider()));
    }
}
