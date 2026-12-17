/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composer
 *  io.github.rwpp.api.ui.aero.AeroSettingsKt
 *  kim.der.relaycn.asm.api.annotation.AsmInject
 *  kim.der.relaycn.asm.api.annotation.AsmMixin
 *  kim.der.relaycn.asm.api.annotation.CallbackInfo
 *  kim.der.relaycn.asm.api.annotation.InjectionPoint
 *  kotlin.jvm.functions.Function3
 */
package com.milkist.idleprompt;

import androidx.compose.runtime.Composer;
import com.milkist.idleprompt.IdlePromptCompactSlidersGroup;
import com.milkist.idleprompt.IdlePromptControlsGroup;
import io.github.rwpp.api.ui.aero.AeroSettingsKt;
import kim.der.relaycn.asm.api.annotation.AsmInject;
import kim.der.relaycn.asm.api.annotation.AsmMixin;
import kim.der.relaycn.asm.api.annotation.CallbackInfo;
import kim.der.relaycn.asm.api.annotation.InjectionPoint;
import kotlin.jvm.functions.Function3;

@AsmMixin(value="io/github/rwpp/ui/ClientHudSettingsKt")
public final class IdlePromptSettingsMixin {
    @AsmInject(method="ClientHudSettings(Lio/github/rwpp/config/Settings;Landroidx/compose/runtime/Composer;I)V", target=InjectionPoint.HEAD, require=1)
    public static void addSettings(CallbackInfo callbackInfo, Object object, Object object2, int n) {
        Composer composer = (Composer)object2;
        AeroSettingsKt.AeroSettingGroup((String)"\u53d1\u5446\u63d0\u793a\u5668\u8bbe\u7f6e", (String)"\u8c03\u6574\u68c0\u6d4b\u65f6\u95f4\u3001\u663e\u793a\u65b9\u5f0f\u548c\u63d0\u793a\u5668\u5916\u89c2", (Function3)IdlePromptCompactSlidersGroup.INSTANCE, (Composer)composer, (int)0, (int)0);
        AeroSettingsKt.AeroSettingGroup((String)"\u5e38\u89c4\u8bbe\u7f6e", (String)"\u53d1\u5446\u63d0\u793a\u5668\u7684\u542f\u7528\u3001\u663e\u793a\u65b9\u5f0f\u548c\u4ea4\u4e92\u9009\u9879", (Function3)IdlePromptControlsGroup.INSTANCE, (Composer)composer, (int)0, (int)0);
    }
}

