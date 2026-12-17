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

import com.milkist.idleprompt.IdlePromptExtension;
import com.milkist.idleprompt.IdlePromptTracker;
import kim.der.relaycn.asm.api.annotation.AsmInject;
import kim.der.relaycn.asm.api.annotation.AsmMixin;
import kim.der.relaycn.asm.api.annotation.CallbackInfo;
import kim.der.relaycn.asm.api.annotation.InjectionPoint;

@AsmMixin(value="com/corrodinggames/rts/game/RWGameEngine")
public final class IdlePromptGameUpdateMixin {
    private static volatile boolean logged;

    @AsmInject(method="updateFrameInternal(FI)V", target=InjectionPoint.RETURN, require=1)
    public static void update(CallbackInfo callbackInfo, Object object, float f, int n) {
        if (!logged) {
            logged = true;
            try {
                if (IdlePromptExtension.CONTEXT != null) {
                    IdlePromptExtension.CONTEXT.log("\u53d1\u5446\u63d0\u793a\u5668\uff1a\u5df2\u8fde\u63a5\u5230\u6e38\u620f\u5e27\u66f4\u65b0\uff0c\u5f00\u59cb\u5237\u65b0\u68c0\u6d4b\u7ed3\u679c");
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        IdlePromptTracker.updateHudState();
    }
}

