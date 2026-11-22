package com.barlinc.unusual_prehistory.registry;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class UP2LootTables {

    public static final ResourceKey<LootTable> AUSTRORAPTOR_SHEARING = ResourceKey.create(Registries.LOOT_TABLE, UnusualPrehistory2.modPrefix("entities/austroraptor_shearing"));
}
