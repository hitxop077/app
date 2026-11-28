package plmyuea;

import android.text.Layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 {
    public int aXYSYCVY;
    public boolean eLbhX59K;
    public String eszJ2B0a;
    public boolean ivfTYNl;
    public AAnYcst jAM6dcNA;
    public Layout.Alignment mTWLV;
    public String q1ORKN;
    public float qLLw0g;
    public Layout.Alignment yxejkub;
    public int zDWsfFRp;
    public int osx7Pl0E = -1;
    public int dUI84 = -1;
    public int oZ7qYn = -1;
    public int rjljd6i = -1;
    public int zPJpxWz = -1;
    public int uTIfLNK0 = -1;
    public int uYRSwDm = -1;
    public int rJCQt16 = -1;
    public float rtsRj = Float.MAX_VALUE;

    public int aXYSYCVY() {
        if (this.ivfTYNl) {
            return this.zDWsfFRp;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public W7Cnq5 bsO5Vo(boolean z10) {
        this.oZ7qYn = z10 ? 1 : 0;
        return this;
    }

    public W7Cnq5 c1pvtY(String str) {
        this.eszJ2B0a = str;
        return this;
    }

    public W7Cnq5 ceTXybVl(boolean z10) {
        this.rJCQt16 = z10 ? 1 : 0;
        return this;
    }

    public W7Cnq5 d3penA(AAnYcst aAnYcst) {
        this.jAM6dcNA = aAnYcst;
        return this;
    }

    public String dUI84() {
        return this.q1ORKN;
    }

    public W7Cnq5 eImdmIyv(float f10) {
        this.qLLw0g = f10;
        return this;
    }

    public int eLbhX59K() {
        if (this.eLbhX59K) {
            return this.aXYSYCVY;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public W7Cnq5 eTQUrp(String str) {
        this.q1ORKN = str;
        return this;
    }

    public W7Cnq5 egsKh(Layout.Alignment alignment) {
        this.yxejkub = alignment;
        return this;
    }

    public W7Cnq5 eszJ2B0a(W7Cnq5 w7Cnq5) {
        return jAM6dcNA(w7Cnq5, true);
    }

    public W7Cnq5 f4bPf(boolean z10) {
        this.dUI84 = z10 ? 1 : 0;
        return this;
    }

    public W7Cnq5 fk0tr(int i10) {
        this.uTIfLNK0 = i10;
        return this;
    }

    public W7Cnq5 gA0EO(int i10) {
        this.uYRSwDm = i10;
        return this;
    }

    public float ivfTYNl() {
        return this.qLLw0g;
    }

    public final W7Cnq5 jAM6dcNA(W7Cnq5 w7Cnq5, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (w7Cnq5 != null) {
            if (!this.eLbhX59K && w7Cnq5.eLbhX59K) {
                sMxPLer(w7Cnq5.aXYSYCVY);
            }
            if (this.oZ7qYn == -1) {
                this.oZ7qYn = w7Cnq5.oZ7qYn;
            }
            if (this.rjljd6i == -1) {
                this.rjljd6i = w7Cnq5.rjljd6i;
            }
            if (this.eszJ2B0a == null && (str = w7Cnq5.eszJ2B0a) != null) {
                this.eszJ2B0a = str;
            }
            if (this.osx7Pl0E == -1) {
                this.osx7Pl0E = w7Cnq5.osx7Pl0E;
            }
            if (this.dUI84 == -1) {
                this.dUI84 = w7Cnq5.dUI84;
            }
            if (this.uYRSwDm == -1) {
                this.uYRSwDm = w7Cnq5.uYRSwDm;
            }
            if (this.yxejkub == null && (alignment2 = w7Cnq5.yxejkub) != null) {
                this.yxejkub = alignment2;
            }
            if (this.mTWLV == null && (alignment = w7Cnq5.mTWLV) != null) {
                this.mTWLV = alignment;
            }
            if (this.rJCQt16 == -1) {
                this.rJCQt16 = w7Cnq5.rJCQt16;
            }
            if (this.zPJpxWz == -1) {
                this.zPJpxWz = w7Cnq5.zPJpxWz;
                this.qLLw0g = w7Cnq5.qLLw0g;
            }
            if (this.jAM6dcNA == null) {
                this.jAM6dcNA = w7Cnq5.jAM6dcNA;
            }
            if (this.rtsRj == Float.MAX_VALUE) {
                this.rtsRj = w7Cnq5.rtsRj;
            }
            if (z10 && !this.ivfTYNl && w7Cnq5.ivfTYNl) {
                n84TFkA9(w7Cnq5.zDWsfFRp);
            }
            if (z10 && this.uTIfLNK0 == -1 && (i10 = w7Cnq5.uTIfLNK0) != -1) {
                this.uTIfLNK0 = i10;
            }
        }
        return this;
    }

    public W7Cnq5 jdF33N(Layout.Alignment alignment) {
        this.mTWLV = alignment;
        return this;
    }

    public W7Cnq5 mK94T(int i10) {
        this.zPJpxWz = i10;
        return this;
    }

    public boolean mTWLV() {
        return this.ivfTYNl;
    }

    public W7Cnq5 n84TFkA9(int i10) {
        this.zDWsfFRp = i10;
        this.ivfTYNl = true;
        return this;
    }

    public W7Cnq5 nyeBEo(boolean z10) {
        this.rjljd6i = z10 ? 1 : 0;
        return this;
    }

    public Layout.Alignment oZ7qYn() {
        return this.mTWLV;
    }

    public int osx7Pl0E() {
        return this.zPJpxWz;
    }

    public boolean oyaOvpOs() {
        return this.dUI84 == 1;
    }

    public int q1ORKN() {
        int i10 = this.oZ7qYn;
        if (i10 == -1 && this.rjljd6i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.rjljd6i == 1 ? 2 : 0);
    }

    public float qLLw0g() {
        return this.rtsRj;
    }

    public boolean rJCQt16() {
        return this.eLbhX59K;
    }

    public int rjljd6i() {
        return this.uYRSwDm;
    }

    public boolean rtsRj() {
        return this.osx7Pl0E == 1;
    }

    public W7Cnq5 sMxPLer(int i10) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = true;
        return this;
    }

    public Layout.Alignment uTIfLNK0() {
        return this.yxejkub;
    }

    public boolean uYRSwDm() {
        return this.rJCQt16 == 1;
    }

    public W7Cnq5 wtGiK9b(boolean z10) {
        this.osx7Pl0E = z10 ? 1 : 0;
        return this;
    }

    public AAnYcst yxejkub() {
        return this.jAM6dcNA;
    }

    public W7Cnq5 z3luKc(float f10) {
        this.rtsRj = f10;
        return this;
    }

    public String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public int zPJpxWz() {
        return this.uTIfLNK0;
    }
}
