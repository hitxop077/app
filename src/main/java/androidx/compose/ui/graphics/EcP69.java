package androidx.compose.ui.graphics;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class EcP69 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final float[] eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ EcP69(float[] fArr) {
        this.eszJ2B0a = fArr;
    }

    public static final void dUI84(float[] fArr, fu36n3.N1vNRFSd n1vNRFSd) {
        long jOsx7Pl0E = osx7Pl0E(fArr, fu36n3.GU39Hcg.eszJ2B0a(n1vNRFSd.aXYSYCVY(), n1vNRFSd.zDWsfFRp()));
        long jOsx7Pl0E2 = osx7Pl0E(fArr, fu36n3.GU39Hcg.eszJ2B0a(n1vNRFSd.aXYSYCVY(), n1vNRFSd.eszJ2B0a()));
        long jOsx7Pl0E3 = osx7Pl0E(fArr, fu36n3.GU39Hcg.eszJ2B0a(n1vNRFSd.eLbhX59K(), n1vNRFSd.zDWsfFRp()));
        long jOsx7Pl0E4 = osx7Pl0E(fArr, fu36n3.GU39Hcg.eszJ2B0a(n1vNRFSd.eLbhX59K(), n1vNRFSd.eszJ2B0a()));
        n1vNRFSd.rjljd6i(Math.min(Math.min(fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E), fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E2)), Math.min(fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E3), fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E4))));
        n1vNRFSd.qLLw0g(Math.min(Math.min(fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E), fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E2)), Math.min(fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E3), fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E4))));
        n1vNRFSd.zPJpxWz(Math.max(Math.max(fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E), fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E2)), Math.max(fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E3), fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E4))));
        n1vNRFSd.oZ7qYn(Math.max(Math.max(fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E), fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E2)), Math.max(fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E3), fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E4))));
    }

    public static /* synthetic */ float[] eLbhX59K(float[] fArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        }
        return aXYSYCVY(fArr);
    }

    public static final /* synthetic */ EcP69 eszJ2B0a(float[] fArr) {
        return new EcP69(fArr);
    }

    public static int ivfTYNl(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    public static final void mTWLV(float[] fArr, float f10, float f11, float f12) {
        float f13 = (fArr[0] * f10) + (fArr[4] * f11) + (fArr[8] * f12) + fArr[12];
        float f14 = (fArr[1] * f10) + (fArr[5] * f11) + (fArr[9] * f12) + fArr[13];
        float f15 = (fArr[2] * f10) + (fArr[6] * f11) + (fArr[10] * f12) + fArr[14];
        float f16 = (fArr[3] * f10) + (fArr[7] * f11) + (fArr[11] * f12) + fArr[15];
        fArr[12] = f13;
        fArr[13] = f14;
        fArr[14] = f15;
        fArr[15] = f16;
    }

    public static final void oZ7qYn(float[] fArr) {
        int i10 = 0;
        while (i10 < 4) {
            int i11 = 0;
            while (i11 < 4) {
                fArr[(i11 * 4) + i10] = i10 == i11 ? 1.0f : 0.0f;
                i11++;
            }
            i10++;
        }
    }

    public static final long osx7Pl0E(float[] fArr, long j10) {
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(j10);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10);
        float f10 = 1 / (((fArr[3] * fUTIfLNK0) + (fArr[7] * fUYRSwDm)) + fArr[15]);
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            f10 = 0.0f;
        }
        return fu36n3.GU39Hcg.eszJ2B0a(((fArr[0] * fUTIfLNK0) + (fArr[4] * fUYRSwDm) + fArr[12]) * f10, f10 * ((fArr[1] * fUTIfLNK0) + (fArr[5] * fUYRSwDm) + fArr[13]));
    }

    public static final void q1ORKN(float[] fArr, float f10, float f11, float f12) {
        fArr[0] = fArr[0] * f10;
        fArr[1] = fArr[1] * f10;
        fArr[2] = fArr[2] * f10;
        fArr[3] = fArr[3] * f10;
        fArr[4] = fArr[4] * f11;
        fArr[5] = fArr[5] * f11;
        fArr[6] = fArr[6] * f11;
        fArr[7] = fArr[7] * f11;
        fArr[8] = fArr[8] * f12;
        fArr[9] = fArr[9] * f12;
        fArr[10] = fArr[10] * f12;
        fArr[11] = fArr[11] * f12;
    }

    public static final void qLLw0g(float[] fArr, float f10) {
        double d10 = (((double) f10) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f11 = fArr[0];
        float f12 = fArr[4];
        float f13 = (fCos * f11) + (fSin * f12);
        float f14 = -fSin;
        float f15 = fArr[1];
        float f16 = fArr[5];
        float f17 = (fCos * f15) + (fSin * f16);
        float f18 = fArr[2];
        float f19 = fArr[6];
        float f20 = (fCos * f18) + (fSin * f19);
        float f21 = fArr[3];
        float f22 = fArr[7];
        fArr[0] = f13;
        fArr[1] = f17;
        fArr[2] = f20;
        fArr[3] = (fCos * f21) + (fSin * f22);
        fArr[4] = (f11 * f14) + (f12 * fCos);
        fArr[5] = (f15 * f14) + (f16 * fCos);
        fArr[6] = (f18 * f14) + (f19 * fCos);
        fArr[7] = (f14 * f21) + (fCos * f22);
    }

    public static /* synthetic */ void rJCQt16(float[] fArr, float f10, float f11, float f12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        mTWLV(fArr, f10, f11, f12);
    }

    public static final void rjljd6i(float[] fArr, float f10) {
        double d10 = (((double) f10) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[5];
        float f14 = fArr[6];
        float f15 = fArr[9];
        float f16 = fArr[10];
        float f17 = fArr[13];
        float f18 = fArr[14];
        fArr[1] = (f11 * fCos) - (f12 * fSin);
        fArr[2] = (f11 * fSin) + (f12 * fCos);
        fArr[5] = (f13 * fCos) - (f14 * fSin);
        fArr[6] = (f13 * fSin) + (f14 * fCos);
        fArr[9] = (f15 * fCos) - (f16 * fSin);
        fArr[10] = (f15 * fSin) + (f16 * fCos);
        fArr[13] = (f17 * fCos) - (f18 * fSin);
        fArr[14] = (f17 * fSin) + (f18 * fCos);
    }

    public static /* synthetic */ void uTIfLNK0(float[] fArr, float f10, float f11, float f12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 1.0f;
        }
        q1ORKN(fArr, f10, f11, f12);
    }

    public static final void uYRSwDm(float[] fArr, float[] fArr2) {
        float fAXYSYCVY = AM305.aXYSYCVY(fArr, 0, fArr2, 0);
        float fAXYSYCVY2 = AM305.aXYSYCVY(fArr, 0, fArr2, 1);
        float fAXYSYCVY3 = AM305.aXYSYCVY(fArr, 0, fArr2, 2);
        float fAXYSYCVY4 = AM305.aXYSYCVY(fArr, 0, fArr2, 3);
        float fAXYSYCVY5 = AM305.aXYSYCVY(fArr, 1, fArr2, 0);
        float fAXYSYCVY6 = AM305.aXYSYCVY(fArr, 1, fArr2, 1);
        float fAXYSYCVY7 = AM305.aXYSYCVY(fArr, 1, fArr2, 2);
        float fAXYSYCVY8 = AM305.aXYSYCVY(fArr, 1, fArr2, 3);
        float fAXYSYCVY9 = AM305.aXYSYCVY(fArr, 2, fArr2, 0);
        float fAXYSYCVY10 = AM305.aXYSYCVY(fArr, 2, fArr2, 1);
        float fAXYSYCVY11 = AM305.aXYSYCVY(fArr, 2, fArr2, 2);
        float fAXYSYCVY12 = AM305.aXYSYCVY(fArr, 2, fArr2, 3);
        float fAXYSYCVY13 = AM305.aXYSYCVY(fArr, 3, fArr2, 0);
        float fAXYSYCVY14 = AM305.aXYSYCVY(fArr, 3, fArr2, 1);
        float fAXYSYCVY15 = AM305.aXYSYCVY(fArr, 3, fArr2, 2);
        float fAXYSYCVY16 = AM305.aXYSYCVY(fArr, 3, fArr2, 3);
        fArr[0] = fAXYSYCVY;
        fArr[1] = fAXYSYCVY2;
        fArr[2] = fAXYSYCVY3;
        fArr[3] = fAXYSYCVY4;
        fArr[4] = fAXYSYCVY5;
        fArr[5] = fAXYSYCVY6;
        fArr[6] = fAXYSYCVY7;
        fArr[7] = fAXYSYCVY8;
        fArr[8] = fAXYSYCVY9;
        fArr[9] = fAXYSYCVY10;
        fArr[10] = fAXYSYCVY11;
        fArr[11] = fAXYSYCVY12;
        fArr[12] = fAXYSYCVY13;
        fArr[13] = fAXYSYCVY14;
        fArr[14] = fAXYSYCVY15;
        fArr[15] = fAXYSYCVY16;
    }

    public static String yxejkub(float[] fArr) {
        return StringsKt.trimIndent("\n            |" + fArr[0] + ' ' + fArr[1] + ' ' + fArr[2] + ' ' + fArr[3] + "|\n            |" + fArr[4] + ' ' + fArr[5] + ' ' + fArr[6] + ' ' + fArr[7] + "|\n            |" + fArr[8] + ' ' + fArr[9] + ' ' + fArr[10] + ' ' + fArr[11] + "|\n            |" + fArr[12] + ' ' + fArr[13] + ' ' + fArr[14] + ' ' + fArr[15] + "|\n        ");
    }

    public static boolean zDWsfFRp(float[] fArr, Object obj) {
        return (obj instanceof EcP69) && Intrinsics.areEqual(fArr, ((EcP69) obj).jAM6dcNA());
    }

    public static final void zPJpxWz(float[] fArr, float f10) {
        double d10 = (((double) f10) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f11 = fArr[0];
        float f12 = fArr[2];
        float f13 = fArr[4];
        float f14 = fArr[6];
        float f15 = fArr[8];
        float f16 = fArr[10];
        float f17 = fArr[12];
        float f18 = fArr[14];
        fArr[0] = (f11 * fCos) + (f12 * fSin);
        fArr[2] = ((-f11) * fSin) + (f12 * fCos);
        fArr[4] = (f13 * fCos) + (f14 * fSin);
        fArr[6] = ((-f13) * fSin) + (f14 * fCos);
        fArr[8] = (f15 * fCos) + (f16 * fSin);
        fArr[10] = ((-f15) * fSin) + (f16 * fCos);
        fArr[12] = (f17 * fCos) + (f18 * fSin);
        fArr[14] = ((-f17) * fSin) + (f18 * fCos);
    }

    public boolean equals(Object obj) {
        return zDWsfFRp(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return ivfTYNl(this.eszJ2B0a);
    }

    public final /* synthetic */ float[] jAM6dcNA() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return yxejkub(this.eszJ2B0a);
    }

    public static float[] aXYSYCVY(float[] fArr) {
        return fArr;
    }
}
