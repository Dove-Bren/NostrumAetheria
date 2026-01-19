package com.smanzana.nostrumaetheria.entity;

import com.smanzana.nostrumaetheria.NostrumAetheria;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = NostrumAetheria.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class AetheriaEntityTypes {
	
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, NostrumAetheria.MODID);

	public static final RegistryObject<EntityType<EntityAetherBatteryMinecart>> batteryCart = REGISTRY.register(EntityAetherBatteryMinecart.ID, () -> EntityType.Builder.<EntityAetherBatteryMinecart>of(EntityAetherBatteryMinecart::new, MobCategory.MISC)
			.sized(0.98F, 0.7F)
			.setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false)
		.build(""));
	public static final RegistryObject<EntityType<SentinelWispEntity>> sentinelWisp = REGISTRY.register(SentinelWispEntity.ID, () -> EntityType.Builder.<SentinelWispEntity>of(SentinelWispEntity::new, MobCategory.CREATURE)
			.setTrackingRange(64).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false)
			.sized(.75F, .75F)
		.build(""));
	
	@SubscribeEvent
	public static void registerEntityPlacement(FMLCommonSetupEvent event) {
		; // No naturally spawning entities
	}
	
	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(sentinelWisp.get(), SentinelWispEntity.BuildSentinelAttributes().build());
		// No attributes event.put(batteryCart, EntityAetherBatteryMinecart.BuildAttributes().create());
	}
	
}
