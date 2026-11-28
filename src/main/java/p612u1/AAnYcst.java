package p612u1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static final AAnYcst osx7Pl0E = new AAnYcst(929, 3);
    public final int[] aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final int[] eszJ2B0a;
    public final int ivfTYNl;
    public final RFQ3AA8 zDWsfFRp;

    public AAnYcst(int i10, int i11) {
        this.ivfTYNl = i10;
        this.eszJ2B0a = new int[i10];
        this.aXYSYCVY = new int[i10];
        int i12 = 1;
        for (int i13 = 0; i13 < i10; i13++) {
            this.eszJ2B0a[i13] = i12;
            i12 = (i12 * i11) % i10;
        }
        for (int i14 = 0; i14 < i10 - 1; i14++) {
            this.aXYSYCVY[this.eszJ2B0a[i14]] = i14;
        }
        this.eLbhX59K = new RFQ3AA8(this, new int[]{0});
        this.zDWsfFRp = new RFQ3AA8(this, new int[]{1});
    }

    public RFQ3AA8 aXYSYCVY(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.eLbhX59K;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new RFQ3AA8(this, iArr);
    }

    public int dUI84(int i10) {
        if (i10 != 0) {
            return this.eszJ2B0a[(this.ivfTYNl - this.aXYSYCVY[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    public int eLbhX59K(int i10) {
        return this.eszJ2B0a[i10];
    }

    public int eszJ2B0a(int i10, int i11) {
        return (i10 + i11) % this.ivfTYNl;
    }

    public int ivfTYNl() {
        return this.ivfTYNl;
    }

    public int oZ7qYn(int i10) {
        if (i10 != 0) {
            return this.aXYSYCVY[i10];
        }
        throw new IllegalArgumentException();
    }

    public RFQ3AA8 osx7Pl0E() {
        return this.eLbhX59K;
    }

    public int rjljd6i(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.eszJ2B0a;
        int[] iArr2 = this.aXYSYCVY;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.ivfTYNl - 1)];
    }

    public RFQ3AA8 zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public int zPJpxWz(int i10, int i11) {
        int i12 = this.ivfTYNl;
        return ((i10 + i12) - i11) % i12;
    }
}
