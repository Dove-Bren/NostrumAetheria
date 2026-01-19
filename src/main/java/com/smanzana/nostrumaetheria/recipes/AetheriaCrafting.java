package com.smanzana.nostrumaetheria.recipes;

import com.smanzana.nostrumaetheria.NostrumAetheria;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AetheriaCrafting {
	
	public static final DeferredRegister<RecipeSerializer<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, NostrumAetheria.MODID);

	public static final RegistryObject<AetherCloakColorRecipe.Serializer> aetherCloakColorSerializer = REGISTRY.register(AetherCloakColorRecipe.Serializer.ID, AetherCloakColorRecipe.Serializer::new);
	public static final RegistryObject<AetherCloakToggleRecipe.Serializer> aetherCloakToggleSerializer = REGISTRY.register(AetherCloakToggleRecipe.Serializer.ID, AetherCloakToggleRecipe.Serializer::new);
}
