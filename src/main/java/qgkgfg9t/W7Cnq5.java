package qgkgfg9t;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements LineHeightSpan {
    public final float eszJ2B0a;

    public W7Cnq5(float f10) {
        this.eszJ2B0a = f10;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        int iEszJ2B0a = HicDZW.eszJ2B0a(fontMetricsInt);
        if (iEszJ2B0a <= 0) {
            return;
        }
        int iCeil = (int) Math.ceil(this.eszJ2B0a);
        int iCeil2 = (int) Math.ceil(((double) fontMetricsInt.descent) * ((double) ((iCeil * 1.0f) / iEszJ2B0a)));
        fontMetricsInt.descent = iCeil2;
        fontMetricsInt.ascent = iCeil2 - iCeil;
    }
}
