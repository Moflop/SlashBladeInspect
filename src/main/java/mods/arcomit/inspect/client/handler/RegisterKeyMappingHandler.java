package mods.arcomit.inspect.client.handler;

import com.mojang.blaze3d.platform.InputConstants;
import mods.arcomit.inspect.SlashBladeInspectMod;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

/**
 * 注册视检按键
 *
 * @author Arcomit
 * @since 2026-05-20
 */
@Mod.EventBusSubscriber(modid = SlashBladeInspectMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class RegisterKeyMappingHandler {
	public static final KeyMapping INSPECT_KEY = new KeyMapping(
		"key."+ SlashBladeInspectMod.MODID +".inspect",
		KeyConflictContext.IN_GAME,
		InputConstants.Type.KEYSYM,
		GLFW.GLFW_KEY_G,
		"category."+ SlashBladeInspectMod.MODID
	);

	@SubscribeEvent
	public static void registerKeys(RegisterKeyMappingsEvent event) {
		event.register(INSPECT_KEY);
	}
}
