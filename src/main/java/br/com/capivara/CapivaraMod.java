package br.com.capivara;

import br.com.capivara.registry.CapivaraEntities;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.BiomeLoadingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(CapivaraMod.MOD_ID)
public class CapivaraMod {
    public static final String MOD_ID = "capivara_praia";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public CapivaraMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        CapivaraEntities.ENTITY_TYPES.register(modBus);
        modBus.addListener(this::registerAttributes);
        MinecraftForge.EVENT_BUS.addListener(this::addBeachSpawns);
        LOGGER.info("Capivara da Praia carregada: mob passivo registrado; praias receberão capivaras.");
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(CapivaraEntities.CAPIVARA.get(), br.com.capivara.entity.CapivaraEntity.createCapivaraAttributes().build());
    }

    private void addBeachSpawns(BiomeLoadingEvent event) {
        if (event.getCategory() == net.minecraft.world.level.biome.Biome.BiomeCategory.BEACH) {
            event.getSpawns().getSpawner(net.minecraft.world.entity.MobCategory.CREATURE)
                    .add(new net.minecraft.world.level.biome.MobSpawnSettings.SpawnerData(
                            CapivaraEntities.CAPIVARA.get(), 8, 2, 4));
        }
    }
}
