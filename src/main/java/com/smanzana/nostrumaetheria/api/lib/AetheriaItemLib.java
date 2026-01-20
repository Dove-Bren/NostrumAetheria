package com.smanzana.nostrumaetheria.api.lib;

import com.smanzana.nostrumaetheria.NostrumAetheria;
import com.smanzana.nostrumaetheria.api.proxy.AetheriaIDs;
import com.smanzana.nostrumaetheria.items.ActivePendant;
import com.smanzana.nostrumaetheria.items.AetherBatteryMinecartItem;
import com.smanzana.nostrumaetheria.items.AetherGem;
import com.smanzana.nostrumaetheria.items.AetherSightTool;
import com.smanzana.nostrumaetheria.items.ItemAetherLens;
import com.smanzana.nostrumaetheria.items.NostrumAetherResourceItem;
import com.smanzana.nostrumaetheria.items.PassivePendant;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AetheriaItemLib {

	public static final RegistryObject<ActivePendant> activePendant = get(AetheriaIDs.ACTIVE_PENDANT);
	public static final RegistryObject<PassivePendant> passivePendant = get(AetheriaIDs.PASSIVE_PENDANT);
	public static final RegistryObject<AetherGem> aetherGem = get(AetheriaIDs.AETHER_GEM);
	public static final RegistryObject<AetherBatteryMinecartItem> aetherBatteryMinecart = get(AetheriaIDs.AETHER_BATTERY_MINECART);
	public static final RegistryObject<NostrumAetherResourceItem> ginsengFlower = get(AetheriaIDs.GINSENG_FLOWER);
	public static final RegistryObject<NostrumAetherResourceItem> mandrakeFlower = get(AetheriaIDs.MANDRAKE_FLOWER);
	public static final RegistryObject<ItemAetherLens> spreadAetherLens = get(AetheriaIDs.LENS_SPREAD);
	public static final RegistryObject<ItemAetherLens> chargeAetherLens = get(AetheriaIDs.LENS_CHARGE);
	public static final RegistryObject<ItemAetherLens> growAetherLens = get(AetheriaIDs.LENS_GROW);
	public static final RegistryObject<ItemAetherLens> swiftnessAetherLens = get(AetheriaIDs.LENS_SWIFTNESS);
	public static final RegistryObject<ItemAetherLens> elevatorAetherLens = get(AetheriaIDs.LENS_ELEVATOR);
	public static final RegistryObject<ItemAetherLens> healAetherLens = get(AetheriaIDs.LENS_HEAL);
	public static final RegistryObject<ItemAetherLens> boreAetherLens = get(AetheriaIDs.LENS_BORE);
	public static final RegistryObject<ItemAetherLens> reversedBoreAetherLens = get(AetheriaIDs.LENS_BORE_REVERSED);
	public static final RegistryObject<ItemAetherLens> manaRegenAetherLens = get(AetheriaIDs.LENS_MANA_REGEN);
	public static final RegistryObject<ItemAetherLens> noSpawnAetherLens = get(AetheriaIDs.LENS_NO_SPAWN);
	public static final RegistryObject<AetherSightTool> aetherSightTool = get(AetheriaIDs.AETHER_SIGHT_TOOL);
	
	protected static final <T extends Item> RegistryObject<T> get(String id) {
		return RegistryObject.create(NostrumAetheria.Loc(id), ForgeRegistries.ITEMS);
	}
}
