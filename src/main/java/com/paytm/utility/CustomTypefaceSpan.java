package com.paytm.utility;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class CustomTypefaceSpan extends TypefaceSpan {
    public final Typeface njNibPNp;

    public CustomTypefaceSpan(String str, Typeface typeface) {
        super(str);
        this.njNibPNp = typeface;
    }

    public static void eszJ2B0a(Paint paint, Typeface typeface) {
        Typeface typeface2 = paint.getTypeface();
        int style = (typeface2 == null ? 0 : typeface2.getStyle()) & (~typeface.getStyle());
        if ((style & 1) != 0) {
            paint.setFakeBoldText(true);
        }
        if ((style & 2) != 0) {
            paint.setTextSkewX(-0.25f);
        }
        paint.setTypeface(typeface);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        eszJ2B0a(textPaint, this.njNibPNp);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        eszJ2B0a(textPaint, this.njNibPNp);
    }

    public CustomTypefaceSpan(Typeface typeface) {
        super("");
        this.njNibPNp = typeface;
    }
}
