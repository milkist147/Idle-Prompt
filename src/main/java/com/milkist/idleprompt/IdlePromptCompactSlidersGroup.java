/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ScopeUpdateScope
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 */
package com.milkist.idleprompt;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ScopeUpdateScope;
import com.milkist.idleprompt.IdlePromptStandaloneSliderGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

public final class IdlePromptCompactSlidersGroup
implements Function3<Object, Composer, Integer, Unit> {
    public static final IdlePromptCompactSlidersGroup INSTANCE = new IdlePromptCompactSlidersGroup();
    private static final int KEY_IDLE = 1296630017;
    private static final int KEY_DURATION = 1296630018;
    private static final int KEY_ROWS = 1296630019;
    private static final int KEY_ICON_SIZE = 1296630020;
    private static final int KEY_BACKING_SIZE = 1296630021;
    private static final int KEY_OUTLINE = 1296630022;

    private IdlePromptCompactSlidersGroup() {
    }

    public Unit invoke(Object object, Composer composer, Integer n) {
        IdlePromptCompactSlidersGroup.renderSlider(composer, 1296630017, IdlePromptStandaloneSliderGroup.IDLE_GROUP);
        IdlePromptCompactSlidersGroup.renderSlider(composer, 1296630018, IdlePromptStandaloneSliderGroup.DURATION_GROUP);
        IdlePromptCompactSlidersGroup.renderSlider(composer, 1296630019, IdlePromptStandaloneSliderGroup.ROWS_GROUP);
        IdlePromptCompactSlidersGroup.renderSlider(composer, 1296630020, IdlePromptStandaloneSliderGroup.ICON_SIZE_GROUP);
        IdlePromptCompactSlidersGroup.renderSlider(composer, 1296630021, IdlePromptStandaloneSliderGroup.BACKING_SIZE_GROUP);
        IdlePromptCompactSlidersGroup.renderSlider(composer, 1296630022, IdlePromptStandaloneSliderGroup.OUTLINE_GROUP);
        return Unit.INSTANCE;
    }

    private static void renderSlider(Composer composer, int n, IdlePromptStandaloneSliderGroup idlePromptStandaloneSliderGroup) {
        Composer composer2 = composer.startRestartGroup(n);
        idlePromptStandaloneSliderGroup.invoke(null, composer2, 0);
        ScopeUpdateScope scopeUpdateScope = composer2.endRestartGroup();
        if (scopeUpdateScope != null) {
            scopeUpdateScope.updateScope((Function2)new SliderRestart(idlePromptStandaloneSliderGroup, n));
        }
    }

    private static final class SliderRestart
    implements Function2<Composer, Integer, Unit> {
        private final IdlePromptStandaloneSliderGroup slider;
        private final int key;

        private SliderRestart(IdlePromptStandaloneSliderGroup idlePromptStandaloneSliderGroup, int n) {
            this.slider = idlePromptStandaloneSliderGroup;
            this.key = n;
        }

        public Unit invoke(Composer composer, Integer n) {
            IdlePromptCompactSlidersGroup.renderSlider(composer, this.key, this.slider);
            return Unit.INSTANCE;
        }
    }
}

