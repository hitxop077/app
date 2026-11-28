package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IWl30kg {
    public static final IWl30kg osx7Pl0E = new IWl30kg(0, new int[0], new Object[0], false);
    public int[] aXYSYCVY;
    public Object[] eLbhX59K;
    public int eszJ2B0a;
    public boolean ivfTYNl;
    public int zDWsfFRp = -1;

    public IWl30kg(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = iArr;
        this.eLbhX59K = objArr;
        this.ivfTYNl = z10;
    }

    public static IWl30kg eLbhX59K() {
        return osx7Pl0E;
    }

    public static IWl30kg ivfTYNl(IWl30kg iWl30kg, IWl30kg iWl30kg2) {
        int i10 = iWl30kg.eszJ2B0a + iWl30kg2.eszJ2B0a;
        int[] iArrCopyOf = Arrays.copyOf(iWl30kg.aXYSYCVY, i10);
        System.arraycopy(iWl30kg2.aXYSYCVY, 0, iArrCopyOf, iWl30kg.eszJ2B0a, iWl30kg2.eszJ2B0a);
        Object[] objArrCopyOf = Arrays.copyOf(iWl30kg.eLbhX59K, i10);
        System.arraycopy(iWl30kg2.eLbhX59K, 0, objArrCopyOf, iWl30kg.eszJ2B0a, iWl30kg2.eszJ2B0a);
        return new IWl30kg(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public static IWl30kg osx7Pl0E() {
        return new IWl30kg(0, new int[8], new Object[8], true);
    }

    public final int aXYSYCVY() {
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            return i10;
        }
        int iEszJ2B0a = 0;
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            int i12 = this.aXYSYCVY[i11] >>> 3;
            CPitRVD cPitRVD = (CPitRVD) this.eLbhX59K[i11];
            int iEszJ2B0a2 = MCUSO.eszJ2B0a(8);
            int iEszJ2B0a3 = MCUSO.eszJ2B0a(16) + MCUSO.eszJ2B0a(i12);
            int iEszJ2B0a4 = MCUSO.eszJ2B0a(24);
            int iZzd = cPitRVD.zzd();
            iEszJ2B0a += iEszJ2B0a2 + iEszJ2B0a2 + iEszJ2B0a3 + iEszJ2B0a4 + MCUSO.eszJ2B0a(iZzd) + iZzd;
        }
        this.zDWsfFRp = iEszJ2B0a;
        return iEszJ2B0a;
    }

    public final void dUI84() {
        if (!this.ivfTYNl) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof IWl30kg)) {
            return false;
        }
        IWl30kg iWl30kg = (IWl30kg) obj;
        int i10 = this.eszJ2B0a;
        if (i10 == iWl30kg.eszJ2B0a) {
            int[] iArr = this.aXYSYCVY;
            int[] iArr2 = iWl30kg.aXYSYCVY;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.eLbhX59K;
            Object[] objArr2 = iWl30kg.eLbhX59K;
            int i12 = this.eszJ2B0a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int eszJ2B0a() {
        int iEszJ2B0a;
        int iAXYSYCVY;
        int iEszJ2B0a2;
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
            int i13 = this.aXYSYCVY[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.eLbhX59K[i12]).getClass();
                    iEszJ2B0a2 = MCUSO.eszJ2B0a(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    CPitRVD cPitRVD = (CPitRVD) this.eLbhX59K[i12];
                    int iEszJ2B0a3 = MCUSO.eszJ2B0a(i16);
                    int iZzd = cPitRVD.zzd();
                    iEszJ2B0a2 = iEszJ2B0a3 + MCUSO.eszJ2B0a(iZzd) + iZzd;
                } else if (i15 == 3) {
                    int iEszJ2B0a4 = MCUSO.eszJ2B0a(i14 << 3);
                    iEszJ2B0a = iEszJ2B0a4 + iEszJ2B0a4;
                    iAXYSYCVY = ((IWl30kg) this.eLbhX59K[i12]).eszJ2B0a();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(new Xad7syi("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.eLbhX59K[i12]).getClass();
                    iEszJ2B0a2 = MCUSO.eszJ2B0a(i14 << 3) + 4;
                }
                i11 += iEszJ2B0a2;
            } else {
                int i17 = i14 << 3;
                long jLongValue = ((Long) this.eLbhX59K[i12]).longValue();
                iEszJ2B0a = MCUSO.eszJ2B0a(i17);
                iAXYSYCVY = MCUSO.aXYSYCVY(jLongValue);
            }
            iEszJ2B0a2 = iEszJ2B0a + iAXYSYCVY;
            i11 += iEszJ2B0a2;
        }
        this.zDWsfFRp = i11;
        return i11;
    }

    public final int hashCode() {
        int i10 = this.eszJ2B0a;
        int i11 = i10 + 527;
        int[] iArr = this.aXYSYCVY;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.eLbhX59K;
        int i15 = this.eszJ2B0a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public final void oZ7qYn() {
        if (this.ivfTYNl) {
            this.ivfTYNl = false;
        }
    }

    public final void q1ORKN(H2DWl h2DWl) {
        if (this.eszJ2B0a != 0) {
            for (int i10 = 0; i10 < this.eszJ2B0a; i10++) {
                int i11 = this.aXYSYCVY[i10];
                Object obj = this.eLbhX59K[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    h2DWl.nyeBEo(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    h2DWl.c1pvtY(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    h2DWl.zPJpxWz(i13, (CPitRVD) obj);
                } else if (i12 == 3) {
                    h2DWl.yxejkub(i13);
                    ((IWl30kg) obj).q1ORKN(h2DWl);
                    h2DWl.uYRSwDm(i13);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new Xad7syi("Protocol message tag had invalid wire type."));
                    }
                    h2DWl.rJCQt16(i13, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void qLLw0g(H2DWl h2DWl) {
        for (int i10 = 0; i10 < this.eszJ2B0a; i10++) {
            h2DWl.bsO5Vo(this.aXYSYCVY[i10] >>> 3, this.eLbhX59K[i10]);
        }
    }

    public final void rjljd6i(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            IWF8xU2q.aXYSYCVY(sb2, i10, String.valueOf(this.aXYSYCVY[i11] >>> 3), this.eLbhX59K[i11]);
        }
    }

    public final void uTIfLNK0(int i10) {
        int[] iArr = this.aXYSYCVY;
        if (i10 > iArr.length) {
            int i11 = this.eszJ2B0a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.aXYSYCVY = Arrays.copyOf(iArr, i10);
            this.eLbhX59K = Arrays.copyOf(this.eLbhX59K, i10);
        }
    }

    public final IWl30kg zDWsfFRp(IWl30kg iWl30kg) {
        if (iWl30kg.equals(osx7Pl0E)) {
            return this;
        }
        dUI84();
        int i10 = this.eszJ2B0a + iWl30kg.eszJ2B0a;
        uTIfLNK0(i10);
        System.arraycopy(iWl30kg.aXYSYCVY, 0, this.aXYSYCVY, this.eszJ2B0a, iWl30kg.eszJ2B0a);
        System.arraycopy(iWl30kg.eLbhX59K, 0, this.eLbhX59K, this.eszJ2B0a, iWl30kg.eszJ2B0a);
        this.eszJ2B0a = i10;
        return this;
    }

    public final void zPJpxWz(int i10, Object obj) {
        dUI84();
        uTIfLNK0(this.eszJ2B0a + 1);
        int[] iArr = this.aXYSYCVY;
        int i11 = this.eszJ2B0a;
        iArr[i11] = i10;
        this.eLbhX59K[i11] = obj;
        this.eszJ2B0a = i11 + 1;
    }
}
