package br.com.capivara.client.model;

import br.com.capivara.CapivaraMod;
import br.com.capivara.entity.CapivaraEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CapivaraModel extends GeoModel<CapivaraEntity> {
    @Override
    public ResourceLocation getModelResource(CapivaraEntity entity) {
        return new ResourceLocation(CapivaraMod.MOD_ID, "geo/capivara.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(CapivaraEntity entity) {
        return new ResourceLocation(CapivaraMod.MOD_ID, "textures/entity/capivara.png");
    }

    @Override
    public ResourceLocation getAnimationResource(CapivaraEntity entity) {
        return new ResourceLocation(CapivaraMod.MOD_ID, "animations/capivara.animation.json");
    }
}
