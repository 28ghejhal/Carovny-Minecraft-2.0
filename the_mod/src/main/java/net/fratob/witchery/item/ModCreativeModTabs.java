package net.fratob.witchery.item;

import net.fratob.witchery.Witchery;
import net.fratob.witchery.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

// Same process in ModItems.java
public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS = 
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Witchery.MODID);

    // Add Witchery tab with icon texture of White Berry
    public static final RegistryObject<CreativeModeTab> WITCHERY_TAB = CREATIVE_MOD_TABS.register("witchery_tab", 
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.WHITE_BERRIES.get()))
                    .title(Component.translatable("creativetab.witchery_tab"))
                    // Define items that you want in a tab
                    .displayItems((pParameters, pOutput) -> {
                        // Custom Item
                        pOutput.accept(ModItems.WHITE_BERRIES.get());
                        pOutput.accept(ModItems.MANA_BERRIES.get());

                        pOutput.accept(ModItems.WAND_OF_LIGHT.get());
                        pOutput.accept(ModItems.WAND_OF_ICE.get());

                        pOutput.accept(ModItems.CRYSTAL.get());
                        pOutput.accept(ModItems.MANA_CRYSTAL.get());
                        pOutput.accept(ModItems.LIGHT_CRYSTAL.get());
                        pOutput.accept(ModItems.ICE_CRYSTAL.get());
                        pOutput.accept(ModItems.FIRE_CRYSTAL.get());
                        
                        pOutput.accept(ModItems.MANA_POWDER.get());
                        pOutput.accept(ModItems.ICE_POWDER.get());
                        pOutput.accept(ModItems.FIRE_POWDER.get());


                        pOutput.accept(ModBlocks.CRYSTAL_ORE.get());
                        pOutput.accept(ModBlocks.DEEPSLATE_CRYSTAL_ORE.get());

                        pOutput.accept(ModBlocks.DESTILLERY_STATION.get());

                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MOD_TABS.register(eventBus);
    }

}
