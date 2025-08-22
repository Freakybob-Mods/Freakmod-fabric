/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.freakmodfabric.init;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

@Environment(EnvType.CLIENT)
public class FreakmodfabricModEntityRenderers {
	public static void load() {
		EntityRendererRegistry.register(FreakmodfabricModEntities.FREAKPROJECTILE, ThrownItemRenderer::new);
	}
}