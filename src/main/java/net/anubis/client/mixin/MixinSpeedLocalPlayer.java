package net.anubis.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.anubis.client.module.impl.movement.SpeedModule;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Environment(EnvType.CLIENT)
@Mixin({ClientPlayerEntity.class})
public abstract class MixinSpeedLocalPlayer {
    @ModifyVariable(
        method = {"move"},
        at = @At("HEAD"),
        argsOnly = true
    )
    private Vec3d anubis$speedMove(Vec3d movement, @Local(argsOnly = true) MovementType type) {
        SpeedModule speed = SpeedModule.active;
        return speed != null && type == MovementType.SELF ? speed.onSelfMove((ClientPlayerEntity)(Object)this, movement) : movement;
    }
}
