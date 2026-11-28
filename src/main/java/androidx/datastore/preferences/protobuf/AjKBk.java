package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AjKBk {
    public static final AjKBk osx7Pl0E = new AjKBk(0, new int[0], new Object[0], false);
    public int[] aXYSYCVY;
    public Object[] eLbhX59K;
    public int eszJ2B0a;
    public boolean ivfTYNl;
    public int zDWsfFRp;

    public AjKBk() {
        this(0, new int[8], new Object[8], true);
    }

    public static int dUI84(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    public static AjKBk eLbhX59K() {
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

    public static AjKBk qLLw0g() {
        return new AjKBk();
    }

    public static void rJCQt16(int i10, Object obj, OhhnIqrf ohhnIqrf) {
        int iEszJ2B0a = Ctz0A.eszJ2B0a(i10);
        int iAXYSYCVY = Ctz0A.aXYSYCVY(i10);
        if (iAXYSYCVY == 0) {
            ohhnIqrf.wtGiK9b(iEszJ2B0a, ((Long) obj).longValue());
            return;
        }
        if (iAXYSYCVY == 1) {
            ohhnIqrf.uTIfLNK0(iEszJ2B0a, ((Long) obj).longValue());
            return;
        }
        if (iAXYSYCVY == 2) {
            ohhnIqrf.d3penA(iEszJ2B0a, (GU39Hcg) obj);
            return;
        }
        if (iAXYSYCVY != 3) {
            if (iAXYSYCVY != 5) {
                throw new RuntimeException(IMpOqqn.invalidWireType());
            }
            ohhnIqrf.eLbhX59K(iEszJ2B0a, ((Integer) obj).intValue());
        } else if (ohhnIqrf.nyeBEo() == OhhnIqrf.MY3jR.ASCENDING) {
            ohhnIqrf.mTWLV(iEszJ2B0a);
            ((AjKBk) obj).jAM6dcNA(ohhnIqrf);
            ohhnIqrf.jAM6dcNA(iEszJ2B0a);
        } else {
            ohhnIqrf.jAM6dcNA(iEszJ2B0a);
            ((AjKBk) obj).jAM6dcNA(ohhnIqrf);
            ohhnIqrf.mTWLV(iEszJ2B0a);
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

    public static AjKBk zPJpxWz(AjKBk ajKBk, AjKBk ajKBk2) {
        int i10 = ajKBk.eszJ2B0a + ajKBk2.eszJ2B0a;
        int[] iArrCopyOf = Arrays.copyOf(ajKBk.aXYSYCVY, i10);
        System.arraycopy(ajKBk2.aXYSYCVY, 0, iArrCopyOf, ajKBk.eszJ2B0a, ajKBk2.eszJ2B0a);
        Object[] objArrCopyOf = Arrays.copyOf(ajKBk.eLbhX59K, i10);
        System.arraycopy(ajKBk2.eLbhX59K, 0, objArrCopyOf, ajKBk.eszJ2B0a, ajKBk2.eszJ2B0a);
        return new AjKBk(i10, iArrCopyOf, objArrCopyOf, true);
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
        if (obj == null || !(obj instanceof AjKBk)) {
            return false;
        }
        AjKBk ajKBk = (AjKBk) obj;
        int i10 = this.eszJ2B0a;
        return i10 == ajKBk.eszJ2B0a && yxejkub(this.aXYSYCVY, ajKBk.aXYSYCVY, i10) && q1ORKN(this.eLbhX59K, ajKBk.eLbhX59K, this.eszJ2B0a);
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
            iGA0EO += Lx1jI.gA0EO(Ctz0A.eszJ2B0a(this.aXYSYCVY[i11]), (GU39Hcg) this.eLbhX59K[i11]);
        }
        this.zDWsfFRp = iGA0EO;
        return iGA0EO;
    }

    public void jAM6dcNA(OhhnIqrf ohhnIqrf) {
        if (this.eszJ2B0a == 0) {
            return;
        }
        if (ohhnIqrf.nyeBEo() == OhhnIqrf.MY3jR.ASCENDING) {
            for (int i10 = 0; i10 < this.eszJ2B0a; i10++) {
                rJCQt16(this.aXYSYCVY[i10], this.eLbhX59K[i10], ohhnIqrf);
            }
            return;
        }
        for (int i11 = this.eszJ2B0a - 1; i11 >= 0; i11--) {
            rJCQt16(this.aXYSYCVY[i11], this.eLbhX59K[i11], ohhnIqrf);
        }
    }

    public void mTWLV(OhhnIqrf ohhnIqrf) {
        if (ohhnIqrf.nyeBEo() == OhhnIqrf.MY3jR.DESCENDING) {
            for (int i10 = this.eszJ2B0a - 1; i10 >= 0; i10--) {
                ohhnIqrf.aXYSYCVY(Ctz0A.eszJ2B0a(this.aXYSYCVY[i10]), this.eLbhX59K[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            ohhnIqrf.aXYSYCVY(Ctz0A.eszJ2B0a(this.aXYSYCVY[i11]), this.eLbhX59K[i11]);
        }
    }

    public void oZ7qYn() {
        if (this.ivfTYNl) {
            this.ivfTYNl = false;
        }
    }

    public AjKBk rjljd6i(AjKBk ajKBk) {
        if (ajKBk.equals(eLbhX59K())) {
            return this;
        }
        eszJ2B0a();
        int i10 = this.eszJ2B0a + ajKBk.eszJ2B0a;
        aXYSYCVY(i10);
        System.arraycopy(ajKBk.aXYSYCVY, 0, this.aXYSYCVY, this.eszJ2B0a, ajKBk.eszJ2B0a);
        System.arraycopy(ajKBk.eLbhX59K, 0, this.eLbhX59K, this.eszJ2B0a, ajKBk.eszJ2B0a);
        this.eszJ2B0a = i10;
        return this;
    }

    public final void uTIfLNK0(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            Kuh1mAB7.zDWsfFRp(sb2, i10, String.valueOf(Ctz0A.eszJ2B0a(this.aXYSYCVY[i11])), this.eLbhX59K[i11]);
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
            int iEszJ2B0a = Ctz0A.eszJ2B0a(i13);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(i13);
            if (iAXYSYCVY == 0) {
                iRrOpSI = Lx1jI.rrOpSI(iEszJ2B0a, ((Long) this.eLbhX59K[i12]).longValue());
            } else if (iAXYSYCVY == 1) {
                iRrOpSI = Lx1jI.yxejkub(iEszJ2B0a, ((Long) this.eLbhX59K[i12]).longValue());
            } else if (iAXYSYCVY == 2) {
                iRrOpSI = Lx1jI.dUI84(iEszJ2B0a, (GU39Hcg) this.eLbhX59K[i12]);
            } else if (iAXYSYCVY == 3) {
                iRrOpSI = (Lx1jI.fIz14cTt(iEszJ2B0a) * 2) + ((AjKBk) this.eLbhX59K[i12]).zDWsfFRp();
            } else {
                if (iAXYSYCVY != 5) {
                    throw new IllegalStateException(IMpOqqn.invalidWireType());
                }
                iRrOpSI = Lx1jI.uTIfLNK0(iEszJ2B0a, ((Integer) this.eLbhX59K[i12]).intValue());
            }
            i11 += iRrOpSI;
        }
        this.zDWsfFRp = i11;
        return i11;
    }

    public AjKBk(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zDWsfFRp = -1;
        this.eszJ2B0a = i10;
        this.aXYSYCVY = iArr;
        this.eLbhX59K = objArr;
        this.ivfTYNl = z10;
    }
}
