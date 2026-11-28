package p612u1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final int[] aXYSYCVY;
    public final AAnYcst eszJ2B0a;

    public RFQ3AA8(AAnYcst aAnYcst, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.eszJ2B0a = aAnYcst;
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

    public int aXYSYCVY(int i10) {
        if (i10 == 0) {
            return eLbhX59K(0);
        }
        if (i10 == 1) {
            int iEszJ2B0a = 0;
            for (int i11 : this.aXYSYCVY) {
                iEszJ2B0a = this.eszJ2B0a.eszJ2B0a(iEszJ2B0a, i11);
            }
            return iEszJ2B0a;
        }
        int[] iArr = this.aXYSYCVY;
        int iEszJ2B0a2 = iArr[0];
        int length = iArr.length;
        for (int i12 = 1; i12 < length; i12++) {
            AAnYcst aAnYcst = this.eszJ2B0a;
            iEszJ2B0a2 = aAnYcst.eszJ2B0a(aAnYcst.rjljd6i(i10, iEszJ2B0a2), this.aXYSYCVY[i12]);
        }
        return iEszJ2B0a2;
    }

    public RFQ3AA8 dUI84(RFQ3AA8 rfq3aa8) {
        if (!this.eszJ2B0a.equals(rfq3aa8.eszJ2B0a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (ivfTYNl() || rfq3aa8.ivfTYNl()) {
            return this.eszJ2B0a.osx7Pl0E();
        }
        int[] iArr = this.aXYSYCVY;
        int length = iArr.length;
        int[] iArr2 = rfq3aa8.aXYSYCVY;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            for (int i12 = 0; i12 < length2; i12++) {
                int i13 = i10 + i12;
                AAnYcst aAnYcst = this.eszJ2B0a;
                iArr3[i13] = aAnYcst.eszJ2B0a(iArr3[i13], aAnYcst.rjljd6i(i11, iArr2[i12]));
            }
        }
        return new RFQ3AA8(this.eszJ2B0a, iArr3);
    }

    public int eLbhX59K(int i10) {
        int[] iArr = this.aXYSYCVY;
        return iArr[(iArr.length - 1) - i10];
    }

    public RFQ3AA8 eszJ2B0a(RFQ3AA8 rfq3aa8) {
        if (!this.eszJ2B0a.equals(rfq3aa8.eszJ2B0a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (ivfTYNl()) {
            return rfq3aa8;
        }
        if (rfq3aa8.ivfTYNl()) {
            return this;
        }
        int[] iArr = this.aXYSYCVY;
        int[] iArr2 = rfq3aa8.aXYSYCVY;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i10 = length; i10 < iArr.length; i10++) {
            iArr3[i10] = this.eszJ2B0a.eszJ2B0a(iArr2[i10 - length], iArr[i10]);
        }
        return new RFQ3AA8(this.eszJ2B0a, iArr3);
    }

    public boolean ivfTYNl() {
        return this.aXYSYCVY[0] == 0;
    }

    public RFQ3AA8 oZ7qYn(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.eszJ2B0a.osx7Pl0E();
        }
        int length = this.aXYSYCVY.length;
        int[] iArr = new int[i10 + length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.eszJ2B0a.rjljd6i(this.aXYSYCVY[i12], i11);
        }
        return new RFQ3AA8(this.eszJ2B0a, iArr);
    }

    public RFQ3AA8 osx7Pl0E(int i10) {
        if (i10 == 0) {
            return this.eszJ2B0a.osx7Pl0E();
        }
        if (i10 == 1) {
            return this;
        }
        int length = this.aXYSYCVY.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = this.eszJ2B0a.rjljd6i(this.aXYSYCVY[i11], i10);
        }
        return new RFQ3AA8(this.eszJ2B0a, iArr);
    }

    public RFQ3AA8 rjljd6i() {
        int length = this.aXYSYCVY.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = this.eszJ2B0a.zPJpxWz(0, this.aXYSYCVY[i10]);
        }
        return new RFQ3AA8(this.eszJ2B0a, iArr);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(zDWsfFRp() * 8);
        for (int iZDWsfFRp = zDWsfFRp(); iZDWsfFRp >= 0; iZDWsfFRp--) {
            int iELbhX59K = eLbhX59K(iZDWsfFRp);
            if (iELbhX59K != 0) {
                if (iELbhX59K < 0) {
                    sb2.append(" - ");
                    iELbhX59K = -iELbhX59K;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iZDWsfFRp == 0 || iELbhX59K != 1) {
                    sb2.append(iELbhX59K);
                }
                if (iZDWsfFRp != 0) {
                    if (iZDWsfFRp == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iZDWsfFRp);
                    }
                }
            }
        }
        return sb2.toString();
    }

    public int zDWsfFRp() {
        return this.aXYSYCVY.length - 1;
    }

    public RFQ3AA8 zPJpxWz(RFQ3AA8 rfq3aa8) {
        if (this.eszJ2B0a.equals(rfq3aa8.eszJ2B0a)) {
            return rfq3aa8.ivfTYNl() ? this : eszJ2B0a(rfq3aa8.rjljd6i());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }
}
