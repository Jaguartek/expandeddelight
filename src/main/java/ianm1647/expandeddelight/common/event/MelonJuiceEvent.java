package ianm1647.expandeddelight.common.event;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ConsumeEffect;

import java.util.ArrayList;
import java.util.List;

/** Gives Farmer's Delight's melon juice a Resistance effect (the one lemon juice used to have). */
public class MelonJuiceEvent {
    private static final Identifier MELON_JUICE = Identifier.parse("farmersdelight:melon_juice");

    public static void init() {
        DefaultItemComponentEvents.MODIFY.register(context ->
                context.modify(item -> BuiltInRegistries.ITEM.getKey(item).equals(MELON_JUICE), (builder, item) -> {
                    Consumable old = builder.build().get(DataComponents.CONSUMABLE);
                    if (old == null) return;
                    List<ConsumeEffect> effects = new ArrayList<>(old.onConsumeEffects());
                    effects.add(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 200, 0), 1.0f));
                    builder.set(DataComponents.CONSUMABLE, new Consumable(old.consumeSeconds(), old.animation(), old.sound(), old.hasConsumeParticles(), effects));
                }));
    }
}
