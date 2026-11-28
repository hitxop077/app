package com.paytm.android.pd.tomobile;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 extends MetricAffectingSpan {
    public final void eszJ2B0a(TextPaint textPaint) {
        textPaint.baselineShift += (int) (textPaint.getTextSize() * 0.18f);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint tp2) {
        Intrinsics.checkNotNullParameter(tp2, "tp");
        eszJ2B0a(tp2);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint tp2) {
        Intrinsics.checkNotNullParameter(tp2, "tp");
        eszJ2B0a(tp2);
    }
}
