package p729y1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final byte[] aXYSYCVY;
    public final int eszJ2B0a;

    public AAnYcst(int i10, byte[] bArr) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = bArr;
    }

    public static AAnYcst[] aXYSYCVY(byte[] bArr, JQAVH jqavh, XbU7b xbU7b) {
        if (bArr.length != jqavh.oZ7qYn()) {
            throw new IllegalArgumentException();
        }
        JQAVH.AAnYcst aAnYcstOsx7Pl0E = jqavh.osx7Pl0E(xbU7b);
        JQAVH.MY3jR[] mY3jRArrEszJ2B0a = aAnYcstOsx7Pl0E.eszJ2B0a();
        int iEszJ2B0a = 0;
        for (JQAVH.MY3jR mY3jR : mY3jRArrEszJ2B0a) {
            iEszJ2B0a += mY3jR.eszJ2B0a();
        }
        AAnYcst[] aAnYcstArr = new AAnYcst[iEszJ2B0a];
        int i10 = 0;
        for (JQAVH.MY3jR mY3jR2 : mY3jRArrEszJ2B0a) {
            int i11 = 0;
            while (i11 < mY3jR2.eszJ2B0a()) {
                int iAXYSYCVY = mY3jR2.aXYSYCVY();
                aAnYcstArr[i10] = new AAnYcst(iAXYSYCVY, new byte[aAnYcstOsx7Pl0E.aXYSYCVY() + iAXYSYCVY]);
                i11++;
                i10++;
            }
        }
        int length = aAnYcstArr[0].aXYSYCVY.length;
        int i12 = iEszJ2B0a - 1;
        while (i12 >= 0 && aAnYcstArr[i12].aXYSYCVY.length != length) {
            i12--;
        }
        int i13 = i12 + 1;
        int iAXYSYCVY2 = length - aAnYcstOsx7Pl0E.aXYSYCVY();
        int i14 = 0;
        for (int i15 = 0; i15 < iAXYSYCVY2; i15++) {
            int i16 = 0;
            while (i16 < i10) {
                aAnYcstArr[i16].aXYSYCVY[i15] = bArr[i14];
                i16++;
                i14++;
            }
        }
        int i17 = i13;
        while (i17 < i10) {
            aAnYcstArr[i17].aXYSYCVY[iAXYSYCVY2] = bArr[i14];
            i17++;
            i14++;
        }
        int length2 = aAnYcstArr[0].aXYSYCVY.length;
        while (iAXYSYCVY2 < length2) {
            int i18 = 0;
            while (i18 < i10) {
                aAnYcstArr[i18].aXYSYCVY[i18 < i13 ? iAXYSYCVY2 : iAXYSYCVY2 + 1] = bArr[i14];
                i18++;
                i14++;
            }
            iAXYSYCVY2++;
        }
        return aAnYcstArr;
    }

    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public byte[] eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
