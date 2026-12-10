package com.ludwici.moblootvariants.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;

import java.util.stream.Stream;

public class ModEntityLootTableGenerator extends EntityLootSubProvider {

    protected ModEntityLootTableGenerator(HolderLookup.Provider registries) {
        super(FeatureFlags.DEFAULT_FLAGS, registries);
    }

    @Override
    public void generate() {

    }

//    @Override
//    protected Stream<EntityType<?>> getKnownEntityTypes() {
//        return super.getKnownEntityTypes();
//    }
}
