package com.google.android.material.internal;

import android.animation.TimeInterpolator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AXWzg4r implements TimeInterpolator {
    public final TimeInterpolator eszJ2B0a;

    public AXWzg4r(TimeInterpolator timeInterpolator) {
        this.eszJ2B0a = timeInterpolator;
    }

    public static TimeInterpolator eszJ2B0a(boolean z10, TimeInterpolator timeInterpolator) {
        return z10 ? timeInterpolator : new AXWzg4r(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        return 1.0f - this.eszJ2B0a.getInterpolation(f10);
    }
}
