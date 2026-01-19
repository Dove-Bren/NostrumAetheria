package com.smanzana.nostrumaetheria.tiles;

import com.smanzana.nostrumaetheria.NostrumAetheria;
import com.smanzana.nostrumaetheria.api.proxy.AetheriaIDs;
import com.smanzana.nostrumaetheria.blocks.AetheriaBlocks;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AetheriaTileEntities {
	
	private static final String ID_BATH = "nostrum_aether_altar_te";
	private static final String ID_BATTERY = "aether_battery_te";
	private static final String ID_BOILER = "aether_boiler_block_te";
	private static final String ID_CHARGER = "aether_charger_te";
	private static final String ID_FURNACE = "aether_furnace_block_te";
	private static final String ID_PUMP = "aether_pump_te";
	private static final String ID_RELAY = "aether_relay_te";
	private static final String ID_REPAIRER = "aether_repairer_te";
	private static final String ID_UNRAVELER = "aether_unraveler_te";	
	private static final String ID_INFINITE = "infinite_aether_block_te";
	private static final String ID_WISPBLOCK = AetheriaIDs.WISP_BLOCK + "_entity";
	private static final String ID_INFUSER = AetheriaIDs.AETHER_INFUSER + "_entity";
	private static final String ID_ENHANCED_RELAY = "enhanced_aether_relay_te";
	private static final String ID_LENS_HOLDER = "lens_holder";
	
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, NostrumAetheria.MODID);

	public static final RegistryObject<BlockEntityType<AetherBathTileEntity>> Bath = BLOCK_ENTITIES.register(ID_BATH, () -> BlockEntityType.Builder.of(AetherBathTileEntity::new, AetheriaBlocks.bath.get()).build(null));
	public static final RegistryObject<BlockEntityType<AetherBatteryEntity>> Battery = BLOCK_ENTITIES.register(ID_BATTERY, () -> BlockEntityType.Builder.of(AetherBatteryEntity::new, AetheriaBlocks.smallBattery.get(), AetheriaBlocks.mediumBattery.get(), AetheriaBlocks.largeBattery.get(), AetheriaBlocks.giantBattery.get()).build(null));
	public static final RegistryObject<BlockEntityType<AetherBoilerBlockEntity>> Boiler = BLOCK_ENTITIES.register(ID_BOILER, () -> BlockEntityType.Builder.of(AetherBoilerBlockEntity::new, AetheriaBlocks.boiler.get()).build(null));
	public static final RegistryObject<BlockEntityType<AetherChargerBlockEntity>> Charger = BLOCK_ENTITIES.register(ID_CHARGER, () -> BlockEntityType.Builder.of(AetherChargerBlockEntity::new, AetheriaBlocks.charger.get()).build(null));
	public static final RegistryObject<BlockEntityType<AetherFurnaceBlockEntity>> Furnace = BLOCK_ENTITIES.register(ID_FURNACE, () -> BlockEntityType.Builder.of(AetherFurnaceBlockEntity::new, AetheriaBlocks.smallFurnace.get(), AetheriaBlocks.mediumFurnace.get(), AetheriaBlocks.largeFurnace.get()).build(null));
	public static final RegistryObject<BlockEntityType<AetherPumpBlockEntity>> Pump = BLOCK_ENTITIES.register(ID_PUMP, () -> BlockEntityType.Builder.of(AetherPumpBlockEntity::new, AetheriaBlocks.pump.get()).build(null));
	public static final RegistryObject<BlockEntityType<AetherRelayEntity>> Relay = BLOCK_ENTITIES.register(ID_RELAY, () -> BlockEntityType.Builder.of(AetherRelayEntity::new, AetheriaBlocks.relay.get()).build(null));
	public static final RegistryObject<BlockEntityType<AetherRepairerBlockEntity>> Repairer = BLOCK_ENTITIES.register(ID_REPAIRER, () -> BlockEntityType.Builder.of(AetherRepairerBlockEntity::new, AetheriaBlocks.repairer.get()).build(null));
	public static final RegistryObject<BlockEntityType<AetherUnravelerBlockEntity>> Unraveler = BLOCK_ENTITIES.register(ID_UNRAVELER, () -> BlockEntityType.Builder.of(AetherUnravelerBlockEntity::new, AetheriaBlocks.unraveler.get()).build(null));
	public static final RegistryObject<BlockEntityType<InfiniteAetherBlockEntity>> InfiniteBlock = BLOCK_ENTITIES.register(ID_INFINITE, () -> BlockEntityType.Builder.of(InfiniteAetherBlockEntity::new, AetheriaBlocks.infiteAetherBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<WispBlockTileEntity>> WispBlockEnt = BLOCK_ENTITIES.register(ID_WISPBLOCK, () -> BlockEntityType.Builder.of(WispBlockTileEntity::new, AetheriaBlocks.wispBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<AetherInfuserTileEntity>> AetherInfuserEnt = BLOCK_ENTITIES.register(ID_INFUSER, () -> BlockEntityType.Builder.of(AetherInfuserTileEntity::new, AetheriaBlocks.infuser.get()).build(null));
	public static final RegistryObject<BlockEntityType<EnhancedAetherRelayEntity>> EnhancedRelay = BLOCK_ENTITIES.register(ID_ENHANCED_RELAY, () -> BlockEntityType.Builder.of(EnhancedAetherRelayEntity::new, AetheriaBlocks.enhancedRelay.get()).build(null));
	public static final RegistryObject<BlockEntityType<LensHolderBlockEntity>> LensHolder = BLOCK_ENTITIES.register(ID_LENS_HOLDER, () -> BlockEntityType.Builder.of(LensHolderBlockEntity::new, AetheriaBlocks.lensHolder.get()).build(null));
}
