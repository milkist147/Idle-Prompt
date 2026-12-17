/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ImageKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.ImageBitmap
 *  androidx.compose.ui.layout.ContentScale
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 */
package com.milkist.idleprompt;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.layout.ContentScale;
import com.milkist.idleprompt.IdlePromptSettings;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

public final class IdlePromptIconLayers
implements Function3 {
    private final ImageBitmap bitmap;
    private final String description;
    private final float iconSize;
    private final float backingSize;
    private final float outline;
    private final long color;

    public IdlePromptIconLayers(ImageBitmap imageBitmap, String string, float f, float f2, float f3, long l) {
        this.bitmap = imageBitmap;
        this.description = string;
        this.iconSize = f;
        this.backingSize = f2;
        this.outline = f3;
        this.color = l;
    }

    private static Modifier size(Modifier modifier, float f) throws Exception {
        for (Method method : SizeKt.class.getDeclaredMethods()) {
            if (!method.getName().equals("size-3ABfNKs") || method.getParameterTypes().length != 2) continue;
            return (Modifier)method.invoke(null, modifier, Float.valueOf(f));
        }
        throw new NoSuchMethodException("Compose SizeKt.size(float)");
    }

    public Object invoke(Object object, Object object2, Object object3) {
        Composer composer = (Composer)object2;
        try {
            Modifier modifier = IdlePromptIconLayers.size((Modifier)Modifier.Companion, this.backingSize);
            for (Method method : BorderKt.class.getDeclaredMethods()) {
                if (!method.getName().equals("border-xT4_qwU") || method.getParameterTypes().length != 4) continue;
                modifier = (Modifier)method.invoke(null, modifier, Float.valueOf(this.outline), this.color, RoundedCornerShapeKt.getCircleShape());
                break;
            }
            BoxKt.Box((Modifier)modifier, (Composer)composer, (int)0);
            Modifier modifier2 = IdlePromptIconLayers.size((Modifier)Modifier.Companion, this.iconSize);
            for (Method method : ImageKt.class.getDeclaredMethods()) {
                if (!method.getName().equals("Image-5h-nEew") || method.getParameterTypes().length != 11) continue;
                method.invoke(null, this.bitmap, this.description, modifier2, Alignment.Companion.getCenter(), ContentScale.Companion.getFit(), Float.valueOf(1.0f), null, 0, composer, 0, 0);
                break;
            }
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u7ed8\u5236\u5355\u4f4d\u56fe\u6807\u53e0\u5c42\u5931\u8d25: " + this.description, throwable);
        }
        return Unit.INSTANCE;
    }
}

