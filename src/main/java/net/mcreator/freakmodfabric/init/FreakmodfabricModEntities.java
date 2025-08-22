/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.freakmodfabric.init;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mcreator.freakmodfabric.entity.FreakprojectileEntity;
import net.mcreator.freakmodfabric.FreakmodfabricMod;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;

public class FreakmodfabricModEntities {
	public static EntityType<FreakprojectileEntity> FREAKPROJECTILE;

	public static void load() {
		FREAKPROJECTILE = Registry.register(BuiltInRegistries.ENTITY_TYPE, new ResourceLocation(FreakmodfabricMod.MODID, "freakprojectile"), createArrowEntityType(FreakprojectileEntity::new));
	}

	private static <T extends Entity> EntityType<T> createArrowEntityType(EntityType.EntityFactory<T> factory) {
		return FabricEntityTypeBuilder.create(MobCategory.MISC, factory).dimensions(EntityDimensions.fixed(0.5f, 0.5f)).trackRangeBlocks(1).trackedUpdateRate(64).build();
	}
}