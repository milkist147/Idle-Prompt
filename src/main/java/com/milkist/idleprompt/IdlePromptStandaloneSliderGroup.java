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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.ClosedFloatingPointRange;

public final class IdlePromptStandaloneSliderGroup
implements Function3<Object, Composer, Integer, Unit> {
    private static final int IDLE = 0;
    private static final int DURATION = 1;
    private static final int ROWS = 2;
    private static final int ICON_SIZE = 3;
    private static final int BACKING_SIZE = 4;
    private static final int OUTLINE = 5;
    public static final IdlePromptStandaloneSliderGroup IDLE_GROUP = new IdlePromptStandaloneSliderGroup(0, "\u8fde\u7eed\u9759\u6b62\u65f6\u95f4", IdlePromptSettings.idleSeconds, 0.1f, 30.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.IDLE_FORMAT);
    public static final IdlePromptStandaloneSliderGroup DURATION_GROUP = new IdlePromptStandaloneSliderGroup(1, "\u9650\u65f6\u663e\u793a\u6301\u7eed\u65f6\u95f4", IdlePromptSettings.durationSeconds, 0.5f, 30.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.DURATION_FORMAT);
    public static final IdlePromptStandaloneSliderGroup ROWS_GROUP = new IdlePromptStandaloneSliderGroup(2, "\u6700\u5927\u663e\u793a\u884c\u6570", IdlePromptSettings.maxRows, 1.0f, 20.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.ROWS_FORMAT);
    public static final IdlePromptStandaloneSliderGroup ICON_SIZE_GROUP = new IdlePromptStandaloneSliderGroup(3, "\u5355\u4f4d\u56fe\u6807\u5927\u5c0f", IdlePromptSettings.iconSizeDp, 12.0f, 48.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.ICON_SIZE_FORMAT);
    public static final IdlePromptStandaloneSliderGroup BACKING_SIZE_GROUP = new IdlePromptStandaloneSliderGroup(4, "\u5e95\u90e8\u5706\u5f62\u5927\u5c0f", IdlePromptSettings.backingSizeDp, 16.0f, 72.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.BACKING_SIZE_FORMAT);
    public static final IdlePromptStandaloneSliderGroup OUTLINE_GROUP = new IdlePromptStandaloneSliderGroup(5, "\u63cf\u8fb9\u539a\u5ea6", IdlePromptSettings.outlineThicknessDp, 0.0f, 24.0f, (Function1<Float, String>)IdlePromptSettingCallbacks.OUTLINE_FORMAT);
    private final int kind;
    private final String label;
    private final float min;
    private final float max;
    private final MutableFloatState tempValue;
    private final IdlePromptFloatRange range;
    private final Function1<Float, String> formatter;
    private final Function1<Float, Unit> onChange;
    private final Function0<Unit> onFinish;

    private IdlePromptStandaloneSliderGroup(int n, String string, float f, float f2, float f3, Function1<Float, String> function1) {
        this.kind = n;
        this.label = string;
        this.min = f2;
        this.max = f3;
        this.tempValue = SnapshotFloatState_nonAndroidKt.createSnapshotMutableFloatState((float)IdlePromptStandaloneSliderGroup.clamp(f, f2, f3));
        this.range = new IdlePromptFloatRange(f2, f3);
        this.formatter = function1;
        this.onChange = new Change(this);
        this.onFinish = new Finish(this);
    }

    public Unit invoke(Object object, Composer composer, Integer n) {
        AeroSettingsKt.AeroSettingSlider((String)this.label, (float)this.tempValue.getFloatValue(), this.onChange, (Modifier)Modifier.Companion, (ClosedFloatingPointRange)this.range, this.formatter, this.onFinish, (Composer)composer, (int)0, (int)0);
        return Unit.INSTANCE;
    }

    private void updateTemporary(float f) {
        this.tempValue.setFloatValue(IdlePromptStandaloneSliderGroup.clamp(f, this.min, this.max));
    }

    private void commit() {
        float f = IdlePromptStandaloneSliderGroup.clamp(this.tempValue.getFloatValue(), this.min, this.max);
        switch (this.kind) {
            case 0: {
                IdlePromptSettings.idleSeconds = Math.max(0.1f, f);
                break;
            }
            case 1: {
                IdlePromptSettings.durationSeconds = Math.max(0.5f, f);
                break;
            }
            case 2: {
                IdlePromptSettings.maxRows = Math.max(1, Math.min(20, Math.round(f)));
                break;
            }
            case 3: {
                IdlePromptSettings.iconSizeDp = f;
                break;
            }
            case 4: {
                IdlePromptSettings.backingSizeDp = f;
                break;
            }
            case 5: {
                IdlePromptSettings.outlineThicknessDp = f;
                break;
            }
            default: {
                throw new IllegalStateException("Unknown slider kind: " + this.kind);
            }
        }
        IdlePromptSettings.save();
    }

    private static float clamp(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    private static final class Change
    implements Function1<Float, Unit> {
        private final IdlePromptStandaloneSliderGroup owner;

        private Change(IdlePromptStandaloneSliderGroup idlePromptStandaloneSliderGroup) {
            this.owner = idlePromptStandaloneSliderGroup;
        }

        public Unit invoke(Float f) {
            this.owner.updateTemporary(f.floatValue());
            return Unit.INSTANCE;
        }
    }

    private static final class Finish
    implements Function0<Unit> {
        private final IdlePromptStandaloneSliderGroup owner;

        private Finish(IdlePromptStandaloneSliderGroup idlePromptStandaloneSliderGroup) {
            this.owner = idlePromptStandaloneSliderGroup;
        }

        public Unit invoke() {
            this.owner.commit();
            return Unit.INSTANCE;
        }
    }
}

