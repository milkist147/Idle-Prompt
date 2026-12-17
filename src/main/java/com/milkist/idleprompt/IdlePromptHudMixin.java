/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kim.der.relaycn.asm.api.annotation.AsmInject
 *  kim.der.relaycn.asm.api.annotation.AsmMixin
 *  kim.der.relaycn.asm.api.annotation.CallbackInfo
 *  kim.der.relaycn.asm.api.annotation.InjectionPoint
 */
package com.milkist.idleprompt;

import com.milkist.idleprompt.IdlePromptSettings;
import com.milkist.idleprompt.IdlePromptTracker;
import kim.der.relaycn.asm.api.annotation.AsmInject;
import kim.der.relaycn.asm.api.annotation.AsmMixin;
import kim.der.relaycn.asm.api.annotation.CallbackInfo;
import kim.der.relaycn.asm.api.annotation.InjectionPoint;

@AsmMixin(value="io/github/rwpp/ui/GameScreen")
public final class IdlePromptHudMixin {
    @AsmInject(method="Content(Landroidx/compose/runtime/Composer;I)V", target=InjectionPoint.HEAD, require=1)
    public static void sampleOnContent(CallbackInfo callbackInfo, Object object, Object object2, int n) {
        if (IdlePromptSettings.enabled) {
            IdlePromptTracker.snapshot();
        }
    }
}

