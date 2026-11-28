package net.one97.paytm.searchv2.utils;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 extends MetricAffectingSpan {
    public final Typeface njNibPNp;

    public RFQ3AA8(Typeface typeface) {
        this.njNibPNp = typeface;
    }

    public final void eszJ2B0a(TextPaint textPaint) {
        Typeface typeface = this.njNibPNp;
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        float f10 = textPaint.density;
        if (f10 <= 0.0f) {
            f10 = 1.0f;
        }
        textPaint.setTextSize(14 * f10);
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
