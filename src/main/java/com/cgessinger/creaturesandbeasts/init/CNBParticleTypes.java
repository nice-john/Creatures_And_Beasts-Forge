package com.cgessinger.creaturesandbeasts.init;

import com.cgessinger.creaturesandbeasts.CreaturesAndBeasts;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CNBParticleTypes {

    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, CreaturesAndBeasts.MOD_ID);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PINK_MINIPAD_FLOWER =
            PARTICLE_TYPES.register("pink_minipad_flower", () -> new SimpleParticleType(false));
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> LIGHT_PINK_MINIPAD_FLOWER =
            PARTICLE_TYPES.register("light_pink_minipad_flower", () -> new SimpleParticleType(false));
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> YELLOW_MINIPAD_FLOWER =
            PARTICLE_TYPES.register("yellow_minipad_flower", () -> new SimpleParticleType(false));
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> CACTEM_HEAL_PARTICLE =
            PARTICLE_TYPES.register("heal", () -> new SimpleParticleType(false));
}
