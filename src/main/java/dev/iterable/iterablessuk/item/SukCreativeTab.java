package dev.iterable.iterablessuk.item;

import dev.iterable.iterablessuk.IterableSUK;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SukCreativeTab {

    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IterableSUK.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + IterableSUK.MODID))
                    .icon(() -> SukItems.GOLD_COIN.get().getDefaultInstance())
                    .displayItems((params, output) ->
                            SukItems.ITEMS.getEntries().forEach(e -> output.accept(e.get())))
                    .build());

    private SukCreativeTab() {}

    public static void register(IEventBus bus) { TABS.register(bus); }
}
