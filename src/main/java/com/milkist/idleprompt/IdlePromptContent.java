/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.Modifier$Companion
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 */
package com.milkist.idleprompt;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.milkist.idleprompt.IdlePromptClick;
import com.milkist.idleprompt.IdlePromptRowsContent;
import com.milkist.idleprompt.IdlePromptSettings;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

public final class IdlePromptContent
implements Function2 {
    public static final IdlePromptContent INSTANCE = new IdlePromptContent();

    private IdlePromptContent() {
    }

    public Unit invoke(Object object, Object object2) {
        Composer composer = (Composer)object;
        try {
            Modifier companion = Modifier.Companion;
            if (IdlePromptSettings.mouseInteraction) {
                for (Method method : Class.forName("androidx.compose.foundation.ClickableKt").getDeclaredMethods()) {
                    if (!method.getName().startsWith("clickable-XHw0xAI") || method.getParameterTypes().length != 5) continue;
                    companion = (Modifier)method.invoke(null, Modifier.Companion, true, null, null, IdlePromptClick.INSTANCE);
                    break;
                }
            }
            ColumnKt.Column((Modifier)companion, (Arrangement.Vertical)Arrangement.INSTANCE.getTop(), (Alignment.Horizontal)Alignment.Companion.getStart(), (Function3)IdlePromptRowsContent.INSTANCE, (Composer)composer, (int)0, (int)0);
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u7ed8\u5236\u53d1\u5446\u63d0\u793a\u5668\u5931\u8d25", throwable);
        }
        return Unit.INSTANCE;
    }
}

