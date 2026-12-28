package net.anubis.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.anubis.client.module.impl.misc.FreecamModule;
import net.anubis.client.module.impl.render.FreelookModule;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin({WorldRenderer.class})
public abstract class MixinFreecamLevelRenderer {
    @Inject(
        method = {"isRenderingReady"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void anubis$freecamEntitiesReady(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (FreecamModule.active != null) {
            cir.setReturnValue(true);
        }
    }

    @WrapOperation(
        method = {"render"},
        at = {@At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/render/WorldRenderer;updateCamera(Lnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/Frustum;Z)V"
        )}
    )
    private void anubis$freelookCullInsideBlocks(WorldRenderer renderer, Camera camera, Frustum frustum, boolean spectator, Operation<Void> original) {
        original.call(new Object[]{renderer, camera, frustum, spectator || camera.isThirdPerson() && FreelookModule.throughBlocks()});
    }
}
