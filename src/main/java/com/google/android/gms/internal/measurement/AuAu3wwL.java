package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AuAu3wwL {
    public static final AuAu3wwL osx7Pl0E = new AuAu3wwL(0, new int[0], new Object[0], false);
    public int[] aXYSYCVY;
    public Object[] eLbhX59K;
    public int eszJ2B0a;
    public boolean ivfTYNl;
    public int zDWsfFRp;

    public AuAu3wwL() {
        this(0, new int[8], new Object[8], true);
    }

    public static AuAu3wwL eLbhX59K(AuAu3wwL auAu3wwL, AuAu3wwL auAu3wwL2) {
        int i10 = auAu3wwL.eszJ2B0a + auAu3wwL2.eszJ2B0a;
        int[] iArrCopyOf = Arrays.copyOf(auAu3wwL.aXYSYCVY, i10);
        System.arraycopy(auAu3wwL2.aXYSYCVY, 0, iArrCopyOf, auAu3wwL.eszJ2B0a, auAu3wwL2.eszJ2B0a);
        Object[] objArrCopyOf = Arrays.copyOf(auAu3wwL.eLbhX59K, i10);
        System.arraycopy(auAu3wwL2.eLbhX59K, 0, objArrCopyOf, auAu3wwL.eszJ2B0a, auAu3wwL2.eszJ2B0a);
        return new AuAu3wwL(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public static void osx7Pl0E(int i10, Object obj, MGkQJbs mGkQJbs) {
        int i11 = i10 >>> 3;
        int i12 = i10 & 7;
        if (i12 == 0) {
            mGkQJbs.oZ7qYn(i11, ((Long) obj).longValue());
            return;
        }
        if (i12 == 1) {
            mGkQJbs.rJCQt16(i11, ((Long) obj).longValue());
            return;
        }
        if (i12 == 2) {
            mGkQJbs.d3penA(i11, (QYn9P) obj);
            return;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw new RuntimeException(TcB7WRNu.zza());
            }
            mGkQJbs.zPJpxWz(i11, ((Integer) obj).intValue());
        } else if (mGkQJbs.zza() == 1) {
            mGkQJbs.rjljd6i(i11);
            ((AuAu3wwL) obj).zPJpxWz(mGkQJbs);
            mGkQJbs.osx7Pl0E(i11);
        } else {
            mGkQJbs.osx7Pl0E(i11);
            ((AuAu3wwL) obj).zPJpxWz(mGkQJbs);
            mGkQJbs.rjljd6i(i11);
        }
    }

    public static AuAu3wwL q1ORKN() {
        return new AuAu3wwL();
    }

    public static AuAu3wwL qLLw0g() {
        return osx7Pl0E;
    }

    public final AuAu3wwL aXYSYCVY(AuAu3wwL auAu3wwL) {
        if (auAu3wwL.equals(osx7Pl0E)) {
            return this;
        }
        uYRSwDm();
        int i10 = this.eszJ2B0a + auAu3wwL.eszJ2B0a;
        zDWsfFRp(i10);
        System.arraycopy(auAu3wwL.aXYSYCVY, 0, this.aXYSYCVY, this.eszJ2B0a, auAu3wwL.eszJ2B0a);
        System.arraycopy(auAu3wwL.eLbhX59K, 0, this.eLbhX59K, this.eszJ2B0a, auAu3wwL.eszJ2B0a);
        this.eszJ2B0a = i10;
        return this;
    }

    public final void dUI84(MGkQJbs mGkQJbs) {
        if (mGkQJbs.zza() == 2) {
            for (int i10 = this.eszJ2B0a - 1; i10 >= 0; i10--) {
                mGkQJbs.uYRSwDm(this.aXYSYCVY[i10] >>> 3, this.eLbhX59K[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            mGkQJbs.uYRSwDm(this.aXYSYCVY[i11] >>> 3, this.eLbhX59K[i11]);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AuAu3wwL)) {
            return false;
        }
        AuAu3wwL auAu3wwL = (AuAu3wwL) obj;
        int i10 = this.eszJ2B0a;
        if (i10 == auAu3wwL.eszJ2B0a) {
            int[] iArr = this.aXYSYCVY;
            int[] iArr2 = auAu3wwL.aXYSYCVY;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.eLbhX59K;
            Object[] objArr2 = auAu3wwL.eLbhX59K;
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
        int iE13FQ6;
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
            int i13 = this.aXYSYCVY[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 == 0) {
                iE13FQ6 = EknO3.e13FQ6(i14, ((Long) this.eLbhX59K[i12]).longValue());
            } else if (i15 == 1) {
                iE13FQ6 = EknO3.fIz14cTt(i14, ((Long) this.eLbhX59K[i12]).longValue());
            } else if (i15 == 2) {
                iE13FQ6 = EknO3.sVizei(i14, (QYn9P) this.eLbhX59K[i12]);
            } else if (i15 == 3) {
                iE13FQ6 = (EknO3.zgyCN88q(i14) << 1) + ((AuAu3wwL) this.eLbhX59K[i12]).eszJ2B0a();
            } else {
                if (i15 != 5) {
                    throw new IllegalStateException(TcB7WRNu.zza());
                }
                iE13FQ6 = EknO3.oFBLnx7(i14, ((Integer) this.eLbhX59K[i12]).intValue());
            }
            i11 += iE13FQ6;
        }
        this.zDWsfFRp = i11;
        return i11;
    }

    public final int hashCode() {
        int i10 = this.eszJ2B0a;
        int i11 = (i10 + 527) * 31;
        int[] iArr = this.aXYSYCVY;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.eLbhX59K;
        int i15 = this.eszJ2B0a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public final void ivfTYNl(int i10, Object obj) {
        uYRSwDm();
        zDWsfFRp(this.eszJ2B0a + 1);
        int[] iArr = this.aXYSYCVY;
        int i11 = this.eszJ2B0a;
        iArr[i11] = i10;
        this.eLbhX59K[i11] = obj;
        this.eszJ2B0a = i11 + 1;
    }

    public final void oZ7qYn(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            IeaDhWyT.zDWsfFRp(sb2, i10, String.valueOf(this.aXYSYCVY[i11] >>> 3), this.eLbhX59K[i11]);
        }
    }

    public final int rjljd6i() {
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            return i10;
        }
        int iWZvYQ = 0;
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            iWZvYQ += EknO3.wZvYQ(this.aXYSYCVY[i11] >>> 3, (QYn9P) this.eLbhX59K[i11]);
        }
        this.zDWsfFRp = iWZvYQ;
        return iWZvYQ;
    }

    public final void uTIfLNK0() {
        if (this.ivfTYNl) {
            this.ivfTYNl = false;
        }
    }

    public final void uYRSwDm() {
        if (!this.ivfTYNl) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zDWsfFRp(int i10) {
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

    public final void zPJpxWz(MGkQJbs mGkQJbs) {
        if (this.eszJ2B0a == 0) {
            return;
        }
        if (mGkQJbs.zza() == 1) {
            for (int i10 = 0; i10 < this.eszJ2B0a; i10++) {
                osx7Pl0E(this.aXYSYCVY[i10], this.eLbhX59K[i10], mGkQJbs);
            }
            return;
        }
        for (int i11 = this.eszJ2B0a - 1; i11 >= 0; i11--) {
            osx7Pl0E(this.aXYSYCVY[i11], this.eLbhX59K[i11], mGkQJbs);
        }
    }

    public AuAu3wwL(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zDWsfFRp = -1;
        this.eszJ2B0a = i10;
        this.aXYSYCVY = iArr;
        this.eLbhX59K = objArr;
        this.ivfTYNl = z10;
    }
}
