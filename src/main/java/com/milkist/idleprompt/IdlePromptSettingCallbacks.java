/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 */
package com.milkist.idleprompt;

import com.milkist.idleprompt.IdlePromptSettings;
import com.milkist.idleprompt.IdlePromptSettingsGroup;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class IdlePromptSettingCallbacks {
    public static final Function0 IDLE_FINISHED = new Function0(){

        public Object invoke() {
            IdlePromptSettingsGroup.setIdle(IdlePromptSettings.idleSeconds);
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function0 DURATION_FINISHED = new Function0(){

        public Object invoke() {
            IdlePromptSettingsGroup.setDuration(IdlePromptSettings.durationSeconds);
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function0 ROWS_FINISHED = new Function0(){

        public Object invoke() {
            IdlePromptSettingsGroup.setRows(IdlePromptSettings.maxRows);
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function0 OUTLINE_FINISHED = new Function0(){

        public Object invoke() {
            IdlePromptSettingsGroup.setOutlineThickness(IdlePromptSettings.outlineThicknessDp);
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function1 ALL_COLOR_ITEMS_ENABLED = new Function1(){

        public Object invoke(Object object) {
            return Boolean.TRUE;
        }
    };
    public static final Function2 OUTLINE_COLOR = new Function2(){

        public Object invoke(Object object, Object object2) {
            IdlePromptSettings.outlineColorIndex = Math.max(0, Math.min(4, ((Number)object).intValue()));
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function0 BACKING_SIZE_FINISHED = new Function0(){

        public Object invoke() {
            IdlePromptSettingsGroup.setBackingSize(IdlePromptSettings.backingSizeDp);
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function0 ICON_SIZE_FINISHED = new Function0(){

        public Object invoke() {
            IdlePromptSettingsGroup.setIconSize(IdlePromptSettings.iconSizeDp);
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function1 ENABLED = new Function1(){

        public Object invoke(Object object) {
            IdlePromptSettings.enabled = (Boolean)object;
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function1 ALWAYS = new Function1(){

        public Object invoke(Object object) {
            IdlePromptSettings.alwaysVisible = (Boolean)object;
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function1 INTERACT = new Function1(){

        public Object invoke(Object object) {
            IdlePromptSettings.mouseInteraction = (Boolean)object;
            IdlePromptSettings.save();
            return Unit.INSTANCE;
        }
    };
    public static final Function1 IDLE = new Function1(){

        public Object invoke(Object object) {
            float f;
            IdlePromptSettings.idleSeconds = f = Math.max(0.1f, ((Number)object).floatValue());
            IdlePromptSettingsGroup.setIdle(f);
            return Unit.INSTANCE;
        }
    };
    public static final Function1 DURATION = new Function1(){

        public Object invoke(Object object) {
            float f;
            IdlePromptSettings.durationSeconds = f = Math.max(0.5f, ((Number)object).floatValue());
            IdlePromptSettingsGroup.setDuration(f);
            return Unit.INSTANCE;
        }
    };
    public static final Function1 ROWS = new Function1(){

        public Object invoke(Object object) {
            int n;
            IdlePromptSettings.maxRows = n = Math.max(1, Math.min(20, Math.round(((Number)object).floatValue())));
            IdlePromptSettingsGroup.setRows(n);
            return Unit.INSTANCE;
        }
    };
    public static final Function1 BACKING_SIZE = new Function1(){

        public Object invoke(Object object) {
            float f;
            IdlePromptSettings.backingSizeDp = f = Math.max(16.0f, Math.min(72.0f, ((Number)object).floatValue()));
            IdlePromptSettingsGroup.setBackingSize(f);
            return Unit.INSTANCE;
        }
    };
    public static final Function1 ICON_SIZE = new Function1(){

        public Object invoke(Object object) {
            float f;
            IdlePromptSettings.iconSizeDp = f = Math.max(12.0f, Math.min(48.0f, ((Number)object).floatValue()));
            IdlePromptSettingsGroup.setIconSize(f);
            return Unit.INSTANCE;
        }
    };
    public static final Function1 OUTLINE_THICKNESS = new Function1(){

        public Object invoke(Object object) {
            float f;
            IdlePromptSettings.outlineThicknessDp = f = Math.max(0.0f, Math.min(24.0f, ((Number)object).floatValue()));
            IdlePromptSettingsGroup.setOutlineThickness(f);
            return Unit.INSTANCE;
        }
    };
    public static final Function1 IDLE_FORMAT = new Function1(){

        public Object invoke(Object object) {
            return String.format(Locale.ROOT, "%.1f \u79d2", Float.valueOf(((Number)object).floatValue()));
        }
    };
    public static final Function1 DURATION_FORMAT = new Function1(){

        public Object invoke(Object object) {
            return String.format(Locale.ROOT, "%.1f \u79d2", Float.valueOf(((Number)object).floatValue()));
        }
    };
    public static final Function1 ROWS_FORMAT = new Function1(){

        public Object invoke(Object object) {
            return String.format(Locale.ROOT, "%d \u884c", Math.round(((Number)object).floatValue()));
        }
    };
    public static final Function1 OUTLINE_FORMAT = new Function1(){

        public Object invoke(Object object) {
            return String.format(Locale.ROOT, "%.1f dp", Float.valueOf(((Number)object).floatValue()));
        }
    };
    public static final Function1 BACKING_SIZE_FORMAT = new Function1(){

        public Object invoke(Object object) {
            return String.format(Locale.ROOT, "%.0f dp", Float.valueOf(((Number)object).floatValue()));
        }
    };
    public static final Function1 ICON_SIZE_FORMAT = new Function1(){

        public Object invoke(Object object) {
            return String.format(Locale.ROOT, "%.0f dp", Float.valueOf(((Number)object).floatValue()));
        }
    };

    private IdlePromptSettingCallbacks() {
    }
}

