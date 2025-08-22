/*
 *	MCreator note:
 *
 *	If you lock base mod element files, you can edit this file and the proxy files
 *	and they won't get overwritten. If you change your mod package or modid, you
 *	need to apply these changes to this file MANUALLY.
 *
 *
 *	If you do not lock base mod element files in Workspace settings, this file
 *	will be REGENERATED on each build.
 *
 */
package net.mcreator.freakmodfabric;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.mcreator.freakmodfabric.init.FreakmodfabricModTabs;
import net.mcreator.freakmodfabric.init.FreakmodfabricModProcedures;
import net.mcreator.freakmodfabric.init.FreakmodfabricModItems;
import net.mcreator.freakmodfabric.init.FreakmodfabricModEntities;
import net.mcreator.freakmodfabric.init.FreakmodfabricModBlocks;
import net.mcreator.freakmodfabric.init.FreakmodfabricModBiomes;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.api.ModInitializer;

public class FreakmodfabricMod implements ModInitializer {
	public static final Logger LOGGER = LogManager.getLogger();
	public static final String MODID = "freakmodfabric";

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing FreakmodfabricMod");

		FreakmodfabricModTabs.load();

		FreakmodfabricModEntities.load();
		FreakmodfabricModBlocks.load();
		FreakmodfabricModItems.load();

		FreakmodfabricModProcedures.load();

		FreakmodfabricModBiomes.loadEndBiomes();
		ServerLifecycleEvents.SERVER_STARTING.register((server) -> {
			FreakmodfabricModBiomes.load(server);
		});
	}
}