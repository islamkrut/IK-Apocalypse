package com.example.apocalypse.init;

import com.example.apocalypse.ApocalypseMod;
import com.example.apocalypse.block.BarbedWireBlock;
import com.example.apocalypse.block.SandbagBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ApocalypseMod.MOD_ID);

    public static final RegistryObject<Block> BARBED_WIRE = BLOCKS.register("barbed_wire",
            () -> new BarbedWireBlock(AbstractBlock.Properties.of(Material.METAL)
                    .strength(2.0F, 4.0F)
                    .sound(SoundType.METAL)
                    .noOcclusion()
                    .noCollission()));

    public static final RegistryObject<Block> SANDBAG = BLOCKS.register("sandbag",
            () -> new SandbagBlock(AbstractBlock.Properties.of(Material.SAND)
                    .strength(3.0F, 12.0F)
                    .sound(SoundType.SAND)));
}
