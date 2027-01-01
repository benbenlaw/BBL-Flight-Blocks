package com.benbenlaw.flightblocks.data;

import com.benbenlaw.flightblocks.block.FBBLocks;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.data.loot.packs.VanillaBlockLoot;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class FBLootTableProvider extends VanillaBlockLoot {

    private final Set<Block> knownBlocks = new ReferenceOpenHashSet<>();

    public FBLootTableProvider(LootTableSubProvider.Context context) {
        super(context);
    }

    @Override
    protected void generate() {
        this.dropSelf(FBBLocks.FLIGHT_BLOCK.get());
    }

    @Override
    protected void add(@NotNull Block block, @NotNull LootTable.Builder table) {
        super.add(block, table);
        knownBlocks.add(block);
    }

    @NotNull
    @Override
    public Iterable<Block> getKnownBlocks() {
        return knownBlocks;
    }
}
