package net.anubis.client.util;

import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.MappingResolver;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;

/**
 * Reflective access to a few non-public Minecraft members.
 *
 * <p>Member names are resolved through Fabric's {@link MappingResolver}, so this works both in a
 * Yarn-mapped development environment and in production (intermediary names).
 */
public final class AccessHelper {
    private static final Field ATTACK_COOLDOWN;
    private static final Snippet TRANSFORMS_AND_PROJECTION_SNIPPET;
    private static final Method RENDER_LAYER_OF;

    static {
        try {
            MappingResolver mappings = FabricLoader.getInstance().getMappingResolver();

            // MinecraftClient.attackCooldown (intermediary: class_310.field_1771)
            ATTACK_COOLDOWN = MinecraftClient.class.getDeclaredField(
                mappings.mapFieldName("intermediary", "net.minecraft.class_310", "field_1771", "I")
            );
            ATTACK_COOLDOWN.setAccessible(true);

            // RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET (intermediary: class_10799.field_60125)
            Field snippetField = RenderPipelines.class.getDeclaredField(
                mappings.mapFieldName(
                    "intermediary", "net.minecraft.class_10799", "field_60125", "Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;"
                )
            );
            snippetField.setAccessible(true);
            TRANSFORMS_AND_PROJECTION_SNIPPET = (Snippet) snippetField.get(null);

            // RenderLayer.of(String, RenderSetup) (intermediary: class_1921.method_75940)
            RENDER_LAYER_OF = RenderLayer.class.getDeclaredMethod(
                mappings.mapMethodName(
                    "intermediary", "net.minecraft.class_1921", "method_75940",
                    "(Ljava/lang/String;Lnet/minecraft/class_12247;)Lnet/minecraft/class_1921;"
                ),
                String.class,
                RenderSetup.class
            );
            RENDER_LAYER_OF.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private AccessHelper() {
    }

    public static int attackCooldown(MinecraftClient mc) {
        try {
            return ATTACK_COOLDOWN.getInt(mc);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void setAttackCooldown(MinecraftClient mc, int value) {
        try {
            ATTACK_COOLDOWN.setInt(mc, value);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static Snippet renderPipelineSnippet() {
        return TRANSFORMS_AND_PROJECTION_SNIPPET;
    }

    public static RenderLayer createRenderType(String name, RenderSetup setup) {
        try {
            return (RenderLayer) RENDER_LAYER_OF.invoke(null, name, setup);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
