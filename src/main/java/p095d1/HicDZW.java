package p095d1;

import com.google.zxing.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW {
    public static HicDZW eszJ2B0a = new XbU7b();

    public static HicDZW aXYSYCVY() {
        return eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:55:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x007d A[SYNTHETIC] */
    public static void eszJ2B0a(AAnYcst aAnYcst, float[] fArr) throws Bv3FS {
        int iUYRSwDm = aAnYcst.uYRSwDm();
        int iRjljd6i = aAnYcst.rjljd6i();
        boolean z10 = true;
        for (int i10 = 0; i10 < fArr.length && z10; i10 += 2) {
            int i11 = (int) fArr[i10];
            int i12 = i10 + 1;
            int i13 = (int) fArr[i12];
            if (i11 < -1 || i11 > iUYRSwDm || i13 < -1 || i13 > iRjljd6i) {
                throw Bv3FS.getNotFoundInstance();
            }
            if (i11 == -1) {
                fArr[i10] = 0.0f;
            } else {
                if (i11 == iUYRSwDm) {
                    fArr[i10] = iUYRSwDm - 1;
                } else {
                    z10 = false;
                }
                if (i13 == -1) {
                    fArr[i12] = 0.0f;
                } else {
                    if (i13 == iRjljd6i) {
                        fArr[i12] = iRjljd6i - 1;
                    }
                }
                z10 = true;
            }
            z10 = true;
            if (i13 == -1) {
                fArr[i12] = 0.0f;
            } else {
                if (i13 == iRjljd6i) {
                    fArr[i12] = iRjljd6i - 1;
                }
            }
            z10 = true;
        }
        boolean z11 = true;
        for (int length = fArr.length - 2; length >= 0 && z11; length -= 2) {
            int i14 = (int) fArr[length];
            int i15 = length + 1;
            int i16 = (int) fArr[i15];
            if (i14 < -1 || i14 > iUYRSwDm || i16 < -1 || i16 > iRjljd6i) {
                throw Bv3FS.getNotFoundInstance();
            }
            if (i14 == -1) {
                fArr[length] = 0.0f;
            } else {
                if (i14 == iUYRSwDm) {
                    fArr[length] = iUYRSwDm - 1;
                } else {
                    z11 = false;
                }
                if (i16 == -1) {
                    fArr[i15] = 0.0f;
                } else {
                    if (i16 == iRjljd6i) {
                        fArr[i15] = iRjljd6i - 1;
                    }
                }
                z11 = true;
            }
            z11 = true;
            if (i16 == -1) {
                fArr[i15] = 0.0f;
            } else {
                if (i16 == iRjljd6i) {
                    fArr[i15] = iRjljd6i - 1;
                }
            }
            z11 = true;
        }
    }

    public abstract AAnYcst eLbhX59K(AAnYcst aAnYcst, int i10, int i11, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25);

    public abstract AAnYcst zDWsfFRp(AAnYcst aAnYcst, int i10, int i11, Lx1jI lx1jI);
}
