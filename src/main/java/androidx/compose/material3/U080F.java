package androidx.compose.material3;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F {
    public final long aXYSYCVY;
    public final long dUI84;
    public final long eLbhX59K;
    public final long eszJ2B0a;
    public final long ivfTYNl;
    public final long oZ7qYn;
    public final long osx7Pl0E;
    public final long q1ORKN;
    public final long qLLw0g;
    public final long rjljd6i;
    public final long zDWsfFRp;
    public final long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[joef5.MY3jR.values().length];
            try {
                iArr[joef5.MY3jR.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[joef5.MY3jR.Indeterminate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[joef5.MY3jR.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public /* synthetic */ U080F(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21);
    }

    public final QwG7ExJ aXYSYCVY(boolean z10, joef5.MY3jR mY3jR, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        long j10;
        QwG7ExJ qwG7ExJJAM6dcNA;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(360729865, i10, -1, "androidx.compose.material3.CheckboxColors.boxColor (Checkbox.kt:501)");
        }
        if (z10) {
            int i11 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
            if (i11 == 1 || i11 == 2) {
                j10 = this.eLbhX59K;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.zDWsfFRp;
            }
        } else {
            int i12 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
            if (i12 == 1) {
                j10 = this.ivfTYNl;
            } else if (i12 == 2) {
                j10 = this.dUI84;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.osx7Pl0E;
            }
        }
        long j11 = j10;
        if (z10) {
            sFMiYa.rJCQt16(-392211906);
            qwG7ExJJAM6dcNA = androidx.compose.animation.BgOcqi.eszJ2B0a(j11, androidx.compose.animation.core.JQAVH.uYRSwDm(mY3jR == joef5.MY3jR.Off ? 100 : 50, 0, null, 6, null), null, null, sFMiYa, 0, 12);
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(-392031362);
            qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j11), sFMiYa, 0);
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJJAM6dcNA;
    }

    public final QwG7ExJ eLbhX59K(joef5.MY3jR mY3jR, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-507585681, i10, -1, "androidx.compose.material3.CheckboxColors.checkmarkColor (Checkbox.kt:481)");
        }
        joef5.MY3jR mY3jR2 = joef5.MY3jR.Off;
        QwG7ExJ qwG7ExJEszJ2B0a = androidx.compose.animation.BgOcqi.eszJ2B0a(mY3jR == mY3jR2 ? this.aXYSYCVY : this.eszJ2B0a, androidx.compose.animation.core.JQAVH.uYRSwDm(mY3jR == mY3jR2 ? 100 : 50, 0, null, 6, null), null, null, sFMiYa, 0, 12);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJEszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eszJ2B0a, u080f.eszJ2B0a) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.aXYSYCVY, u080f.aXYSYCVY) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eLbhX59K, u080f.eLbhX59K) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.zDWsfFRp, u080f.zDWsfFRp) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.ivfTYNl, u080f.ivfTYNl) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.osx7Pl0E, u080f.osx7Pl0E) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.dUI84, u080f.dUI84) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.oZ7qYn, u080f.oZ7qYn) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.rjljd6i, u080f.rjljd6i) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.zPJpxWz, u080f.zPJpxWz) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.qLLw0g, u080f.qLLw0g) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.q1ORKN, u080f.q1ORKN);
    }

    public final QwG7ExJ eszJ2B0a(boolean z10, joef5.MY3jR mY3jR, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        long j10;
        QwG7ExJ qwG7ExJJAM6dcNA;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1009643462, i10, -1, "androidx.compose.material3.CheckboxColors.borderColor (Checkbox.kt:534)");
        }
        if (z10) {
            int i11 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
            if (i11 == 1 || i11 == 2) {
                j10 = this.oZ7qYn;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.rjljd6i;
            }
        } else {
            int i12 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
            if (i12 == 1) {
                j10 = this.zPJpxWz;
            } else if (i12 == 2) {
                j10 = this.q1ORKN;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.qLLw0g;
            }
        }
        long j11 = j10;
        if (z10) {
            sFMiYa.rJCQt16(-1725816497);
            qwG7ExJJAM6dcNA = androidx.compose.animation.BgOcqi.eszJ2B0a(j11, androidx.compose.animation.core.JQAVH.uYRSwDm(mY3jR == joef5.MY3jR.Off ? 100 : 50, 0, null, 6, null), null, null, sFMiYa, 0, 12);
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(-1725635953);
            qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(androidx.compose.ui.graphics.ANa7XE.rjljd6i(j11), sFMiYa, 0);
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJJAM6dcNA;
    }

    public int hashCode() {
        return (((((((((((((((((((((androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.aXYSYCVY)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eLbhX59K)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.zDWsfFRp)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.ivfTYNl)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.osx7Pl0E)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.dUI84)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.oZ7qYn)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.rjljd6i)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.zPJpxWz)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.qLLw0g)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.q1ORKN);
    }

    public final U080F zDWsfFRp(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        return new U080F(j10 != 16 ? j10 : this.eszJ2B0a, j11 != 16 ? j11 : this.aXYSYCVY, j12 != 16 ? j12 : this.eLbhX59K, j13 != 16 ? j13 : this.zDWsfFRp, j14 != 16 ? j14 : this.ivfTYNl, j15 != 16 ? j15 : this.osx7Pl0E, j16 != 16 ? j16 : this.dUI84, j17 != 16 ? j17 : this.oZ7qYn, j18 != 16 ? j18 : this.rjljd6i, j19 != 16 ? j19 : this.zPJpxWz, j20 != 16 ? j20 : this.qLLw0g, j21 != 16 ? j21 : this.q1ORKN, null);
    }

    public U080F(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
        this.zDWsfFRp = j13;
        this.ivfTYNl = j14;
        this.osx7Pl0E = j15;
        this.dUI84 = j16;
        this.oZ7qYn = j17;
        this.rjljd6i = j18;
        this.zPJpxWz = j19;
        this.qLLw0g = j20;
        this.q1ORKN = j21;
    }
}
