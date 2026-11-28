package androidx.compose.animation.core;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi {
    public static final AAnYcst eLbhX59K = new AAnYcst(null);
    public static final int zDWsfFRp = 8;
    public final boolean aXYSYCVY = true;
    public final MY3jR[][] eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static float[] n84TFkA9;
        public final float aXYSYCVY;
        public float dUI84;
        public final float eLbhX59K;
        public final float eszJ2B0a;
        public final float ivfTYNl;
        public final boolean jAM6dcNA;
        public final float mTWLV;
        public float oZ7qYn;
        public final float osx7Pl0E;
        public final float q1ORKN;
        public final float qLLw0g;
        public final boolean rJCQt16;
        public float rjljd6i;
        public final float uTIfLNK0;
        public final float uYRSwDm;
        public final float yxejkub;
        public final float zDWsfFRp;
        public final float[] zPJpxWz;
        public static final C0316MY3jR rtsRj = new C0316MY3jR(null);
        public static final int oyaOvpOs = 8;

        /* JADX INFO: renamed from: androidx.compose.animation.core.JmXmcSi$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0316MY3jR {
            public /* synthetic */ C0316MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final float[] aXYSYCVY() {
                if (MY3jR.n84TFkA9 != null) {
                    float[] fArr = MY3jR.n84TFkA9;
                    Intrinsics.checkNotNull(fArr);
                    return fArr;
                }
                MY3jR.n84TFkA9 = new float[91];
                float[] fArr2 = MY3jR.n84TFkA9;
                Intrinsics.checkNotNull(fArr2);
                return fArr2;
            }

            public C0316MY3jR() {
            }
        }

        public MY3jR(int i10, float f10, float f11, float f12, float f13, float f14, float f15) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = f12;
            this.zDWsfFRp = f13;
            this.ivfTYNl = f14;
            this.osx7Pl0E = f15;
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            boolean z10 = true;
            boolean z11 = i10 == 1 || (i10 == 4 ? f17 > 0.0f : !(i10 != 5 || f17 >= 0.0f));
            this.rJCQt16 = z11;
            float f18 = 1 / (f11 - f10);
            this.qLLw0g = f18;
            boolean z12 = 3 == i10;
            if (z12 || Math.abs(f16) < 0.001f || Math.abs(f17) < 0.001f) {
                float fHypot = (float) Math.hypot(f17, f16);
                this.dUI84 = fHypot;
                this.mTWLV = fHypot * f18;
                this.uYRSwDm = f16 / (f11 - f10);
                this.yxejkub = f17 / (f11 - f10);
                this.zPJpxWz = new float[101];
                this.q1ORKN = Float.NaN;
                this.uTIfLNK0 = Float.NaN;
            } else {
                this.zPJpxWz = new float[101];
                this.q1ORKN = f16 * (z11 ? -1 : 1);
                this.uTIfLNK0 = f17 * (z11 ? 1 : -1);
                this.uYRSwDm = z11 ? f14 : f12;
                this.yxejkub = z11 ? f13 : f15;
                eLbhX59K(f12, f13, f14, f15);
                this.mTWLV = this.dUI84 * f18;
                z10 = z12;
            }
            this.jAM6dcNA = z10;
        }

        public final float dUI84() {
            return this.yxejkub + (this.uTIfLNK0 * this.rjljd6i);
        }

        public final void eLbhX59K(float f10, float f11, float f12, float f13) {
            float f14 = f12 - f10;
            float f15 = f11 - f13;
            int length = rtsRj.aXYSYCVY().length;
            float fHypot = 0.0f;
            float f16 = 0.0f;
            float f17 = 0.0f;
            int i10 = 0;
            while (i10 < length) {
                C0316MY3jR c0316MY3jR = rtsRj;
                double radians = (float) Math.toRadians((((double) i10) * 90.0d) / ((double) (c0316MY3jR.aXYSYCVY().length - 1)));
                float fSin = ((float) Math.sin(radians)) * f14;
                float fCos = ((float) Math.cos(radians)) * f15;
                if (i10 > 0) {
                    fHypot += (float) Math.hypot(fSin - f16, fCos - f17);
                    c0316MY3jR.aXYSYCVY()[i10] = fHypot;
                }
                i10++;
                f17 = fCos;
                f16 = fSin;
            }
            this.dUI84 = fHypot;
            int length2 = rtsRj.aXYSYCVY().length;
            for (int i11 = 0; i11 < length2; i11++) {
                float[] fArrAXYSYCVY = rtsRj.aXYSYCVY();
                fArrAXYSYCVY[i11] = fArrAXYSYCVY[i11] / fHypot;
            }
            int length3 = this.zPJpxWz.length;
            for (int i12 = 0; i12 < length3; i12++) {
                float length4 = i12 / (this.zPJpxWz.length - 1);
                C0316MY3jR c0316MY3jR2 = rtsRj;
                int iBinarySearch$default = ArraysKt.binarySearch$default(c0316MY3jR2.aXYSYCVY(), length4, 0, 0, 6, (Object) null);
                if (iBinarySearch$default >= 0) {
                    this.zPJpxWz[i12] = iBinarySearch$default / (c0316MY3jR2.aXYSYCVY().length - 1);
                } else if (iBinarySearch$default == -1) {
                    this.zPJpxWz[i12] = 0.0f;
                } else {
                    int i13 = -iBinarySearch$default;
                    int i14 = i13 - 2;
                    this.zPJpxWz[i12] = (i14 + ((length4 - c0316MY3jR2.aXYSYCVY()[i14]) / (c0316MY3jR2.aXYSYCVY()[i13 - 1] - c0316MY3jR2.aXYSYCVY()[i14]))) / (c0316MY3jR2.aXYSYCVY().length - 1);
                }
            }
        }

        public final float ivfTYNl() {
            float f10 = this.q1ORKN * this.rjljd6i;
            float f11 = (-this.uTIfLNK0) * this.oZ7qYn;
            float fHypot = this.mTWLV / ((float) Math.hypot(f10, f11));
            return this.rJCQt16 ? (-f11) * fHypot : f11 * fHypot;
        }

        public final void mTWLV(float f10) {
            double dYxejkub = yxejkub((this.rJCQt16 ? this.aXYSYCVY - f10 : f10 - this.eszJ2B0a) * this.qLLw0g) * 1.5707964f;
            this.oZ7qYn = (float) Math.sin(dYxejkub);
            this.rjljd6i = (float) Math.cos(dYxejkub);
        }

        public final float oZ7qYn() {
            return this.uYRSwDm;
        }

        public final float osx7Pl0E() {
            return this.uYRSwDm + (this.q1ORKN * this.oZ7qYn);
        }

        public final float q1ORKN() {
            return this.eszJ2B0a;
        }

        public final float qLLw0g(float f10) {
            float f11 = (f10 - this.eszJ2B0a) * this.qLLw0g;
            float f12 = this.zDWsfFRp;
            return f12 + (f11 * (this.osx7Pl0E - f12));
        }

        public final float rjljd6i() {
            return this.yxejkub;
        }

        public final float uTIfLNK0() {
            return this.aXYSYCVY;
        }

        public final boolean uYRSwDm() {
            return this.jAM6dcNA;
        }

        public final float yxejkub(float f10) {
            if (f10 <= 0.0f) {
                return 0.0f;
            }
            if (f10 >= 1.0f) {
                return 1.0f;
            }
            float[] fArr = this.zPJpxWz;
            float length = f10 * (fArr.length - 1);
            int i10 = (int) length;
            float f11 = length - i10;
            float f12 = fArr[i10];
            return f12 + (f11 * (fArr[i10 + 1] - f12));
        }

        public final float zDWsfFRp() {
            float f10 = this.q1ORKN * this.rjljd6i;
            float fHypot = this.mTWLV / ((float) Math.hypot(f10, (-this.uTIfLNK0) * this.oZ7qYn));
            return this.rJCQt16 ? (-f10) * fHypot : f10 * fHypot;
        }

        public final float zPJpxWz(float f10) {
            float f11 = (f10 - this.eszJ2B0a) * this.qLLw0g;
            float f12 = this.eLbhX59K;
            return f12 + (f11 * (this.ivfTYNl - f12));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[PHI: r10
  0x0028: PHI (r10v1 int) = (r10v0 int), (r10v5 int), (r10v6 int) binds: [B:5:0x0018, B:10:0x0021, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    public JmXmcSi(int[] iArr, float[] fArr, float[][] fArr2) {
        int i10;
        int length = fArr.length - 1;
        MY3jR[][] mY3jRArr = new MY3jR[length][];
        int i11 = 1;
        int i12 = 1;
        int i13 = 0;
        while (i13 < length) {
            int i14 = iArr[i13];
            int i15 = 3;
            if (i14 == 0) {
                i10 = i15;
            } else if (i14 == 1) {
                i11 = 1;
                i10 = i11;
            } else {
                if (i14 != 2) {
                    if (i14 != 3) {
                        i15 = 4;
                        if (i14 != 4) {
                            i15 = 5;
                            if (i14 != 5) {
                                i10 = i12;
                            } else {
                                i10 = i15;
                            }
                        } else {
                            i10 = i15;
                        }
                    } else {
                        if (i11 != 1) {
                            i11 = 1;
                        }
                        i10 = i11;
                    }
                }
                i11 = 2;
                i10 = i11;
            }
            float[] fArr3 = fArr2[i13];
            int length2 = (fArr3.length / 2) + (fArr3.length % 2);
            MY3jR[] mY3jRArr2 = new MY3jR[length2];
            for (int i16 = 0; i16 < length2; i16++) {
                int i17 = i16 * 2;
                float f10 = fArr[i13];
                int i18 = i13 + 1;
                float f11 = fArr[i18];
                float[] fArr4 = fArr2[i13];
                float f12 = fArr4[i17];
                int i19 = i17 + 1;
                float f13 = fArr4[i19];
                float[] fArr5 = fArr2[i18];
                mY3jRArr2[i16] = new MY3jR(i10, f10, f11, f12, f13, fArr5[i17], fArr5[i19]);
            }
            mY3jRArr[i13] = mY3jRArr2;
            i13++;
            i12 = i10;
        }
        this.eszJ2B0a = mY3jRArr;
    }

    public final void aXYSYCVY(float f10, float[] fArr) {
        if (f10 < this.eszJ2B0a[0][0].q1ORKN()) {
            f10 = this.eszJ2B0a[0][0].q1ORKN();
        } else {
            MY3jR[][] mY3jRArr = this.eszJ2B0a;
            if (f10 > mY3jRArr[mY3jRArr.length - 1][0].uTIfLNK0()) {
                MY3jR[][] mY3jRArr2 = this.eszJ2B0a;
                f10 = mY3jRArr2[mY3jRArr2.length - 1][0].uTIfLNK0();
            }
        }
        int length = this.eszJ2B0a.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = 0;
            int i12 = 0;
            while (i11 < fArr.length) {
                if (f10 <= this.eszJ2B0a[i10][i12].uTIfLNK0()) {
                    if (this.eszJ2B0a[i10][i12].uYRSwDm()) {
                        fArr[i11] = this.eszJ2B0a[i10][i12].oZ7qYn();
                        fArr[i11 + 1] = this.eszJ2B0a[i10][i12].rjljd6i();
                    } else {
                        this.eszJ2B0a[i10][i12].mTWLV(f10);
                        fArr[i11] = this.eszJ2B0a[i10][i12].zDWsfFRp();
                        fArr[i11 + 1] = this.eszJ2B0a[i10][i12].ivfTYNl();
                    }
                    z10 = true;
                }
                i11 += 2;
                i12++;
            }
            if (z10) {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r9 > r0[r0.length - 1][0].uTIfLNK0()) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void eszJ2B0a(float r9, float[] r10) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.JmXmcSi.eszJ2B0a(float, float[]):void");
    }
}
