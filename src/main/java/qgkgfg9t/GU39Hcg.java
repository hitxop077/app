package qgkgfg9t;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements LineHeightSpan {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final float eszJ2B0a;
    public final boolean ivfTYNl;
    public final float osx7Pl0E;
    public int q1ORKN;
    public int qLLw0g;
    public final boolean zDWsfFRp;
    public int dUI84 = Integer.MIN_VALUE;
    public int oZ7qYn = Integer.MIN_VALUE;
    public int rjljd6i = Integer.MIN_VALUE;
    public int zPJpxWz = Integer.MIN_VALUE;

    public GU39Hcg(float f10, int i10, int i11, boolean z10, boolean z11, float f11) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = z10;
        this.ivfTYNl = z11;
        this.osx7Pl0E = f11;
        if ((0.0f > f11 || f11 > 1.0f) && f11 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    public final GU39Hcg aXYSYCVY(int i10, int i11, boolean z10) {
        return new GU39Hcg(this.eszJ2B0a, i10, i11, z10, this.ivfTYNl, this.osx7Pl0E);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        if (HicDZW.eszJ2B0a(fontMetricsInt) <= 0) {
            return;
        }
        boolean z10 = i10 == this.aXYSYCVY;
        boolean z11 = i11 == this.eLbhX59K;
        if (z10 && z11 && this.zDWsfFRp && this.ivfTYNl) {
            return;
        }
        if (this.dUI84 == Integer.MIN_VALUE) {
            eszJ2B0a(fontMetricsInt);
        }
        fontMetricsInt.ascent = z10 ? this.dUI84 : this.oZ7qYn;
        fontMetricsInt.descent = z11 ? this.zPJpxWz : this.rjljd6i;
    }

    public final int eLbhX59K() {
        return this.qLLw0g;
    }

    public final void eszJ2B0a(Paint.FontMetricsInt fontMetricsInt) {
        int iEszJ2B0a = HicDZW.eszJ2B0a(fontMetricsInt);
        int iCeil = (int) Math.ceil(this.eszJ2B0a);
        int i10 = iCeil - iEszJ2B0a;
        float fAbs = this.osx7Pl0E;
        if (fAbs == -1.0f) {
            fAbs = Math.abs(fontMetricsInt.ascent) / HicDZW.eszJ2B0a(fontMetricsInt);
        }
        int iCeil2 = (int) (i10 <= 0 ? Math.ceil(i10 * fAbs) : Math.ceil(i10 * (1.0f - fAbs)));
        int i11 = fontMetricsInt.descent;
        int i12 = iCeil2 + i11;
        this.rjljd6i = i12;
        int i13 = i12 - iCeil;
        this.oZ7qYn = i13;
        if (this.zDWsfFRp) {
            i13 = fontMetricsInt.ascent;
        }
        this.dUI84 = i13;
        if (this.ivfTYNl) {
            i12 = i11;
        }
        this.zPJpxWz = i12;
        this.qLLw0g = fontMetricsInt.ascent - i13;
        this.q1ORKN = i12 - i11;
    }

    public final boolean ivfTYNl() {
        return this.ivfTYNl;
    }

    public final int zDWsfFRp() {
        return this.q1ORKN;
    }
}
