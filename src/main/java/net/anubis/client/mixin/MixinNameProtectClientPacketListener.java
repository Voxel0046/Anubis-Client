package net.anubis.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.anubis.client.module.impl.misc.NameProtectModule;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin({ClientPlayNetworkHandler.class})
public abstract class MixinNameProtectClientPacketListener {
    @Inject(
        method = {"onPlayerList"},
        at = {@At("TAIL")}
    )
    private void anubis$nameProtectPlayerList(PlayerListS2CPacket packet, CallbackInfo ci) {
        NameProtectModule.onPlayerInfoApplied(packet);
    }

    @ModifyExpressionValue(
        method = {"onDeathMessage"},
        at = {@At(
            value = "INVOKE",
            target = "Lnet/minecraft/network/packet/s2c/play/DeathMessageS2CPacket;message()Lnet/minecraft/text/Text;"
        )}
    )
    private Text anubis$nameProtectDeathMessage(Text message) {
        return NameProtectModule.protect(message);
    }
}
