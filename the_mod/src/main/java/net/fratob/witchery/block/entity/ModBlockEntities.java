package net.fratob.witchery.block.entity;

import net.fratob.witchery.Witchery;
import net.fratob.witchery.block.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

// Register new block entities (cca similar as items or blocks)
public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = 
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Witchery.MODID);

    public static final RegistryObject<BlockEntityType<DestilleryStationBlockEntity>> DESTILLERY_STATION_BE =
            BLOCK_ENTITIES.register("destillery_station_be", () -> 
                BlockEntityType.Builder.of(DestilleryStationBlockEntity::new,
                    ModBlocks.DESTILLERY_STATION.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }

}
