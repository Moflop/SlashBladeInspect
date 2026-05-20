package mods.arcomit.inspect.init;

import mods.arcomit.inspect.SlashBladeInspectMod;
import mods.arcomit.inspect.client.camera.CameraShaker;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.event.client.UserPoseOverrider;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import mods.flammpfeil.slashblade.util.AttackManager;
import mods.flammpfeil.slashblade.util.TimeValueHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * 连招注册类
 *
 * @author Arcomit
 * @since 2026-04-29
 */
public class SbiComboStates {
    public static final DeferredRegister<ComboState> COMBO_STATES =
            DeferredRegister.create(ComboState.REGISTRY_KEY, SlashBladeInspectMod.MODID);

    private static final ResourceLocation INSPECT_A_LOC = SlashBladeInspectMod.prefix("combostate/inspect_a.vmd");
    public static final RegistryObject<ComboState> INSPECT_A = COMBO_STATES.register(
            "inspect_a",
            ComboState.Builder.newInstance()
                    .startAndEnd(0, 202)
                    .priority(50)
                    .motionLoc(INSPECT_A_LOC)
                    .next(entity -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put((int) TimeValueHelper.getTicksFromFrames(26)-1, SbiSounds::playHold)
                            .put((int)TimeValueHelper.getTicksFromFrames(32)-1,SbiSounds::playShedSheath)
                            .put((int)TimeValueHelper.getTicksFromFrames(34)-1,livingEntity -> {
                                    SbiSounds.playQuicklyDraw(livingEntity);
                                    SbiSounds.playDraw(livingEntity);
                            })
                            .put((int)TimeValueHelper.getTicksFromFrames(82)-1,livingEntity -> {
                                AttackManager.doSlash(livingEntity, 73,new Vec3(0,0,0.3956945), false, false, 0.00001f);
                                CameraShaker.shake(3.2f, 10f,73);
                            })
                            .put((int)TimeValueHelper.getTicksFromFrames(119)-1,SbiSounds::playSpin)
                            .put((int)TimeValueHelper.getTicksFromFrames(185)-1,AttackManager::playQuickSheathSoundAction)
                            .build())
                    .addTickAction(entity -> UserPoseOverrider.resetRot(entity))
                    ::build);

        private static final ResourceLocation INSPECT_B_LOC = SlashBladeInspectMod.prefix("combostate/inspect_b.vmd");
        public static final RegistryObject<ComboState> INSPECT_B = COMBO_STATES.register(
                "inspect_b",
                ComboState.Builder.newInstance()
                        .startAndEnd(0, 180)
                        .priority(50)
                        .motionLoc(INSPECT_B_LOC)
                        .next(entity -> SlashBlade.prefix("none"))
                        .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                        .addTickAction(entity -> UserPoseOverrider.resetRot(entity))
                        ::build);


        public static void register(IEventBus modEventBus) {
        COMBO_STATES.register(modEventBus);
    }
}
