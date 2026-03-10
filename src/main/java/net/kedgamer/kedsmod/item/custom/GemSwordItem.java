package net.kedgamer.kedsmod.item.custom;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;

public class GemSwordItem extends SwordItem {
    public GemSwordItem(Tier pTier, int pAttackDamageModifier, float pAttackSpeedModifier, Properties pProperties) {
        super(pTier, pAttackDamageModifier, pAttackSpeedModifier, pProperties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pUsedHand) {
        ItemStack pStack = pPlayer.getItemInHand(pUsedHand);
        if (!pLevel.isClientSide) {
            if (!pPlayer.getCooldowns().isOnCooldown(this)) {
                pPlayer.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200, 1, false, false, true));
                pPlayer.getCooldowns().addCooldown(this, 160);
                return InteractionResultHolder.success(pStack);
            }
        }
        return InteractionResultHolder.fail(pStack);
    }
}
