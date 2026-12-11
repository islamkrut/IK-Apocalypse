package com.example.apocalypse.init;

import com.example.apocalypse.ApocalypseMod;
import com.example.apocalypse.entity.ApocalypseZombieEntity;
import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITIES, ApocalypseMod.MOD_ID);

    public static final RegistryObject<EntityType<ApocalypseZombieEntity>> APOCALYPSE_ZOMBIE =
            ENTITY_TYPES.register("apocalypse_zombie",
                    () -> EntityType.Builder.of(ApocalypseZombieEntity::new, EntityClassification.MONSTER)
                            .sized(0.6F, 1.95F)
                            .build(new ResourceLocation(ApocalypseMod.MOD_ID, "apocalypse_zombie").toString()));
}
