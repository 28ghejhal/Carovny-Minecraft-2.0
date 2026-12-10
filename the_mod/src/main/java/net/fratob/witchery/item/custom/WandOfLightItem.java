package net.fratob.witchery.item.custom;

import net.fratob.witchery.block.ModBlocks;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class WandOfLightItem extends Item {
    private final float maxMana = 100.0F;

    public WandOfLightItem(Item.Properties pProperties) {
        super(pProperties);
    }

    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pUsedHand) {
        ItemStack pStack = pPlayer.getItemInHand(pUsedHand);
        BlockState pState = pPlayer.level().getBlockState(pPlayer.blockPosition());

        if(pState.is(BlockTags.REPLACEABLE) && getMana(pStack) > 0) {
            pLevel.playSound((Player)null, pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(), SoundEvents.ILLUSIONER_CAST_SPELL, SoundSource.NEUTRAL, 1F, 0.4F / (pLevel.getRandom().nextFloat() * 0.4F + 0.8F));
            pLevel.setBlock(pPlayer.blockPosition(), ModBlocks.TICKING_LIGHT.get().defaultBlockState(), 54);
            pStack.getOrCreateTag().putFloat("Mana", getMana(pStack) - 1);;
            return InteractionResultHolder.sidedSuccess(pPlayer.getItemInHand(pUsedHand), pLevel.isClientSide());
        }

        return InteractionResultHolder.fail(pStack);
    }

    public float getMana(ItemStack pStack) {
        if(!pStack.hasTag() || !pStack.getTag().contains("Mana")) {
            pStack.getOrCreateTag().putFloat("Mana", 100);
        }

        return pStack.getTag().getFloat("Mana");
    }

    @Deprecated @Override
    public ItemStack getDefaultInstance() {
        ItemStack pStack = super.getDefaultInstance();
        pStack.getOrCreateTag().putFloat("Mana", maxMana);

        return pStack;
    }

    @Deprecated @Override
    public boolean isBarVisible(ItemStack pStack) {
        return pStack.hasTag();
    }

    @Deprecated @Override
    public int getBarWidth(ItemStack pStack) {
        return Math.round(getMana(pStack) * 13.0F / maxMana);
    }

    @Deprecated @Override
    public int getBarColor(ItemStack pStack) {
        return 0x36CFF5;
    }
}
