package com.smanzana.nostrumaetheria.client.gui.container;

import com.smanzana.nostrumaetheria.NostrumAetheria;

import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AetheriaContainers {
	
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, NostrumAetheria.MODID);

	public static final RegistryObject<MenuType<ActivePendantGui.ActivePendantContainer>> ActivePendant = REGISTRY.register(ActivePendantGui.ActivePendantContainer.ID, () -> IForgeMenuType.create(ActivePendantGui.ActivePendantContainer::FromNetwork));
	public static final RegistryObject<MenuType<AetherBoilerGui.AetherBoilerContainer>> Boiler = REGISTRY.register(AetherBoilerGui.AetherBoilerContainer.ID, () -> IForgeMenuType.create(AetherBoilerGui.AetherBoilerContainer::FromNetwork));
	public static final RegistryObject<MenuType<AetherChargerGui.AetherChargerContainer>> Charger = REGISTRY.register(AetherChargerGui.AetherChargerContainer.ID, () -> IForgeMenuType.create(AetherChargerGui.AetherChargerContainer::FromNetwork));
	public static final RegistryObject<MenuType<AetherFurnaceGui.AetherFurnaceContainer>> Furnace = REGISTRY.register(AetherFurnaceGui.AetherFurnaceContainer.ID, () -> IForgeMenuType.create(AetherFurnaceGui.AetherFurnaceContainer::FromNetwork));
	public static final RegistryObject<MenuType<AetherRepairerGui.AetherRepairerContainer>> Repairer = REGISTRY.register(AetherRepairerGui.AetherRepairerContainer.ID, () -> IForgeMenuType.create(AetherRepairerGui.AetherRepairerContainer::FromNetwork));
	public static final RegistryObject<MenuType<AetherUnravelerGui.AetherUnravelerContainer>> Unraveler = REGISTRY.register(AetherUnravelerGui.AetherUnravelerContainer.ID, () -> IForgeMenuType.create(AetherUnravelerGui.AetherUnravelerContainer::FromNetwork));
	public static final RegistryObject<MenuType<WispBlockGui.WispBlockContainer>> WispBlock = REGISTRY.register(WispBlockGui.WispBlockContainer.ID, () -> IForgeMenuType.create(WispBlockGui.WispBlockContainer::FromNetwork));
}
