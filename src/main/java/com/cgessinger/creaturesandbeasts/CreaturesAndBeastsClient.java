package com.cgessinger.creaturesandbeasts;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import com.cgessinger.creaturesandbeasts.client.CNBClient;
import com.cgessinger.creaturesandbeasts.client.entity.model.CactemSpearModel;
import com.cgessinger.creaturesandbeasts.client.entity.render.*;
import com.cgessinger.creaturesandbeasts.init.CNBEntityTypes;
import com.cgessinger.creaturesandbeasts.init.CNBParticleTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.FabricSpriteSet;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import com.cgessinger.creaturesandbeasts.client.particle.CactemHealParticle;
import com.cgessinger.creaturesandbeasts.client.particle.MinipadFlowerParticle;

@Environment(EnvType.CLIENT)
public class CreaturesAndBeastsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // ── Entity renderers ─────────────────────────────────────────────────
        renderer(CNBEntityTypes.LITTLE_GREBE, LittleGrebeRenderer::new);
        renderer(CNBEntityTypes.LIZARD,       LizardRenderer::new);
        renderer(CNBEntityTypes.CINDERSHELL,  CindershellRenderer::new);
        renderer(CNBEntityTypes.LILYTAD,      LilytadRenderer::new);
        renderer(CNBEntityTypes.SPORELING,    SporelingRenderer::new);
        renderer(CNBEntityTypes.YETI,         YetiRenderer::new);
        renderer(CNBEntityTypes.MINIPAD,      MinipadRenderer::new);
        renderer(CNBEntityTypes.END_WHALE,    EndWhaleRenderer::new);
        renderer(CNBEntityTypes.CACTEM,       CactemRenderer::new);
        renderer(CNBEntityTypes.LIZARD_EGG,
                ctx -> new ThrownItemRenderer<>(ctx, 1.0F, true));
        renderer(CNBEntityTypes.THROWN_CACTEM_SPEAR,
                ThrownCactemSpearRenderer::new);

        // ── Model layers ─────────────────────────────────────────────────────
        ModelLayerRegistry.registerModelLayer(CactemSpearModel.LAYER_LOCATION,
                CactemSpearModel::createLayer);

        // ── GeckoLib armor renderers ─────────────────────────────────────────
        // No-op here on Fabric — there is no equivalent of Forge's static
        // GeoArmorRenderer.registerFor(...). Renderer wiring lives on each
        // item via createRenderer / getRenderProvider returning a
        // RenderProvider that builds the GeoArmorRenderer lazily on the
        // client. See FlowerCrownItem and SporelingBackpackItem for the
        // implementations; GlowingFlowerCrownItem inherits the FlowerCrown
        // wiring through extension.

        // ── Particle factories ───────────────────────────────────────────────
        ParticleProviderRegistry.getInstance().register(CNBParticleTypes.PINK_MINIPAD_FLOWER, (FabricSpriteSet sprites) -> new MinipadFlowerParticle.Factory(sprites));
        ParticleProviderRegistry.getInstance().register(CNBParticleTypes.LIGHT_PINK_MINIPAD_FLOWER, (FabricSpriteSet sprites) -> new MinipadFlowerParticle.Factory(sprites));
        ParticleProviderRegistry.getInstance().register(CNBParticleTypes.YELLOW_MINIPAD_FLOWER, (FabricSpriteSet sprites) -> new MinipadFlowerParticle.Factory(sprites));
        ParticleProviderRegistry.getInstance().register(CNBParticleTypes.CACTEM_HEAL_PARTICLE, (FabricSpriteSet sprites) -> new CactemHealParticle.Factory(sprites));

        // ── Misc client setup ────────────────────────────────────────────────
        CNBClient.init();
    }

    private static <E extends Entity> void renderer(EntityType<E> type, EntityRendererProvider<E> provider) {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER,
                ResourceKey.create(ClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type)), provider);
    }
}
