package net.fratob.witchery.event;

import net.fratob.witchery.Witchery;
import net.fratob.witchery.entity.ModEntities;
import net.fratob.witchery.entity.custom.owlentity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Witchery.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvent {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event){
        event.put(ModEntities.OWL.get(), owlentity.createAttributes().build());
    }
}
