package mods.arcomit.inspect.client.camera.handler;

import mods.arcomit.inspect.SlashBladeInspectMod;
import mods.arcomit.inspect.client.camera.CameraShaker;
import mods.flammpfeil.slashblade.SlashBlade;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 摄像机摇晃处理器
 *
 * @author Arcomit
 * @since 2026-05-20
 */
@Mod.EventBusSubscriber(modid = SlashBladeInspectMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class CameraShakerHandler {
	@SubscribeEvent
	public static void clientTick(TickEvent.ClientTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			CameraShaker.tick();
		}
	}

	@SubscribeEvent
	public static void cameraOffset(ViewportEvent.ComputeCameraAngles event) {
		if (event.getCamera().getEntity() instanceof Player) {
			Vec3 offsets = CameraShaker.getShakeOffset();

			// 分配偏移到相机参数（可根据需要调整比例）
			event.setYaw((float) (event.getYaw() + offsets.x * 0.8f));    // 水平左右
			event.setPitch((float) (event.getPitch() + offsets.y * 0.5f)); // 垂直上下
			event.setRoll((float) (event.getRoll() + offsets.z * 0.2f));   // 旋转变换
		}
	}
}