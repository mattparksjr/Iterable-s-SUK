package dev.iterable.iterablessuk.block;

import dev.iterable.iterablessuk.IterableSUK;
import dev.iterable.iterablessuk.item.SukItems;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class SukBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(IterableSUK.MODID);

    public static final DeferredBlock<Block> CITY_CORE = register("city_core",
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0f).requiresCorrectToolForDrops());

    // Custom block class: use registerBlock with a constructor reference
    // public static final DeferredBlock<BuildBoxBlock> BUILD_BOX = register("build_box", BuildBoxBlock::new, props);

    private static DeferredBlock<Block> register(String name, BlockBehaviour.Properties props) {
        DeferredBlock<Block> block = BLOCKS.registerSimpleBlock(name, props);
        SukItems.ITEMS.registerSimpleBlockItem(name, block);
        return block;
    }

    private static <B extends Block> DeferredBlock<B> register(String name,
                                                               Function<BlockBehaviour.Properties, B> factory, BlockBehaviour.Properties props) {
        DeferredBlock<B> block = BLOCKS.registerBlock(name, factory, props);
        SukItems.ITEMS.registerSimpleBlockItem(name, block);
        return block;
    }

    private SukBlocks() {
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
