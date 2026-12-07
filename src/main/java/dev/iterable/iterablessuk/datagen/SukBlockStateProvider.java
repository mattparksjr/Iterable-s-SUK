package dev.iterable.iterablessuk.datagen;

import dev.iterable.iterablessuk.IterableSUK;
import dev.iterable.iterablessuk.block.SukBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class SukBlockStateProvider extends BlockStateProvider {

    public SukBlockStateProvider(PackOutput output, ExistingFileHelper efh) {
        super(output, IterableSUK.MODID, efh);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(SukBlocks.CITY_CORE.get(), cubeAll(SukBlocks.CITY_CORE.get()));
    }
}
