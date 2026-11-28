package p639ut;

import kotlin.UByte;
import ku.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW {
    public int aXYSYCVY;
    public int[] eLbhX59K;
    public AAnYcst eszJ2B0a;

    public HicDZW(AAnYcst aAnYcst, int i10) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = i10;
        int[] iArr = new int[i10 + 1];
        this.eLbhX59K = iArr;
        iArr[i10] = 1;
    }

    public static int eLbhX59K(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    public static int[] mTWLV(int[] iArr, int i10) {
        int iELbhX59K = eLbhX59K(iArr);
        if (iELbhX59K == -1) {
            return new int[1];
        }
        int[] iArr2 = new int[iELbhX59K + i10 + 1];
        System.arraycopy(iArr, 0, iArr2, i10, iELbhX59K + 1);
        return iArr2;
    }

    public static int[] rJCQt16(int[] iArr) {
        int iELbhX59K = eLbhX59K(iArr);
        if (iELbhX59K == -1) {
            return new int[1];
        }
        int i10 = iELbhX59K + 1;
        if (iArr.length == i10) {
            return LNd998w.eszJ2B0a(iArr);
        }
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, 0, iArr2, 0, i10);
        return iArr2;
    }

    public static int rjljd6i(int[] iArr) {
        int iELbhX59K = eLbhX59K(iArr);
        if (iELbhX59K == -1) {
            return 0;
        }
        return iArr[iELbhX59K];
    }

    public static boolean zPJpxWz(int[] iArr, int[] iArr2) {
        int iELbhX59K = eLbhX59K(iArr);
        if (iELbhX59K != eLbhX59K(iArr2)) {
            return false;
        }
        for (int i10 = 0; i10 <= iELbhX59K; i10++) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public void aXYSYCVY(HicDZW hicDZW) {
        this.eLbhX59K = eszJ2B0a(this.eLbhX59K, hicDZW.eLbhX59K);
        zDWsfFRp();
    }

    public int dUI84() {
        int[] iArr = this.eLbhX59K;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            return -1;
        }
        return length;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof HicDZW)) {
            HicDZW hicDZW = (HicDZW) obj;
            if (this.eszJ2B0a.equals(hicDZW.eszJ2B0a) && this.aXYSYCVY == hicDZW.aXYSYCVY && zPJpxWz(this.eLbhX59K, hicDZW.eLbhX59K)) {
                return true;
            }
        }
        return false;
    }

    public final int[] eszJ2B0a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr3[length] = this.eszJ2B0a.eszJ2B0a(iArr3[length], iArr[length]);
        }
        return iArr3;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode();
        int i10 = 0;
        while (true) {
            int[] iArr = this.eLbhX59K;
            if (i10 >= iArr.length) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 31) + iArr[i10];
            i10++;
        }
    }

    public int ivfTYNl(int i10) {
        int[] iArr = this.eLbhX59K;
        int i11 = this.aXYSYCVY;
        int iOZ7qYn = iArr[i11];
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            iOZ7qYn = this.eszJ2B0a.oZ7qYn(iOZ7qYn, i10) ^ this.eLbhX59K[i12];
        }
        return iOZ7qYn;
    }

    public byte[] oZ7qYn() {
        int i10 = 8;
        int i11 = 1;
        while (this.eszJ2B0a.zDWsfFRp() > i10) {
            i11++;
            i10 += 8;
        }
        byte[] bArr = new byte[this.eLbhX59K.length * i11];
        int i12 = 0;
        for (int i13 = 0; i13 < this.eLbhX59K.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                bArr[i12] = (byte) (this.eLbhX59K[i13] >>> i14);
                i14 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public int osx7Pl0E(int i10) {
        if (i10 < 0 || i10 > this.aXYSYCVY) {
            return 0;
        }
        return this.eLbhX59K[i10];
    }

    public final int[] q1ORKN(int[] iArr, int[] iArr2) {
        int iELbhX59K = eLbhX59K(iArr2);
        if (iELbhX59K == -1) {
            throw new ArithmeticException("Division by zero");
        }
        int length = iArr.length;
        int[] iArrEszJ2B0a = new int[length];
        int iOsx7Pl0E = this.eszJ2B0a.osx7Pl0E(rjljd6i(iArr2));
        System.arraycopy(iArr, 0, iArrEszJ2B0a, 0, length);
        while (iELbhX59K <= eLbhX59K(iArrEszJ2B0a)) {
            iArrEszJ2B0a = eszJ2B0a(yxejkub(mTWLV(iArr2, eLbhX59K(iArrEszJ2B0a) - iELbhX59K), this.eszJ2B0a.oZ7qYn(rjljd6i(iArrEszJ2B0a), iOsx7Pl0E)), iArrEszJ2B0a);
        }
        return iArrEszJ2B0a;
    }

    public HicDZW qLLw0g(HicDZW hicDZW) {
        return new HicDZW(this.eszJ2B0a, q1ORKN(this.eLbhX59K, hicDZW.eLbhX59K));
    }

    public String toString() {
        String str = " Polynomial over " + this.eszJ2B0a.toString() + ": \n";
        for (int i10 = 0; i10 < this.eLbhX59K.length; i10++) {
            str = str + this.eszJ2B0a.aXYSYCVY(this.eLbhX59K[i10]) + "Y^" + i10 + XbU7b.ANY_NON_NULL_MARKER;
        }
        return str + ";";
    }

    public void uTIfLNK0(int i10) {
        if (!this.eszJ2B0a.dUI84(i10)) {
            throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
        }
        this.eLbhX59K = yxejkub(this.eLbhX59K, i10);
        zDWsfFRp();
    }

    public HicDZW uYRSwDm(int i10) {
        if (!this.eszJ2B0a.dUI84(i10)) {
            throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
        }
        return new HicDZW(this.eszJ2B0a, yxejkub(this.eLbhX59K, i10));
    }

    public final int[] yxejkub(int[] iArr, int i10) {
        int iELbhX59K = eLbhX59K(iArr);
        if (iELbhX59K == -1 || i10 == 0) {
            return new int[1];
        }
        if (i10 == 1) {
            return LNd998w.eszJ2B0a(iArr);
        }
        int[] iArr2 = new int[iELbhX59K + 1];
        while (iELbhX59K >= 0) {
            iArr2[iELbhX59K] = this.eszJ2B0a.oZ7qYn(iArr[iELbhX59K], i10);
            iELbhX59K--;
        }
        return iArr2;
    }

    public final void zDWsfFRp() {
        int length = this.eLbhX59K.length;
        do {
            this.aXYSYCVY = length - 1;
            length = this.aXYSYCVY;
            if (length < 0) {
                return;
            }
        } while (this.eLbhX59K[length] == 0);
    }

    public HicDZW(AAnYcst aAnYcst, byte[] bArr) {
        this.eszJ2B0a = aAnYcst;
        int i10 = 8;
        int i11 = 1;
        while (aAnYcst.zDWsfFRp() > i10) {
            i11++;
            i10 += 8;
        }
        if (bArr.length % i11 != 0) {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
        this.eLbhX59K = new int[bArr.length / i11];
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.eLbhX59K;
            if (i12 >= iArr.length) {
                if (iArr.length != 1 && iArr[iArr.length - 1] == 0) {
                    throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                }
                zDWsfFRp();
                return;
            }
            int i14 = 0;
            while (i14 < i10) {
                int[] iArr2 = this.eLbhX59K;
                iArr2[i12] = ((bArr[i13] & UByte.MAX_VALUE) << i14) ^ iArr2[i12];
                i14 += 8;
                i13++;
            }
            if (!this.eszJ2B0a.dUI84(this.eLbhX59K[i12])) {
                throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
            }
            i12++;
        }
    }

    public HicDZW(AAnYcst aAnYcst, int[] iArr) {
        this.eszJ2B0a = aAnYcst;
        this.eLbhX59K = rJCQt16(iArr);
        zDWsfFRp();
    }

    public HicDZW(HicDZW hicDZW) {
        this.eszJ2B0a = hicDZW.eszJ2B0a;
        this.aXYSYCVY = hicDZW.aXYSYCVY;
        this.eLbhX59K = LNd998w.eszJ2B0a(hicDZW.eLbhX59K);
    }
}
