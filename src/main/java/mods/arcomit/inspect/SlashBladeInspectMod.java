package mods.arcomit.inspect;

import com.mojang.logging.LogUtils;
import mods.arcomit.inspect.init.SbiComboStates;
import mods.arcomit.inspect.init.SbiSounds;
import mods.arcomit.inspect.network.SbiNetworkManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * MOD主类
 *
 * @author Arcomit
 * @since 2026-04-29
 */
@SuppressWarnings("removal")// new ResourceLocation被标记为过时，但为了兼容旧版本Forge，所以应依旧使用new ResourceLocation，并使用该注解抑制相关警告
@Mod(SlashBladeInspectMod.MODID)
public class SlashBladeInspectMod {

    public static final String MODID = "slashblade_inspect";
    private static final Logger LOGGER = LogUtils.getLogger();

    public SlashBladeInspectMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        IEventBus forgeEventBus = MinecraftForge.EVENT_BUS;

        SbiSounds.register(modEventBus);
        SbiComboStates.register(modEventBus);
        SbiNetworkManager.register();
    }

    // 一个工具方法，用于创建带有MOD ID前缀的资源位置，方便注册物品、方块等内容时使用
    public static ResourceLocation prefix(String path) {
        return new ResourceLocation(SlashBladeInspectMod.MODID, path);
    }
}
