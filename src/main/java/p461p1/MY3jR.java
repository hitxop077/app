package p461p1;

import com.google.zxing.Bv3FS;
import kotlin.jvm.internal.IntCompanionObject;
import p432o1.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR extends NUIvmoc {
    public final int[] aXYSYCVY;
    public final int[] ivfTYNl;
    public final int[] osx7Pl0E;
    public final int[] eszJ2B0a = new int[4];
    public final float[] eLbhX59K = new float[4];
    public final float[] zDWsfFRp = new float[4];

    public MY3jR() {
        int[] iArr = new int[8];
        this.aXYSYCVY = iArr;
        this.ivfTYNl = new int[iArr.length / 2];
        this.osx7Pl0E = new int[iArr.length / 2];
    }

    public static void dUI84(int[] iArr, float[] fArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 < f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] - 1;
    }

    public static int mTWLV(int[] iArr, int[][] iArr2) throws Bv3FS {
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            if (NUIvmoc.zDWsfFRp(iArr, iArr2[i10], 0.45f) < 0.2f) {
                return i10;
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public static void uYRSwDm(int[] iArr, float[] fArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 > f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] + 1;
    }

    public static boolean yxejkub(int[] iArr) {
        int i10 = iArr[0] + iArr[1];
        float f10 = i10 / ((iArr[2] + i10) + iArr[3]);
        if (f10 >= 0.7916667f && f10 <= 0.89285713f) {
            int i11 = IntCompanionObject.MAX_VALUE;
            int i12 = Integer.MIN_VALUE;
            for (int i13 : iArr) {
                if (i13 > i12) {
                    i12 = i13;
                }
                if (i13 < i11) {
                    i11 = i13;
                }
            }
            if (i12 < i11 * 10) {
                return true;
            }
        }
        return false;
    }

    public final int[] oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final int[] q1ORKN() {
        return this.ivfTYNl;
    }

    public final float[] qLLw0g() {
        return this.zDWsfFRp;
    }

    public final int[] rjljd6i() {
        return this.eszJ2B0a;
    }

    public final float[] uTIfLNK0() {
        return this.eLbhX59K;
    }

    public final int[] zPJpxWz() {
        return this.osx7Pl0E;
    }
}
