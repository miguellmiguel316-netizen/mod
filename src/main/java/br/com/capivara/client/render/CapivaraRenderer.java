package br.com.capivara.client.render;

import br.com.capivara.CapivaraMod;
import br.com.capivara.client.model.CapivaraModel;
import br.com.capivara.entity.CapivaraEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class CapivaraRenderer extends GeoEntityRenderer<CapivaraEntity> {
    public CapivaraRenderer(EntityRendererProvider.Context context) {
        super(context, new CapivaraModel());
        this.shadowRadius = 0.45F;
    }

    @Override
    public ResourceLocation getTextureLocation(CapivaraEntity entity) {
        return new ResourceLocation(CapivaraMod.MOD_ID, "textures/entity/capivara.png");
    }
}
