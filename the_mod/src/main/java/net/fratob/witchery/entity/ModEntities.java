package net.fratob.witchery.entity;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.fratob.witchery.Witchery;
import net.fratob.witchery.entity.custom.owlentity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities{
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Witchery.MODID);

    public static void register(IEventBus eventbus){
        ENTITY_TYPES.register(eventbus);
    }
    public static final RegistryObject<EntityType<owlentity>> OWL =
        ENTITY_TYPES.register("owl", () -> EntityType.Builder.of(owlentity::new, MobCategory.CREATURE)
            .sized(0.2f, 0.2f).build("owl"));


   }
