package mods.arcomit.inspect.network;

import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/**
 * 向服务端发送的设置连招网络包
 *
 * @author Arcomit
 * @since 2026-05-20
 */
public class SetComboC2SPayload {

	public ResourceLocation targetCombo;

	public SetComboC2SPayload(ResourceLocation targetCombo) {
		this.targetCombo = targetCombo;
	}

	public static SetComboC2SPayload decode(FriendlyByteBuf buf) {
		return new SetComboC2SPayload(buf.readResourceLocation());
	}

	public static void encode(SetComboC2SPayload msg, FriendlyByteBuf buf) {
		buf.writeResourceLocation(msg.targetCombo);
	}

	public static void handle(SetComboC2SPayload msg, Supplier<NetworkEvent.Context> ctx) {
		ctx.get().enqueueWork(() -> {
			ServerPlayer sender = ctx.get().getSender();
			if (sender == null || msg.targetCombo == null) {
				return;
			}
			var mainHandItem = sender.getMainHandItem();
			if (mainHandItem.isEmpty()) {
				return;
			}
			if (!(mainHandItem.getItem() instanceof ItemSlashBlade)) {
				return;
			}
			mainHandItem.getCapability(ItemSlashBlade.BLADESTATE).ifPresent(state -> {
				state.updateComboSeq(sender, msg.targetCombo);
			});
		});

		ctx.get().setPacketHandled(true);
	}
}