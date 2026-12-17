/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.Modifier
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 */
package com.milkist.idleprompt;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.milkist.idleprompt.IdlePromptComposeText;
import com.milkist.idleprompt.IdlePromptRowContent;
import com.milkist.idleprompt.IdlePromptSettings;
import com.milkist.idleprompt.IdlePromptTracker;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

public final class IdlePromptRowsContent
implements Function3<Object, Object, Object, Object> {
    public static final IdlePromptRowsContent INSTANCE = new IdlePromptRowsContent();

    private IdlePromptRowsContent() {
    }

    public Object invoke(Object object, Object object2, Object object3) {
        Composer composer = (Composer)object2;
        try {
            List<IdlePromptTracker.Entry> list = IdlePromptTracker.observedEntries();
            if (list == null || list.isEmpty()) {
                IdlePromptComposeText.draw("\u6682\u65e0\u53d1\u5446\u5355\u4f4d", composer);
                return Unit.INSTANCE;
            }
            int n = IdlePromptSettings.maxRows;
            if (n < 1) {
                n = 1;
            }
            Iterator<IdlePromptTracker.Entry> iterator = list.iterator();
            for (int i = 0; iterator.hasNext() && i < n; ++i) {
                IdlePromptTracker.Entry entry = iterator.next();
                RowKt.Row((Modifier)Modifier.Companion, (Arrangement.Horizontal)Arrangement.INSTANCE.getStart(), (Alignment.Vertical)Alignment.Companion.getCenterVertically(), (Function3)new IdlePromptRowContent(entry), (Composer)composer, (int)0, (int)0);
            }
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u7ed8\u5236\u53d1\u5446\u63d0\u793a\u5217\u8868\u5931\u8d25", throwable);
        }
        return Unit.INSTANCE;
    }
}

