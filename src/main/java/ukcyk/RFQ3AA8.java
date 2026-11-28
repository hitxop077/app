package ukcyk;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public final MY3jR aXYSYCVY;
    public final float[] dUI84;
    public final int eLbhX59K;
    public final boolean eszJ2B0a;
    public int ivfTYNl;
    public final float[] oZ7qYn;
    public final float[] osx7Pl0E;
    public final ukcyk.MY3jR[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        Lsq2,
        Impulse
    }

    public RFQ3AA8(boolean z10, MY3jR mY3jR) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = mY3jR;
        if (z10 && mY3jR.equals(MY3jR.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i10 = AAnYcst.eszJ2B0a[mY3jR.ordinal()];
        int i11 = 2;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 3;
        }
        this.eLbhX59K = i11;
        this.zDWsfFRp = new ukcyk.MY3jR[20];
        this.osx7Pl0E = new float[20];
        this.dUI84 = new float[20];
        this.oZ7qYn = new float[3];
    }

    public final float aXYSYCVY(float[] fArr, float[] fArr2, int i10) {
        try {
            return N1vNRFSd.rjljd6i(fArr2, fArr, i10, 2, this.oZ7qYn)[1];
        } catch (IllegalArgumentException unused) {
            return 0.0f;
        }
    }

    public final float eLbhX59K() {
        float fOsx7Pl0E;
        float[] fArr = this.osx7Pl0E;
        float[] fArr2 = this.dUI84;
        int i10 = this.ivfTYNl;
        ukcyk.MY3jR mY3jR = this.zDWsfFRp[i10];
        if (mY3jR == null) {
            return 0.0f;
        }
        int i11 = 0;
        ukcyk.MY3jR mY3jR2 = mY3jR;
        while (true) {
            ukcyk.MY3jR mY3jR3 = this.zDWsfFRp[i10];
            if (mY3jR3 == null) {
                break;
            }
            float fAXYSYCVY = mY3jR.aXYSYCVY() - mY3jR3.aXYSYCVY();
            float fAbs = Math.abs(mY3jR3.aXYSYCVY() - mY3jR2.aXYSYCVY());
            ukcyk.MY3jR mY3jR4 = (this.aXYSYCVY == MY3jR.Lsq2 || this.eszJ2B0a) ? mY3jR3 : mY3jR;
            if (fAXYSYCVY > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i11] = mY3jR3.eszJ2B0a();
            fArr2[i11] = -fAXYSYCVY;
            if (i10 == 0) {
                i10 = 20;
            }
            i10--;
            i11++;
            if (i11 >= 20) {
                break;
            }
            mY3jR2 = mY3jR4;
        }
        if (i11 < this.eLbhX59K) {
            return 0.0f;
        }
        int i12 = AAnYcst.eszJ2B0a[this.aXYSYCVY.ordinal()];
        if (i12 == 1) {
            fOsx7Pl0E = N1vNRFSd.osx7Pl0E(fArr, fArr2, i11, this.eszJ2B0a);
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            fOsx7Pl0E = aXYSYCVY(fArr, fArr2, i11);
        }
        return fOsx7Pl0E * 1000;
    }

    public final void eszJ2B0a(long j10, float f10) {
        int i10 = (this.ivfTYNl + 1) % 20;
        this.ivfTYNl = i10;
        N1vNRFSd.zPJpxWz(this.zDWsfFRp, i10, j10, f10);
    }

    public final void ivfTYNl() {
        ArraysKt.fill$default(this.zDWsfFRp, (Object) null, 0, 0, 6, (Object) null);
        this.ivfTYNl = 0;
    }

    public final float zDWsfFRp(float f10) {
        if (!(f10 > 0.0f)) {
            hery3p.MY3jR.aXYSYCVY("maximumVelocity should be a positive value. You specified=" + f10);
        }
        float fELbhX59K = eLbhX59K();
        if (fELbhX59K == 0.0f || Float.isNaN(fELbhX59K)) {
            return 0.0f;
        }
        return fELbhX59K > 0.0f ? RangesKt.coerceAtMost(fELbhX59K, f10) : RangesKt.coerceAtLeast(fELbhX59K, -f10);
    }

    public /* synthetic */ RFQ3AA8(boolean z10, MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? MY3jR.Lsq2 : mY3jR);
    }
}
