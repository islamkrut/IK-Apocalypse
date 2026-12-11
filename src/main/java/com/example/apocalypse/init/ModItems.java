package com.example.apocalypse.init;

import com.example.apocalypse.ApocalypseMod;
import com.example.apocalypse.item.GunItem;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundEvents;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ApocalypseMod.MOD_ID);

    public static final ArmorMaterial TACTICAL_ARMOR = new ArmorMaterial() {
        private final int[] durability = new int[]{180, 220, 240, 160};
        private final int[] defense = new int[]{3, 6, 8, 3};

        @Override public int getDurabilityForSlot(EquipmentSlotType slot) { return durability[slot.getIndex()]; }
        @Override public int getDefenseForSlot(EquipmentSlotType slot) { return defense[slot.getIndex()]; }
        @Override public int getEnchantmentValue() { return 12; }
        @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_IRON; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(AMMO_545.get()); }
        @Override public String getName() { return ApocalypseMod.MOD_ID + ":tactical"; }
        @Override public float getToughness() { return 2.0F; }
        @Override public float getKnockbackResistance() { return 0.1F; }
    };

    // Блоки в инвентаре
    public static final RegistryObject<Item> BARBED_WIRE_ITEM = ITEMS.register("barbed_wire",
            () -> new BlockItem(ModBlocks.BARBED_WIRE.get(), new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB)));
    public static final RegistryObject<Item> SANDBAG_ITEM = ITEMS.register("sandbag",
            () -> new BlockItem(ModBlocks.SANDBAG.get(), new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB)));

    // Патроны и детали крафта
    public static final RegistryObject<Item> AMMO_9MM = ITEMS.register("ammo_9mm",
            () -> new Item(new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB).stacksTo(64)));
    public static final RegistryObject<Item> AMMO_545 = ITEMS.register("ammo_545",
            () -> new Item(new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB).stacksTo(64)));
    public static final RegistryObject<Item> WEAPON_PARTS = ITEMS.register("weapon_parts",
            () -> new Item(new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB).stacksTo(64)));

    // Оружие
    public static final RegistryObject<Item> PISTOL_M1911 = ITEMS.register("pistol_m1911",
            () -> new GunItem(new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB).stacksTo(1),
                    6.0F, 35.0D, 8, 6, AMMO_9MM.get()));
    public static final RegistryObject<Item> RIFLE_AK74 = ITEMS.register("rifle_ak74",
            () -> new GunItem(new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB).stacksTo(1),
                    8.5F, 55.0D, 30, 3, AMMO_545.get()));

    // Тактическая экипировка
    public static final RegistryObject<Item> TACTICAL_HELMET = ITEMS.register("tactical_helmet",
            () -> new ArmorItem(TACTICAL_ARMOR, EquipmentSlotType.HEAD, new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB)));
    public static final RegistryObject<Item> TACTICAL_CHESTPLATE = ITEMS.register("tactical_chestplate",
            () -> new ArmorItem(TACTICAL_ARMOR, EquipmentSlotType.CHEST, new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB)));
    public static final RegistryObject<Item> TACTICAL_LEGGINGS = ITEMS.register("tactical_leggings",
            () -> new ArmorItem(TACTICAL_ARMOR, EquipmentSlotType.LEGS, new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB)));
    public static final RegistryObject<Item> TACTICAL_BOOTS = ITEMS.register("tactical_boots",
            () -> new ArmorItem(TACTICAL_ARMOR, EquipmentSlotType.FEET, new Item.Properties().tab(ApocalypseMod.APOCALYPSE_TAB)));
}
