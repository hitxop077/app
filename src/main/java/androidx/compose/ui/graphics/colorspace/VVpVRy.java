package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.IvVqPzQ;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy extends RFQ3AA8 {
    public static final float[] dUI84;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final float[] oZ7qYn;
    public static final float[] osx7Pl0E;
    public static final float[] rjljd6i;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        float[] fArrAXYSYCVY = androidx.compose.ui.graphics.colorspace.MY3jR.aXYSYCVY.eszJ2B0a().aXYSYCVY();
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        float[] fArrQ1ORKN = LNd998w.q1ORKN(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, LNd998w.ivfTYNl(fArrAXYSYCVY, lx1jI.aXYSYCVY().eLbhX59K(), lx1jI.ivfTYNl().eLbhX59K()));
        osx7Pl0E = fArrQ1ORKN;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        dUI84 = fArr;
        oZ7qYn = LNd998w.qLLw0g(fArrQ1ORKN);
        rjljd6i = LNd998w.qLLw0g(fArr);
    }

    public VVpVRy(String str, int i10) {
        super(str, AAnYcst.eszJ2B0a.eszJ2B0a(), i10, null);
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float eLbhX59K(int i10) {
        return i10 == 0 ? 1.0f : 0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public long oZ7qYn(float f10, float f11, float f12) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f11 < -0.5f) {
            f11 = -0.5f;
        }
        if (f11 > 0.5f) {
            f11 = 0.5f;
        }
        if (f12 < -0.5f) {
            f12 = -0.5f;
        }
        float f13 = f12 <= 0.5f ? f12 : 0.5f;
        float[] fArr = rjljd6i;
        float f14 = (fArr[0] * f10) + (fArr[3] * f11) + (fArr[6] * f13);
        float f15 = (fArr[1] * f10) + (fArr[4] * f11) + (fArr[7] * f13);
        float f16 = (fArr[2] * f10) + (fArr[5] * f11) + (fArr[8] * f13);
        float f17 = f14 * f14 * f14;
        float f18 = f15 * f15 * f15;
        float f19 = f16 * f16 * f16;
        float[] fArr2 = oZ7qYn;
        return (((long) Float.floatToRawIntBits(((fArr2[0] * f17) + (fArr2[3] * f18)) + (fArr2[6] * f19))) << 32) | (((long) Float.floatToRawIntBits((fArr2[1] * f17) + (fArr2[4] * f18) + (fArr2[7] * f19))) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float rjljd6i(float f10, float f11, float f12) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f11 < -0.5f) {
            f11 = -0.5f;
        }
        if (f11 > 0.5f) {
            f11 = 0.5f;
        }
        if (f12 < -0.5f) {
            f12 = -0.5f;
        }
        float f13 = f12 <= 0.5f ? f12 : 0.5f;
        float[] fArr = rjljd6i;
        float f14 = (fArr[0] * f10) + (fArr[3] * f11) + (fArr[6] * f13);
        float f15 = (fArr[1] * f10) + (fArr[4] * f11) + (fArr[7] * f13);
        float f16 = (fArr[2] * f10) + (fArr[5] * f11) + (fArr[8] * f13);
        float f17 = f14 * f14 * f14;
        float f18 = f15 * f15 * f15;
        float[] fArr2 = oZ7qYn;
        return (fArr2[2] * f17) + (fArr2[5] * f18) + (fArr2[8] * f16 * f16 * f16);
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float zDWsfFRp(int i10) {
        return i10 == 0 ? 0.0f : -0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public long zPJpxWz(float f10, float f11, float f12, float f13, RFQ3AA8 rfq3aa8) {
        float[] fArr = osx7Pl0E;
        float f14 = (fArr[0] * f10) + (fArr[3] * f11) + (fArr[6] * f12);
        float f15 = (fArr[1] * f10) + (fArr[4] * f11) + (fArr[7] * f12);
        float f16 = (fArr[2] * f10) + (fArr[5] * f11) + (fArr[8] * f12);
        float fEszJ2B0a = bz1me5.AAnYcst.eszJ2B0a(f14);
        float fEszJ2B0a2 = bz1me5.AAnYcst.eszJ2B0a(f15);
        float fEszJ2B0a3 = bz1me5.AAnYcst.eszJ2B0a(f16);
        float[] fArr2 = dUI84;
        return IvVqPzQ.eszJ2B0a((fArr2[0] * fEszJ2B0a) + (fArr2[3] * fEszJ2B0a2) + (fArr2[6] * fEszJ2B0a3), (fArr2[1] * fEszJ2B0a) + (fArr2[4] * fEszJ2B0a2) + (fArr2[7] * fEszJ2B0a3), (fArr2[2] * fEszJ2B0a) + (fArr2[5] * fEszJ2B0a2) + (fArr2[8] * fEszJ2B0a3), f13, rfq3aa8);
    }
}
