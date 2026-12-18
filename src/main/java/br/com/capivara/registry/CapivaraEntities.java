package br.com.capivara.registry;

import br.com.capivara.CapivaraMod;
import br.com.capivara.entity.CapivaraEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class CapivaraEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, CapivaraMod.MOD_ID);

    public static final RegistryObject<EntityType<CapivaraEntity>> CAPIVARA = ENTITY_TYPES.register("capivara",
            () -> EntityType.Builder.of(CapivaraEntity::new, MobCategory.CREATURE)
                    .sized(0.9F, 0.8F)
                    .clientTrackingRange(8)
                    .updateInterval(3)
                    .build(CapivaraMod.MOD_ID + ":capivara"));

    private CapivaraEntities() {}
}
