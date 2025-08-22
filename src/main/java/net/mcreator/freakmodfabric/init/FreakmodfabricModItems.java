/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.freakmodfabric.init;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.item.ClampedItemPropertyFunction;

import net.mcreator.freakmodfabric.item.SpongebobItem;
import net.mcreator.freakmodfabric.item.FreakswordItem;
import net.mcreator.freakmodfabric.item.FreakshovelItem;
import net.mcreator.freakmodfabric.item.FreakpickaxeItem;
import net.mcreator.freakmodfabric.item.FreakingotItem;
import net.mcreator.freakmodfabric.item.FreakhoeItem;
import net.mcreator.freakmodfabric.item.FreakcarrotItem;
import net.mcreator.freakmodfabric.item.FreakaxeItem;
import net.mcreator.freakmodfabric.item.FreakarrowItem;
import net.mcreator.freakmodfabric.item.FreakarmorItem;
import net.mcreator.freakmodfabric.FreakmodfabricMod;

public class FreakmodfabricModItems {
	public static Item FREAKARMOR_HELMET;
	public static Item FREAKARMOR_CHESTPLATE;
	public static Item FREAKARMOR_LEGGINGS;
	public static Item FREAKARMOR_BOOTS;
	public static Item SPONGEBOB;
	public static Item FREAKINGOT;
	public static Item FREAKORE;
	public static Item DEEPSLATE_FREAKORE;
	public static Item FREAKSWORD;
	public static Item FREAKPICKAXE;
	public static Item FREAKHOE;
	public static Item FREAKAXE;
	public static Item FREAKSHOVEL;
	public static Item FREAKCARROT;
	public static Item FREAKBLOCK;
	public static Item FREAKGRASS;
	public static Item FREAKDIRT;
	public static Item FREAKSTONE;
	public static Item FREAKARROW;

	public static void load() {
		FREAKARMOR_HELMET = register("freakarmor_helmet", new FreakarmorItem.Helmet());
		FREAKARMOR_CHESTPLATE = register("freakarmor_chestplate", new FreakarmorItem.Chestplate());
		FREAKARMOR_LEGGINGS = register("freakarmor_leggings", new FreakarmorItem.Leggings());
		FREAKARMOR_BOOTS = register("freakarmor_boots", new FreakarmorItem.Boots());
		SPONGEBOB = register("spongebob", new SpongebobItem());
		FREAKINGOT = register("freakingot", new FreakingotItem());
		FREAKORE = register("freakore", new BlockItem(FreakmodfabricModBlocks.FREAKORE, new Item.Properties()));
		DEEPSLATE_FREAKORE = register("deepslate_freakore", new BlockItem(FreakmodfabricModBlocks.DEEPSLATE_FREAKORE, new Item.Properties()));
		FREAKSWORD = register("freaksword", new FreakswordItem());
		FREAKPICKAXE = register("freakpickaxe", new FreakpickaxeItem());
		FREAKHOE = register("freakhoe", new FreakhoeItem());
		FREAKAXE = register("freakaxe", new FreakaxeItem());
		FREAKSHOVEL = register("freakshovel", new FreakshovelItem());
		FREAKCARROT = register("freakcarrot", new FreakcarrotItem());
		FREAKBLOCK = register("freakblock", new BlockItem(FreakmodfabricModBlocks.FREAKBLOCK, new Item.Properties()));
		FREAKGRASS = register("freakgrass", new BlockItem(FreakmodfabricModBlocks.FREAKGRASS, new Item.Properties()));
		FREAKDIRT = register("freakdirt", new BlockItem(FreakmodfabricModBlocks.FREAKDIRT, new Item.Properties()));
		FREAKSTONE = register("freakstone", new BlockItem(FreakmodfabricModBlocks.FREAKSTONE, new Item.Properties()));
		FREAKARROW = register("freakarrow", new FreakarrowItem());
	}

	public static void clientLoad() {
	}

	private static Item register(String registryName, Item item) {
		return Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(FreakmodfabricMod.MODID, registryName), item);
	}

	private static void registerBlockingProperty(Item item) {
		ItemProperties.register(item, new ResourceLocation("blocking"), (ClampedItemPropertyFunction) ItemProperties.getProperty(Items.SHIELD, new ResourceLocation("blocking")));
	}
}