package com.example.apocalypse.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.World;

public class BarbedWireBlock extends Block {
    public BarbedWireBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void entityInside(BlockState state, World world, BlockPos pos, Entity entity) {
        if (!world.isClientSide && entity instanceof LivingEntity) {
            entity.makeStuckInBlock(state, new Vector3d(0.30D, 0.25D, 0.30D));
            if (entity.tickCount % 15 == 0) {
                entity.hurt(DamageSource.CACTUS, 2.0F);
            }
        }
    }
}
