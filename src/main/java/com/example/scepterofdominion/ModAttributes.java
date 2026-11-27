package com.example.scepterofdominion;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModAttributes {
    public static final double DEFAULT_MAX_SQUADS = 2.0D;
    public static final double DEFAULT_MAX_SQUAD_MEMBERS = 2.0D;
    public static final double MIN_LIMIT = 0.0D;
    public static final double MAX_LIMIT = 10.0D;

    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(ForgeRegistries.ATTRIBUTES, ScepterOfDominion.MODID);

    public static final RegistryObject<Attribute> MAX_SQUADS = ATTRIBUTES.register("max_squads",
            () -> new RangedAttribute("attribute.scepterofdominion.max_squads",
                    DEFAULT_MAX_SQUADS, MIN_LIMIT, MAX_LIMIT).setSyncable(true));

    public static final RegistryObject<Attribute> MAX_SQUAD_MEMBERS = ATTRIBUTES.register("max_squad_members",
            () -> new RangedAttribute("attribute.scepterofdominion.max_squad_members",
                    DEFAULT_MAX_SQUAD_MEMBERS, MIN_LIMIT, MAX_LIMIT).setSyncable(true));

    private ModAttributes() {
    }

    public static void addPlayerAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, MAX_SQUADS.get());
        event.add(EntityType.PLAYER, MAX_SQUAD_MEMBERS.get());
    }
}
