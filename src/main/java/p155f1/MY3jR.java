package p155f1;

import com.paytm.network.utils.RedirectTrail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final MY3jR q1ORKN;
    public static final MY3jR qLLw0g;
    public static final MY3jR uTIfLNK0;
    public static final MY3jR uYRSwDm;
    public static final MY3jR yxejkub;
    public static final MY3jR zPJpxWz;
    public final int[] aXYSYCVY;
    public final int dUI84;
    public final AAnYcst eLbhX59K;
    public final int[] eszJ2B0a;
    public final int ivfTYNl;
    public final int osx7Pl0E;
    public final AAnYcst zDWsfFRp;
    public static final MY3jR oZ7qYn = new MY3jR(4201, 4096, 1);
    public static final MY3jR rjljd6i = new MY3jR(1033, RedirectTrail.MAX_SERIALIZED_LEN, 1);

    static {
        MY3jR mY3jR = new MY3jR(67, 64, 1);
        zPJpxWz = mY3jR;
        qLLw0g = new MY3jR(19, 16, 1);
        q1ORKN = new MY3jR(285, 256, 0);
        MY3jR mY3jR2 = new MY3jR(301, 256, 1);
        uTIfLNK0 = mY3jR2;
        uYRSwDm = mY3jR2;
        yxejkub = mY3jR;
    }

    public MY3jR(int i10, int i11, int i12) {
        this.osx7Pl0E = i10;
        this.ivfTYNl = i11;
        this.dUI84 = i12;
        this.eszJ2B0a = new int[i11];
        this.aXYSYCVY = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.eszJ2B0a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.aXYSYCVY[this.eszJ2B0a[i15]] = i15;
        }
        this.eLbhX59K = new AAnYcst(this, new int[]{0});
        this.zDWsfFRp = new AAnYcst(this, new int[]{1});
    }

    public static int eszJ2B0a(int i10, int i11) {
        return i10 ^ i11;
    }

    public AAnYcst aXYSYCVY(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.eLbhX59K;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new AAnYcst(this, iArr);
    }

    public AAnYcst dUI84() {
        return this.eLbhX59K;
    }

    public int eLbhX59K(int i10) {
        return this.eszJ2B0a[i10];
    }

    public AAnYcst ivfTYNl() {
        return this.zDWsfFRp;
    }

    public int oZ7qYn(int i10) {
        if (i10 != 0) {
            return this.eszJ2B0a[(this.ivfTYNl - this.aXYSYCVY[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    public int osx7Pl0E() {
        return this.ivfTYNl;
    }

    public int rjljd6i(int i10) {
        if (i10 != 0) {
            return this.aXYSYCVY[i10];
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.osx7Pl0E) + ',' + this.ivfTYNl + ')';
    }

    public int zDWsfFRp() {
        return this.dUI84;
    }

    public int zPJpxWz(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.eszJ2B0a;
        int[] iArr2 = this.aXYSYCVY;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.ivfTYNl - 1)];
    }
}
