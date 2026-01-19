package com.smanzana.nostrumaetheria.items;

import java.util.function.Supplier;

import com.smanzana.nostrumaetheria.NostrumAetheria;
import com.smanzana.nostrumaetheria.api.proxy.AetheriaIDs;
import com.smanzana.nostrumaetheria.blocks.AetheriaBlocks;
import com.smanzana.nostrumaetheria.integration.curios.items.AetheriaCurios;
import com.smanzana.nostrummagica.loretag.ILoreTagged;
import com.smanzana.nostrummagica.loretag.LoreRegistry;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.CreativeModeTabEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = NostrumAetheria.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class AetheriaItems {
	
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, NostrumAetheria.MODID);

	public static final RegistryObject<ActivePendant> activePendant = register(AetheriaIDs.ACTIVE_PENDANT, () -> new ActivePendant());
	public static final RegistryObject<PassivePendant> passivePendant = register(AetheriaIDs.PASSIVE_PENDANT, () -> new PassivePendant());
	public static final RegistryObject<AetherGem> aetherGem = register(AetheriaIDs.AETHER_GEM, () -> new AetherGem());
	public static final RegistryObject<AetherBatteryMinecartItem> aetherBatteryMinecart = register(AetheriaIDs.AETHER_BATTERY_MINECART, () -> new AetherBatteryMinecartItem());
	public static final RegistryObject<NostrumAetherResourceItem> ginsengFlower = register(AetheriaIDs.GINSENG_FLOWER, () -> new NostrumAetherResourceItem(300, 450, PropBase()));
	public static final RegistryObject<NostrumAetherResourceItem> mandrakeFlower = register(AetheriaIDs.MANDRAKE_FLOWER, () -> new NostrumAetherResourceItem(300, 350, PropBase()));
	public static final RegistryObject<ItemAetherLens> spreadAetherLens = register(AetheriaIDs.LENS_SPREAD, () -> new ItemAetherLens(ItemAetherLens.LensType.SPREAD, PropBase()));
	public static final RegistryObject<ItemAetherLens> chargeAetherLens = register(AetheriaIDs.LENS_CHARGE, () -> new ItemAetherLens(ItemAetherLens.LensType.CHARGE, PropBase()));
	public static final RegistryObject<ItemAetherLens> growAetherLens = register(AetheriaIDs.LENS_GROW, () -> new ItemAetherLens(ItemAetherLens.LensType.GROW, PropBase()));
	public static final RegistryObject<ItemAetherLens> swiftnessAetherLens = register(AetheriaIDs.LENS_SWIFTNESS, () -> new ItemAetherLens(ItemAetherLens.LensType.SWIFTNESS, PropBase()));
	public static final RegistryObject<ItemAetherLens> elevatorAetherLens = register(AetheriaIDs.LENS_ELEVATOR, () -> new ItemAetherLens(ItemAetherLens.LensType.ELEVATOR, PropBase()));
	public static final RegistryObject<ItemAetherLens> healAetherLens = register(AetheriaIDs.LENS_HEAL, () -> new ItemAetherLens(ItemAetherLens.LensType.HEAL, PropBase()));
	public static final RegistryObject<ItemAetherLens> boreAetherLens = register(AetheriaIDs.LENS_BORE, () -> new ItemAetherLens(ItemAetherLens.LensType.BORE, PropBase()));
	public static final RegistryObject<ItemAetherLens> reversedBoreAetherLens = register(AetheriaIDs.LENS_BORE_REVERSED, () -> new ItemAetherLens(ItemAetherLens.LensType.BORE_REVERSED, PropBase()));
	public static final RegistryObject<ItemAetherLens> manaRegenAetherLens = register(AetheriaIDs.LENS_MANA_REGEN, () -> new ItemAetherLens(ItemAetherLens.LensType.MANA_REGEN, PropBase()));
	public static final RegistryObject<ItemAetherLens> noSpawnAetherLens = register(AetheriaIDs.LENS_NO_SPAWN, () -> new ItemAetherLens(ItemAetherLens.LensType.NO_SPAWN, PropBase()));
	public static final RegistryObject<AetherSightTool> aetherSightTool = register(AetheriaIDs.AETHER_SIGHT_TOOL, () -> new AetherSightTool());
	
	public static CreativeModeTab creativeTab;
	
	public static Item.Properties PropBase() {
		return new Item.Properties()
				;
	}
	
	public static Item.Properties PropUnstackable() {
		return PropBase()
				.stacksTo(1);
	}
	
	public static Item.Properties PropEquipment() {
		return PropUnstackable()
				;
	}
	
	private static final <T extends Item> RegistryObject<T> register(String id, Supplier<T> item) {
		return ITEMS.register(id, () -> {
			final var rawItem = item.get();
			
			if (item instanceof ILoreTagged loreTag) {
				LoreRegistry.instance().register(loreTag);
			}
			
			return rawItem;
		});
	}

	@SubscribeEvent
	public static final void registerCreativeTabs(CreativeModeTabEvent.Register event) {
		creativeTab = event.registerCreativeModeTab(NostrumAetheria.Loc("items"), b -> {
			b.title(Component.translatable("item_group." + NostrumAetheria.MODID))
				.icon(() -> new ItemStack(AetheriaBlocks.largeBattery.get()))
				.displayItems((params, output) -> {
					output.accept(AetheriaItems.activePendant.get());
					output.accept(AetheriaItems.passivePendant.get());
					output.accept(AetheriaItems.aetherGem.get());
					output.accept(AetheriaItems.aetherBatteryMinecart.get());
					output.accept(AetheriaItems.ginsengFlower.get());
					output.accept(AetheriaItems.mandrakeFlower.get());
					output.accept(AetheriaItems.spreadAetherLens.get());
					output.accept(AetheriaItems.chargeAetherLens.get());
					output.accept(AetheriaItems.growAetherLens.get());
					output.accept(AetheriaItems.swiftnessAetherLens.get());
					output.accept(AetheriaItems.elevatorAetherLens.get());
					output.accept(AetheriaItems.healAetherLens.get());
					output.accept(AetheriaItems.boreAetherLens.get());
					output.accept(AetheriaItems.reversedBoreAetherLens.get());
					output.accept(AetheriaItems.manaRegenAetherLens.get());
					output.accept(AetheriaItems.noSpawnAetherLens.get());
					output.accept(AetheriaItems.aetherSightTool.get());
					
					output.accept(AetheriaBlocks.infiteAetherBlock.get());
					output.accept(AetheriaBlocks.smallBattery.get());
					output.accept(AetheriaBlocks.mediumBattery.get());
					output.accept(AetheriaBlocks.largeBattery.get());
					output.accept(AetheriaBlocks.giantBattery.get());
					output.accept(AetheriaBlocks.relay.get());
					output.accept(AetheriaBlocks.enhancedRelay.get());
					output.accept(AetheriaBlocks.smallFurnace.get());
					output.accept(AetheriaBlocks.mediumFurnace.get());
					output.accept(AetheriaBlocks.largeFurnace.get());
					output.accept(AetheriaBlocks.boiler.get());
					output.accept(AetheriaBlocks.bath.get());
					output.accept(AetheriaBlocks.charger.get());
					output.accept(AetheriaBlocks.repairer.get());
					output.accept(AetheriaBlocks.unraveler.get());
					output.accept(AetheriaBlocks.pump.get());
					output.accept(AetheriaBlocks.wispBlock.get());
					output.accept(AetheriaBlocks.infuser.get());
					output.accept(AetheriaBlocks.lensHolder.get());
				})
				;
		});
	}
	
	@SubscribeEvent
	public static final void buildContents(CreativeModeTabEvent.BuildContents event) {
		if (event.getTab() == creativeTab) {
			if (NostrumAetheria.curios.isEnabled()) {
				event.accept(AetheriaCurios.aetherCloak);
				event.accept(AetheriaCurios.eludeCape);
				event.accept(AetheriaCurios.ringShieldLarge);
				event.accept(AetheriaCurios.ringShieldSmall);
				event.accept(AetheriaCurios.sightPendant);
			}
		}
	}
}
