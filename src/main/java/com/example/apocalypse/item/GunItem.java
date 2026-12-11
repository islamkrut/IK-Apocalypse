package com.example.apocalypse.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DamageSource;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.EntityRayTraceResult;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

import java.util.Optional;
import java.util.function.Predicate;

public class GunItem extends Item {
    private static final String AMMO_TAG = "AmmoCount";

    private final float damage;
    private final double range;
    private final int magSize;
    private final int cooldownTicks;
    private final Item ammoItem;

    public GunItem(Properties properties, float damage, double range, int magSize, int cooldownTicks, Item ammoItem) {
        super(properties);
        this.damage = damage;
        this.range = range;
        this.magSize = magSize;
        this.cooldownTicks = cooldownTicks;
        this.ammoItem = ammoItem;
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getItemInHand(hand);
        CompoundNBT tag = stack.getOrCreateTag();
        int currentAmmo = tag.getInt(AMMO_TAG);

        if (player.isShiftKeyDown()) {
            reload(player, stack, tag, currentAmmo);
            return ActionResult.sidedSuccess(stack, world.isClientSide());
        }

        if (currentAmmo <= 0) {
            if (!world.isClientSide) {
                reload(player, stack, tag, currentAmmo);
            }
            return ActionResult.fail(stack);
        }

        if (!world.isClientSide) {
            tag.putInt(AMMO_TAG, currentAmmo - 1);
            fireShot(world, player);
            player.getCooldowns().addCooldown(this, this.cooldownTicks);
        }

        return ActionResult.sidedSuccess(stack, world.isClientSide());
    }

    private void reload(PlayerEntity player, ItemStack stack, CompoundNBT tag, int currentAmmo) {
        int needed = this.magSize - currentAmmo;
        if (needed <= 0) return;

        int loaded = 0;
        for (int i = 0; i < player.inventory.getContainerSize(); i++) {
            ItemStack invStack = player.inventory.getItem(i);
            if (!invStack.isEmpty() && invStack.getItem() == this.ammoItem) {
                int take = Math.min(needed - loaded, invStack.getCount());
                invStack.shrink(take);
                loaded += take;
                if (loaded >= needed) break;
            }
        }

        if (loaded > 0) {
            tag.putInt(AMMO_TAG, currentAmmo + loaded);
            player.displayClientMessage(
                    new StringTextComponent("Перезарядка: " + (currentAmmo + loaded) + "/" + this.magSize),
                    true
            );
            player.level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ARMOR_EQUIP_CHAIN, SoundCategory.PLAYERS, 0.8F, 1.2F);
        } else {
            player.displayClientMessage(new StringTextComponent("Нет патронов!"), true);
        }
    }

    private void fireShot(World world, PlayerEntity player) {
        Vector3d start = player.getEyePosition(1.0F);
        Vector3d look = player.getLookAngle();
        Vector3d end = start.add(look.scale(this.range));

        RayTraceResult blockHit = world.clip(new RayTraceContext(
                start, end, RayTraceContext.BlockMode.COLLIDER, RayTraceContext.FluidMode.NONE, player
        ));

        double maxDistSq = blockHit.getType() != RayTraceResult.Type.MISS
                ? start.distanceToSqr(blockHit.getLocation())
                : this.range * this.range;

        AxisAlignedBB searchBox = player.getBoundingBox().expandTowards(look.scale(this.range)).inflate(1.0D);
        Predicate<Entity> filter = e -> !e.isSpectator() && e.isPickable() && e != player;

        EntityRayTraceResult bestHit = null;
        for (Entity target : world.getEntities(player, searchBox, filter)) {
            AxisAlignedBB box = target.getBoundingBox().inflate(0.25D);
            Optional<Vector3d> hitVec = box.clip(start, end);
            if (hitVec.isPresent()) {
                double distSq = start.distanceToSqr(hitVec.get());
                if (distSq < maxDistSq) {
                    maxDistSq = distSq;
                    bestHit = new EntityRayTraceResult(target, hitVec.get());
                }
            }
        }

        if (bestHit != null && bestHit.getEntity() instanceof LivingEntity) {
            bestHit.getEntity().hurt(DamageSource.playerAttack(player), this.damage);
        }

        world.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.GENERIC_EXPLODE, SoundCategory.PLAYERS, 0.35F, 1.85F);
    }
}
