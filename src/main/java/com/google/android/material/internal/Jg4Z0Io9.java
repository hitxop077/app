package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 {
    public static final int uYRSwDm = 1;
    public final TextPaint aXYSYCVY;
    public final int eLbhX59K;
    public CharSequence eszJ2B0a;
    public int ivfTYNl;
    public boolean q1ORKN;
    public int zDWsfFRp = 0;
    public Layout.Alignment osx7Pl0E = Layout.Alignment.ALIGN_NORMAL;
    public int dUI84 = IntCompanionObject.MAX_VALUE;
    public float oZ7qYn = 0.0f;
    public float rjljd6i = 1.0f;
    public int zPJpxWz = uYRSwDm;
    public boolean qLLw0g = true;
    public TextUtils.TruncateAt uTIfLNK0 = null;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Exception {
        public MY3jR(Throwable th2) {
            super("Error thrown initializing StaticLayout " + th2.getMessage(), th2);
        }
    }

    public Jg4Z0Io9(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.eszJ2B0a = charSequence;
        this.aXYSYCVY = textPaint;
        this.eLbhX59K = i10;
        this.ivfTYNl = charSequence.length();
    }

    public static Jg4Z0Io9 aXYSYCVY(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new Jg4Z0Io9(charSequence, textPaint, i10);
    }

    public Jg4Z0Io9 dUI84(boolean z10) {
        this.q1ORKN = z10;
        return this;
    }

    public Jg4Z0Io9 eLbhX59K(Layout.Alignment alignment) {
        this.osx7Pl0E = alignment;
        return this;
    }

    public StaticLayout eszJ2B0a() {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = "";
        }
        int iMax = Math.max(0, this.eLbhX59K);
        CharSequence charSequenceEllipsize = this.eszJ2B0a;
        if (this.dUI84 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.aXYSYCVY, iMax, this.uTIfLNK0);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.ivfTYNl);
        this.ivfTYNl = iMin;
        if (this.q1ORKN && this.dUI84 == 1) {
            this.osx7Pl0E = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.zDWsfFRp, iMin, this.aXYSYCVY, iMax);
        builderObtain.setAlignment(this.osx7Pl0E);
        builderObtain.setIncludePad(this.qLLw0g);
        builderObtain.setTextDirection(this.q1ORKN ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.uTIfLNK0;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.dUI84);
        float f10 = this.oZ7qYn;
        if (f10 != 0.0f || this.rjljd6i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.rjljd6i);
        }
        if (this.dUI84 > 1) {
            builderObtain.setHyphenationFrequency(this.zPJpxWz);
        }
        return builderObtain.build();
    }

    public Jg4Z0Io9 ivfTYNl(int i10) {
        this.zPJpxWz = i10;
        return this;
    }

    public Jg4Z0Io9 oZ7qYn(float f10, float f11) {
        this.oZ7qYn = f10;
        this.rjljd6i = f11;
        return this;
    }

    public Jg4Z0Io9 osx7Pl0E(boolean z10) {
        this.qLLw0g = z10;
        return this;
    }

    public Jg4Z0Io9 rjljd6i(int i10) {
        this.dUI84 = i10;
        return this;
    }

    public Jg4Z0Io9 zDWsfFRp(TextUtils.TruncateAt truncateAt) {
        this.uTIfLNK0 = truncateAt;
        return this;
    }

    public Jg4Z0Io9 zPJpxWz(XR9Xco xR9Xco) {
        return this;
    }
}
