package mods.arcomit.inspect.network;

import mods.arcomit.inspect.SlashBladeInspectMod;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

/**
 * 发包管理
 *
 * @author Arcomit
 * @since 2026-05-20
 */
public class SbiNetworkManager {
	private static final String PROTOCOL_VERSION = "1";

	public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
		SlashBladeInspectMod.prefix("main_channel"),
		() -> PROTOCOL_VERSION,
		PROTOCOL_VERSION::equals,
		PROTOCOL_VERSION::equals
	);

	public static void register() {
		int id = 0;

		INSTANCE.registerMessage(id++,
			SetComboC2SPayload.class,
			SetComboC2SPayload::encode,
			SetComboC2SPayload::decode,
			SetComboC2SPayload::handle);
	}
}
