package net.fratob.witchery;

import com.mojang.logging.LogUtils;

import net.fratob.witchery.block.ModBlocks;

import net.fratob.witchery.entity.ModEntities;
import net.fratob.witchery.entity.client.owlrenderer;
import net.fratob.witchery.block.entity.ModBlockEntities;
import net.fratob.witchery.item.ModCreativeModTabs;
import net.fratob.witchery.item.ModItems;
import net.fratob.witchery.recipe.ModRecipes;
import net.fratob.witchery.screen.DestilleryStationScreen;
import net.fratob.witchery.screen.ModMenuTypes;
import net.fratob.witchery.util.villagers.ModVillagers;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file*
@Mod(Witchery.MODID)
public class Witchery {
    // Define mod id in a common place for everything to reference*
    public static final String MODID = "fratob_witchery";
    // Directly reference a slf4j logger*
    private static final Logger LOGGER = LogUtils.getLogger();

    public Witchery(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        // Register new Creative Mod Tab (Same process with items)
        ModCreativeModTabs.register(modEventBus);
        // Register ModItems
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModVillagers.register(modEventBus);
        ModEntities.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModRecipes.register(modEventBus);

        // Register the commonSetup method for modloading*
        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab*
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us*
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    // Method that everytime that user open creative inventory add items (White_Berry) to the Ingredients Tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.WHITE_BERRIES);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call*
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent*
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(ModEntities.OWL.get(), owlrenderer::new);
            // Connect menu and screen
            MenuScreens.register(ModMenuTypes.DESTILLERY_STATION.get(), DestilleryStationScreen::new);

        }
    }
}
