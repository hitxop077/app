package f5kfo1;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IJQvNt {
    public final int aXYSYCVY;
    public final Layout.Alignment dUI84;
    public final int eLbhX59K;
    public final CharSequence eszJ2B0a;
    public final int ivfTYNl;
    public final int jAM6dcNA;
    public final int mTWLV;
    public final int[] n84TFkA9;
    public final int oZ7qYn;
    public final TextDirectionHeuristic osx7Pl0E;
    public final int[] oyaOvpOs;
    public final float q1ORKN;
    public final float qLLw0g;
    public final int rJCQt16;
    public final TextUtils.TruncateAt rjljd6i;
    public final int rtsRj;
    public final int uTIfLNK0;
    public final boolean uYRSwDm;
    public final boolean yxejkub;
    public final TextPaint zDWsfFRp;
    public final int zPJpxWz;

    public IJQvNt(CharSequence charSequence, int i10, int i11, TextPaint textPaint, int i12, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i13, TextUtils.TruncateAt truncateAt, int i14, float f10, float f11, int i15, boolean z10, boolean z11, int i16, int i17, int i18, int i19, int[] iArr, int[] iArr2) {
        this.eszJ2B0a = charSequence;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = textPaint;
        this.ivfTYNl = i12;
        this.osx7Pl0E = textDirectionHeuristic;
        this.dUI84 = alignment;
        this.oZ7qYn = i13;
        this.rjljd6i = truncateAt;
        this.zPJpxWz = i14;
        this.qLLw0g = f10;
        this.q1ORKN = f11;
        this.uTIfLNK0 = i15;
        this.uYRSwDm = z10;
        this.yxejkub = z11;
        this.mTWLV = i16;
        this.rJCQt16 = i17;
        this.jAM6dcNA = i18;
        this.rtsRj = i19;
        this.oyaOvpOs = iArr;
        this.n84TFkA9 = iArr2;
        if (i10 < 0 || i10 > i11) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i11 < 0 || i11 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i14 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("invalid lineSpacingMultiplier value");
        }
    }

    public final int aXYSYCVY() {
        return this.mTWLV;
    }

    public final boolean dUI84() {
        return this.uYRSwDm;
    }

    public final TextUtils.TruncateAt eLbhX59K() {
        return this.rjljd6i;
    }

    public final Layout.Alignment eszJ2B0a() {
        return this.dUI84;
    }

    public final int ivfTYNl() {
        return this.eLbhX59K;
    }

    public final CharSequence jAM6dcNA() {
        return this.eszJ2B0a;
    }

    public final int[] mTWLV() {
        return this.n84TFkA9;
    }

    public final int n84TFkA9() {
        return this.ivfTYNl;
    }

    public final int oZ7qYn() {
        return this.uTIfLNK0;
    }

    public final int osx7Pl0E() {
        return this.rtsRj;
    }

    public final boolean oyaOvpOs() {
        return this.yxejkub;
    }

    public final float q1ORKN() {
        return this.q1ORKN;
    }

    public final int qLLw0g() {
        return this.jAM6dcNA;
    }

    public final int rJCQt16() {
        return this.aXYSYCVY;
    }

    public final int[] rjljd6i() {
        return this.oyaOvpOs;
    }

    public final TextDirectionHeuristic rtsRj() {
        return this.osx7Pl0E;
    }

    public final float uTIfLNK0() {
        return this.qLLw0g;
    }

    public final int uYRSwDm() {
        return this.oZ7qYn;
    }

    public final TextPaint yxejkub() {
        return this.zDWsfFRp;
    }

    public final int zDWsfFRp() {
        return this.zPJpxWz;
    }

    public final int zPJpxWz() {
        return this.rJCQt16;
    }
}
