package dev.iterable.iterablessuk.item;

import dev.iterable.iterablessuk.IterableSUK;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SukItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(IterableSUK.MODID);

    public static final DeferredItem<Item> GOLD_COIN = ITEMS.registerSimpleItem("gold_coin");

    private SukItems() {}

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
