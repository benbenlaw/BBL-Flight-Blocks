package com.benbenlaw.flightblocks.data;

import com.benbenlaw.flightblocks.FlightBlocks;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = FlightBlocks.MOD_ID)
public class FBDataGenerator {

    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.gatherFor(FlightBlocks.MOD_ID)
                .lootTable(new LootTableProvider.SubProviderEntry(FBLootTableProvider::new, LootContextParamSets.BLOCK))
                .recipe(FBRecipeProvider::new);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(output -> new FBBlockTags(output, event.registries()));
        event.addProvider(FBLangProvider::new);
        //event.addProvider(FBModelProvider::new);
    }

}
