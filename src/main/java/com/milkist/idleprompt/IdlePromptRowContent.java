/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.Modifier$Companion
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.ImageBitmap
 *  io.github.rwpp.graphics.ActionImages
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 */
package com.milkist.idleprompt;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import com.milkist.idleprompt.IdlePromptComposeText;
import com.milkist.idleprompt.IdlePromptIconLayers;
import com.milkist.idleprompt.IdlePromptSettings;
import com.milkist.idleprompt.IdlePromptTracker;
import io.github.rwpp.graphics.ActionImages;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

public final class IdlePromptRowContent
implements Function3 {
    private final IdlePromptTracker.Entry entry;

    public IdlePromptRowContent(IdlePromptTracker.Entry entry) {
        this.entry = entry;
    }

    public Object invoke(Object object, Object object2, Object object3) {
        Composer composer = (Composer)object2;
        try {
            ImageBitmap imageBitmap = null;
            if (this.entry.type != null && this.entry.team != null) {
                imageBitmap = ActionImages.INSTANCE.loadUnitType(this.entry.type, this.entry.team, true);
            }
            if (imageBitmap != null) {
                float f = IdlePromptSettings.iconSizeDp;
                float f2 = IdlePromptSettings.backingSizeDp;
                float f3 = IdlePromptSettings.outlineThicknessDp;
                int[] nArray = new int[]{-1, -16777216, -65536, -256, -16776961};
                long l = ColorKt.Color((int)nArray[Math.max(0, Math.min(4, IdlePromptSettings.outlineColorIndex))]);
                Modifier companion = Modifier.Companion;
                for (Method method : SizeKt.class.getDeclaredMethods()) {
                    if (!method.getName().equals("size-3ABfNKs") || method.getParameterTypes().length != 2) continue;
                    companion = (Modifier)method.invoke(null, companion, Float.valueOf(Math.max(f, f2)));
                    break;
                }
                for (Method method : BoxKt.class.getDeclaredMethods()) {
                    if (!method.getName().equals("Box") || method.getParameterTypes().length != 7) continue;
                    method.invoke(null, companion, Alignment.Companion.getCenter(), false, new IdlePromptIconLayers(imageBitmap, this.entry.name, f, f2, f3, l), composer, 0, 0);
                    break;
                }
            }
            IdlePromptComposeText.draw(this.entry.name + "  \u00d7" + this.entry.count, composer);
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u8bfb\u53d6\u539f\u7248\u5355\u4f4d\u56fe\u6807\u5931\u8d25: " + this.entry.name, throwable);
            try {
                IdlePromptComposeText.draw(this.entry.name + "  \u00d7" + this.entry.count, composer);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
        return Unit.INSTANCE;
    }
}

