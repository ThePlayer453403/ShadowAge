package com.tp4.shadow_age.item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class ModFoodComponents {
    public static final FoodComponent STATUSLESS_MEDICINE = new FoodComponent.Builder().alwaysEdible().snack().build();
    public static final FoodComponent WINE = new FoodComponent.Builder().alwaysEdible().nutrition(8).saturationModifier(.8f)
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 4800, 0), 1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 7200, 0), 1f).build();

    public static final FoodComponent CANNED_FOOD = new FoodComponent.Builder().nutrition(8).saturationModifier(.5f).build();
    public static final FoodComponent CANNED_BEANS = new FoodComponent.Builder().nutrition(7).saturationModifier(.5f).build();
    public static final FoodComponent CANNED_FRUIT = new FoodComponent.Builder().nutrition(5).saturationModifier(.5f).build();
    public static final FoodComponent CANNED_MEAT = new FoodComponent.Builder().nutrition(6).saturationModifier(.5f).build();
    public static final FoodComponent CANNED_SOUP = new FoodComponent.Builder().nutrition(8).saturationModifier(.5f).build();
    public static final FoodComponent CHIPS = new FoodComponent.Builder().nutrition(4).saturationModifier(.3f).build();
    public static final FoodComponent BREAD_SLICE = new FoodComponent.Builder().nutrition(4).saturationModifier(.6f).build();
    public static final FoodComponent DOUGH = new FoodComponent.Builder().nutrition(6).saturationModifier(.1f).build();
    public static final FoodComponent COKE = new FoodComponent.Builder().nutrition(2).saturationModifier(1f).alwaysEdible().build();
    public static final FoodComponent SODA = new FoodComponent.Builder().nutrition(1).saturationModifier(1f).alwaysEdible().build();
    public static final FoodComponent JUICE = new FoodComponent.Builder().nutrition(1).saturationModifier(2f).alwaysEdible().build();
    public static final FoodComponent BOTTLED_WATER = new FoodComponent.Builder().nutrition(1).saturationModifier(1f).alwaysEdible().build();
    public static final FoodComponent JAM = new FoodComponent.Builder().nutrition(8).saturationModifier(.8f).build();

    public static final FoodComponent VODKA = WINE;
    public static final FoodComponent WHISKEY = WINE;

    public static final FoodComponent GREEN_APPLE = new FoodComponent.Builder().nutrition(5).saturationModifier(.2f).build();
    public static final FoodComponent ROTTEN_APPLE = new FoodComponent.Builder().nutrition(4).saturationModifier(1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 0), 1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 200, 0), 1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 200, 0), 1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.POISON, 400, 0), 1f).build();

    public static final FoodComponent PAINKILLERS = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 200, 1), 1.0f).build();
    public static final FoodComponent DIZZINESS_PILL = STATUSLESS_MEDICINE;
    public static final FoodComponent ANTI_HUNGER_PILL = STATUSLESS_MEDICINE;
    public static final FoodComponent ANTI_RADON_ENHANCED_PILL = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.LUCK, 1800, 0), 1.0f).build();
    public static final FoodComponent NIGHT_VISION_PILL = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 1800, 0), 1.0f).build();
    public static final FoodComponent PROTECTION_PILL = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 1800, 0), 1.0f).build();
    public static final FoodComponent PSYCHO_PILL = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 1800, 0), 1.0f).build();
    public static final FoodComponent BANDAGE = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 500, 0), 1.0f).build();
    public static final FoodComponent FIRST_AID_KIT = STATUSLESS_MEDICINE;
    public static final FoodComponent NIGHT_VISION_SYRINGE = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 6000, 2), 1.0f).build();
    public static final FoodComponent SPEED_SYRINGE = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 800, 1), 1.0f).build();
    public static final FoodComponent DRUG_SYRINGE = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 4800, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 7200, 0), 1.0f).build();
    public static final FoodComponent INFLECTION_SYRINGE = new FoodComponent.Builder()
            .statusEffect(new StatusEffectInstance(StatusEffects.LUCK, 9600, 0), 1.0f)
            .alwaysEdible().snack().build();
    public static final FoodComponent ANTI_SELECTIVE_VACCINE = STATUSLESS_MEDICINE;
    public static final FoodComponent ADRENALINE = new FoodComponent.Builder().alwaysEdible().snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 800, 2), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 800, 2), 1.0f).build();
}
