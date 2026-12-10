package com.ludwici.moblootvariants;

import com.ludwici.moblootvariants.datagen.VariantLootModifier;
import com.mojang.serialization.MapCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

@Mod(MobLootVariants.MODID)
public class MobLootVariants
{
    public static final String MODID = "moblootvariants";

    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> GLOBAL_LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MODID);

    public static final Supplier<MapCodec<VariantLootModifier>> ADD_VARIANT_LOOT =
            GLOBAL_LOOT_MODIFIER_SERIALIZERS.register("add_vairant_loot", () -> VariantLootModifier.CODEC);

    public MobLootVariants(IEventBus modEventBus, ModContainer modContainer) {
        GLOBAL_LOOT_MODIFIER_SERIALIZERS.register(modEventBus);
    }
}
