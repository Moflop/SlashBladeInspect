package mods.arcomit.inspect.client.handler;

import mods.arcomit.inspect.SlashBladeInspectMod;
import mods.arcomit.inspect.init.SbiComboStates;
import mods.arcomit.inspect.network.SbiNetworkManager;
import mods.arcomit.inspect.network.SetComboC2SPayload;
import mods.flammpfeil.slashblade.compat.jei.JEICompat;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 处理视检按键被按下
 *
 * @author Arcomit
 * @since 2026-05-20
 */
@Mod.EventBusSubscriber(modid = SlashBladeInspectMod.MODID, value = Dist.CLIENT)
public class PressInspectKeyHandler {

	// 缓存获取到的检视动作列表（避免每 tick 或每次按键都去遍历注册表）
	private static List<RegistryObject<ComboState>> inspectCombos = null;

	@SubscribeEvent
	public static void onClientTick(TickEvent.ClientTickEvent event) {
		if(event.phase != TickEvent.Phase.END) return;
		Player player = Minecraft.getInstance().player;
		if(player == null) return;

		while(RegisterKeyMappingHandler.INSPECT_KEY.consumeClick()) {
			ItemStack mainHandItem = player.getMainHandItem();
			if (mainHandItem.isEmpty()) {
				return;
			}
			if (!(mainHandItem.getItem() instanceof ItemSlashBlade)){
				return;
			}

			if (inspectCombos == null) {
				inspectCombos = new ArrayList<>(SbiComboStates.COMBO_STATES.getEntries());
			}

			if (inspectCombos.isEmpty()) return;

			mainHandItem.getCapability(ItemSlashBlade.BLADESTATE).ifPresent(state -> {
				// 获取随机索引
				int randomIndex = player.getRandom().nextInt(inspectCombos.size());

				// 拿到随机动作的 ID
				ResourceLocation targetInspect = inspectCombos.get(randomIndex).getId();

				// 客户端设置状态反馈
				state.updateComboSeq(player, targetInspect);

				// 发送给服务端同步
				SbiNetworkManager.INSTANCE.sendToServer(new SetComboC2SPayload(targetInspect));
			});
		}
	}
}
