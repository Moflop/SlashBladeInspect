package mods.arcomit.inspect.init;

import mods.arcomit.inspect.SlashBladeInspectMod;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Supplier;

/**
 * 音效
 *
 * @author Arcomit
 * @since 2026-05-20
 */
public class SbiSounds {
	public static final DeferredRegister<SoundEvent> SOUNDS =
		DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, SlashBladeInspectMod.MODID);

	public static final Supplier<SoundEvent> DRAW = SOUNDS.register("draw",
		() -> SoundEvent.createVariableRangeEvent(SlashBladeInspectMod.prefix("draw")));

	public static final Supplier<SoundEvent> QUICKLY_DRAW = SOUNDS.register("quickly_draw",
		() -> SoundEvent.createVariableRangeEvent(SlashBladeInspectMod.prefix("quickly_draw")));

	public static final Supplier<SoundEvent> SPIN = SOUNDS.register("spin",
		() -> SoundEvent.createVariableRangeEvent(SlashBladeInspectMod.prefix("spin")));

	public static final Supplier<SoundEvent> SHED_SHEATH = SOUNDS.register("shed_sheath",
		() -> SoundEvent.createVariableRangeEvent(SlashBladeInspectMod.prefix("shed_sheath")));

	public static final Supplier<SoundEvent> HOLD = SOUNDS.register("hold",
		() -> SoundEvent.createVariableRangeEvent(SlashBladeInspectMod.prefix("hold")));


	public static void playHold(LivingEntity entity) {
		if(entity.level().isClientSide())
			return ;
		entity.level().playSound((Player)null, entity.getX(), entity.getY(), entity.getZ(),
			HOLD.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
	}

	public static void playQuicklyDraw(LivingEntity entity) {
		if(entity.level().isClientSide())
			return ;
		entity.level().playSound((Player)null, entity.getX(), entity.getY(), entity.getZ(),
			QUICKLY_DRAW.get(), SoundSource.PLAYERS, 0.9F, 1.0F);
	}

	public static void playDraw(LivingEntity entity) {
		if(entity.level().isClientSide())
			return ;
		entity.level().playSound((Player)null, entity.getX(), entity.getY(), entity.getZ(),
			DRAW.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
	}

	public static void playSpin(LivingEntity entity) {
		if(entity.level().isClientSide())
			return ;
		entity.level().playSound((Player)null, entity.getX(), entity.getY(), entity.getZ(),
			SPIN.get(), SoundSource.PLAYERS, 0.8F, 0.65F);
	}

	public static void playShedSheath(LivingEntity entity) {
		if(entity.level().isClientSide())
			return ;
		entity.level().playSound((Player)null, entity.getX(), entity.getY(), entity.getZ(),
			SHED_SHEATH.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
	}

	public static void register(IEventBus modEventBus) {
		SOUNDS.register(modEventBus);
	}
}
