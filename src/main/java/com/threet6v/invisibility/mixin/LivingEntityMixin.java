package com.threet6v.invisibility.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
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
        World world = entity.getWorld();

        if (!world.isClient || !entity.isAlive() || !entity.hasStatusEffect(StatusEffects.INVISIBILITY)) {
            return;
        }

        double red = ((INVISIBILITY_COLOR >> 16) & 0xFF) / 255.0;
        double green = ((INVISIBILITY_COLOR >> 8) & 0xFF) / 255.0;
        double blue = (INVISIBILITY_COLOR & 0xFF) / 255.0;

        for (int i = 0; i < THREE_T6V_EXTRA_PARTICLES; i++) {
            double x = entity.getX() + (entity.getRandom().nextDouble() - 0.5) * entity.getWidth();
            double y = entity.getY() + entity.getRandom().nextDouble() * entity.getHeight();
            double z = entity.getZ() + (entity.getRandom().nextDouble() - 0.5) * entity.getWidth();
            world.addParticle(ParticleTypes.ENTITY_EFFECT, x, y, z, red, green, blue);
        }
    }
}
