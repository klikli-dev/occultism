/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.occultism.handlers;

import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.client.particle.BlackMarkerParticle.Factory;
import com.klikli_dev.occultism.client.particle.RitualWaitingParticle;
import com.klikli_dev.occultism.client.particle.SnowflakeParticle;
import com.klikli_dev.occultism.registry.OccultismParticles;
import net.minecraft.client.particle.FlameParticle.Provider;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

public class ClientRegistryEventHandler {
    public static final DependentDeferredRegister.ParticleProviders PARTICLE_PROVIDERS =
            DependentDeferredRegister.createParticleProviders(Occultism.MODID);

    static {
        PARTICLE_PROVIDERS.registerSpriteRegistration(OccultismParticles.RITUAL_WAITING, RitualWaitingParticle.Factory::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(OccultismParticles.SNOWFLAKE, SnowflakeParticle.Factory::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(OccultismParticles.SPIRIT_FIRE_FLAME, Provider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(OccultismParticles.RED_FIRE_FLAME, Provider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(OccultismParticles.BLACK_MARKER, Factory::new);
    }
}
