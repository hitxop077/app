package p155f1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final int[] aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public AAnYcst(MY3jR mY3jR, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.eszJ2B0a = mY3jR;
        int length = iArr.length;
        int i10 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.aXYSYCVY = iArr;
            return;
        }
        while (i10 < length && iArr[i10] == 0) {
            i10++;
        }
        if (i10 == length) {
            this.aXYSYCVY = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i10];
        this.aXYSYCVY = iArr2;
        System.arraycopy(iArr, i10, iArr2, 0, iArr2.length);
    }

    public AAnYcst[] aXYSYCVY(AAnYcst aAnYcst) {
        if (!this.eszJ2B0a.equals(aAnYcst.eszJ2B0a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (aAnYcst.dUI84()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        AAnYcst aAnYcstDUI84 = this.eszJ2B0a.dUI84();
        int iOZ7qYn = this.eszJ2B0a.oZ7qYn(aAnYcst.zDWsfFRp(aAnYcst.osx7Pl0E()));
        AAnYcst aAnYcstEszJ2B0a = this;
        while (aAnYcstEszJ2B0a.osx7Pl0E() >= aAnYcst.osx7Pl0E() && !aAnYcstEszJ2B0a.dUI84()) {
            int iOsx7Pl0E = aAnYcstEszJ2B0a.osx7Pl0E() - aAnYcst.osx7Pl0E();
            int iZPJpxWz = this.eszJ2B0a.zPJpxWz(aAnYcstEszJ2B0a.zDWsfFRp(aAnYcstEszJ2B0a.osx7Pl0E()), iOZ7qYn);
            AAnYcst aAnYcstZPJpxWz = aAnYcst.zPJpxWz(iOsx7Pl0E, iZPJpxWz);
            aAnYcstDUI84 = aAnYcstDUI84.eszJ2B0a(this.eszJ2B0a.aXYSYCVY(iOsx7Pl0E, iZPJpxWz));
            aAnYcstEszJ2B0a = aAnYcstEszJ2B0a.eszJ2B0a(aAnYcstZPJpxWz);
        }
        return new AAnYcst[]{aAnYcstDUI84, aAnYcstEszJ2B0a};
    }

    public boolean dUI84() {
        return this.aXYSYCVY[0] == 0;
    }

    public int eLbhX59K(int i10) {
        if (i10 == 0) {
            return zDWsfFRp(0);
        }
        if (i10 == 1) {
            int iEszJ2B0a = 0;
            for (int i11 : this.aXYSYCVY) {
                iEszJ2B0a = MY3jR.eszJ2B0a(iEszJ2B0a, i11);
            }
            return iEszJ2B0a;
        }
        int[] iArr = this.aXYSYCVY;
        int iEszJ2B0a2 = iArr[0];
        int length = iArr.length;
        for (int i12 = 1; i12 < length; i12++) {
            iEszJ2B0a2 = MY3jR.eszJ2B0a(this.eszJ2B0a.zPJpxWz(i10, iEszJ2B0a2), this.aXYSYCVY[i12]);
        }
        return iEszJ2B0a2;
    }

    public AAnYcst eszJ2B0a(AAnYcst aAnYcst) {
        if (!this.eszJ2B0a.equals(aAnYcst.eszJ2B0a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (dUI84()) {
            return aAnYcst;
        }
        if (aAnYcst.dUI84()) {
            return this;
        }
        int[] iArr = this.aXYSYCVY;
        int[] iArr2 = aAnYcst.aXYSYCVY;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i10 = length; i10 < iArr.length; i10++) {
            iArr3[i10] = MY3jR.eszJ2B0a(iArr2[i10 - length], iArr[i10]);
        }
        return new AAnYcst(this.eszJ2B0a, iArr3);
    }

    public int[] ivfTYNl() {
        return this.aXYSYCVY;
    }

    public AAnYcst oZ7qYn(int i10) {
        if (i10 == 0) {
            return this.eszJ2B0a.dUI84();
        }
        if (i10 == 1) {
            return this;
        }
        int length = this.aXYSYCVY.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = this.eszJ2B0a.zPJpxWz(this.aXYSYCVY[i11], i10);
        }
        return new AAnYcst(this.eszJ2B0a, iArr);
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY.length - 1;
    }

    public AAnYcst rjljd6i(AAnYcst aAnYcst) {
        if (!this.eszJ2B0a.equals(aAnYcst.eszJ2B0a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (dUI84() || aAnYcst.dUI84()) {
            return this.eszJ2B0a.dUI84();
        }
        int[] iArr = this.aXYSYCVY;
        int length = iArr.length;
        int[] iArr2 = aAnYcst.aXYSYCVY;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            for (int i12 = 0; i12 < length2; i12++) {
                int i13 = i10 + i12;
                iArr3[i13] = MY3jR.eszJ2B0a(iArr3[i13], this.eszJ2B0a.zPJpxWz(i11, iArr2[i12]));
            }
        }
        return new AAnYcst(this.eszJ2B0a, iArr3);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(osx7Pl0E() * 8);
        for (int iOsx7Pl0E = osx7Pl0E(); iOsx7Pl0E >= 0; iOsx7Pl0E--) {
            int iZDWsfFRp = zDWsfFRp(iOsx7Pl0E);
            if (iZDWsfFRp != 0) {
                if (iZDWsfFRp < 0) {
                    sb2.append(" - ");
                    iZDWsfFRp = -iZDWsfFRp;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iOsx7Pl0E == 0 || iZDWsfFRp != 1) {
                    int iRjljd6i = this.eszJ2B0a.rjljd6i(iZDWsfFRp);
                    if (iRjljd6i == 0) {
                        sb2.append('1');
                    } else if (iRjljd6i == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(iRjljd6i);
                    }
                }
                if (iOsx7Pl0E != 0) {
                    if (iOsx7Pl0E == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iOsx7Pl0E);
                    }
                }
            }
        }
        return sb2.toString();
    }

    public int zDWsfFRp(int i10) {
        int[] iArr = this.aXYSYCVY;
        return iArr[(iArr.length - 1) - i10];
    }

    public AAnYcst zPJpxWz(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.eszJ2B0a.dUI84();
        }
        int length = this.aXYSYCVY.length;
        int[] iArr = new int[i10 + length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.eszJ2B0a.zPJpxWz(this.aXYSYCVY[i12], i11);
        }
        return new AAnYcst(this.eszJ2B0a, iArr);
    }
}
