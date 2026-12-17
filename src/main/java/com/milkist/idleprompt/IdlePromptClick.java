/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 */
package com.milkist.idleprompt;

import com.milkist.idleprompt.IdlePromptTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class IdlePromptClick
implements Function0 {
    public static final IdlePromptClick INSTANCE = new IdlePromptClick();

    public Object invoke() {
        IdlePromptTracker.jumpToFirstIdleUnit();
        return Unit.INSTANCE;
    }
}

