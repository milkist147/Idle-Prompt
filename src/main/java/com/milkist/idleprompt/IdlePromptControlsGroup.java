/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composer
 *  androidx.compose.ui.Modifier
 *  io.github.rwpp.api.ui.aero.AeroSettingsKt
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 */
package com.milkist.idleprompt;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.milkist.idleprompt.IdlePromptSettingCallbacks;
import com.milkist.idleprompt.IdlePromptSettings;
import io.github.rwpp.api.ui.aero.AeroSettingsKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

public final class IdlePromptControlsGroup
implements Function3<Object, Composer, Integer, Unit> {
    public static final IdlePromptControlsGroup INSTANCE = new IdlePromptControlsGroup();
    private static final List<String> OUTLINE_COLORS = Arrays.asList("\u767d\u8272", "\u9ed1\u8272", "\u7ea2\u8272", "\u9ec4\u8272", "\u84dd\u8272");

    private IdlePromptControlsGroup() {
    }

    public Unit invoke(Object object, Composer composer, Integer n) {
        AeroSettingsKt.AeroSettingToggle((String)"\u542f\u7528\u53d1\u5446\u63d0\u793a\u5668", (boolean)IdlePromptSettings.enabled, (Modifier)Modifier.Companion, (String)"\u5173\u95ed\u540e\u505c\u6b62\u626b\u63cf\u5e76\u9690\u85cf\u63d0\u793a\u5668", (Function1)IdlePromptSettingCallbacks.ENABLED, (Composer)composer, (int)0, (int)0);
        AeroSettingsKt.AeroSettingToggle((String)"\u5e38\u6001\u663e\u793a", (boolean)IdlePromptSettings.alwaysVisible, (Modifier)Modifier.Companion, (String)"\u5173\u95ed\u540e\u4ec5\u5728\u68c0\u6d4b\u5230\u53d1\u5446\u5355\u4f4d\u65f6\u9650\u65f6\u663e\u793a", (Function1)IdlePromptSettingCallbacks.ALWAYS, (Composer)composer, (int)0, (int)0);
        AeroSettingsKt.AeroSettingToggle((String)"\u5141\u8bb8\u9f20\u6807\u5de6\u952e\u4ea4\u4e92", (boolean)IdlePromptSettings.mouseInteraction, (Modifier)Modifier.Companion, (String)"\u5f00\u542f\u540e\u70b9\u51fb\u63d0\u793a\u5668\u53ef\u8df3\u8f6c\u5230\u5bf9\u5e94\u53d1\u5446\u5355\u4f4d", (Function1)IdlePromptSettingCallbacks.INTERACT, (Composer)composer, (int)0, (int)0);
        AeroSettingsKt.AeroSettingDropDown((String)"\u63cf\u8fb9\u989c\u8272", OUTLINE_COLORS, (int)IdlePromptSettings.outlineColorIndex, (Function2)IdlePromptSettingCallbacks.OUTLINE_COLOR, (Modifier)Modifier.Companion, (boolean)true, (Function1)IdlePromptSettingCallbacks.ALL_COLOR_ITEMS_ENABLED, (Composer)composer, (int)0, (int)0);
        return Unit.INSTANCE;
    }
}

