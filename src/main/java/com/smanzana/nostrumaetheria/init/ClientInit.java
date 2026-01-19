package com.smanzana.nostrumaetheria.init;

import com.smanzana.nostrumaetheria.NostrumAetheria;
import com.smanzana.nostrumaetheria.blocks.AetheriaBlocks;
import com.smanzana.nostrumaetheria.client.gui.container.ActivePendantGui;
import com.smanzana.nostrumaetheria.client.gui.container.AetherBoilerGui;
import com.smanzana.nostrumaetheria.client.gui.container.AetherChargerGui;
import com.smanzana.nostrumaetheria.client.gui.container.AetherFurnaceGui;
import com.smanzana.nostrumaetheria.client.gui.container.AetherRepairerGui;
import com.smanzana.nostrumaetheria.client.gui.container.AetherUnravelerGui;
import com.smanzana.nostrumaetheria.client.gui.container.AetheriaContainers;
import com.smanzana.nostrumaetheria.client.gui.container.WispBlockGui;
import com.smanzana.nostrumaetheria.client.render.AetherBathRenderer;
import com.smanzana.nostrumaetheria.client.render.AetherBatteryRenderer;
import com.smanzana.nostrumaetheria.client.render.AetherRelayRenderer;
import com.smanzana.nostrumaetheria.client.render.LensHolderBlockEntityRenderer;
import com.smanzana.nostrumaetheria.client.render.RenderAetherBatteryMinecart;
import com.smanzana.nostrumaetheria.client.render.TileEntityAetherDebugRenderer;
import com.smanzana.nostrumaetheria.client.render.TileEntityAetherInfuserRenderer;
import com.smanzana.nostrumaetheria.client.render.TileEntityWispBlockRenderer;
import com.smanzana.nostrumaetheria.entity.AetheriaEntityTypes;
import com.smanzana.nostrumaetheria.integration.curios.items.AetherCloakItem;
import com.smanzana.nostrumaetheria.tiles.AetheriaTileEntities;
import com.smanzana.nostrummagica.client.render.entity.WispRenderer;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/**
 * Client handler for MOD bus events.
 * MOD bus is not game event bus.
 * @author Skyler
 *
 */
@Mod.EventBusSubscriber(modid = NostrumAetheria.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientInit {
	
	@SubscribeEvent
	public static void clientSetup(FMLClientSetupEvent event) {
		MenuScreens.register(AetheriaContainers.ActivePendant.get(), ActivePendantGui.ActivePendantGuiContainer::new);
		MenuScreens.register(AetheriaContainers.Boiler.get(), AetherBoilerGui.AetherBoilerGuiContainer::new);
		MenuScreens.register(AetheriaContainers.Charger.get(), AetherChargerGui.AetherChargerGuiContainer::new);
		MenuScreens.register(AetheriaContainers.Furnace.get(), AetherFurnaceGui.AetherFurnaceGuiContainer::new);
		MenuScreens.register(AetheriaContainers.Repairer.get(), AetherRepairerGui.AetherRepairerGuiContainer::new);
		MenuScreens.register(AetheriaContainers.Unraveler.get(), AetherUnravelerGui.AetherUnravelerGuiContainer::new);
		MenuScreens.register(AetheriaContainers.WispBlock.get(), WispBlockGui.WispBlockGuiContainer::new);
		
		registerBlockRenderLayers();
	}
	
	@SubscribeEvent
	public static final void registerTileEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		TileEntityAetherDebugRenderer.registerFor(event, AetheriaTileEntities.InfiniteBlock.get());
		TileEntityAetherDebugRenderer.registerFor(event, AetheriaTileEntities.Battery.get());
		event.registerBlockEntityRenderer(AetheriaTileEntities.Relay.get(), AetherRelayRenderer::new);
		event.registerBlockEntityRenderer(AetheriaTileEntities.EnhancedRelay.get(), AetherRelayRenderer::new);
		event.registerBlockEntityRenderer(AetheriaTileEntities.Battery.get(),	AetherBatteryRenderer::new);
		event.registerBlockEntityRenderer(AetheriaTileEntities.Bath.get(), AetherBathRenderer::new);
		event.registerBlockEntityRenderer(AetheriaTileEntities.AetherInfuserEnt.get(), TileEntityAetherInfuserRenderer::new);
		event.registerBlockEntityRenderer(AetheriaTileEntities.WispBlockEnt.get(), TileEntityWispBlockRenderer::new);
		event.registerBlockEntityRenderer(AetheriaTileEntities.LensHolder.get(), LensHolderBlockEntityRenderer::new);
	}
	
	private static final void registerBlockRenderLayers() {
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.bath.get(), RenderType.cutoutMipped());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.smallBattery.get(), RenderType.cutoutMipped());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.mediumBattery.get(), RenderType.cutoutMipped());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.largeBattery.get(), RenderType.cutoutMipped());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.giantBattery.get(), RenderType.cutoutMipped());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.boiler.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.charger.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.smallFurnace.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.mediumFurnace.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.largeFurnace.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.infuser.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.pump.get(), RenderType.cutoutMipped());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.relay.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.repairer.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.unraveler.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.enhancedRelay.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.infiteAetherBlock.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.wispBlock.get(), RenderType.solid()); // actually invisible
		ItemBlockRenderTypes.setRenderLayer(AetheriaBlocks.lensHolder.get(), RenderType.solid());
	}
	
	@SubscribeEvent
	public static final void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(AetheriaEntityTypes.batteryCart.get(), RenderAetherBatteryMinecart::new);
		event.registerEntityRenderer(AetheriaEntityTypes.sentinelWisp.get(), WispRenderer::new);
	}
	
	@SubscribeEvent
	public static void registerAllModels(ModelEvent.RegisterAdditional event) {
		// Register extra models to load even if block and items don't reference them.
		for (ResourceLocation loc : AetherCloakItem.AetherCloakModels.AllCapeModels) {
			event.register(loc);
		}
	}

}
