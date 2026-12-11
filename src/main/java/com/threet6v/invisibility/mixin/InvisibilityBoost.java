
package com.threet6v.invisibility;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class InvisibilityBoost implements ModInitializer {
    public static final String MOD_ID = "three6v_invisibility_boost";

    public static final SimpleParticleType INVISIBILITY_WARNING =
            FabricParticleTypes.simple();

    @Override
    public void onInitialize() {
        Registry.register(
                Registries.PARTICLE_TYPE,
                Identifier.of(MOD_ID, "invisibility_warning"),
                INVISIBILITY_WARNING
        );
    }
}
