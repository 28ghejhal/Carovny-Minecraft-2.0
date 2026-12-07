package net.fratob.witchery.event;

import java.util.List;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.fratob.witchery.Witchery;
import net.fratob.witchery.item.ModItems;
import net.fratob.witchery.util.villagers.ModVillagers;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Witchery.MODID)
public class ModEvents {
    @SubscribeEvent 
    public static void addCustomTrades(VillagerTradesEvent event){
        if(event.getType() == ModVillagers.CRYSTAL_MASTER.get()){
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();;
            
            //For level 1
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 2),
                new ItemStack(ModItems.MANA_BERRIES.get(), 6),
                10, 8, 0.02f));
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 2),
                new ItemStack(ModItems.WHITE_BERRIES.get(), 6),
                10, 8, 0.02f));
            
            //For level 2
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 5),
                new ItemStack(ModItems.CRYSTAL.get(), 1),
                5, 4, 0.02f));
            
            //For level 3
            trades.get(3).add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 15),
                new ItemStack(ModItems.MANA_CRYSTAL.get(), 1),
                5, 4, 0.02f));
            trades.get(3).add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 15),
                new ItemStack(ModItems.ICE_CRYSTAL.get(), 1),
                5, 4, 0.02f));
            
                //For level 4
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 15),
                new ItemStack(ModItems.LIGHT_CRYSTAL.get(), 1),
                5, 4, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 15),
                new ItemStack(ModItems.FIRE_CRYSTAL.get(), 1),
                5, 4, 0.02f));
            
                //For level 5
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 32),
                new ItemStack(ModItems.WAND_OF_LIGHT.get(), 1),
                5, 4, 0.02f));
        }
    }
}
