package com.smanzana.nostrumaetheria.blocks;

import java.util.function.Supplier;

import com.smanzana.nostrumaetheria.NostrumAetheria;
import com.smanzana.nostrumaetheria.api.proxy.AetheriaIDs;
import com.smanzana.nostrumaetheria.items.AetheriaItems;
import com.smanzana.nostrummagica.loretag.ILoreTagged;
import com.smanzana.nostrummagica.loretag.LoreRegistry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AetheriaBlocks {
	
	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, NostrumAetheria.MODID);
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, NostrumAetheria.MODID);
	
	public static final RegistryObject<InfiniteAetherBlock> infiteAetherBlock = registerBlockItem(AetheriaIDs.INFINITE_AETHER_BLOCK, () -> new InfiniteAetherBlock());
	public static final RegistryObject<AetherBatteryBlock> smallBattery = registerBlockItem(AetheriaIDs.SMALL_BATTERY, () -> new AetherBatteryBlock(AetherBatteryBlock.Size.SMALL));
	public static final RegistryObject<AetherBatteryBlock> mediumBattery = registerBlockItem(AetheriaIDs.MEDIUM_BATTERY, () -> new AetherBatteryBlock(AetherBatteryBlock.Size.MEDIUM));
	public static final RegistryObject<AetherBatteryBlock> largeBattery = registerBlockItem(AetheriaIDs.LARGE_BATTERY, () -> new AetherBatteryBlock(AetherBatteryBlock.Size.LARGE));
	public static final RegistryObject<AetherBatteryBlock> giantBattery = registerBlockItem(AetheriaIDs.GIANT_BARRY, () -> new AetherBatteryBlock(AetherBatteryBlock.Size.GIANT));
	public static final RegistryObject<AetherRelay> relay = registerBlockItem(AetheriaIDs.RELAY, () -> new AetherRelay());
	public static final RegistryObject<EnhancedAetherRelay> enhancedRelay = registerBlockItem(AetheriaIDs.ENHANCED_RELAY, () -> new EnhancedAetherRelay());
	public static final RegistryObject<AetherFurnaceBlock> smallFurnace = registerBlockItem(AetheriaIDs.SMALL_FURNACE, () -> new AetherFurnaceBlock(AetherFurnaceBlock.Type.SMALL));
	public static final RegistryObject<AetherFurnaceBlock> mediumFurnace = registerBlockItem(AetheriaIDs.MEDIUM_FURNACE, () -> new AetherFurnaceBlock(AetherFurnaceBlock.Type.MEDIUM));
	public static final RegistryObject<AetherFurnaceBlock> largeFurnace = registerBlockItem(AetheriaIDs.LARGE_FURNACE, () -> new AetherFurnaceBlock(AetherFurnaceBlock.Type.LARGE));
	public static final RegistryObject<AetherBoilerBlock> boiler = registerBlockItem(AetheriaIDs.BOILER, () -> new AetherBoilerBlock());
	public static final RegistryObject<AetherBathBlock> bath = registerBlockItem(AetheriaIDs.BATH, () -> new AetherBathBlock());
	public static final RegistryObject<AetherChargerBlock> charger = registerBlockItem(AetheriaIDs.CHARGER, () -> new AetherChargerBlock());
	public static final RegistryObject<AetherRepairerBlock> repairer = registerBlockItem(AetheriaIDs.REPAIRER, () -> new AetherRepairerBlock());
	public static final RegistryObject<AetherUnravelerBlock> unraveler = registerBlockItem(AetheriaIDs.UNRAVELER, () -> new AetherUnravelerBlock());
	public static final RegistryObject<AetherPumpBlock> pump = registerBlockItem(AetheriaIDs.PUMP, () -> new AetherPumpBlock());
	public static final RegistryObject<WispBlock> wispBlock = registerBlockItem(AetheriaIDs.WISP_BLOCK, () -> new WispBlock());
	public static final RegistryObject<AetherInfuser> infuser = registerBlockItem(AetheriaIDs.AETHER_INFUSER, () -> new AetherInfuser());
	public static final RegistryObject<LensHolderBlock> lensHolder = registerBlockItem(AetheriaIDs.LENS_HOLDER, () -> new LensHolderBlock());

	private static <T extends Block> RegistryObject<T> registerBlockItem(String id, Supplier<T> block) {
		final var registryObject = registerBlock(id, block);
		ITEMS.register(id, () -> {
			return new BlockItem(registryObject.get(), AetheriaItems.PropBase());
		});
		return registryObject;
	}
	
    private static <T extends Block> RegistryObject<T> registerBlock(String id, Supplier<T> block) {
    	return BLOCKS.register(id, () -> {
    		final var rawBlock = block.get();
    		
    		if (block instanceof ILoreTagged loreTag) {
    			LoreRegistry.instance().register(loreTag);
    		}
    		
    		return rawBlock;
    	});
    }
}
