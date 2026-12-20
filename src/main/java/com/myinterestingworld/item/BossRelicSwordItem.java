package com.myinterestingworld.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

public class BossRelicSwordItem extends SwordItem {
    public enum Power { VOID, KING, ROOT, FROST, INFERNAL, ASTRAL }
    private final Power power;

    public BossRelicSwordItem(Power power) {
        super(Tiers.NETHERITE, 5, -2.4F,
                new Properties().stacksTo(1).durability(2600).rarity(Rarity.EPIC));
        this.power = power;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);
        if (!(attacker instanceof Player player) || target.level().isClientSide
                || player.getCooldowns().isOnCooldown(this)) {
            return result;
        }

        switch (power) {
            case VOID -> {
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 1));
                target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 35, 0));
            }
            case KING -> {
                target.addEffect(new MobEffectInstance(MobEffects.WITHER, 80, 1));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 50, 0));
            }
            case ROOT -> {
                target.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 1));
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
                player.heal(2.0F);
            }
            case FROST -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 3));
            case INFERNAL -> {
                target.setSecondsOnFire(6);
                target.hurt(target.damageSources().magic(), 2.0F);
            }
            case ASTRAL -> {
                target.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 45, 0));
                target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
                target.hurt(target.damageSources().magic(), 3.0F);
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 45, 0));
            }
        }
        player.getCooldowns().addCooldown(this, 35);
        return result;
    }
}
