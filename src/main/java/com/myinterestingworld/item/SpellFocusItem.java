package com.myinterestingworld.item;

import com.myinterestingworld.magic.SpellType;
import com.myinterestingworld.registry.ManaHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class SpellFocusItem extends Item {
    private final SpellType spell;
    public SpellFocusItem(SpellType spell, Properties properties) { super(properties); this.spell = spell; }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) return InteractionResultHolder.success(stack);
        if (!ManaHandler.spend(player, spell.manaCost())) {
            player.displayClientMessage(Component.literal("Not enough mana: " + spell.manaCost() + " required").withStyle(ChatFormatting.LIGHT_PURPLE), true);
            return InteractionResultHolder.fail(stack);
        }
        cast(level, player);
        player.getCooldowns().addCooldown(this, spell.cooldownTicks());
        player.displayClientMessage(Component.literal(spell.displayName() + " spell cast").withStyle(ChatFormatting.AQUA), true);
        return InteractionResultHolder.consume(stack);
    }

    private void cast(Level level, Player player) {
        switch (spell) {
            case FIRE -> { burst(level, player, ParticleTypes.FLAME, 48, 1.8D, 0.02D); burst(level, player, ParticleTypes.SMOKE, 18, 1.2D, 0.01D); level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(5.0),
                    e -> e != player && e.isAlive()).forEach(e -> { e.setSecondsOnFire(5); e.hurt(level.damageSources().playerAttack(player), 4.0F); }); }
            case FROST -> { burst(level, player, ParticleTypes.SNOWFLAKE, 55, 2.4D, 0.01D); level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(6.0),
                    e -> e != player && e.isAlive()).forEach(e -> {
                        e.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 100, 1));
                        e.hurt(level.damageSources().playerAttack(player), 2.0F);
                    }); }
            case STORM -> {
                burst(level, player, ParticleTypes.ELECTRIC_SPARK, 45, 2.0D, 0.08D);
                HitResult hit = player.pick(24.0D, 0.0F, false);
                if (hit instanceof BlockHitResult blockHit && level instanceof ServerLevel server) {
                    BlockPos pos = blockHit.getBlockPos().relative(blockHit.getDirection());
                    LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(server);
                    if (bolt != null) { bolt.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D); server.addFreshEntity(bolt); }
                }
            }
            case NATURE -> {
                burst(level, player, ParticleTypes.HAPPY_VILLAGER, 36, 1.7D, 0.04D);
                player.heal(6.0F);
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.REGENERATION, 160, 1));
                level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(5.0),
                        e -> e != player && e.getType().getCategory().isFriendly() && e.isAlive()).forEach(e -> e.heal(4.0F));
            }
            case SHADOW -> {
                burst(level, player, ParticleTypes.PORTAL, 60, 1.5D, 0.12D);
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.INVISIBILITY, 160, 0));
                level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(4.0),
                        e -> e != player && e.isAlive()).forEach(e -> e.addEffect(
                        new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.BLINDNESS, 60, 0)));
            }
        }
    }

    private static void burst(Level level, Player player, ParticleOptions particle, int count, double spread, double speed) {
        if (level instanceof ServerLevel server) {
            server.sendParticles(particle, player.getX(), player.getY() + 1.0D, player.getZ(), count,
                    spread, spread, spread, speed);
        }
    }
}
