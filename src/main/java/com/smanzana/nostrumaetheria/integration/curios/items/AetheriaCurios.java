package com.smanzana.nostrumaetheria.integration.curios.items;

import java.util.function.Supplier;

import com.smanzana.nostrumaetheria.NostrumAetheria;
import com.smanzana.nostrumaetheria.items.AetheriaItems;
import com.smanzana.nostrummagica.loretag.ILoreTagged;
import com.smanzana.nostrummagica.loretag.LoreRegistry;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AetheriaCurios {
	
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, NostrumAetheria.MODID);

	public static final RegistryObject<ShieldRingItem> ringShieldSmall = register(ShieldRingItem.ID_SMALL, () -> new ShieldRingItem(2, ShieldRingItem.ID_SMALL)); // Requires Aether
	public static final RegistryObject<ShieldRingItem> ringShieldLarge = register(ShieldRingItem.ID_LARGE, () -> new ShieldRingItem(4, ShieldRingItem.ID_LARGE)); // Requires Aether
	public static final RegistryObject<EludeCloakItem> eludeCape = register(EludeCloakItem.ID, () -> new EludeCloakItem()); // Requires Aether
	public static final RegistryObject<AetherCloakItem> aetherCloak = register(AetherCloakItem.ID, () -> new AetherCloakItem()); // Requires Aether
	public static final RegistryObject<AetherSightPendant> sightPendant = register(AetherSightPendant.ID, () -> new AetherSightPendant());
	
	public static Item.Properties PropCurio() {
		return AetheriaItems.PropEquipment();
	}
	
	private static final <T extends Item> RegistryObject<T> register(String id, Supplier<T> item) {
		return ITEMS.register(id, () -> {
			final var rawItem = item.get();
			
			if (item instanceof ILoreTagged loreTagged) {
				LoreRegistry.instance().register(loreTagged);
			}
			
			return rawItem;
		});
	}
}
