package net.anubis.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.anubis.client.event.impl.Render2DEvent;
import net.anubis.client.module.impl.misc.FreecamModule;
import net.anubis.client.module.impl.render.NoRenderModule;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin({InGameHud.class})
public abstract class MixinGui {
    @ModifyExpressionValue(
        method = {"renderCrosshair"},
        at = {@At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/option/Perspective;isFirstPerson()Z"
        )}
    )
    private boolean anubis$freecamCrosshair(boolean firstPerson) {
        FreecamModule freecam = FreecamModule.active;
        return freecam != null && freecam.showBody() && !firstPerson || firstPerson;
    }

    @Inject(
        method = {"render"},
        at = {@At("TAIL")}
    )
    private void anubis$onRender2D(DrawContext graphics, RenderTickCounter deltaTracker, CallbackInfo ci) {
        Render2DEvent.dispatch(graphics, deltaTracker.getTickProgress(false));
    }

    @Inject(
        method = {"renderStatusEffectOverlay"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void anubis$cancelVanillaEffects(DrawContext guiGraphics, RenderTickCounter deltaTracker, CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(
        method = {"renderOverlay"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void anubis$cancelTextureOverlay(DrawContext graphics, Identifier sprite, float alpha, CallbackInfo ci) {
        if (NoRenderModule.hidePumpkinPowderSnow()) {
            ci.cancel();
        }
    }

    @Inject(
        method = {"renderPortalOverlay"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void anubis$cancelPortalOverlay(DrawContext graphics, float alpha, CallbackInfo ci) {
        if (NoRenderModule.hideNauseaPortal()) {
            ci.cancel();
        }
    }

    @Inject(
        method = {"renderNauseaOverlay"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void anubis$cancelConfusionOverlay(DrawContext graphics, float alpha, CallbackInfo ci) {
        if (NoRenderModule.hideNauseaPortal()) {
            ci.cancel();
        }
    }
}
