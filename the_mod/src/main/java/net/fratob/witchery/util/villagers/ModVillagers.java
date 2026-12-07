package net.fratob.witchery.util.villagers;
import com.google.common.collect.ImmutableSet;

import net.fratob.witchery.Witchery;
import net.fratob.witchery.block.ModBlocks;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModVillagers {
    public static final DeferredRegister<PoiType> POI_TYPES =
        DeferredRegister.create(ForgeRegistries.POI_TYPES, Witchery.MODID);
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFFESIONS = 
        DeferredRegister.create(ForgeRegistries.VILLAGER_PROFESSIONS, Witchery.MODID);
        
    public static final RegistryObject<PoiType> CRYSTAL_POI = POI_TYPES.register("crystal_poi",
        () -> new PoiType(ImmutableSet.copyOf(ModBlocks.CRYSTAL_ORE.get().getStateDefinition().getPossibleStates()),
        1, 1));
    public static final RegistryObject<VillagerProfession> CRYSTAL_MASTER = 
        VILLAGER_PROFFESIONS.register("crystal_master", () -> new VillagerProfession("crystal_master",
            holder -> holder.get() == CRYSTAL_POI.get(), holder -> holder.get() == CRYSTAL_POI.get(),
            ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_ARMORER));
    
    
    public static void register(IEventBus eventBus){
        POI_TYPES.register(eventBus);
        VILLAGER_PROFFESIONS.register(eventBus);
    }

}
