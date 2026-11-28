package p639ut;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI {
    public HicDZW aXYSYCVY;
    public HicDZW[] eLbhX59K;
    public AAnYcst eszJ2B0a;
    public HicDZW[] zDWsfFRp;

    public Lx1jI(AAnYcst aAnYcst, HicDZW hicDZW) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = hicDZW;
        aXYSYCVY();
        eszJ2B0a();
    }

    public static void zDWsfFRp(HicDZW[] hicDZWArr, int i10, int i11) {
        HicDZW hicDZW = hicDZWArr[i10];
        hicDZWArr[i10] = hicDZWArr[i11];
        hicDZWArr[i11] = hicDZW;
    }

    public final void aXYSYCVY() {
        int i10;
        int iDUI84 = this.aXYSYCVY.dUI84();
        this.eLbhX59K = new HicDZW[iDUI84];
        int i11 = 0;
        while (true) {
            i10 = iDUI84 >> 1;
            if (i11 >= i10) {
                break;
            }
            int i12 = i11 << 1;
            int[] iArr = new int[i12 + 1];
            iArr[i12] = 1;
            this.eLbhX59K[i11] = new HicDZW(this.eszJ2B0a, iArr);
            i11++;
        }
        while (i10 < iDUI84) {
            int i13 = i10 << 1;
            int[] iArr2 = new int[i13 + 1];
            iArr2[i13] = 1;
            this.eLbhX59K[i10] = new HicDZW(this.eszJ2B0a, iArr2).qLLw0g(this.aXYSYCVY);
            i10++;
        }
    }

    public HicDZW[] eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final void eszJ2B0a() {
        int iOsx7Pl0E;
        int iDUI84 = this.aXYSYCVY.dUI84();
        HicDZW[] hicDZWArr = new HicDZW[iDUI84];
        int i10 = iDUI84 - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            hicDZWArr[i11] = new HicDZW(this.eLbhX59K[i11]);
        }
        this.zDWsfFRp = new HicDZW[iDUI84];
        while (i10 >= 0) {
            this.zDWsfFRp[i10] = new HicDZW(this.eszJ2B0a, i10);
            i10--;
        }
        for (int i12 = 0; i12 < iDUI84; i12++) {
            if (hicDZWArr[i12].osx7Pl0E(i12) == 0) {
                int i13 = i12 + 1;
                boolean z10 = false;
                while (i13 < iDUI84) {
                    if (hicDZWArr[i13].osx7Pl0E(i12) != 0) {
                        zDWsfFRp(hicDZWArr, i12, i13);
                        zDWsfFRp(this.zDWsfFRp, i12, i13);
                        i13 = iDUI84;
                        z10 = true;
                    }
                    i13++;
                }
                if (!z10) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int iOsx7Pl0E2 = this.eszJ2B0a.osx7Pl0E(hicDZWArr[i12].osx7Pl0E(i12));
            hicDZWArr[i12].uTIfLNK0(iOsx7Pl0E2);
            this.zDWsfFRp[i12].uTIfLNK0(iOsx7Pl0E2);
            for (int i14 = 0; i14 < iDUI84; i14++) {
                if (i14 != i12 && (iOsx7Pl0E = hicDZWArr[i14].osx7Pl0E(i12)) != 0) {
                    HicDZW hicDZWUYRSwDm = hicDZWArr[i12].uYRSwDm(iOsx7Pl0E);
                    HicDZW hicDZWUYRSwDm2 = this.zDWsfFRp[i12].uYRSwDm(iOsx7Pl0E);
                    hicDZWArr[i14].aXYSYCVY(hicDZWUYRSwDm);
                    this.zDWsfFRp[i14].aXYSYCVY(hicDZWUYRSwDm2);
                }
            }
        }
    }
}
