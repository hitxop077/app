package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.IvVqPzQ;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class H8UuVVi extends androidx.compose.ui.graphics.colorspace.RFQ3AA8 {
    public final float dUI84;
    public final RkdvoZ ivfTYNl;
    public final boolean jAM6dcNA;
    public final Function1 mTWLV;
    public final LksRT6 oZ7qYn;
    public final float osx7Pl0E;
    public final JQAVH q1ORKN;
    public final float[] qLLw0g;
    public final JQAVH rJCQt16;
    public final float[] rjljd6i;
    public final boolean rtsRj;
    public final Function1 uTIfLNK0;
    public final JQAVH uYRSwDm;
    public final JQAVH yxejkub;
    public final float[] zPJpxWz;
    public static final MY3jR oyaOvpOs = new MY3jR(null);
    public static final JQAVH n84TFkA9 = new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.Gyx10a
        @Override // androidx.compose.ui.graphics.colorspace.JQAVH
        public final double eszJ2B0a(double d10) {
            return H8UuVVi.oyaOvpOs(d10);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).doubleValue());
        }

        public final Double invoke(double d10) {
            return Double.valueOf(H8UuVVi.this.fk0tr().eszJ2B0a(RangesKt.coerceIn(d10, H8UuVVi.this.osx7Pl0E, H8UuVVi.this.dUI84)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float[] dUI84(float[] fArr, RkdvoZ rkdvoZ) {
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = fArr[5];
            float fEszJ2B0a = rkdvoZ.eszJ2B0a();
            float fAXYSYCVY = rkdvoZ.aXYSYCVY();
            float f16 = 1;
            float f17 = (f16 - f10) / f11;
            float f18 = (f16 - f12) / f13;
            float f19 = (f16 - f14) / f15;
            float f20 = (f16 - fEszJ2B0a) / fAXYSYCVY;
            float f21 = f10 / f11;
            float f22 = (f12 / f13) - f21;
            float f23 = (fEszJ2B0a / fAXYSYCVY) - f21;
            float f24 = f18 - f17;
            float f25 = (f14 / f15) - f21;
            float f26 = (((f20 - f17) * f22) - (f23 * f24)) / (((f19 - f17) * f22) - (f24 * f25));
            float f27 = (f23 - (f25 * f26)) / f22;
            float f28 = (1.0f - f27) - f26;
            float f29 = f28 / f11;
            float f30 = f27 / f13;
            float f31 = f26 / f15;
            return new float[]{f29 * f10, f28, f29 * ((1.0f - f10) - f11), f30 * f12, f27, f30 * ((1.0f - f12) - f13), f31 * f14, f26, f31 * ((1.0f - f14) - f15)};
        }

        public final float ivfTYNl(float[] fArr) {
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = fArr[5];
            float f16 = ((((((f10 * f13) + (f11 * f14)) + (f12 * f15)) - (f13 * f14)) - (f11 * f12)) - (f10 * f15)) * 0.5f;
            return f16 < 0.0f ? -f16 : f16;
        }

        public final boolean oZ7qYn(float[] fArr, float[] fArr2) {
            float f10 = fArr[0];
            float f11 = fArr2[0];
            float f12 = fArr[1];
            float f13 = fArr2[1];
            float f14 = fArr[2] - fArr2[2];
            float f15 = fArr[3] - fArr2[3];
            float f16 = fArr[4];
            float f17 = fArr2[4];
            float f18 = fArr[5];
            float f19 = fArr2[5];
            float[] fArr3 = {f10 - f11, f12 - f13, f14, f15, f16 - f17, f18 - f19};
            return rjljd6i(fArr3[0], fArr3[1], f11 - f17, f13 - f19) >= 0.0f && rjljd6i(fArr2[0] - fArr2[2], fArr2[1] - fArr2[3], fArr3[0], fArr3[1]) >= 0.0f && rjljd6i(fArr3[2], fArr3[3], fArr2[2] - fArr2[0], fArr2[3] - fArr2[1]) >= 0.0f && rjljd6i(fArr2[2] - fArr2[4], fArr2[3] - fArr2[5], fArr3[2], fArr3[3]) >= 0.0f && rjljd6i(fArr3[4], fArr3[5], fArr2[4] - fArr2[2], fArr2[5] - fArr2[3]) >= 0.0f && rjljd6i(fArr2[4] - fArr2[0], fArr2[5] - fArr2[1], fArr3[4], fArr3[5]) >= 0.0f;
        }

        public final boolean osx7Pl0E(double d10, JQAVH jqavh, JQAVH jqavh2) {
            return Math.abs(jqavh.eszJ2B0a(d10) - jqavh2.eszJ2B0a(d10)) <= 0.001d;
        }

        public final float[] q1ORKN(float[] fArr) {
            float[] fArr2 = new float[6];
            if (fArr.length != 9) {
                ArraysKt.copyInto$default(fArr, fArr2, 0, 0, 6, 6, (Object) null);
                return fArr2;
            }
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = f10 + f11 + fArr[2];
            fArr2[0] = f10 / f12;
            fArr2[1] = f11 / f12;
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = f13 + f14 + fArr[5];
            fArr2[2] = f13 / f15;
            fArr2[3] = f14 / f15;
            float f16 = fArr[6];
            float f17 = fArr[7];
            float f18 = f16 + f17 + fArr[8];
            fArr2[4] = f16 / f18;
            fArr2[5] = f17 / f18;
            return fArr2;
        }

        public final boolean qLLw0g(float[] fArr, float f10, float f11) {
            float fIvfTYNl = ivfTYNl(fArr);
            W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
            if (fIvfTYNl / ivfTYNl(w7Cnq5.rtsRj()) <= 0.9f || !oZ7qYn(fArr, w7Cnq5.c1pvtY())) {
                return f10 < 0.0f && f11 > 1.0f;
            }
            return true;
        }

        public final float rjljd6i(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        public final boolean zPJpxWz(float[] fArr, RkdvoZ rkdvoZ, JQAVH jqavh, JQAVH jqavh2, float f10, float f11, int i10) {
            if (i10 == 0) {
                return true;
            }
            W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
            if (!LNd998w.dUI84(fArr, w7Cnq5.c1pvtY()) || !LNd998w.osx7Pl0E(rkdvoZ, Lx1jI.eszJ2B0a.ivfTYNl()) || f10 != 0.0f || f11 != 1.0f) {
                return false;
            }
            H8UuVVi h8UuVViSMxPLer = w7Cnq5.sMxPLer();
            for (double d10 = 0.0d; d10 <= 1.0d; d10 += 0.00392156862745098d) {
                if (!osx7Pl0E(d10, jqavh, h8UuVViSMxPLer.d3penA()) || !osx7Pl0E(d10, jqavh2, h8UuVViSMxPLer.fk0tr())) {
                    return false;
                }
            }
            return true;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).doubleValue());
        }

        public final Double invoke(double d10) {
            return Double.valueOf(RangesKt.coerceIn(H8UuVVi.this.d3penA().eszJ2B0a(d10), H8UuVVi.this.osx7Pl0E, H8UuVVi.this.dUI84));
        }
    }

    public H8UuVVi(String str, float[] fArr, RkdvoZ rkdvoZ, float[] fArr2, JQAVH jqavh, JQAVH jqavh2, float f10, float f11, LksRT6 lksRT6, int i10) {
        super(str, androidx.compose.ui.graphics.colorspace.AAnYcst.eszJ2B0a.aXYSYCVY(), i10, null);
        this.ivfTYNl = rkdvoZ;
        this.osx7Pl0E = f10;
        this.dUI84 = f11;
        this.oZ7qYn = lksRT6;
        this.q1ORKN = jqavh;
        this.uTIfLNK0 = new RFQ3AA8();
        this.uYRSwDm = new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.U080F
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return H8UuVVi.aNB31q(this.eszJ2B0a, d10);
            }
        };
        this.yxejkub = jqavh2;
        this.mTWLV = new AAnYcst();
        this.rJCQt16 = new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.VI3TfJlk
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return H8UuVVi.wtGiK9b(this.eszJ2B0a, d10);
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f10 >= f11) {
            throw new IllegalArgumentException("Invalid range: min=" + f10 + ", max=" + f11 + "; min must be strictly < max");
        }
        MY3jR mY3jR = oyaOvpOs;
        float[] fArrQ1ORKN = mY3jR.q1ORKN(fArr);
        this.rjljd6i = fArrQ1ORKN;
        if (fArr2 == null) {
            this.zPJpxWz = mY3jR.dUI84(fArrQ1ORKN, rkdvoZ);
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.zPJpxWz = fArr2;
        }
        this.qLLw0g = LNd998w.qLLw0g(this.zPJpxWz);
        this.jAM6dcNA = mY3jR.qLLw0g(fArrQ1ORKN, f10, f11);
        this.rtsRj = mY3jR.zPJpxWz(fArrQ1ORKN, rkdvoZ, jqavh, jqavh2, f10, f11, i10);
    }

    public static final double aNB31q(H8UuVVi h8UuVVi, double d10) {
        return RangesKt.coerceIn(h8UuVVi.q1ORKN.eszJ2B0a(d10), h8UuVVi.osx7Pl0E, h8UuVVi.dUI84);
    }

    public static final double bsO5Vo(double d10, double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        return Math.pow(d11, d10);
    }

    public static final double c1pvtY(LksRT6 lksRT6, double d10) {
        return LNd998w.mTWLV(d10, lksRT6.eszJ2B0a(), lksRT6.aXYSYCVY(), lksRT6.eLbhX59K(), lksRT6.zDWsfFRp(), lksRT6.ivfTYNl(), lksRT6.osx7Pl0E(), lksRT6.dUI84());
    }

    public static final double eImdmIyv(LksRT6 lksRT6, double d10) {
        return LNd998w.rJCQt16(d10, lksRT6.eszJ2B0a(), lksRT6.aXYSYCVY(), lksRT6.eLbhX59K(), lksRT6.zDWsfFRp(), lksRT6.dUI84());
    }

    public static final double mK94T(LksRT6 lksRT6, double d10) {
        return LNd998w.jAM6dcNA(d10, lksRT6.eszJ2B0a(), lksRT6.aXYSYCVY(), lksRT6.eLbhX59K(), lksRT6.zDWsfFRp(), lksRT6.ivfTYNl(), lksRT6.osx7Pl0E(), lksRT6.dUI84());
    }

    public static final double n84TFkA9(double d10, double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        return Math.pow(d11, 1.0d / d10);
    }

    public static final double sMxPLer(LksRT6 lksRT6, double d10) {
        return LNd998w.yxejkub(d10, lksRT6.eszJ2B0a(), lksRT6.aXYSYCVY(), lksRT6.eLbhX59K(), lksRT6.zDWsfFRp(), lksRT6.dUI84());
    }

    public static final double wtGiK9b(H8UuVVi h8UuVVi, double d10) {
        return h8UuVVi.yxejkub.eszJ2B0a(RangesKt.coerceIn(d10, h8UuVVi.osx7Pl0E, h8UuVVi.dUI84));
    }

    public final JQAVH ceTXybVl() {
        return this.uYRSwDm;
    }

    public final JQAVH d3penA() {
        return this.q1ORKN;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public boolean dUI84() {
        return this.rtsRj;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float eLbhX59K(int i10) {
        return this.dUI84;
    }

    public final Function1 egsKh() {
        return this.uTIfLNK0;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || H8UuVVi.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        H8UuVVi h8UuVVi = (H8UuVVi) obj;
        if (Float.compare(h8UuVVi.osx7Pl0E, this.osx7Pl0E) != 0 || Float.compare(h8UuVVi.dUI84, this.dUI84) != 0 || !Intrinsics.areEqual(this.ivfTYNl, h8UuVVi.ivfTYNl) || !Arrays.equals(this.rjljd6i, h8UuVVi.rjljd6i)) {
            return false;
        }
        LksRT6 lksRT6 = this.oZ7qYn;
        if (lksRT6 != null) {
            return Intrinsics.areEqual(lksRT6, h8UuVVi.oZ7qYn);
        }
        if (h8UuVVi.oZ7qYn == null) {
            return true;
        }
        if (Intrinsics.areEqual(this.q1ORKN, h8UuVVi.q1ORKN)) {
            return Intrinsics.areEqual(this.yxejkub, h8UuVVi.yxejkub);
        }
        return false;
    }

    public final float[] f4bPf() {
        return this.rjljd6i;
    }

    public final JQAVH fk0tr() {
        return this.yxejkub;
    }

    public final JQAVH gA0EO() {
        return this.rJCQt16;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.ivfTYNl.hashCode()) * 31) + Arrays.hashCode(this.rjljd6i)) * 31;
        float f10 = this.osx7Pl0E;
        int iFloatToIntBits = (iHashCode + (f10 == 0.0f ? 0 : Float.floatToIntBits(f10))) * 31;
        float f11 = this.dUI84;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 == 0.0f ? 0 : Float.floatToIntBits(f11))) * 31;
        LksRT6 lksRT6 = this.oZ7qYn;
        int iHashCode2 = iFloatToIntBits2 + (lksRT6 != null ? lksRT6.hashCode() : 0);
        return this.oZ7qYn == null ? (((iHashCode2 * 31) + this.q1ORKN.hashCode()) * 31) + this.yxejkub.hashCode() : iHashCode2;
    }

    public final Function1 jdF33N() {
        return this.mTWLV;
    }

    public final LksRT6 myMyVU() {
        return this.oZ7qYn;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public long oZ7qYn(float f10, float f11, float f12) {
        float fEszJ2B0a = (float) this.rJCQt16.eszJ2B0a(f10);
        float fEszJ2B0a2 = (float) this.rJCQt16.eszJ2B0a(f11);
        float fEszJ2B0a3 = (float) this.rJCQt16.eszJ2B0a(f12);
        float[] fArr = this.zPJpxWz;
        return (((long) Float.floatToRawIntBits(((fArr[0] * fEszJ2B0a) + (fArr[3] * fEszJ2B0a2)) + (fArr[6] * fEszJ2B0a3))) << 32) | (((long) Float.floatToRawIntBits((fArr[1] * fEszJ2B0a) + (fArr[4] * fEszJ2B0a2) + (fArr[7] * fEszJ2B0a3))) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float rjljd6i(float f10, float f11, float f12) {
        float fEszJ2B0a = (float) this.rJCQt16.eszJ2B0a(f10);
        float fEszJ2B0a2 = (float) this.rJCQt16.eszJ2B0a(f11);
        float fEszJ2B0a3 = (float) this.rJCQt16.eszJ2B0a(f12);
        float[] fArr = this.zPJpxWz;
        return (fArr[2] * fEszJ2B0a) + (fArr[5] * fEszJ2B0a2) + (fArr[8] * fEszJ2B0a3);
    }

    public final float[] sgXstV() {
        return this.zPJpxWz;
    }

    public final RkdvoZ ydGaB1bU() {
        return this.ivfTYNl;
    }

    public final float[] z3luKc() {
        return this.qLLw0g;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float zDWsfFRp(int i10) {
        return this.osx7Pl0E;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public long zPJpxWz(float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8) {
        float[] fArr = this.qLLw0g;
        return IvVqPzQ.eszJ2B0a((float) this.uYRSwDm.eszJ2B0a((fArr[0] * f10) + (fArr[3] * f11) + (fArr[6] * f12)), (float) this.uYRSwDm.eszJ2B0a((fArr[1] * f10) + (fArr[4] * f11) + (fArr[7] * f12)), (float) this.uYRSwDm.eszJ2B0a((fArr[2] * f10) + (fArr[5] * f11) + (fArr[8] * f12)), f13, rfq3aa8);
    }

    public static final double oyaOvpOs(double d10) {
        return d10;
    }

    public H8UuVVi(String str, float[] fArr, RkdvoZ rkdvoZ, final LksRT6 lksRT6, int i10) {
        this(str, fArr, rkdvoZ, null, (lksRT6.ivfTYNl() == 0.0d && lksRT6.osx7Pl0E() == 0.0d) ? new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.AXWzg4r
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return H8UuVVi.sMxPLer(lksRT6, d10);
            }
        } : new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.JmXmcSi
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return H8UuVVi.c1pvtY(lksRT6, d10);
            }
        }, (lksRT6.ivfTYNl() == 0.0d && lksRT6.osx7Pl0E() == 0.0d) ? new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.Jg4Z0Io9
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return H8UuVVi.eImdmIyv(lksRT6, d10);
            }
        } : new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.XR9Xco
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return H8UuVVi.mK94T(lksRT6, d10);
            }
        }, 0.0f, 1.0f, lksRT6, i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public H8UuVVi(String str, float[] fArr, RkdvoZ rkdvoZ, final double d10, float f10, float f11, int i10) {
        JQAVH jqavh;
        JQAVH jqavh2;
        if (d10 == 1.0d) {
            jqavh = n84TFkA9;
        } else {
            jqavh = new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.NUIvmoc
                @Override // androidx.compose.ui.graphics.colorspace.JQAVH
                public final double eszJ2B0a(double d11) {
                    return H8UuVVi.n84TFkA9(d10, d11);
                }
            };
        }
        JQAVH jqavh3 = jqavh;
        if (d10 == 1.0d) {
            jqavh2 = n84TFkA9;
        } else {
            jqavh2 = new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.O5Z56VT6
                @Override // androidx.compose.ui.graphics.colorspace.JQAVH
                public final double eszJ2B0a(double d11) {
                    return H8UuVVi.bsO5Vo(d10, d11);
                }
            };
        }
        this(str, fArr, rkdvoZ, null, jqavh3, jqavh2, f10, f11, new LksRT6(d10, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 96, null), i10);
    }

    public H8UuVVi(H8UuVVi h8UuVVi, float[] fArr, RkdvoZ rkdvoZ) {
        this(h8UuVVi.osx7Pl0E(), h8UuVVi.rjljd6i, rkdvoZ, fArr, h8UuVVi.q1ORKN, h8UuVVi.yxejkub, h8UuVVi.osx7Pl0E, h8UuVVi.dUI84, h8UuVVi.oZ7qYn, -1);
    }
}
