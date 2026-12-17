/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.github.rwpp.hud.HudComponentMode
 *  io.github.rwpp.hud.HudComponentTemplate
 *  kim.der.relaycn.asm.api.annotation.AsmInject
 *  kim.der.relaycn.asm.api.annotation.AsmMixin
 *  kim.der.relaycn.asm.api.annotation.CallbackInfo
 *  kim.der.relaycn.asm.api.annotation.InjectionPoint
 *  kotlin.jvm.functions.Function2
 */
package com.milkist.idleprompt;

import com.milkist.idleprompt.IdlePromptContent;
import com.milkist.idleprompt.IdlePromptSettings;
import io.github.rwpp.hud.HudComponentMode;
import io.github.rwpp.hud.HudComponentTemplate;
import java.util.Map;
import kim.der.relaycn.asm.api.annotation.AsmInject;
import kim.der.relaycn.asm.api.annotation.AsmMixin;
import kim.der.relaycn.asm.api.annotation.CallbackInfo;
import kim.der.relaycn.asm.api.annotation.InjectionPoint;
import kotlin.jvm.functions.Function2;

@AsmMixin(value="io/github/rwpp/ui/GameScreen")
public final class IdlePromptGameScreenMixin {
    @AsmInject(method="getAvailableTemplates()Ljava/util/Map;", target=InjectionPoint.RETURN, cancellable=true, require=1)
    public static void addTemplate(CallbackInfo callbackInfo, Object object) {
        try {
            Object object2 = callbackInfo.getReturnValue();
            if (!(object2 instanceof Map)) {
                return;
            }
            Map map = (Map)object2;
            if (!map.containsKey("chatgpt-idle-prompt")) {
                HudComponentTemplate hudComponentTemplate = new HudComponentTemplate("\u53d1\u5446\u63d0\u793a\u5668", 220.0f, 350.0f, false, false, true, false, HudComponentMode.ALWAYS, (Function2)IdlePromptContent.INSTANCE);
                map.put("chatgpt-idle-prompt", hudComponentTemplate);
            }
            callbackInfo.setReturnValue((Object)map);
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u6ce8\u518c\u53d1\u5446\u63d0\u793a\u5668 HUD \u7ec4\u4ef6\u5931\u8d25", throwable);
        }
    }
}

