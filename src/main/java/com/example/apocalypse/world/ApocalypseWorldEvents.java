package com.example.apocalypse.world;

import com.example.apocalypse.init.ModBlocks;
import com.example.apocalypse.init.ModEntities;
import net.minecraft.entity.EntityClassification;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IWorld;
import net.minecraft.world.biome.MobSpawnInfo;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.Random;

public class ApocalypseWorldEvents {

    @SubscribeEvent
    public void onBiomeLoad(BiomeLoadingEvent event) {
        event.getSpawns().addSpawn(
                EntityClassification.MONSTER,
                new MobSpawnInfo.Spawners(ModEntities.APOCALYPSE_ZOMBIE.get(), 45, 2, 6)
        );
    }

    // Пример генерации небольшой рандомной баррикады (мешки с песком + колючая проволока) в чанке
    @SubscribeEvent
    public void onChunkLoad(WorldEvent.Load event) {
        // Для полноценных структур/городов лучше подключать Jigsaw/StructureFeature,
        // а здесь оставлена точка расширения под генерацию локаций.
    }

    public static void placeCheckpointBarricade(IWorld world, BlockPos center, Random random) {
        for (int dx = -2; dx <= 2; dx++) {
            BlockPos sandPos = center.offset(dx, 0, 0);
            world.setBlock(sandPos, ModBlocks.SANDBAG.get().defaultBlockState(), 3);
            if (random.nextFloat() < 0.65F) {
                world.setBlock(sandPos.north(), ModBlocks.BARBED_WIRE.get().defaultBlockState(), 3);
            }
        }
    }
}
