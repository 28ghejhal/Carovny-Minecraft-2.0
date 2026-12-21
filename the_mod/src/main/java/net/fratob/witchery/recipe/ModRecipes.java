package net.fratob.witchery.recipe;

import net.fratob.witchery.Witchery;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

// Register mod recipes similar to items or blocks
public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
        DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, Witchery.MODID);

    public static final RegistryObject<RecipeSerializer> DISTILLING_SERIALIZER =
        SERIALIZERS.register("distilling", () -> DestilleryStationRecipe.Serializer.INSTANCE);

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }

}
