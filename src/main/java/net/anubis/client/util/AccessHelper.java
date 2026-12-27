package net.anubis.client.util;

import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_10799;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_310;

public final class AccessHelper {
    private static final Field FIELD_1771;
    private static final Snippet FIELD_60125;
    private static final Method METHOD_75940;

    static {
        try {
            FIELD_1771 = class_310.class.getDeclaredField("field_1771");
            FIELD_1771.setAccessible(true);

            Field snippetField = class_10799.class.getDeclaredField("field_60125");
            snippetField.setAccessible(true);
            FIELD_60125 = (Snippet) snippetField.get(null);

            METHOD_75940 = class_1921.class.getDeclaredMethod("method_75940", String.class, class_12247.class);
            METHOD_75940.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private AccessHelper() {
    }

    public static int attackCooldown(class_310 mc) {
        try {
            return FIELD_1771.getInt(mc);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void setAttackCooldown(class_310 mc, int value) {
        try {
            FIELD_1771.setInt(mc, value);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static Snippet renderPipelineSnippet() {
        return FIELD_60125;
    }

    public static class_1921 createRenderType(String name, class_12247 setup) {
        try {
            return (class_1921) METHOD_75940.invoke(null, name, setup);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
