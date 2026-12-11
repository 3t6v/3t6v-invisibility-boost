
package com.threet6v.invisibility;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.particle.EndRodParticle;

public class InvisibilityBoostClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ParticleFactoryRegistry.getInstance().register(
                InvisibilityBoost.INVISIBILITY_WARNING,
                EndRodParticle.Factory::new
        );
    }
}
