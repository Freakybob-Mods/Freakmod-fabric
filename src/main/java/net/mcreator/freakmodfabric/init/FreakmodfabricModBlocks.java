/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.freakmodfabric.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mcreator.freakmodfabric.FreakmodfabricMod;

public class FreakmodfabricModBlocks {
	public static Block FREAKORE;
	public static Block DEEPSLATE_FREAKORE;
	public static Block FREAKBLOCK;
	public static Block FREAKGRASS;
	public static Block FREAKDIRT;
	public static Block FREAKSTONE;

	public static void load() {
		FREAKORE = register("freakore", new FreakoreBlock());
		DEEPSLATE_FREAKORE = register("deepslate_freakore", new DeepslateFreakoreBlock());
		FREAKBLOCK = register("freakblock", new FreakblockBlock());
		FREAKGRASS = register("freakgrass", new FreakgrassBlock());
		FREAKDIRT = register("freakdirt", new FreakdirtBlock());
		FREAKSTONE = register("freakstone", new FreakstoneBlock());
	}

	public static void clientLoad() {
		FreakoreBlock.clientInit();
		DeepslateFreakoreBlock.clientInit();
		FreakblockBlock.clientInit();
		FreakgrassBlock.clientInit();
		FreakdirtBlock.clientInit();
		FreakstoneBlock.clientInit();
	}

	private static Block register(String registryName, Block block) {
		return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(FreakmodfabricMod.MODID, registryName), block);
	}
}