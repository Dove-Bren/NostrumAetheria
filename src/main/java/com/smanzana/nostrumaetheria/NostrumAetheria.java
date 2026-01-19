package com.smanzana.nostrumaetheria;

import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.smanzana.nostrumaetheria.api.proxy.APIProxy;
import com.smanzana.nostrumaetheria.init.ModInit;
import com.smanzana.nostrumaetheria.integration.curios.CuriosAetheriaProxy;
import com.smanzana.nostrumaetheria.integration.curios.CuriosClientProxy;
import com.smanzana.nostrumaetheria.proxy.AetheriaAPIProxy;
import com.smanzana.nostrumaetheria.proxy.ClientProxy;
import com.smanzana.nostrumaetheria.proxy.CommonProxy;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import top.theillusivec4.curios.api.CuriosApi;

@Mod(NostrumAetheria.MODID)
public class NostrumAetheria
{
    public static final String MODID = "nostrumaetheria";
    public static NostrumAetheria instance;
    public static CommonProxy proxy;
    public static CuriosAetheriaProxy curios;
    public static Logger logger = LogManager.getLogger(MODID);
    public static Random random = new Random();
    
    public NostrumAetheria(FMLJavaModLoadingContext context) {
    	instance = this;
    	
    	proxy = DistExecutor.unsafeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);
    	curios = DistExecutor.unsafeRunForDist(() -> CuriosClientProxy::new, () -> CuriosAetheriaProxy::new);
    	
    	APIProxy.handler = new AetheriaAPIProxy();
    	
    	if (ModList.get().isLoaded(CuriosApi.MODID)) {
			curios.enable();
		}
    	
    	ModInit.addRegistries(context);
		
	    //InfineAetherBlock.instance().setCreativeTab(APIProxy.creativeTab);
		//FMLJavaModLoadingContext.get().getModEventBus().register(this);
    }

	public static ResourceLocation Loc(String string) {
		return ResourceLocation.fromNamespaceAndPath(MODID, string);
	}
}
