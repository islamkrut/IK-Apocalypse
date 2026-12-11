package com.example.apocalypse.init;

import com.example.apocalypse.ApocalypseMod;
import com.example.apocalypse.item.GunItem;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.IArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.LazyValue;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundEvents;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ApocalypseMod.MOD_ID);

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

    // Материал тактической брони (объявлен после AMMO_545)
    public static final IArmorMaterial TACTICAL_ARMOR = new CustomArmorMaterial(
            ApocalypseMod.MOD_ID + ":tactical",
            18,
            new int[]{3, 6, 8, 3},
            12,
            SoundEvents.ARMOR_EQUIP_IRON,
            2.0F,
            0.1F,
            () -> Ingredient.of(AMMO_545.get())
    );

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

    private static class CustomArmorMaterial implements IArmorMaterial {
        private static final int[] HEALTH_PER_SLOT = new int[]{13, 15, 16, 11};
        private final String name;
        private final int durabilityMultiplier;
        private final int[] slotProtections;
        private final int enchantmentValue;
        private final SoundEvent sound;
        private final float toughness;
        private final float knockbackResistance;
        private final LazyValue<Ingredient> repairIngredient;

        public CustomArmorMaterial(String name, int durabilityMultiplier, int[] slotProtections,
                                   int enchantmentValue, SoundEvent sound, float toughness,
                                   float knockbackResistance, Supplier<Ingredient> repairIngredient) {
            this.name = name;
            this.durabilityMultiplier = durabilityMultiplier;
            this.slotProtections = slotProtections;
            this.enchantmentValue = enchantmentValue;
            this.sound = sound;
            this.toughness = toughness;
            this.knockbackResistance = knockbackResistance;
            this.repairIngredient = new LazyValue<>(repairIngredient);
        }

        @Override
        public int getDurabilityForSlot(EquipmentSlotType slot) {
            return HEALTH_PER_SLOT[slot.getIndex()] * this.durabilityMultiplier;
        }

        @Override
        public int getDefenseForSlot(EquipmentSlotType slot) {
            return this.slotProtections[slot.getIndex()];
        }

        @Override
        public int getEnchantmentValue() {
            return this.enchantmentValue;
        }

        @Override
        public SoundEvent getEquipSound() {
            return this.sound;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return this.repairIngredient.get();
        }

        @Override
        public String getName() {
            return this.name;
        }

        @Override
        public float getToughness() {
            return this.toughness;
        }

        @Override
        public float getKnockbackResistance() {
            return this.knockbackResistance;
        }
    }
}
