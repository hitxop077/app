package p612u1;

import com.google.zxing.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public final AAnYcst eszJ2B0a = AAnYcst.osx7Pl0E;

    public final int[] aXYSYCVY(RFQ3AA8 rfq3aa8) throws LNd998w {
        int iZDWsfFRp = rfq3aa8.zDWsfFRp();
        int[] iArr = new int[iZDWsfFRp];
        int i10 = 0;
        for (int i11 = 1; i11 < this.eszJ2B0a.ivfTYNl() && i10 < iZDWsfFRp; i11++) {
            if (rfq3aa8.aXYSYCVY(i11) == 0) {
                iArr[i10] = this.eszJ2B0a.dUI84(i11);
                i10++;
            }
        }
        if (i10 == iZDWsfFRp) {
            return iArr;
        }
        throw LNd998w.getChecksumInstance();
    }

    public final int[] eLbhX59K(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int[] iArr) {
        int iZDWsfFRp = rfq3aa9.zDWsfFRp();
        int[] iArr2 = new int[iZDWsfFRp];
        for (int i10 = 1; i10 <= iZDWsfFRp; i10++) {
            iArr2[iZDWsfFRp - i10] = this.eszJ2B0a.rjljd6i(i10, rfq3aa9.eLbhX59K(i10));
        }
        RFQ3AA8 rfq3aa10 = new RFQ3AA8(this.eszJ2B0a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            int iDUI84 = this.eszJ2B0a.dUI84(iArr[i11]);
            iArr3[i11] = this.eszJ2B0a.rjljd6i(this.eszJ2B0a.zPJpxWz(0, rfq3aa8.aXYSYCVY(iDUI84)), this.eszJ2B0a.dUI84(rfq3aa10.aXYSYCVY(iDUI84)));
        }
        return iArr3;
    }

    public int eszJ2B0a(int[] iArr, int i10, int[] iArr2) throws LNd998w {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.eszJ2B0a, iArr);
        int[] iArr3 = new int[i10];
        boolean z10 = false;
        for (int i11 = i10; i11 > 0; i11--) {
            int iAXYSYCVY = rfq3aa8.aXYSYCVY(this.eszJ2B0a.eLbhX59K(i11));
            iArr3[i10 - i11] = iAXYSYCVY;
            if (iAXYSYCVY != 0) {
                z10 = true;
            }
        }
        if (!z10) {
            return 0;
        }
        RFQ3AA8 rfq3aa8ZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (iArr2 != null) {
            for (int i12 : iArr2) {
                int iELbhX59K = this.eszJ2B0a.eLbhX59K((iArr.length - 1) - i12);
                AAnYcst aAnYcst = this.eszJ2B0a;
                rfq3aa8ZDWsfFRp = rfq3aa8ZDWsfFRp.dUI84(new RFQ3AA8(aAnYcst, new int[]{aAnYcst.zPJpxWz(0, iELbhX59K), 1}));
            }
        }
        RFQ3AA8[] rfq3aa8ArrZDWsfFRp = zDWsfFRp(this.eszJ2B0a.aXYSYCVY(i10, 1), new RFQ3AA8(this.eszJ2B0a, iArr3), i10);
        RFQ3AA8 rfq3aa9 = rfq3aa8ArrZDWsfFRp[0];
        RFQ3AA8 rfq3aa10 = rfq3aa8ArrZDWsfFRp[1];
        int[] iArrAXYSYCVY = aXYSYCVY(rfq3aa9);
        int[] iArrELbhX59K = eLbhX59K(rfq3aa10, rfq3aa9, iArrAXYSYCVY);
        for (int i13 = 0; i13 < iArrAXYSYCVY.length; i13++) {
            int length = (iArr.length - 1) - this.eszJ2B0a.oZ7qYn(iArrAXYSYCVY[i13]);
            if (length < 0) {
                throw LNd998w.getChecksumInstance();
            }
            iArr[length] = this.eszJ2B0a.zPJpxWz(iArr[length], iArrELbhX59K[i13]);
        }
        return iArrAXYSYCVY.length;
    }

    public final RFQ3AA8[] zDWsfFRp(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int i10) throws LNd998w {
        if (rfq3aa8.zDWsfFRp() < rfq3aa9.zDWsfFRp()) {
            rfq3aa9 = rfq3aa8;
            rfq3aa8 = rfq3aa9;
        }
        RFQ3AA8 rfq3aa8Osx7Pl0E = this.eszJ2B0a.osx7Pl0E();
        RFQ3AA8 rfq3aa8ZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        while (true) {
            RFQ3AA8 rfq3aa10 = rfq3aa9;
            rfq3aa9 = rfq3aa8;
            rfq3aa8 = rfq3aa10;
            RFQ3AA8 rfq3aa11 = rfq3aa8ZDWsfFRp;
            RFQ3AA8 rfq3aa12 = rfq3aa8Osx7Pl0E;
            rfq3aa8Osx7Pl0E = rfq3aa11;
            if (rfq3aa8.zDWsfFRp() < i10 / 2) {
                int iELbhX59K = rfq3aa8Osx7Pl0E.eLbhX59K(0);
                if (iELbhX59K == 0) {
                    throw LNd998w.getChecksumInstance();
                }
                int iDUI84 = this.eszJ2B0a.dUI84(iELbhX59K);
                return new RFQ3AA8[]{rfq3aa8Osx7Pl0E.osx7Pl0E(iDUI84), rfq3aa8.osx7Pl0E(iDUI84)};
            }
            if (rfq3aa8.ivfTYNl()) {
                throw LNd998w.getChecksumInstance();
            }
            RFQ3AA8 rfq3aa8Osx7Pl0E2 = this.eszJ2B0a.osx7Pl0E();
            int iDUI85 = this.eszJ2B0a.dUI84(rfq3aa8.eLbhX59K(rfq3aa8.zDWsfFRp()));
            while (rfq3aa9.zDWsfFRp() >= rfq3aa8.zDWsfFRp() && !rfq3aa9.ivfTYNl()) {
                int iZDWsfFRp = rfq3aa9.zDWsfFRp() - rfq3aa8.zDWsfFRp();
                int iRjljd6i = this.eszJ2B0a.rjljd6i(rfq3aa9.eLbhX59K(rfq3aa9.zDWsfFRp()), iDUI85);
                rfq3aa8Osx7Pl0E2 = rfq3aa8Osx7Pl0E2.eszJ2B0a(this.eszJ2B0a.aXYSYCVY(iZDWsfFRp, iRjljd6i));
                rfq3aa9 = rfq3aa9.zPJpxWz(rfq3aa8.oZ7qYn(iZDWsfFRp, iRjljd6i));
            }
            rfq3aa8ZDWsfFRp = rfq3aa8Osx7Pl0E2.dUI84(rfq3aa8Osx7Pl0E).zPJpxWz(rfq3aa12).rjljd6i();
        }
    }
}
