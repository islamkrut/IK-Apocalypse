package com.example.apocalypse;

import com.example.apocalypse.entity.ApocalypseZombieEntity;
import com.example.apocalypse.init.ModBlocks;
import com.example.apocalypse.init.ModEntities;
import com.example.apocalypse.init.ModItems;
import com.example.apocalypse.world.ApocalypseWorldEvents;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.entity.ai.attributes.GlobalEntityTypeAttributes;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ApocalypseMod.MOD_ID)
public class ApocalypseMod {
    public static final String MOD_ID = "apocalypse";

    public static final ItemGroup APOCALYPSE_TAB = new ItemGroup("apocalypse_tab") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ModItems.RIFLE_AK74.get());
        }
    };

    public ApocalypseMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModEntities.ENTITY_TYPES.register(modBus);

        modBus.addListener(this::commonSetup);
        modBus.addListener(this::clientSetup);
        modBus.addListener(this::registerAttributes);

        MinecraftForge.EVENT_BUS.register(new ApocalypseWorldEvents());
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            GlobalEntityTypeAttributes.put(
                    ModEntities.APOCALYPSE_ZOMBIE.get(),
                    ApocalypseZombieEntity.createAttributes().build()
            );
        });
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(
                ModEntities.APOCALYPSE_ZOMBIE.get(),
                ZombieRenderer::new
        );
    }

    private void registerAttributes(final EntityAttributeCreationEvent event) {
        event.put(
                ModEntities.APOCALYPSE_ZOMBIE.get(),
                ApocalypseZombieEntity.createAttributes().build()
        );
    }
}
