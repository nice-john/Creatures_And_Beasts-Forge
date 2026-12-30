package com.cgessinger.creaturesandbeasts.events;

import com.cgessinger.creaturesandbeasts.client.particle.CactemHealParticle;
import com.cgessinger.creaturesandbeasts.client.particle.MinipadFlowerParticle;
import com.cgessinger.creaturesandbeasts.init.CNBParticleTypes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import com.cgessinger.creaturesandbeasts.CreaturesAndBeasts;
import com.cgessinger.creaturesandbeasts.client.entity.model.CactemSpearModel;
import com.cgessinger.creaturesandbeasts.client.entity.render.CactemRenderer;
import com.cgessinger.creaturesandbeasts.client.entity.render.CindershellRenderer;
import com.cgessinger.creaturesandbeasts.client.entity.render.EndWhaleRenderer;
import com.cgessinger.creaturesandbeasts.client.entity.render.LilytadRenderer;
import com.cgessinger.creaturesandbeasts.client.entity.render.LittleGrebeRenderer;
import com.cgessinger.creaturesandbeasts.client.entity.render.LizardRenderer;
import com.cgessinger.creaturesandbeasts.client.entity.render.MinipadRenderer;
import com.cgessinger.creaturesandbeasts.client.entity.render.SporelingRenderer;
import com.cgessinger.creaturesandbeasts.client.entity.render.ThrownCactemSpearRenderer;
import com.cgessinger.creaturesandbeasts.client.entity.render.YetiRenderer;
import com.cgessinger.creaturesandbeasts.init.CNBEntityTypes;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import com.cgessinger.creaturesandbeasts.client.gui.screens.inventory.CinderFurnaceScreen;
import com.cgessinger.creaturesandbeasts.init.CNBContainerTypes;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;


@EventBusSubscriber(modid = CreaturesAndBeasts.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS =
            DependentDeferredRegister.createEntityRenderers(CreaturesAndBeasts.MOD_ID);
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS =
            DependentDeferredRegister.createMenuScreens(CreaturesAndBeasts.MOD_ID);
    private static final DependentDeferredRegister.ParticleProviders PARTICLE_PROVIDERS =
            DependentDeferredRegister.createParticleProviders(CreaturesAndBeasts.MOD_ID);

    static {
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.LITTLE_GREBE, LittleGrebeRenderer::new);
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.LIZARD, LizardRenderer::new);
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.CINDERSHELL, CindershellRenderer::new);
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.LILYTAD, LilytadRenderer::new);
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.SPORELING, SporelingRenderer::new);
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.YETI, YetiRenderer::new);
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.MINIPAD, MinipadRenderer::new);
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.END_WHALE, EndWhaleRenderer::new);
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.CACTEM, CactemRenderer::new);
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.LIZARD_EGG, manager -> new ThrownItemRenderer<>(manager, 1.0F, true));
        ENTITY_RENDERERS.registerRenderer(CNBEntityTypes.THROWN_CACTEM_SPEAR, ThrownCactemSpearRenderer::new);
        MENU_SCREENS.registerScreen(CNBContainerTypes.CINDER_FURNACE_CONTAINER, CinderFurnaceScreen::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(CNBParticleTypes.PINK_MINIPAD_FLOWER, MinipadFlowerParticle.Factory::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(CNBParticleTypes.LIGHT_PINK_MINIPAD_FLOWER, MinipadFlowerParticle.Factory::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(CNBParticleTypes.YELLOW_MINIPAD_FLOWER, MinipadFlowerParticle.Factory::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(CNBParticleTypes.CACTEM_HEAL_PARTICLE, CactemHealParticle.Factory::new);
    }

    /** Called from the mod constructor on the client only. */
    public static void register(IEventBus eventBus) {
        ENTITY_RENDERERS.register(eventBus);
        MENU_SCREENS.register(eventBus);
        PARTICLE_PROVIDERS.register(eventBus);
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CactemSpearModel.LAYER_LOCATION, CactemSpearModel::createLayer);
    }


}
