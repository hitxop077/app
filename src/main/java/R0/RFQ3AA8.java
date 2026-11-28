package R0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static final int[] eszJ2B0a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void aXYSYCVY(p095d1.AAnYcst aAnYcst, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12 += 2) {
            int i13 = i10 - i12;
            int i14 = i13;
            while (true) {
                int i15 = i10 + i12;
                if (i14 <= i15) {
                    aAnYcst.rJCQt16(i14, i13);
                    aAnYcst.rJCQt16(i14, i15);
                    aAnYcst.rJCQt16(i13, i14);
                    aAnYcst.rJCQt16(i15, i14);
                    i14++;
                }
            }
        }
        int i16 = i10 - i11;
        aAnYcst.rJCQt16(i16, i16);
        int i17 = i16 + 1;
        aAnYcst.rJCQt16(i17, i16);
        aAnYcst.rJCQt16(i16, i17);
        int i18 = i10 + i11;
        aAnYcst.rJCQt16(i18, i16);
        aAnYcst.rJCQt16(i18, i17);
        aAnYcst.rJCQt16(i18, i18 - 1);
    }

    public static p155f1.MY3jR dUI84(int i10) {
        if (i10 == 4) {
            return p155f1.MY3jR.qLLw0g;
        }
        if (i10 == 6) {
            return p155f1.MY3jR.zPJpxWz;
        }
        if (i10 == 8) {
            return p155f1.MY3jR.uYRSwDm;
        }
        if (i10 == 10) {
            return p155f1.MY3jR.rjljd6i;
        }
        if (i10 == 12) {
            return p155f1.MY3jR.oZ7qYn;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i10)));
    }

    public static void eLbhX59K(p095d1.AAnYcst aAnYcst, boolean z10, int i10, p095d1.MY3jR mY3jR) {
        int i11 = i10 / 2;
        int i12 = 0;
        if (z10) {
            while (i12 < 7) {
                int i13 = (i11 - 3) + i12;
                if (mY3jR.oZ7qYn(i12)) {
                    aAnYcst.rJCQt16(i13, i11 - 5);
                }
                if (mY3jR.oZ7qYn(i12 + 7)) {
                    aAnYcst.rJCQt16(i11 + 5, i13);
                }
                if (mY3jR.oZ7qYn(20 - i12)) {
                    aAnYcst.rJCQt16(i13, i11 + 5);
                }
                if (mY3jR.oZ7qYn(27 - i12)) {
                    aAnYcst.rJCQt16(i11 - 5, i13);
                }
                i12++;
            }
            return;
        }
        while (i12 < 10) {
            int i14 = (i11 - 5) + i12 + (i12 / 5);
            if (mY3jR.oZ7qYn(i12)) {
                aAnYcst.rJCQt16(i14, i11 - 7);
            }
            if (mY3jR.oZ7qYn(i12 + 10)) {
                aAnYcst.rJCQt16(i11 + 7, i14);
            }
            if (mY3jR.oZ7qYn(29 - i12)) {
                aAnYcst.rJCQt16(i14, i11 + 7);
            }
            if (mY3jR.oZ7qYn(39 - i12)) {
                aAnYcst.rJCQt16(i11 - 7, i14);
            }
            i12++;
        }
    }

    public static int[] eszJ2B0a(p095d1.MY3jR mY3jR, int i10, int i11) {
        int[] iArr = new int[i11];
        int iUYRSwDm = mY3jR.uYRSwDm() / i10;
        for (int i12 = 0; i12 < iUYRSwDm; i12++) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                i13 |= mY3jR.oZ7qYn((i12 * i10) + i14) ? 1 << ((i10 - i14) - 1) : 0;
            }
            iArr[i12] = i13;
        }
        return iArr;
    }

    public static p095d1.MY3jR ivfTYNl(p095d1.MY3jR mY3jR, int i10, int i11) {
        int iUYRSwDm = mY3jR.uYRSwDm() / i11;
        p155f1.LNd998w lNd998w = new p155f1.LNd998w(dUI84(i11));
        int i12 = i10 / i11;
        int[] iArrEszJ2B0a = eszJ2B0a(mY3jR, i11, i12);
        lNd998w.aXYSYCVY(iArrEszJ2B0a, i12 - iUYRSwDm);
        p095d1.MY3jR mY3jR2 = new p095d1.MY3jR();
        mY3jR2.eLbhX59K(0, i10 % i11);
        for (int i13 : iArrEszJ2B0a) {
            mY3jR2.eLbhX59K(i13, i11);
        }
        return mY3jR2;
    }

    public static p095d1.MY3jR oZ7qYn(p095d1.MY3jR mY3jR, int i10) {
        p095d1.MY3jR mY3jR2 = new p095d1.MY3jR();
        int iUYRSwDm = mY3jR.uYRSwDm();
        int i11 = (1 << i10) - 2;
        int i12 = 0;
        while (i12 < iUYRSwDm) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                int i15 = i12 + i14;
                if (i15 >= iUYRSwDm || mY3jR.oZ7qYn(i15)) {
                    i13 |= 1 << ((i10 - 1) - i14);
                }
            }
            int i16 = i13 & i11;
            if (i16 == i11) {
                mY3jR2.eLbhX59K(i16, i10);
            } else {
                if (i16 == 0) {
                    mY3jR2.eLbhX59K(i13 | 1, i10);
                } else {
                    mY3jR2.eLbhX59K(i13, i10);
                }
                i12 += i10;
            }
            i12--;
            i12 += i10;
        }
        return mY3jR2;
    }

    public static p095d1.MY3jR osx7Pl0E(boolean z10, int i10, int i11) {
        p095d1.MY3jR mY3jR = new p095d1.MY3jR();
        if (z10) {
            mY3jR.eLbhX59K(i10 - 1, 2);
            mY3jR.eLbhX59K(i11 - 1, 6);
            return ivfTYNl(mY3jR, 28, 4);
        }
        mY3jR.eLbhX59K(i10 - 1, 5);
        mY3jR.eLbhX59K(i11 - 1, 11);
        return ivfTYNl(mY3jR, 40, 4);
    }

    public static int rjljd6i(int i10, boolean z10) {
        return ((z10 ? 88 : 112) + (i10 << 4)) * i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MY3jR zDWsfFRp(byte[] bArr, int i10, int i11) {
        p095d1.MY3jR mY3jROZ7qYn;
        int i12;
        boolean z10;
        int iAbs;
        int iRjljd6i;
        int i13;
        p095d1.MY3jR mY3jREszJ2B0a = new LNd998w(bArr).eszJ2B0a();
        int iUYRSwDm = ((mY3jREszJ2B0a.uYRSwDm() * i10) / 100) + 11;
        int iUYRSwDm2 = mY3jREszJ2B0a.uYRSwDm() + iUYRSwDm;
        int i14 = 1;
        if (i11 != 0) {
            boolean z11 = i11 < 0;
            iAbs = Math.abs(i11);
            if (iAbs > (z11 ? 4 : 32)) {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i11)));
            }
            iRjljd6i = rjljd6i(iAbs, z11);
            i12 = eszJ2B0a[iAbs];
            int i15 = iRjljd6i - (iRjljd6i % i12);
            mY3jROZ7qYn = oZ7qYn(mY3jREszJ2B0a, i12);
            z10 = z11;
            if (mY3jROZ7qYn.uYRSwDm() + iUYRSwDm > i15) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z11) {
                z10 = z11;
                if (mY3jROZ7qYn.uYRSwDm() > (i12 << 6)) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            }
        } else {
            p095d1.MY3jR mY3jROZ7qYn2 = null;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i16 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z12 = i16 <= 3 ? i14 : 0;
                int i18 = z12 != 0 ? i16 + 1 : i16;
                int iRjljd6i2 = rjljd6i(i18, z12);
                if (iUYRSwDm2 <= iRjljd6i2) {
                    if (mY3jROZ7qYn2 == null || i17 != eszJ2B0a[i18]) {
                        int i19 = eszJ2B0a[i18];
                        i17 = i19;
                        mY3jROZ7qYn2 = oZ7qYn(mY3jREszJ2B0a, i19);
                    }
                    int i20 = iRjljd6i2 - (iRjljd6i2 % i17);
                    if ((z12 == 0 || mY3jROZ7qYn2.uYRSwDm() <= (i17 << 6)) && mY3jROZ7qYn2.uYRSwDm() + iUYRSwDm <= i20) {
                        mY3jROZ7qYn = mY3jROZ7qYn2;
                        i12 = i17;
                        z10 = z12;
                        iAbs = i18;
                        iRjljd6i = iRjljd6i2;
                        break;
                    }
                }
                i16++;
                i14 = i14;
            }
        }
        p095d1.MY3jR mY3jRIvfTYNl = ivfTYNl(mY3jROZ7qYn, iRjljd6i, i12);
        int iUYRSwDm3 = mY3jROZ7qYn.uYRSwDm() / i12;
        p095d1.MY3jR mY3jROsx7Pl0E = osx7Pl0E(z10, iAbs, iUYRSwDm3);
        int i21 = (z10 ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i21];
        int i22 = 2;
        if (z10) {
            for (int i23 = 0; i23 < i21; i23++) {
                iArr[i23] = i23;
            }
            i13 = i21;
        } else {
            int i24 = i21 / 2;
            i13 = i21 + 1 + (((i24 - 1) / 15) * 2);
            int i25 = i13 / 2;
            for (int i26 = 0; i26 < i24; i26++) {
                int i27 = (i26 / 15) + i26;
                iArr[(i24 - i26) - i14] = (i25 - i27) - 1;
                iArr[i24 + i26] = i27 + i25 + i14;
            }
        }
        p095d1.AAnYcst aAnYcst = new p095d1.AAnYcst(i13);
        int i28 = 0;
        for (int i29 = 0; i29 < iAbs; i29++) {
            int i30 = ((iAbs - i29) << i22) + (z10 ? 9 : 12);
            for (int i31 = 0; i31 < i30; i31++) {
                int i32 = i31 << 1;
                int i33 = 0;
                while (i33 < i22) {
                    int i34 = i14;
                    if (mY3jRIvfTYNl.oZ7qYn(i28 + i32 + i33)) {
                        int i35 = i29 << 1;
                        aAnYcst.rJCQt16(iArr[i35 + i33], iArr[i35 + i31]);
                    }
                    if (mY3jRIvfTYNl.oZ7qYn((i30 << 1) + i28 + i32 + i33)) {
                        int i36 = i29 << 1;
                        aAnYcst.rJCQt16(iArr[i36 + i31], iArr[((i21 - 1) - i36) - i33]);
                    }
                    if (mY3jRIvfTYNl.oZ7qYn((i30 << 2) + i28 + i32 + i33)) {
                        int i37 = (i21 - 1) - (i29 << 1);
                        aAnYcst.rJCQt16(iArr[i37 - i33], iArr[i37 - i31]);
                    }
                    if (mY3jRIvfTYNl.oZ7qYn((i30 * 6) + i28 + i32 + i33)) {
                        int i38 = i29 << 1;
                        aAnYcst.rJCQt16(iArr[((i21 - 1) - i38) - i31], iArr[i38 + i33]);
                    }
                    i33++;
                    i14 = i34;
                    i22 = i22;
                }
            }
            i28 += i30 << 3;
        }
        eLbhX59K(aAnYcst, z10, i13, mY3jROsx7Pl0E);
        if (z10) {
            aXYSYCVY(aAnYcst, i13 / 2, 5);
        } else {
            int i39 = i13 / 2;
            aXYSYCVY(aAnYcst, i39, 7);
            int i40 = 0;
            int i41 = 0;
            while (i41 < (i21 / 2) - 1) {
                for (int i42 = i39 & 1; i42 < i13; i42 += 2) {
                    int i43 = i39 - i40;
                    aAnYcst.rJCQt16(i43, i42);
                    int i44 = i39 + i40;
                    aAnYcst.rJCQt16(i44, i42);
                    aAnYcst.rJCQt16(i42, i43);
                    aAnYcst.rJCQt16(i42, i44);
                }
                i41 += 15;
                i40 += 16;
            }
        }
        MY3jR mY3jR = new MY3jR();
        mY3jR.eLbhX59K(z10);
        mY3jR.osx7Pl0E(i13);
        mY3jR.zDWsfFRp(iAbs);
        mY3jR.aXYSYCVY(iUYRSwDm3);
        mY3jR.ivfTYNl(aAnYcst);
        return mY3jR;
    }
}
