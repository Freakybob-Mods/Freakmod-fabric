/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.freakmodfabric.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mcreator.freakmodfabric.FreakmodfabricMod;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;

public class FreakmodfabricModTabs {
	public static ResourceKey<CreativeModeTab> TAB_FREAKTAB = ResourceKey.create(Registries.CREATIVE_MODE_TAB, new ResourceLocation(FreakmodfabricMod.MODID, "freaktab"));

	public static void load() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_FREAKTAB,
				FabricItemGroup.builder().title(Component.translatable("item_group." + FreakmodfabricMod.MODID + ".freaktab")).icon(() -> new ItemStack(FreakmodfabricModItems.SPONGEBOB)).build());
	}
}