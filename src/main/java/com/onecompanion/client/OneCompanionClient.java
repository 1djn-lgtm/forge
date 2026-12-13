package com.onecompanion.client;

import com.onecompanion.OneCompanion;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@Mod(value = OneCompanion.MODID, dist = Dist.CLIENT)
public final class OneCompanionClient {
    public OneCompanionClient(IEventBus modEventBus) {
        modEventBus.addListener(this::registerRenderers);
    }

    private void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(OneCompanion.COMPANION.get(), CompanionRenderer::new);
    }
}
