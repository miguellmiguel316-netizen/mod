package br.com.capivara.client;

import br.com.capivara.CapivaraMod;
import br.com.capivara.client.render.CapivaraRenderer;
import br.com.capivara.registry.CapivaraEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CapivaraMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CapivaraClient {
    private CapivaraClient() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(CapivaraEntities.CAPIVARA.get(), CapivaraRenderer::new);
    }
}
