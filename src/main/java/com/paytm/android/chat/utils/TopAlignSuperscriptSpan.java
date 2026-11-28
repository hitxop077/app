package com.paytm.android.chat.utils;

import android.text.TextPaint;
import android.text.style.SuperscriptSpan;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class TopAlignSuperscriptSpan extends SuperscriptSpan {
    public float njNibPNp;
    public float vo5p9AUA;

    @Override // android.text.style.SuperscriptSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        float fAscent = textPaint.ascent();
        textPaint.setTextSize(this.vo5p9AUA);
        float f10 = textPaint.getFontMetrics().ascent;
        float f11 = textPaint.baselineShift;
        float f12 = this.njNibPNp;
        textPaint.baselineShift = (int) (f11 + ((fAscent - (fAscent * f12)) - (f10 - (f12 * f10))));
    }

    @Override // android.text.style.SuperscriptSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        updateDrawState(textPaint);
    }
}
