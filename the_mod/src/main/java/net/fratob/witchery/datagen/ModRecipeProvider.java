package net.fratob.witchery.datagen;

import java.util.List;
import java.util.function.Consumer;

import net.fratob.witchery.Witchery;
import net.fratob.witchery.block.ModBlocks;
import net.fratob.witchery.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

// Autogenerate recipes like smelting etc.
public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder{
    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    private static final List<ItemLike> CRYSTAL_SMELTABLES = List.of(ModBlocks.CRYSTAL_ORE.get(), ModBlocks.DEEPSLATE_CRYSTAL_ORE.get());

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        CrystalShaped(pWriter, ModItems.MANA_CRYSTAL.get(), ModItems.MANA_POWDER.get());
        CrystalShaped(pWriter, ModItems.LIGHT_CRYSTAL.get(), Items.GLOWSTONE_DUST);
        CrystalShaped(pWriter, ModItems.ICE_CRYSTAL.get(), ModItems.ICE_POWDER.get());
        CrystalShaped(pWriter, ModItems.FIRE_CRYSTAL.get(), ModItems.FIRE_POWDER.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.WAND_OF_LIGHT.get())
                .pattern("  L")
                .pattern(" S ")
                .pattern("S  ")
                .define('L', ModItems.LIGHT_CRYSTAL.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.LIGHT_CRYSTAL.get()), has(ModItems.LIGHT_CRYSTAL.get()))
                .save(pWriter);
         
         ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.WAND_OF_ICE.get())
                .pattern(" NI")
                .pattern(" SN")
                .pattern("S  ")
                .define('I', ModItems.ICE_CRYSTAL.get())
                .define('S', Items.STICK)
                .define('N', Items.IRON_NUGGET)
                .unlockedBy(getHasName(ModItems.ICE_CRYSTAL.get()), has(ModItems.ICE_CRYSTAL.get()))
                .save(pWriter);


        oreBlasting(pWriter, CRYSTAL_SMELTABLES, RecipeCategory.MISC, ModItems.CRYSTAL.get(), 0.7f, 100, "crystal");
        oreSmelting(pWriter, CRYSTAL_SMELTABLES, RecipeCategory.MISC, ModItems.CRYSTAL.get(), 0.7f, 200, "crystal");
    }



    private static void CrystalShaped(Consumer<FinishedRecipe> pWriter, ItemLike pResult, ItemLike pPowder) {
         ShapedRecipeBuilder.shaped(RecipeCategory.MISC, pResult)
                  .pattern("CPC")
                  .pattern("PDP")
                  .pattern("CPC")
                  .define('C', ModItems.CRYSTAL.get())
                  .define('P', pPowder)
                  .define('D', Items.DIAMOND)
                  .unlockedBy(getHasName(ModItems.CRYSTAL.get()), has(ModItems.CRYSTAL.get()))
                  .unlockedBy(getHasName(pPowder), has(pPowder))
                  .save(pWriter);
    }
    // Sadly minecraft RecipeProvider does not support different MODIDs, so I have to copy all of them once more

    protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
      oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

   protected static void oreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
      oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
   }

   protected static void oreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
      for(ItemLike itemlike : pIngredients) {
         SimpleCookingRecipeBuilder
         .generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer)
         .group(pGroup)
         .unlockedBy(getHasName(itemlike), has(itemlike))
         .save(pFinishedRecipeConsumer, Witchery.MODID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
      }
   }

}
