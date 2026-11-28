package com.google.android.material.internal;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class O5Z56VT6 implements TypeEvaluator {
    public final Rect eszJ2B0a;

    public O5Z56VT6(Rect rect) {
        this.eszJ2B0a = rect;
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f10, Rect rect, Rect rect2) {
        int i10 = rect.left;
        int i11 = i10 + ((int) ((rect2.left - i10) * f10));
        int i12 = rect.top;
        int i13 = i12 + ((int) ((rect2.top - i12) * f10));
        int i14 = rect.right;
        int i15 = i14 + ((int) ((rect2.right - i14) * f10));
        int i16 = rect.bottom;
        this.eszJ2B0a.set(i11, i13, i15, i16 + ((int) ((rect2.bottom - i16) * f10)));
        return this.eszJ2B0a;
    }
}
