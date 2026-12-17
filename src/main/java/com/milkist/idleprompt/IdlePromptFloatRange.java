/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.ranges.ClosedFloatingPointRange
 */
package com.milkist.idleprompt;

import kotlin.ranges.ClosedFloatingPointRange;

public final class IdlePromptFloatRange
implements ClosedFloatingPointRange<Float> {
    private final float start;
    private final float end;

    public IdlePromptFloatRange(float f, float f2) {
        this.start = f;
        this.end = f2;
    }

    public Float getStart() {
        return Float.valueOf(this.start);
    }

    public Float getEndInclusive() {
        return Float.valueOf(this.end);
    }

    public boolean contains(Float f) {
        return f.floatValue() >= this.start && f.floatValue() <= this.end;
    }

    public boolean isEmpty() {
        return this.start > this.end;
    }

    public boolean lessThanOrEquals(Float f, Float f2) {
        return f.floatValue() <= f2.floatValue();
    }
}

