package com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Wg91SLQ {
    public static final Wg91SLQ osx7Pl0E = new Wg91SLQ(0, new int[0], new Object[0], false);
    public int[] aXYSYCVY;
    public Object[] eLbhX59K;
    public int eszJ2B0a;
    public boolean ivfTYNl;
    public int zDWsfFRp;

    public Wg91SLQ() {
        this(0, new int[8], new Object[8], true);
    }

    public static int dUI84(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    public static Wg91SLQ eLbhX59K() {
        return osx7Pl0E;
    }

    public static int osx7Pl0E(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    public static boolean q1ORKN(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    public static Wg91SLQ qLLw0g() {
        return new Wg91SLQ();
    }

    public static void rJCQt16(int i10, Object obj, HUwff hUwff) {
        int iEszJ2B0a = MCUSO.eszJ2B0a(i10);
        int iAXYSYCVY = MCUSO.aXYSYCVY(i10);
        if (iAXYSYCVY == 0) {
            hUwff.wtGiK9b(iEszJ2B0a, ((Long) obj).longValue());
            return;
        }
        if (iAXYSYCVY == 1) {
            hUwff.uTIfLNK0(iEszJ2B0a, ((Long) obj).longValue());
            return;
        }
        if (iAXYSYCVY == 2) {
            hUwff.d3penA(iEszJ2B0a, (GU39Hcg) obj);
            return;
        }
        if (iAXYSYCVY != 3) {
            if (iAXYSYCVY != 5) {
                throw new RuntimeException(PGzD6265.invalidWireType());
            }
            hUwff.eLbhX59K(iEszJ2B0a, ((Integer) obj).intValue());
        } else if (hUwff.nyeBEo() == HUwff.MY3jR.ASCENDING) {
            hUwff.mTWLV(iEszJ2B0a);
            ((Wg91SLQ) obj).jAM6dcNA(hUwff);
            hUwff.jAM6dcNA(iEszJ2B0a);
        } else {
            hUwff.jAM6dcNA(iEszJ2B0a);
            ((Wg91SLQ) obj).jAM6dcNA(hUwff);
            hUwff.mTWLV(iEszJ2B0a);
        }
    }

    public static boolean yxejkub(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public static Wg91SLQ zPJpxWz(Wg91SLQ wg91SLQ, Wg91SLQ wg91SLQ2) {
        int i10 = wg91SLQ.eszJ2B0a + wg91SLQ2.eszJ2B0a;
        int[] iArrCopyOf = Arrays.copyOf(wg91SLQ.aXYSYCVY, i10);
        System.arraycopy(wg91SLQ2.aXYSYCVY, 0, iArrCopyOf, wg91SLQ.eszJ2B0a, wg91SLQ2.eszJ2B0a);
        Object[] objArrCopyOf = Arrays.copyOf(wg91SLQ.eLbhX59K, i10);
        System.arraycopy(wg91SLQ2.eLbhX59K, 0, objArrCopyOf, wg91SLQ.eszJ2B0a, wg91SLQ2.eszJ2B0a);
        return new Wg91SLQ(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public final void aXYSYCVY(int i10) {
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

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Wg91SLQ)) {
            return false;
        }
        Wg91SLQ wg91SLQ = (Wg91SLQ) obj;
        int i10 = this.eszJ2B0a;
        return i10 == wg91SLQ.eszJ2B0a && yxejkub(this.aXYSYCVY, wg91SLQ.aXYSYCVY, i10) && q1ORKN(this.eLbhX59K, wg91SLQ.eLbhX59K, this.eszJ2B0a);
    }

    public void eszJ2B0a() {
        if (!this.ivfTYNl) {
            throw new UnsupportedOperationException();
        }
    }

    public int hashCode() {
        int i10 = this.eszJ2B0a;
        return ((((527 + i10) * 31) + osx7Pl0E(this.aXYSYCVY, i10)) * 31) + dUI84(this.eLbhX59K, this.eszJ2B0a);
    }

    public int ivfTYNl() {
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            return i10;
        }
        int iGA0EO = 0;
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            iGA0EO += Lx1jI.gA0EO(MCUSO.eszJ2B0a(this.aXYSYCVY[i11]), (GU39Hcg) this.eLbhX59K[i11]);
        }
        this.zDWsfFRp = iGA0EO;
        return iGA0EO;
    }

    public void jAM6dcNA(HUwff hUwff) {
        if (this.eszJ2B0a == 0) {
            return;
        }
        if (hUwff.nyeBEo() == HUwff.MY3jR.ASCENDING) {
            for (int i10 = 0; i10 < this.eszJ2B0a; i10++) {
                rJCQt16(this.aXYSYCVY[i10], this.eLbhX59K[i10], hUwff);
            }
            return;
        }
        for (int i11 = this.eszJ2B0a - 1; i11 >= 0; i11--) {
            rJCQt16(this.aXYSYCVY[i11], this.eLbhX59K[i11], hUwff);
        }
    }

    public void mTWLV(HUwff hUwff) {
        if (hUwff.nyeBEo() == HUwff.MY3jR.DESCENDING) {
            for (int i10 = this.eszJ2B0a - 1; i10 >= 0; i10--) {
                hUwff.aXYSYCVY(MCUSO.eszJ2B0a(this.aXYSYCVY[i10]), this.eLbhX59K[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            hUwff.aXYSYCVY(MCUSO.eszJ2B0a(this.aXYSYCVY[i11]), this.eLbhX59K[i11]);
        }
    }

    public void oZ7qYn() {
        this.ivfTYNl = false;
    }

    public Wg91SLQ rjljd6i(Wg91SLQ wg91SLQ) {
        if (wg91SLQ.equals(eLbhX59K())) {
            return this;
        }
        eszJ2B0a();
        int i10 = this.eszJ2B0a + wg91SLQ.eszJ2B0a;
        aXYSYCVY(i10);
        System.arraycopy(wg91SLQ.aXYSYCVY, 0, this.aXYSYCVY, this.eszJ2B0a, wg91SLQ.eszJ2B0a);
        System.arraycopy(wg91SLQ.eLbhX59K, 0, this.eLbhX59K, this.eszJ2B0a, wg91SLQ.eszJ2B0a);
        this.eszJ2B0a = i10;
        return this;
    }

    public final void uTIfLNK0(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            Kuh1mAB7.zDWsfFRp(sb2, i10, String.valueOf(MCUSO.eszJ2B0a(this.aXYSYCVY[i11])), this.eLbhX59K[i11]);
        }
    }

    public void uYRSwDm(int i10, Object obj) {
        eszJ2B0a();
        aXYSYCVY(this.eszJ2B0a + 1);
        int[] iArr = this.aXYSYCVY;
        int i11 = this.eszJ2B0a;
        iArr[i11] = i10;
        this.eLbhX59K[i11] = obj;
        this.eszJ2B0a = i11 + 1;
    }

    public int zDWsfFRp() {
        int iRrOpSI;
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
            int i13 = this.aXYSYCVY[i12];
            int iEszJ2B0a = MCUSO.eszJ2B0a(i13);
            int iAXYSYCVY = MCUSO.aXYSYCVY(i13);
            if (iAXYSYCVY == 0) {
                iRrOpSI = Lx1jI.rrOpSI(iEszJ2B0a, ((Long) this.eLbhX59K[i12]).longValue());
            } else if (iAXYSYCVY == 1) {
                iRrOpSI = Lx1jI.mTWLV(iEszJ2B0a, ((Long) this.eLbhX59K[i12]).longValue());
            } else if (iAXYSYCVY == 2) {
                iRrOpSI = Lx1jI.oZ7qYn(iEszJ2B0a, (GU39Hcg) this.eLbhX59K[i12]);
            } else if (iAXYSYCVY == 3) {
                iRrOpSI = (Lx1jI.fIz14cTt(iEszJ2B0a) * 2) + ((Wg91SLQ) this.eLbhX59K[i12]).zDWsfFRp();
            } else {
                if (iAXYSYCVY != 5) {
                    throw new IllegalStateException(PGzD6265.invalidWireType());
                }
                iRrOpSI = Lx1jI.uYRSwDm(iEszJ2B0a, ((Integer) this.eLbhX59K[i12]).intValue());
            }
            i11 += iRrOpSI;
        }
        this.zDWsfFRp = i11;
        return i11;
    }

    public Wg91SLQ(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zDWsfFRp = -1;
        this.eszJ2B0a = i10;
        this.aXYSYCVY = iArr;
        this.eLbhX59K = objArr;
        this.ivfTYNl = z10;
    }
}
