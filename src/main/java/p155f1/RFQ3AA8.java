package p155f1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final MY3jR eszJ2B0a;

    public RFQ3AA8(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public final int[] aXYSYCVY(AAnYcst aAnYcst) throws N1vNRFSd {
        int iOsx7Pl0E = aAnYcst.osx7Pl0E();
        if (iOsx7Pl0E == 1) {
            return new int[]{aAnYcst.zDWsfFRp(1)};
        }
        int[] iArr = new int[iOsx7Pl0E];
        int i10 = 0;
        for (int i11 = 1; i11 < this.eszJ2B0a.osx7Pl0E() && i10 < iOsx7Pl0E; i11++) {
            if (aAnYcst.eLbhX59K(i11) == 0) {
                iArr[i10] = this.eszJ2B0a.oZ7qYn(i11);
                i10++;
            }
        }
        if (i10 == iOsx7Pl0E) {
            return iArr;
        }
        throw new N1vNRFSd("Error locator degree does not match number of roots");
    }

    public final int[] eLbhX59K(AAnYcst aAnYcst, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            int iOZ7qYn = this.eszJ2B0a.oZ7qYn(iArr[i10]);
            int iZPJpxWz = 1;
            for (int i11 = 0; i11 < length; i11++) {
                if (i10 != i11) {
                    int iZPJpxWz2 = this.eszJ2B0a.zPJpxWz(iArr[i11], iOZ7qYn);
                    iZPJpxWz = this.eszJ2B0a.zPJpxWz(iZPJpxWz, (iZPJpxWz2 & 1) == 0 ? iZPJpxWz2 | 1 : iZPJpxWz2 & (-2));
                }
            }
            iArr2[i10] = this.eszJ2B0a.zPJpxWz(aAnYcst.eLbhX59K(iOZ7qYn), this.eszJ2B0a.oZ7qYn(iZPJpxWz));
            if (this.eszJ2B0a.zDWsfFRp() != 0) {
                iArr2[i10] = this.eszJ2B0a.zPJpxWz(iArr2[i10], iOZ7qYn);
            }
        }
        return iArr2;
    }

    public void eszJ2B0a(int[] iArr, int i10) throws N1vNRFSd {
        AAnYcst aAnYcst = new AAnYcst(this.eszJ2B0a, iArr);
        int[] iArr2 = new int[i10];
        boolean z10 = true;
        for (int i11 = 0; i11 < i10; i11++) {
            MY3jR mY3jR = this.eszJ2B0a;
            int iELbhX59K = aAnYcst.eLbhX59K(mY3jR.eLbhX59K(mY3jR.zDWsfFRp() + i11));
            iArr2[(i10 - 1) - i11] = iELbhX59K;
            if (iELbhX59K != 0) {
                z10 = false;
            }
        }
        if (z10) {
            return;
        }
        AAnYcst[] aAnYcstArrZDWsfFRp = zDWsfFRp(this.eszJ2B0a.aXYSYCVY(i10, 1), new AAnYcst(this.eszJ2B0a, iArr2), i10);
        AAnYcst aAnYcst2 = aAnYcstArrZDWsfFRp[0];
        AAnYcst aAnYcst3 = aAnYcstArrZDWsfFRp[1];
        int[] iArrAXYSYCVY = aXYSYCVY(aAnYcst2);
        int[] iArrELbhX59K = eLbhX59K(aAnYcst3, iArrAXYSYCVY);
        for (int i12 = 0; i12 < iArrAXYSYCVY.length; i12++) {
            int length = (iArr.length - 1) - this.eszJ2B0a.rjljd6i(iArrAXYSYCVY[i12]);
            if (length < 0) {
                throw new N1vNRFSd("Bad error location");
            }
            iArr[length] = MY3jR.eszJ2B0a(iArr[length], iArrELbhX59K[i12]);
        }
    }

    public final AAnYcst[] zDWsfFRp(AAnYcst aAnYcst, AAnYcst aAnYcst2, int i10) throws N1vNRFSd {
        if (aAnYcst.osx7Pl0E() < aAnYcst2.osx7Pl0E()) {
            aAnYcst2 = aAnYcst;
            aAnYcst = aAnYcst2;
        }
        AAnYcst aAnYcstDUI84 = this.eszJ2B0a.dUI84();
        AAnYcst aAnYcstIvfTYNl = this.eszJ2B0a.ivfTYNl();
        do {
            AAnYcst aAnYcst3 = aAnYcst2;
            aAnYcst2 = aAnYcst;
            aAnYcst = aAnYcst3;
            AAnYcst aAnYcst4 = aAnYcstIvfTYNl;
            AAnYcst aAnYcst5 = aAnYcstDUI84;
            aAnYcstDUI84 = aAnYcst4;
            if (aAnYcst.osx7Pl0E() < i10 / 2) {
                int iZDWsfFRp = aAnYcstDUI84.zDWsfFRp(0);
                if (iZDWsfFRp == 0) {
                    throw new N1vNRFSd("sigmaTilde(0) was zero");
                }
                int iOZ7qYn = this.eszJ2B0a.oZ7qYn(iZDWsfFRp);
                return new AAnYcst[]{aAnYcstDUI84.oZ7qYn(iOZ7qYn), aAnYcst.oZ7qYn(iOZ7qYn)};
            }
            if (aAnYcst.dUI84()) {
                throw new N1vNRFSd("r_{i-1} was zero");
            }
            AAnYcst aAnYcstDUI85 = this.eszJ2B0a.dUI84();
            int iOZ7qYn2 = this.eszJ2B0a.oZ7qYn(aAnYcst.zDWsfFRp(aAnYcst.osx7Pl0E()));
            while (aAnYcst2.osx7Pl0E() >= aAnYcst.osx7Pl0E() && !aAnYcst2.dUI84()) {
                int iOsx7Pl0E = aAnYcst2.osx7Pl0E() - aAnYcst.osx7Pl0E();
                int iZPJpxWz = this.eszJ2B0a.zPJpxWz(aAnYcst2.zDWsfFRp(aAnYcst2.osx7Pl0E()), iOZ7qYn2);
                aAnYcstDUI85 = aAnYcstDUI85.eszJ2B0a(this.eszJ2B0a.aXYSYCVY(iOsx7Pl0E, iZPJpxWz));
                aAnYcst2 = aAnYcst2.eszJ2B0a(aAnYcst.zPJpxWz(iOsx7Pl0E, iZPJpxWz));
            }
            aAnYcstIvfTYNl = aAnYcstDUI85.rjljd6i(aAnYcstDUI84).eszJ2B0a(aAnYcst5);
        } while (aAnYcst2.osx7Pl0E() < aAnYcst.osx7Pl0E());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }
}
