
package com.threet6v.invisibility.mixin;

import com.threet6v.invisibility.InvisibilityBoost;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    private static final int EXTRA_PARTICLES = 1;

    @Inject(method = "tick", at = @At("TAIL"))
    private void three6v$boostInvisibilityParticles(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;
        World world = entity.getEntityWorld();

        MinecraftClient client = MinecraftClient.getInstance();

        if (!world.isClient()
                || !entity.isAlive()
                || !entity.hasStatusEffect(StatusEffects.INVISIBILITY)
                || !(entity instanceof PlayerEntity)
                || entity == client.player) {
            return;
        }

        if (!(world instanceof ClientWorld clientWorld)) {
            return;
        }

        for (int i = 0; i < EXTRA_PARTICLES; i++) {
            double x = entity.getX()
                    + (entity.getRandom().nextDouble() - 0.5) * entity.getWidth();
            double y = entity.getY()
                    + entity.getRandom().nextDouble() * entity.getHeight();
            double z = entity.getZ()
                    + (entity.getRandom().nextDouble() - 0.5) * entity.getWidth();

            clientWorld.addParticleClient(
                    InvisibilityBoost.INVISIBILITY_WARNING,
                    x, y, z, 0, 0, 0
            );
        }
    }
}
