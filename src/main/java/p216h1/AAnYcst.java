package p216h1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final byte[] aXYSYCVY;
    public final int eszJ2B0a;

    public AAnYcst(int i10, byte[] bArr) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = bArr;
    }

    public static AAnYcst[] aXYSYCVY(byte[] bArr, N1vNRFSd n1vNRFSd) {
        N1vNRFSd.RFQ3AA8 rfq3aa8ZDWsfFRp = n1vNRFSd.zDWsfFRp();
        N1vNRFSd.AAnYcst[] aAnYcstArrEszJ2B0a = rfq3aa8ZDWsfFRp.eszJ2B0a();
        int iEszJ2B0a = 0;
        for (N1vNRFSd.AAnYcst aAnYcst : aAnYcstArrEszJ2B0a) {
            iEszJ2B0a += aAnYcst.eszJ2B0a();
        }
        AAnYcst[] aAnYcstArr = new AAnYcst[iEszJ2B0a];
        int i10 = 0;
        for (N1vNRFSd.AAnYcst aAnYcst2 : aAnYcstArrEszJ2B0a) {
            int i11 = 0;
            while (i11 < aAnYcst2.eszJ2B0a()) {
                int iAXYSYCVY = aAnYcst2.aXYSYCVY();
                aAnYcstArr[i10] = new AAnYcst(iAXYSYCVY, new byte[rfq3aa8ZDWsfFRp.aXYSYCVY() + iAXYSYCVY]);
                i11++;
                i10++;
            }
        }
        int length = aAnYcstArr[0].aXYSYCVY.length - rfq3aa8ZDWsfFRp.aXYSYCVY();
        int i12 = length - 1;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = 0;
            while (i15 < i10) {
                aAnYcstArr[i15].aXYSYCVY[i14] = bArr[i13];
                i15++;
                i13++;
            }
        }
        boolean z10 = n1vNRFSd.rjljd6i() == 24;
        int i16 = z10 ? 8 : i10;
        int i17 = 0;
        while (i17 < i16) {
            aAnYcstArr[i17].aXYSYCVY[i12] = bArr[i13];
            i17++;
            i13++;
        }
        int length2 = aAnYcstArr[0].aXYSYCVY.length;
        while (length < length2) {
            int i18 = 0;
            while (i18 < i10) {
                int i19 = z10 ? (i18 + 8) % i10 : i18;
                aAnYcstArr[i19].aXYSYCVY[(!z10 || i19 <= 7) ? length : length - 1] = bArr[i13];
                i18++;
                i13++;
            }
            length++;
        }
        if (i13 == bArr.length) {
            return aAnYcstArr;
        }
        throw new IllegalArgumentException();
    }

    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public byte[] eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
