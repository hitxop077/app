package com.paytm.android.pd.scanner.ui;

import android.animation.TimeInterpolator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ArqY6z implements TimeInterpolator {
    public final float aXYSYCVY;
    public final float eszJ2B0a;

    public ArqY6z(float f10, float f11) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        float f11 = this.eszJ2B0a;
        float f12 = this.aXYSYCVY;
        float fSqrt = ((float) Math.sqrt(RangesKt.coerceAtLeast(1.0f - (f11 * f11), 1.0E-4f))) * f12;
        double d10 = f10 * fSqrt;
        return 1.0f - (((float) Math.exp(((-f11) * f12) * f10)) * (((float) Math.cos(d10)) + (((f11 * f12) / fSqrt) * ((float) Math.sin(d10)))));
    }
}
