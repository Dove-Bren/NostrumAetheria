package com.smanzana.nostrumaetheria.loot;

import com.mojang.serialization.Codec;
import com.smanzana.nostrumaetheria.NostrumAetheria;

import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AetheriaLootMods {
	
	public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOTMOD_CODECS = DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, NostrumAetheria.MODID);

	public static final RegistryObject<Codec<AddItemMod>> CODEC_ADDITEMMOD = LOOTMOD_CODECS.register("add_item", () -> AddItemMod.CODEC);
}
