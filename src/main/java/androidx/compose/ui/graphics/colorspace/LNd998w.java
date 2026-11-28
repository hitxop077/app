package androidx.compose.ui.graphics.colorspace;

import androidx.collection.AliKj1I;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final double aXYSYCVY(double d10, double d11, double d12, double d13, double d14, double d15) {
        return Math.copySign(rJCQt16(d10 < 0.0d ? -d10 : d10, d11, d12, d13, d14, d15), d10);
    }

    public static final boolean dUI84(float[] fArr, float[] fArr2) {
        if (fArr == fArr2) {
            return true;
        }
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (Float.compare(fArr[i10], fArr2[i10]) != 0 && Math.abs(fArr[i10] - fArr2[i10]) > 0.001f) {
                return false;
            }
        }
        return true;
    }

    public static final RFQ3AA8 eLbhX59K(RFQ3AA8 rfq3aa8, RkdvoZ rkdvoZ, MY3jR mY3jR) {
        if (AAnYcst.ivfTYNl(rfq3aa8.ivfTYNl(), AAnYcst.eszJ2B0a.aXYSYCVY())) {
            Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            H8UuVVi h8UuVVi = (H8UuVVi) rfq3aa8;
            if (!osx7Pl0E(h8UuVVi.ydGaB1bU(), rkdvoZ)) {
                return new H8UuVVi(h8UuVVi, q1ORKN(ivfTYNl(mY3jR.aXYSYCVY(), h8UuVVi.ydGaB1bU().eLbhX59K(), rkdvoZ.eLbhX59K()), h8UuVVi.sgXstV()), rkdvoZ);
            }
        }
        return rfq3aa8;
    }

    public static final double eszJ2B0a(double d10, double d11, double d12, double d13, double d14, double d15) {
        return Math.copySign(yxejkub(d10 < 0.0d ? -d10 : d10, d11, d12, d13, d14, d15), d10);
    }

    public static final float[] ivfTYNl(float[] fArr, float[] fArr2, float[] fArr3) {
        float[] fArrUYRSwDm = uYRSwDm(fArr, fArr2);
        float[] fArrUYRSwDm2 = uYRSwDm(fArr, fArr3);
        return q1ORKN(qLLw0g(fArr), uTIfLNK0(new float[]{fArrUYRSwDm2[0] / fArrUYRSwDm[0], fArrUYRSwDm2[1] / fArrUYRSwDm[1], fArrUYRSwDm2[2] / fArrUYRSwDm[2]}, fArr));
    }

    public static final double jAM6dcNA(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        return d10 >= d14 ? Math.pow((d11 * d10) + d12, d17) + d15 : (d13 * d10) + d16;
    }

    public static final double mTWLV(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        return d10 >= d14 * d13 ? (Math.pow(d10 - d15, 1.0d / d17) - d12) / d11 : (d10 - d16) / d13;
    }

    public static final GU39Hcg oZ7qYn(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int i10) {
        int iAXYSYCVY = rfq3aa8.aXYSYCVY();
        int iAXYSYCVY2 = rfq3aa9.aXYSYCVY();
        if ((iAXYSYCVY | iAXYSYCVY2) < 0) {
            return zPJpxWz(rfq3aa8, rfq3aa9, i10);
        }
        AliKj1I aliKj1IEszJ2B0a = HicDZW.eszJ2B0a();
        int i11 = iAXYSYCVY | (iAXYSYCVY2 << 6) | (i10 << 12);
        Object objELbhX59K = aliKj1IEszJ2B0a.eLbhX59K(i11);
        if (objELbhX59K == null) {
            objELbhX59K = zPJpxWz(rfq3aa8, rfq3aa9, i10);
            aliKj1IEszJ2B0a.oyaOvpOs(i11, objELbhX59K);
        }
        return (GU39Hcg) objELbhX59K;
    }

    public static final boolean osx7Pl0E(RkdvoZ rkdvoZ, RkdvoZ rkdvoZ2) {
        if (rkdvoZ == rkdvoZ2) {
            return true;
        }
        return Math.abs(rkdvoZ.eszJ2B0a() - rkdvoZ2.eszJ2B0a()) < 0.001f && Math.abs(rkdvoZ.aXYSYCVY() - rkdvoZ2.aXYSYCVY()) < 0.001f;
    }

    public static final float[] q1ORKN(float[] fArr, float[] fArr2) {
        float f10 = fArr[0];
        float f11 = fArr2[0];
        float f12 = fArr[3];
        float f13 = fArr2[1];
        float f14 = fArr[6];
        float f15 = fArr2[2];
        float f16 = (f10 * f11) + (f12 * f13) + (f14 * f15);
        float f17 = fArr[1];
        float f18 = fArr[4];
        float f19 = fArr[7];
        float f20 = (f17 * f11) + (f18 * f13) + (f19 * f15);
        float f21 = fArr[2];
        float f22 = fArr[5];
        float f23 = fArr[8];
        float f24 = (f11 * f21) + (f13 * f22) + (f15 * f23);
        float f25 = fArr2[3];
        float f26 = fArr2[4];
        float f27 = fArr2[5];
        float f28 = (f10 * f25) + (f12 * f26) + (f14 * f27);
        float f29 = (f17 * f25) + (f18 * f26) + (f19 * f27);
        float f30 = (f25 * f21) + (f26 * f22) + (f27 * f23);
        float f31 = fArr2[6];
        float f32 = fArr2[7];
        float f33 = (f10 * f31) + (f12 * f32);
        float f34 = fArr2[8];
        return new float[]{f16, f20, f24, f28, f29, f30, f33 + (f14 * f34), (f17 * f31) + (f18 * f32) + (f19 * f34), (f21 * f31) + (f22 * f32) + (f23 * f34)};
    }

    public static final float[] qLLw0g(float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[3];
        float f12 = fArr[6];
        float f13 = fArr[1];
        float f14 = fArr[4];
        float f15 = fArr[7];
        float f16 = fArr[2];
        float f17 = fArr[5];
        float f18 = fArr[8];
        float f19 = (f14 * f18) - (f15 * f17);
        float f20 = (f15 * f16) - (f13 * f18);
        float f21 = (f13 * f17) - (f14 * f16);
        float f22 = (f10 * f19) + (f11 * f20) + (f12 * f21);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f19 / f22;
        fArr2[1] = f20 / f22;
        fArr2[2] = f21 / f22;
        fArr2[3] = ((f12 * f17) - (f11 * f18)) / f22;
        fArr2[4] = ((f18 * f10) - (f12 * f16)) / f22;
        fArr2[5] = ((f16 * f11) - (f17 * f10)) / f22;
        fArr2[6] = ((f11 * f15) - (f12 * f14)) / f22;
        fArr2[7] = ((f12 * f13) - (f15 * f10)) / f22;
        fArr2[8] = ((f10 * f14) - (f11 * f13)) / f22;
        return fArr2;
    }

    public static final double rJCQt16(double d10, double d11, double d12, double d13, double d14, double d15) {
        return d10 >= d14 ? Math.pow((d11 * d10) + d12, d15) : d13 * d10;
    }

    public static /* synthetic */ GU39Hcg rjljd6i(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            rfq3aa9 = W7Cnq5.eszJ2B0a.sMxPLer();
        }
        if ((i11 & 2) != 0) {
            i10 = SFMiYa.eszJ2B0a.aXYSYCVY();
        }
        return oZ7qYn(rfq3aa8, rfq3aa9, i10);
    }

    public static final float[] uTIfLNK0(float[] fArr, float[] fArr2) {
        float f10 = fArr[0];
        float f11 = fArr2[0] * f10;
        float f12 = fArr[1];
        float f13 = fArr2[1] * f12;
        float f14 = fArr[2];
        return new float[]{f11, f13, fArr2[2] * f14, fArr2[3] * f10, fArr2[4] * f12, fArr2[5] * f14, f10 * fArr2[6], f12 * fArr2[7], f14 * fArr2[8]};
    }

    public static final float[] uYRSwDm(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = fArr2[1];
        float f12 = fArr2[2];
        fArr2[0] = (fArr[0] * f10) + (fArr[3] * f11) + (fArr[6] * f12);
        fArr2[1] = (fArr[1] * f10) + (fArr[4] * f11) + (fArr[7] * f12);
        fArr2[2] = (fArr[2] * f10) + (fArr[5] * f11) + (fArr[8] * f12);
        return fArr2;
    }

    public static final double yxejkub(double d10, double d11, double d12, double d13, double d14, double d15) {
        return d10 >= d14 * d13 ? (Math.pow(d10, 1.0d / d15) - d12) / d11 : d10 / d13;
    }

    public static /* synthetic */ RFQ3AA8 zDWsfFRp(RFQ3AA8 rfq3aa8, RkdvoZ rkdvoZ, MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            mY3jR = MY3jR.aXYSYCVY.eszJ2B0a();
        }
        return eLbhX59K(rfq3aa8, rkdvoZ, mY3jR);
    }

    public static final GU39Hcg zPJpxWz(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int i10) {
        if (rfq3aa8 == rfq3aa9) {
            return GU39Hcg.dUI84.eLbhX59K(rfq3aa8);
        }
        long jIvfTYNl = rfq3aa8.ivfTYNl();
        AAnYcst.MY3jR mY3jR = AAnYcst.eszJ2B0a;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!AAnYcst.ivfTYNl(jIvfTYNl, mY3jR.aXYSYCVY()) || !AAnYcst.ivfTYNl(rfq3aa9.ivfTYNl(), mY3jR.aXYSYCVY())) {
            return new GU39Hcg(rfq3aa8, rfq3aa9, i10, defaultConstructorMarker);
        }
        Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        Intrinsics.checkNotNull(rfq3aa9, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        return new GU39Hcg.AAnYcst((H8UuVVi) rfq3aa8, (H8UuVVi) rfq3aa9, i10, defaultConstructorMarker);
    }
}
