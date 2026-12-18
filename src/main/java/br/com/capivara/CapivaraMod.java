package br.com.capivara;

import br.com.capivara.registry.CapivaraEntities;
import net.minecraftforge.eventbus.api.IEventBus;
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
        LOGGER.info("Capivara da Praia carregada: mob passivo registrado; a geração natural é definida pelo biome modifier.");
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(CapivaraEntities.CAPIVARA.get(), br.com.capivara.entity.CapivaraEntity.createCapivaraAttributes().build());
    }

}
