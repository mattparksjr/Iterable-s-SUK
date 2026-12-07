package dev.iterable.iterablessuk.datagen;

import dev.iterable.iterablessuk.block.SukBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class SukBlockLootTables extends BlockLootSubProvider {
    public SukBlockLootTables(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        SukBlocks.BLOCKS.getEntries().forEach(b -> dropSelf(b.get()));
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return SukBlocks.BLOCKS.getEntries().stream().map(h -> (Block) h.get())::iterator;
    }
}
