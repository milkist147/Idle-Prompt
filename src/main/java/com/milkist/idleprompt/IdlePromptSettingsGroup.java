/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.MutableFloatState
 *  androidx.compose.runtime.SnapshotFloatState_nonAndroidKt
 *  androidx.compose.ui.Modifier
 *  io.github.rwpp.api.ui.aero.AeroSettingsKt
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.ranges.ClosedFloatingPointRange
 */
package com.milkist.idleprompt;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.SnapshotFloatState_nonAndroidKt;
import androidx.compose.ui.Modifier;
import com.milkist.idleprompt.IdlePromptFloatRange;
import com.milkist.idleprompt.IdlePromptSettingCallbacks;
import com.milkist.idleprompt.IdlePromptSettings;
import io.github.rwpp.api.ui.aero.AeroSettingsKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.ClosedFloatingPointRange;

public final class IdlePromptSettingsGroup
implements Function3<Object, Composer, Integer, Unit> {
    public static final IdlePromptSettingsGroup INSTANCE = new IdlePromptSettingsGroup();
    private static final MutableFloatState IDLE_STATE = SnapshotFloatState_nonAndroidKt.createSnapshotMutableFloatState((float)IdlePromptSettings.idleSeconds);
    private static final MutableFloatState DURATION_STATE = SnapshotFloatState_nonAndroidKt.createSnapshotMutableFloatState((float)IdlePromptSettings.durationSeconds);
    private static final MutableFloatState ROWS_STATE = SnapshotFloatState_nonAndroidKt.createSnapshotMutableFloatState((float)IdlePromptSettings.maxRows);
    private static final MutableFloatState ICON_SIZE_STATE = SnapshotFloatState_nonAndroidKt.createSnapshotMutableFloatState((float)IdlePromptSettings.iconSizeDp);
    private static final MutableFloatState BACKING_SIZE_STATE = SnapshotFloatState_nonAndroidKt.createSnapshotMutableFloatState((float)IdlePromptSettings.backingSizeDp);
    private static final MutableFloatState OUTLINE_STATE = SnapshotFloatState_nonAndroidKt.createSnapshotMutableFloatState((float)IdlePromptSettings.outlineThicknessDp);
    private static final List<String> OUTLINE_COLORS = Arrays.asList("\u767d\u8272", "\u9ed1\u8272", "\u7ea2\u8272", "\u9ec4\u8272", "\u84dd\u8272");

    private IdlePromptSettingsGroup() {
    }

    public static void setIdle(float f) {
        IDLE_STATE.setFloatValue(Math.max(0.1f, f));
    }

    public static void setDuration(float f) {
        DURATION_STATE.setFloatValue(Math.max(0.5f, f));
    }

    public static void setRows(float f) {
        ROWS_STATE.setFloatValue(Math.max(1.0f, Math.min(20.0f, f)));
    }

    public static void setIconSize(float f) {
        ICON_SIZE_STATE.setFloatValue(Math.max(12.0f, Math.min(48.0f, f)));
    }

    public static void setBackingSize(float f) {
        BACKING_SIZE_STATE.setFloatValue(Math.max(16.0f, Math.min(72.0f, f)));
    }

    public static void setOutlineThickness(float f) {
        OUTLINE_STATE.setFloatValue(Math.max(0.0f, Math.min(24.0f, f)));
    }

    private static void slider(Composer composer, int n, String string, MutableFloatState mutableFloatState, Function1<Float, Unit> function1, float f, float f2, Function1<Float, String> function12, Function0<Unit> function0) {
        AeroSettingsKt.AeroSettingSlider((String)string, (float)mutableFloatState.getFloatValue(), function1, (Modifier)Modifier.Companion, (ClosedFloatingPointRange)new IdlePromptFloatRange(f, f2), function12, function0, (Composer)composer, (int)0, (int)0);
    }

    public Unit invoke(Object object, Composer composer, Integer n) {
        AeroSettingsKt.AeroSettingToggle((String)"\u542f\u7528\u53d1\u5446\u63d0\u793a\u5668", (boolean)IdlePromptSettings.enabled, (Modifier)Modifier.Companion, (String)"\u5173\u95ed\u540e\u505c\u6b62\u626b\u63cf\u5e76\u9690\u85cf\u63d0\u793a\u5668", (Function1)IdlePromptSettingCallbacks.ENABLED, (Composer)composer, (int)0, (int)0);
        IdlePromptSettingsGroup.slider(composer, 5349377, "\u8fde\u7eed\u9759\u6b62\u65f6\u95f4", IDLE_STATE, (Function1<Float, Unit>)IdlePromptSettingCallbacks.IDLE, 0.1f, 30.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.IDLE_FORMAT, (Function0<Unit>)IdlePromptSettingCallbacks.IDLE_FINISHED);
        AeroSettingsKt.AeroSettingToggle((String)"\u5e38\u6001\u663e\u793a", (boolean)IdlePromptSettings.alwaysVisible, (Modifier)Modifier.Companion, (String)"\u5173\u95ed\u540e\u4ec5\u5728\u68c0\u6d4b\u5230\u53d1\u5446\u5355\u4f4d\u65f6\u9650\u65f6\u663e\u793a", (Function1)IdlePromptSettingCallbacks.ALWAYS, (Composer)composer, (int)0, (int)0);
        IdlePromptSettingsGroup.slider(composer, 5349378, "\u9650\u65f6\u663e\u793a\u6301\u7eed\u65f6\u95f4", DURATION_STATE, (Function1<Float, Unit>)IdlePromptSettingCallbacks.DURATION, 0.5f, 30.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.DURATION_FORMAT, (Function0<Unit>)IdlePromptSettingCallbacks.DURATION_FINISHED);
        AeroSettingsKt.AeroSettingToggle((String)"\u5141\u8bb8\u9f20\u6807\u5de6\u952e\u4ea4\u4e92", (boolean)IdlePromptSettings.mouseInteraction, (Modifier)Modifier.Companion, (String)"\u5f00\u542f\u540e\u70b9\u51fb\u63d0\u793a\u5668\u53ef\u8df3\u8f6c\u5230\u5bf9\u5e94\u53d1\u5446\u5355\u4f4d", (Function1)IdlePromptSettingCallbacks.INTERACT, (Composer)composer, (int)0, (int)0);
        IdlePromptSettingsGroup.slider(composer, 5349379, "\u6700\u5927\u663e\u793a\u884c\u6570", ROWS_STATE, (Function1<Float, Unit>)IdlePromptSettingCallbacks.ROWS, 1.0f, 20.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.ROWS_FORMAT, (Function0<Unit>)IdlePromptSettingCallbacks.ROWS_FINISHED);
        IdlePromptSettingsGroup.slider(composer, 5349380, "\u5355\u4f4d\u56fe\u6807\u5927\u5c0f", ICON_SIZE_STATE, (Function1<Float, Unit>)IdlePromptSettingCallbacks.ICON_SIZE, 12.0f, 48.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.ICON_SIZE_FORMAT, (Function0<Unit>)IdlePromptSettingCallbacks.ICON_SIZE_FINISHED);
        IdlePromptSettingsGroup.slider(composer, 5349381, "\u5e95\u90e8\u5706\u5f62\u5927\u5c0f", BACKING_SIZE_STATE, (Function1<Float, Unit>)IdlePromptSettingCallbacks.BACKING_SIZE, 16.0f, 72.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.BACKING_SIZE_FORMAT, (Function0<Unit>)IdlePromptSettingCallbacks.BACKING_SIZE_FINISHED);
        IdlePromptSettingsGroup.slider(composer, 5349382, "\u63cf\u8fb9\u539a\u5ea6", OUTLINE_STATE, (Function1<Float, Unit>)IdlePromptSettingCallbacks.OUTLINE_THICKNESS, 0.0f, 24.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.OUTLINE_FORMAT, (Function0<Unit>)IdlePromptSettingCallbacks.OUTLINE_FINISHED);
        AeroSettingsKt.AeroSettingDropDown((String)"\u63cf\u8fb9\u989c\u8272", OUTLINE_COLORS, (int)IdlePromptSettings.outlineColorIndex, (Function2)IdlePromptSettingCallbacks.OUTLINE_COLOR, (Modifier)Modifier.Companion, (boolean)true, (Function1)IdlePromptSettingCallbacks.ALL_COLOR_ITEMS_ENABLED, (Composer)composer, (int)0, (int)0);
        return Unit.INSTANCE;
    }
}

