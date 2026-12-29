package dev.probablyekho.reveriecrux.event;

import dev.probablyekho.reveriecrux.mixin.AbstractArrowInvoker;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;

@EventBusSubscriber
public class ArrowBreakEvent {
    @SubscribeEvent
    public static void onAttackEntity(AttackEntityEvent event) {
        if (event.getTarget() instanceof AbstractArrow arrow) {
            Player player = event.getEntity();
            event.setCanceled(true);
            if (player.level() instanceof ServerLevel serverLevel) {
                if (player.getMainHandItem().is(ItemTags.SWORDS)){
                    player.getMainHandItem().hurtAndBreak(1, serverLevel, player, sword -> {});
                    serverLevel.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.OAK_PLANKS.defaultBlockState()), arrow.getX(), arrow.getY(0.6666666666666666), arrow.getZ(), 10, arrow.getBbWidth() / 4.0F, arrow.getBbHeight() / 4.0F, arrow.getBbWidth() / 4.0F, 0.05);
                    serverLevel.playSound(null, arrow.getX(), arrow.getY(), arrow.getZ(), SoundEvents.ARMOR_STAND_BREAK, arrow.getSoundSource(), 1.0F, 1.0F);
                    arrow.discard();
                } else {
                    ((AbstractArrowInvoker) arrow).onHitEntityInvoker(new EntityHitResult(player));
                }
            }
        }
    }
}
