package mods.arcomit.inspect.client.camera;

import net.minecraft.world.phys.Vec3;

import java.util.Random;

/**
 * 摄像机摇晃
 *
 * @author Arcomit
 * @since 2026-05-20
 */
public class CameraShaker {
	private static float shakeAmount = 0f;
	private static float shakeDecay = 0f;
	private static float shakeDirection = 0f; // 震动主导角度
	private static float dominance = 0.8f;   // 主导方向权重 (0.0-1.0)
	private static Random random = new Random();

	// 添加方向控制和主导权重
	public static void shake(float intensity, float duration, float direction, float dominanceFactor) {

		shakeAmount = intensity;
		shakeDecay = intensity / duration;
		shakeDirection = direction;
		dominance = Math.min(1.0f, Math.max(0.0f, dominanceFactor)); // 限制在0-1之间
	}

	// 重载：默认主导权重0.8
	public static void shake(float intensity, float duration, float direction) {
		shake(intensity, duration, direction, 0.8f);
	}

	// 重载：完全向后兼容
	public static void shake(float intensity, float duration) {
		shake(intensity, duration, 0f, 0.8f);
	}

	public static void tick() {
		if (shakeAmount > 0) {
			shakeAmount -= shakeDecay;
		} else {
			shakeAmount = 0;
		}
	}

	public static Vec3 getShakeOffset() {
		if (shakeAmount <= 0) {
			return new Vec3(0, 0,0 );
		}

		// 计算基础震动（各向同性）
		float baseX = (random.nextFloat() - 0.5f) * 2 * shakeAmount;
		float baseY = (random.nextFloat() - 0.5f) * 2 * shakeAmount;
		float baseZ = (random.nextFloat() - 0.5f) * 2 * shakeAmount;

		// 计算主导方向向量
		double radians = Math.toRadians(shakeDirection);
		float dirX = (float) Math.cos(radians);
		float dirY = 0; // 通常主导方向在水平面
		float dirZ = (float) Math.sin(radians);

		// 计算基础震动在主导方向的投影（强化主导方向）
		float projFactor = baseX * dirX + baseY * dirY + baseZ * dirZ;

		// 混合结果：主导方向强化 + 基础震动减弱
		return new Vec3((projFactor * dirX) * dominance + baseX * (1 - dominance),
			(projFactor * dirY) * dominance + baseY * (1 - dominance),
			(projFactor * dirZ) * dominance + baseZ * (1 - dominance));
	}

	// 获取当前主导方向（用于调试）
	public static float getDirection() {
		return shakeDirection;
	}
}