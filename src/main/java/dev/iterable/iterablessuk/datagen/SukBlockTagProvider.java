package dev.iterable.iterablessuk.datagen;

import dev.iterable.iterablessuk.IterableSUK;
import dev.iterable.iterablessuk.block.SukBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class SukBlockTagProvider extends BlockTagsProvider {

    public SukBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                               @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, IterableSUK.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(SukBlocks.CITY_CORE.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(SukBlocks.CITY_CORE.get());
    }

}
