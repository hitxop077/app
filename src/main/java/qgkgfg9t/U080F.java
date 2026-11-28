package qgkgfg9t;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F extends MetricAffectingSpan {
    public final Typeface njNibPNp;

    public U080F(Typeface typeface) {
        this.njNibPNp = typeface;
    }

    public final void eszJ2B0a(Paint paint) {
        paint.setTypeface(this.njNibPNp);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        eszJ2B0a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        eszJ2B0a(textPaint);
    }
}
