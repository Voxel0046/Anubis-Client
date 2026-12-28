package net.anubis.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.anubis.client.module.impl.movement.BoatNoclipModule;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Environment(EnvType.CLIENT)
@Mixin({AbstractBoatEntity.class})
public abstract class MixinBoatNoclipAbstractBoat {
    @ModifyReturnValue(
        method = {"collidesWith"},
        at = {@At("RETURN")}
    )
    private boolean anubis$boatNoclipCollide(boolean original) {
        if (original && BoatNoclipModule.active != null) {
            AbstractBoatEntity boat = (AbstractBoatEntity)(Object)this;
            return !boat.getEntityWorld().isClient() || boat.getControllingPassenger() != MinecraftClient.getInstance().player;
        } else {
            return original;
        }
    }
}
