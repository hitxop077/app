package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PI2oT3rO implements HUwff {
    public final androidx.collection.U080F aXYSYCVY;
    public int[] dUI84;
    public final int eLbhX59K;
    public final androidx.collection.VVpVRy eszJ2B0a;
    public final ItX6BnZf ivfTYNl;
    public float[] oZ7qYn;
    public final int osx7Pl0E;
    public Gyx10a q1ORKN;
    public Gyx10a qLLw0g;
    public Gyx10a rjljd6i;
    public float[] uTIfLNK0;
    public float[] uYRSwDm;
    public JmXmcSi yxejkub;
    public final int zDWsfFRp;
    public Gyx10a zPJpxWz;

    public /* synthetic */ PI2oT3rO(androidx.collection.VVpVRy vVpVRy, androidx.collection.U080F u080f, int i10, int i11, ItX6BnZf itX6BnZf, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(vVpVRy, u080f, i10, i11, itX6BnZf, i12);
    }

    @Override // androidx.compose.animation.core.HUwff
    public int dUI84() {
        return this.zDWsfFRp;
    }

    @Override // androidx.compose.animation.core.HUwff
    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a ivfTYNl(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        long jAXYSYCVY = OhhnIqrf.aXYSYCVY(this, j10 / 1000000);
        if (jAXYSYCVY < 0) {
            return gyx10a3;
        }
        qLLw0g(gyx10a, gyx10a2, gyx10a3);
        int i10 = 0;
        if (this.yxejkub == null) {
            Gyx10a gyx10aZDWsfFRp = OhhnIqrf.zDWsfFRp(this, jAXYSYCVY - 1, gyx10a, gyx10a2, gyx10a3);
            Gyx10a gyx10aZDWsfFRp2 = OhhnIqrf.zDWsfFRp(this, jAXYSYCVY, gyx10a, gyx10a2, gyx10a3);
            int iAXYSYCVY = gyx10aZDWsfFRp.aXYSYCVY();
            while (i10 < iAXYSYCVY) {
                Gyx10a gyx10a4 = this.zPJpxWz;
                if (gyx10a4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                    gyx10a4 = null;
                }
                gyx10a4.ivfTYNl(i10, (gyx10aZDWsfFRp.eszJ2B0a(i10) - gyx10aZDWsfFRp2.eszJ2B0a(i10)) * 1000.0f);
                i10++;
            }
            Gyx10a gyx10a5 = this.zPJpxWz;
            if (gyx10a5 != null) {
                return gyx10a5;
            }
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            return null;
        }
        float fRjljd6i = rjljd6i((int) jAXYSYCVY);
        JmXmcSi jmXmcSi = this.yxejkub;
        if (jmXmcSi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arcSpline");
            jmXmcSi = null;
        }
        float[] fArr = this.uYRSwDm;
        if (fArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slopeArray");
            fArr = null;
        }
        jmXmcSi.aXYSYCVY(fRjljd6i, fArr);
        float[] fArr2 = this.uYRSwDm;
        if (fArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slopeArray");
            fArr2 = null;
        }
        int length = fArr2.length;
        while (i10 < length) {
            Gyx10a gyx10a6 = this.zPJpxWz;
            if (gyx10a6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                gyx10a6 = null;
            }
            float[] fArr3 = this.uYRSwDm;
            if (fArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slopeArray");
                fArr3 = null;
            }
            gyx10a6.ivfTYNl(i10, fArr3[i10]);
            i10++;
        }
        Gyx10a gyx10a7 = this.zPJpxWz;
        if (gyx10a7 != null) {
            return gyx10a7;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }

    public final int oZ7qYn(int i10) {
        int iAXYSYCVY = QLaNltKD.aXYSYCVY(this.eszJ2B0a, i10, 0, 0, 6, null);
        return iAXYSYCVY < -1 ? -(iAXYSYCVY + 2) : iAXYSYCVY;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a osx7Pl0E(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        int iAXYSYCVY = (int) OhhnIqrf.aXYSYCVY(this, j10 / 1000000);
        if (this.aXYSYCVY.eszJ2B0a(iAXYSYCVY)) {
            Object objELbhX59K = this.aXYSYCVY.eLbhX59K(iAXYSYCVY);
            Intrinsics.checkNotNull(objELbhX59K);
            return ((IDClkQ0) objELbhX59K).eLbhX59K();
        }
        if (iAXYSYCVY >= eLbhX59K()) {
            return gyx10a2;
        }
        if (iAXYSYCVY <= 0) {
            return gyx10a;
        }
        qLLw0g(gyx10a, gyx10a2, gyx10a3);
        int i10 = 0;
        if (this.yxejkub == null) {
            int iOZ7qYn = oZ7qYn(iAXYSYCVY);
            float fZPJpxWz = zPJpxWz(iOZ7qYn, iAXYSYCVY, true);
            int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a(iOZ7qYn);
            if (this.aXYSYCVY.eszJ2B0a(iEszJ2B0a)) {
                Object objELbhX59K2 = this.aXYSYCVY.eLbhX59K(iEszJ2B0a);
                Intrinsics.checkNotNull(objELbhX59K2);
                gyx10a = ((IDClkQ0) objELbhX59K2).eLbhX59K();
            }
            int iEszJ2B0a2 = this.eszJ2B0a.eszJ2B0a(iOZ7qYn + 1);
            if (this.aXYSYCVY.eszJ2B0a(iEszJ2B0a2)) {
                Object objELbhX59K3 = this.aXYSYCVY.eLbhX59K(iEszJ2B0a2);
                Intrinsics.checkNotNull(objELbhX59K3);
                gyx10a2 = ((IDClkQ0) objELbhX59K3).eLbhX59K();
            }
            Gyx10a gyx10a4 = this.rjljd6i;
            if (gyx10a4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                gyx10a4 = null;
            }
            int iAXYSYCVY2 = gyx10a4.aXYSYCVY();
            while (i10 < iAXYSYCVY2) {
                Gyx10a gyx10a5 = this.rjljd6i;
                if (gyx10a5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                    gyx10a5 = null;
                }
                gyx10a5.ivfTYNl(i10, FjjWA4N.qLLw0g(gyx10a.eszJ2B0a(i10), gyx10a2.eszJ2B0a(i10), fZPJpxWz));
                i10++;
            }
            Gyx10a gyx10a6 = this.rjljd6i;
            if (gyx10a6 != null) {
                return gyx10a6;
            }
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            return null;
        }
        float fRjljd6i = rjljd6i(iAXYSYCVY);
        JmXmcSi jmXmcSi = this.yxejkub;
        if (jmXmcSi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arcSpline");
            jmXmcSi = null;
        }
        float[] fArr = this.uTIfLNK0;
        if (fArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("posArray");
            fArr = null;
        }
        jmXmcSi.eszJ2B0a(fRjljd6i, fArr);
        float[] fArr2 = this.uTIfLNK0;
        if (fArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("posArray");
            fArr2 = null;
        }
        int length = fArr2.length;
        while (i10 < length) {
            Gyx10a gyx10a7 = this.rjljd6i;
            if (gyx10a7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                gyx10a7 = null;
            }
            float[] fArr3 = this.uTIfLNK0;
            if (fArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("posArray");
                fArr3 = null;
            }
            gyx10a7.ivfTYNl(i10, fArr3[i10]);
            i10++;
        }
        Gyx10a gyx10a8 = this.rjljd6i;
        if (gyx10a8 != null) {
            return gyx10a8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    public final void qLLw0g(Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        float[] fArr;
        float[] fArr2;
        boolean z10 = this.yxejkub != null;
        if (this.rjljd6i == null) {
            this.rjljd6i = NUIvmoc.dUI84(gyx10a);
            this.zPJpxWz = NUIvmoc.dUI84(gyx10a3);
            int iAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
            float[] fArr3 = new float[iAXYSYCVY];
            for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
                fArr3[i10] = this.eszJ2B0a.eszJ2B0a(i10) / 1000;
            }
            this.oZ7qYn = fArr3;
            int iAXYSYCVY2 = this.eszJ2B0a.aXYSYCVY();
            int[] iArr = new int[iAXYSYCVY2];
            for (int i11 = 0; i11 < iAXYSYCVY2; i11++) {
                IDClkQ0 iDClkQ0 = (IDClkQ0) this.aXYSYCVY.eLbhX59K(this.eszJ2B0a.eszJ2B0a(i11));
                int iEszJ2B0a = iDClkQ0 != null ? iDClkQ0.eszJ2B0a() : this.osx7Pl0E;
                if (!AXWzg4r.eLbhX59K(iEszJ2B0a, AXWzg4r.eszJ2B0a.eszJ2B0a())) {
                    z10 = true;
                }
                iArr[i11] = iEszJ2B0a;
            }
            this.dUI84 = iArr;
        }
        if (z10) {
            float[] fArr4 = null;
            if (this.yxejkub != null) {
                Gyx10a gyx10a4 = this.qLLw0g;
                if (gyx10a4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lastInitialValue");
                    gyx10a4 = null;
                }
                if (Intrinsics.areEqual(gyx10a4, gyx10a)) {
                    Gyx10a gyx10a5 = this.q1ORKN;
                    if (gyx10a5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lastTargetValue");
                        gyx10a5 = null;
                    }
                    if (Intrinsics.areEqual(gyx10a5, gyx10a2)) {
                        return;
                    }
                }
            }
            this.qLLw0g = gyx10a;
            this.q1ORKN = gyx10a2;
            int iAXYSYCVY3 = (gyx10a.aXYSYCVY() % 2) + gyx10a.aXYSYCVY();
            this.uTIfLNK0 = new float[iAXYSYCVY3];
            this.uYRSwDm = new float[iAXYSYCVY3];
            int iAXYSYCVY4 = this.eszJ2B0a.aXYSYCVY();
            float[][] fArr5 = new float[iAXYSYCVY4][];
            for (int i12 = 0; i12 < iAXYSYCVY4; i12++) {
                int iEszJ2B0a2 = this.eszJ2B0a.eszJ2B0a(i12);
                if (iEszJ2B0a2 != 0) {
                    if (iEszJ2B0a2 != eLbhX59K()) {
                        fArr = new float[iAXYSYCVY3];
                        Object objELbhX59K = this.aXYSYCVY.eLbhX59K(iEszJ2B0a2);
                        Intrinsics.checkNotNull(objELbhX59K);
                        Gyx10a gyx10aELbhX59K = ((IDClkQ0) objELbhX59K).eLbhX59K();
                        for (int i13 = 0; i13 < iAXYSYCVY3; i13++) {
                            fArr[i13] = gyx10aELbhX59K.eszJ2B0a(i13);
                        }
                    } else if (this.aXYSYCVY.eszJ2B0a(iEszJ2B0a2)) {
                        fArr = new float[iAXYSYCVY3];
                        Object objELbhX59K2 = this.aXYSYCVY.eLbhX59K(iEszJ2B0a2);
                        Intrinsics.checkNotNull(objELbhX59K2);
                        Gyx10a gyx10aELbhX59K2 = ((IDClkQ0) objELbhX59K2).eLbhX59K();
                        for (int i14 = 0; i14 < iAXYSYCVY3; i14++) {
                            fArr[i14] = gyx10aELbhX59K2.eszJ2B0a(i14);
                        }
                    } else {
                        fArr2 = new float[iAXYSYCVY3];
                        for (int i15 = 0; i15 < iAXYSYCVY3; i15++) {
                            fArr2[i15] = gyx10a2.eszJ2B0a(i15);
                        }
                    }
                    fArr2 = fArr;
                } else if (this.aXYSYCVY.eszJ2B0a(iEszJ2B0a2)) {
                    fArr = new float[iAXYSYCVY3];
                    Object objELbhX59K3 = this.aXYSYCVY.eLbhX59K(iEszJ2B0a2);
                    Intrinsics.checkNotNull(objELbhX59K3);
                    Gyx10a gyx10aELbhX59K3 = ((IDClkQ0) objELbhX59K3).eLbhX59K();
                    for (int i16 = 0; i16 < iAXYSYCVY3; i16++) {
                        fArr[i16] = gyx10aELbhX59K3.eszJ2B0a(i16);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[iAXYSYCVY3];
                    for (int i17 = 0; i17 < iAXYSYCVY3; i17++) {
                        fArr2[i17] = gyx10a.eszJ2B0a(i17);
                    }
                }
                fArr5[i12] = fArr2;
            }
            int[] iArr2 = this.dUI84;
            if (iArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modes");
                iArr2 = null;
            }
            float[] fArr6 = this.oZ7qYn;
            if (fArr6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("times");
            } else {
                fArr4 = fArr6;
            }
            this.yxejkub = new JmXmcSi(iArr2, fArr4, fArr5);
        }
    }

    public final float rjljd6i(int i10) {
        return zPJpxWz(oZ7qYn(i10), i10, false);
    }

    public final float zPJpxWz(int i10, int i11, boolean z10) {
        ItX6BnZf itX6BnZfAXYSYCVY;
        float f10;
        androidx.collection.VVpVRy vVpVRy = this.eszJ2B0a;
        if (i10 >= vVpVRy.aXYSYCVY - 1) {
            f10 = i11;
        } else {
            int iEszJ2B0a = vVpVRy.eszJ2B0a(i10);
            int iEszJ2B0a2 = this.eszJ2B0a.eszJ2B0a(i10 + 1);
            if (i11 == iEszJ2B0a) {
                f10 = iEszJ2B0a;
            } else {
                int i12 = iEszJ2B0a2 - iEszJ2B0a;
                IDClkQ0 iDClkQ0 = (IDClkQ0) this.aXYSYCVY.eLbhX59K(iEszJ2B0a);
                if (iDClkQ0 == null || (itX6BnZfAXYSYCVY = iDClkQ0.aXYSYCVY()) == null) {
                    itX6BnZfAXYSYCVY = this.ivfTYNl;
                }
                float f11 = i12;
                float fEszJ2B0a = itX6BnZfAXYSYCVY.eszJ2B0a((i11 - iEszJ2B0a) / f11);
                if (z10) {
                    return fEszJ2B0a;
                }
                f10 = (f11 * fEszJ2B0a) + iEszJ2B0a;
            }
        }
        return f10 / 1000;
    }

    public PI2oT3rO(androidx.collection.VVpVRy vVpVRy, androidx.collection.U080F u080f, int i10, int i11, ItX6BnZf itX6BnZf, int i12) {
        this.eszJ2B0a = vVpVRy;
        this.aXYSYCVY = u080f;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = itX6BnZf;
        this.osx7Pl0E = i12;
    }
}
