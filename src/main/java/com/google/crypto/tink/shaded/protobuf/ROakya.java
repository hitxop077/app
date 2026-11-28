package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ROakya {
    public static final ROakya osx7Pl0E = new ROakya(0, new int[0], new Object[0], false);
    public int[] aXYSYCVY;
    public Object[] eLbhX59K;
    public int eszJ2B0a;
    public boolean ivfTYNl;
    public int zDWsfFRp;

    public ROakya() {
        this(0, new int[8], new Object[8], true);
    }

    public static boolean eLbhX59K(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public static ROakya ivfTYNl() {
        return osx7Pl0E;
    }

    public static void mTWLV(int i10, Object obj, FjjWA4N fjjWA4N) {
        int iEszJ2B0a = ZIAa4n.eszJ2B0a(i10);
        int iAXYSYCVY = ZIAa4n.aXYSYCVY(i10);
        if (iAXYSYCVY == 0) {
            fjjWA4N.wtGiK9b(iEszJ2B0a, ((Long) obj).longValue());
            return;
        }
        if (iAXYSYCVY == 1) {
            fjjWA4N.uTIfLNK0(iEszJ2B0a, ((Long) obj).longValue());
            return;
        }
        if (iAXYSYCVY == 2) {
            fjjWA4N.aNB31q(iEszJ2B0a, (HicDZW) obj);
            return;
        }
        if (iAXYSYCVY != 3) {
            if (iAXYSYCVY != 5) {
                throw new RuntimeException(PGzD6265.invalidWireType());
            }
            fjjWA4N.eLbhX59K(iEszJ2B0a, ((Integer) obj).intValue());
        } else if (fjjWA4N.nyeBEo() == FjjWA4N.MY3jR.ASCENDING) {
            fjjWA4N.mTWLV(iEszJ2B0a);
            ((ROakya) obj).rJCQt16(fjjWA4N);
            fjjWA4N.jAM6dcNA(iEszJ2B0a);
        } else {
            fjjWA4N.jAM6dcNA(iEszJ2B0a);
            ((ROakya) obj).rJCQt16(fjjWA4N);
            fjjWA4N.mTWLV(iEszJ2B0a);
        }
    }

    public static int oZ7qYn(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    public static ROakya q1ORKN() {
        return new ROakya();
    }

    public static ROakya qLLw0g(ROakya rOakya, ROakya rOakya2) {
        int i10 = rOakya.eszJ2B0a + rOakya2.eszJ2B0a;
        int[] iArrCopyOf = Arrays.copyOf(rOakya.aXYSYCVY, i10);
        System.arraycopy(rOakya2.aXYSYCVY, 0, iArrCopyOf, rOakya.eszJ2B0a, rOakya2.eszJ2B0a);
        Object[] objArrCopyOf = Arrays.copyOf(rOakya.eLbhX59K, i10);
        System.arraycopy(rOakya2.eLbhX59K, 0, objArrCopyOf, rOakya.eszJ2B0a, rOakya2.eszJ2B0a);
        return new ROakya(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public static int rjljd6i(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    public static boolean zDWsfFRp(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    public final void aXYSYCVY() {
        int i10 = this.eszJ2B0a;
        int[] iArr = this.aXYSYCVY;
        if (i10 == iArr.length) {
            int i11 = i10 + (i10 < 4 ? 8 : i10 >> 1);
            this.aXYSYCVY = Arrays.copyOf(iArr, i11);
            this.eLbhX59K = Arrays.copyOf(this.eLbhX59K, i11);
        }
    }

    public int dUI84() {
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            return i10;
        }
        int iNyeBEo = 0;
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            iNyeBEo += Bv3FS.nyeBEo(ZIAa4n.eszJ2B0a(this.aXYSYCVY[i11]), (HicDZW) this.eLbhX59K[i11]);
        }
        this.zDWsfFRp = iNyeBEo;
        return iNyeBEo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ROakya)) {
            return false;
        }
        ROakya rOakya = (ROakya) obj;
        int i10 = this.eszJ2B0a;
        return i10 == rOakya.eszJ2B0a && eLbhX59K(this.aXYSYCVY, rOakya.aXYSYCVY, i10) && zDWsfFRp(this.eLbhX59K, rOakya.eLbhX59K, this.eszJ2B0a);
    }

    public void eszJ2B0a() {
        if (!this.ivfTYNl) {
            throw new UnsupportedOperationException();
        }
    }

    public int hashCode() {
        int i10 = this.eszJ2B0a;
        return ((((527 + i10) * 31) + oZ7qYn(this.aXYSYCVY, i10)) * 31) + rjljd6i(this.eLbhX59K, this.eszJ2B0a);
    }

    public int osx7Pl0E() {
        int iFIz14cTt;
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
            int i13 = this.aXYSYCVY[i12];
            int iEszJ2B0a = ZIAa4n.eszJ2B0a(i13);
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(i13);
            if (iAXYSYCVY == 0) {
                iFIz14cTt = Bv3FS.fIz14cTt(iEszJ2B0a, ((Long) this.eLbhX59K[i12]).longValue());
            } else if (iAXYSYCVY == 1) {
                iFIz14cTt = Bv3FS.yxejkub(iEszJ2B0a, ((Long) this.eLbhX59K[i12]).longValue());
            } else if (iAXYSYCVY == 2) {
                iFIz14cTt = Bv3FS.dUI84(iEszJ2B0a, (HicDZW) this.eLbhX59K[i12]);
            } else if (iAXYSYCVY == 3) {
                iFIz14cTt = (Bv3FS.sgXstV(iEszJ2B0a) * 2) + ((ROakya) this.eLbhX59K[i12]).osx7Pl0E();
            } else {
                if (iAXYSYCVY != 5) {
                    throw new IllegalStateException(PGzD6265.invalidWireType());
                }
                iFIz14cTt = Bv3FS.uTIfLNK0(iEszJ2B0a, ((Integer) this.eLbhX59K[i12]).intValue());
            }
            i11 += iFIz14cTt;
        }
        this.zDWsfFRp = i11;
        return i11;
    }

    public void rJCQt16(FjjWA4N fjjWA4N) {
        if (this.eszJ2B0a == 0) {
            return;
        }
        if (fjjWA4N.nyeBEo() == FjjWA4N.MY3jR.ASCENDING) {
            for (int i10 = 0; i10 < this.eszJ2B0a; i10++) {
                mTWLV(this.aXYSYCVY[i10], this.eLbhX59K[i10], fjjWA4N);
            }
            return;
        }
        for (int i11 = this.eszJ2B0a - 1; i11 >= 0; i11--) {
            mTWLV(this.aXYSYCVY[i11], this.eLbhX59K[i11], fjjWA4N);
        }
    }

    public final void uTIfLNK0(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            CWlPQz9u.eLbhX59K(sb2, i10, String.valueOf(ZIAa4n.eszJ2B0a(this.aXYSYCVY[i11])), this.eLbhX59K[i11]);
        }
    }

    public void uYRSwDm(int i10, Object obj) {
        eszJ2B0a();
        aXYSYCVY();
        int[] iArr = this.aXYSYCVY;
        int i11 = this.eszJ2B0a;
        iArr[i11] = i10;
        this.eLbhX59K[i11] = obj;
        this.eszJ2B0a = i11 + 1;
    }

    public void yxejkub(FjjWA4N fjjWA4N) {
        if (fjjWA4N.nyeBEo() == FjjWA4N.MY3jR.DESCENDING) {
            for (int i10 = this.eszJ2B0a - 1; i10 >= 0; i10--) {
                fjjWA4N.aXYSYCVY(ZIAa4n.eszJ2B0a(this.aXYSYCVY[i10]), this.eLbhX59K[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            fjjWA4N.aXYSYCVY(ZIAa4n.eszJ2B0a(this.aXYSYCVY[i11]), this.eLbhX59K[i11]);
        }
    }

    public void zPJpxWz() {
        this.ivfTYNl = false;
    }

    public ROakya(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zDWsfFRp = -1;
        this.eszJ2B0a = i10;
        this.aXYSYCVY = iArr;
        this.eLbhX59K = objArr;
        this.ivfTYNl = z10;
    }
}
