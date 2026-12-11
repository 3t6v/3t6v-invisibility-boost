
package com.threet6v.invisibility.mixin;

import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    private static final int THREE_T6V_EXTRA_PARTICLES = 3;
    private static final int INVISIBILITY_COLOR = 0x7F8392;

    @Inject(method = "tick", at = @At("TAIL"))
    private void three6v$boostInvisibilityParticles(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;
        World world = entity.getEntityWorld();

        if (!world.isClient() || !entity.isAlive()
                || !entity.hasStatusEffect(StatusEffects.INVISIBILITY)) {
            return;
        }

        if (!(world instanceof ClientWorld clientWorld)) {
            return;
        }

        TintedParticleEffect particle =
                TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, INVISIBILITY_COLOR);

        for (int i = 0; i < THREE_T6V_EXTRA_PARTICLES; i++) {
            double x = entity.getX()
                    + (entity.getRandom().nextDouble() - 0.5) * entity.getWidth();
            double y = entity.getY()
                    + entity.getRandom().nextDouble() * entity.getHeight();
            double z = entity.getZ()
                    + (entity.getRandom().nextDouble() - 0.5) * entity.getWidth();

            clientWorld.addParticleClient(particle, x, y, z, 0, 0, 0);
        }
    }
}
