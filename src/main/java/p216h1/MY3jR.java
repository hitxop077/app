package p216h1;

import com.google.zxing.GU39Hcg;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public final AAnYcst aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final AAnYcst eszJ2B0a;

    public MY3jR(AAnYcst aAnYcst) throws GU39Hcg {
        int iRjljd6i = aAnYcst.rjljd6i();
        if (iRjljd6i < 8 || iRjljd6i > 144 || (iRjljd6i & 1) != 0) {
            throw GU39Hcg.getFormatInstance();
        }
        this.eLbhX59K = zPJpxWz(aAnYcst);
        AAnYcst aAnYcstEszJ2B0a = eszJ2B0a(aAnYcst);
        this.eszJ2B0a = aAnYcstEszJ2B0a;
        this.aXYSYCVY = new AAnYcst(aAnYcstEszJ2B0a.uYRSwDm(), aAnYcstEszJ2B0a.rjljd6i());
    }

    public static N1vNRFSd zPJpxWz(AAnYcst aAnYcst) {
        return N1vNRFSd.oZ7qYn(aAnYcst.rjljd6i(), aAnYcst.uYRSwDm());
    }

    public N1vNRFSd aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int dUI84(int i10, int i11) {
        int i12 = (oZ7qYn(i10 + (-3), 0, i10, i11) ? 1 : 0) << 1;
        if (oZ7qYn(i10 - 2, 0, i10, i11)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (oZ7qYn(i10 - 1, 0, i10, i11)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (oZ7qYn(0, i11 - 2, i10, i11)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        int i16 = i11 - 1;
        if (oZ7qYn(0, i16, i10, i11)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        if (oZ7qYn(1, i16, i10, i11)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        if (oZ7qYn(2, i16, i10, i11)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        return oZ7qYn(3, i16, i10, i11) ? i19 | 1 : i19;
    }

    public byte[] eLbhX59K() throws GU39Hcg {
        byte[] bArr = new byte[this.eLbhX59K.dUI84()];
        int iRjljd6i = this.eszJ2B0a.rjljd6i();
        int iUYRSwDm = this.eszJ2B0a.uYRSwDm();
        int i10 = 0;
        boolean z10 = false;
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        int i12 = 4;
        while (true) {
            if (i12 == iRjljd6i && i10 == 0 && !z10) {
                bArr[i11] = (byte) zDWsfFRp(iRjljd6i, iUYRSwDm);
                i12 -= 2;
                i10 += 2;
                i11++;
                z10 = true;
            } else {
                int i13 = iRjljd6i - 2;
                if (i12 == i13 && i10 == 0 && (iUYRSwDm & 3) != 0 && !z11) {
                    bArr[i11] = (byte) ivfTYNl(iRjljd6i, iUYRSwDm);
                    i12 -= 2;
                    i10 += 2;
                    i11++;
                    z11 = true;
                } else if (i12 == iRjljd6i + 4 && i10 == 2 && (iUYRSwDm & 7) == 0 && !z12) {
                    bArr[i11] = (byte) osx7Pl0E(iRjljd6i, iUYRSwDm);
                    i12 -= 2;
                    i10 += 2;
                    i11++;
                    z12 = true;
                } else if (i12 == i13 && i10 == 0 && (iUYRSwDm & 7) == 4 && !z13) {
                    bArr[i11] = (byte) dUI84(iRjljd6i, iUYRSwDm);
                    i12 -= 2;
                    i10 += 2;
                    i11++;
                    z13 = true;
                } else {
                    while (true) {
                        if (i12 < iRjljd6i && i10 >= 0 && !this.aXYSYCVY.ivfTYNl(i10, i12)) {
                            bArr[i11] = (byte) rjljd6i(i12, i10, iRjljd6i, iUYRSwDm);
                            i11++;
                        }
                        int i14 = i12 - 2;
                        int i15 = i10 + 2;
                        if (i14 < 0 || i15 >= iUYRSwDm) {
                            break;
                        }
                        i12 = i14;
                        i10 = i15;
                    }
                    int i16 = i12 - 1;
                    int i17 = i10 + 5;
                    while (true) {
                        if (i16 >= 0 && i17 < iUYRSwDm && !this.aXYSYCVY.ivfTYNl(i17, i16)) {
                            bArr[i11] = (byte) rjljd6i(i16, i17, iRjljd6i, iUYRSwDm);
                            i11++;
                        }
                        int i18 = i16 + 2;
                        int i19 = i17 - 2;
                        if (i18 >= iRjljd6i || i19 < 0) {
                            break;
                        }
                        i16 = i18;
                        i17 = i19;
                    }
                    i12 = i16 + 5;
                    i10 = i17 - 1;
                }
            }
            if (i12 >= iRjljd6i && i10 >= iUYRSwDm) {
                break;
            }
        }
        if (i11 == this.eLbhX59K.dUI84()) {
            return bArr;
        }
        throw GU39Hcg.getFormatInstance();
    }

    public final AAnYcst eszJ2B0a(AAnYcst aAnYcst) {
        int iOsx7Pl0E = this.eLbhX59K.osx7Pl0E();
        int iIvfTYNl = this.eLbhX59K.ivfTYNl();
        if (aAnYcst.rjljd6i() != iOsx7Pl0E) {
            throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
        }
        int iELbhX59K = this.eLbhX59K.eLbhX59K();
        int iAXYSYCVY = this.eLbhX59K.aXYSYCVY();
        int i10 = iOsx7Pl0E / iELbhX59K;
        int i11 = iIvfTYNl / iAXYSYCVY;
        AAnYcst aAnYcst2 = new AAnYcst(i11 * iAXYSYCVY, i10 * iELbhX59K);
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = i12 * iELbhX59K;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = i14 * iAXYSYCVY;
                for (int i16 = 0; i16 < iELbhX59K; i16++) {
                    int i17 = ((iELbhX59K + 2) * i12) + 1 + i16;
                    int i18 = i13 + i16;
                    for (int i19 = 0; i19 < iAXYSYCVY; i19++) {
                        if (aAnYcst.ivfTYNl(((iAXYSYCVY + 2) * i14) + 1 + i19, i17)) {
                            aAnYcst2.rJCQt16(i15 + i19, i18);
                        }
                    }
                }
            }
        }
        return aAnYcst2;
    }

    public final int ivfTYNl(int i10, int i11) {
        int i12 = (oZ7qYn(i10 + (-3), 0, i10, i11) ? 1 : 0) << 1;
        if (oZ7qYn(i10 - 2, 0, i10, i11)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (oZ7qYn(i10 - 1, 0, i10, i11)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (oZ7qYn(0, i11 - 4, i10, i11)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (oZ7qYn(0, i11 - 3, i10, i11)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (oZ7qYn(0, i11 - 2, i10, i11)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        int i18 = i11 - 1;
        if (oZ7qYn(0, i18, i10, i11)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        return oZ7qYn(1, i18, i10, i11) ? i19 | 1 : i19;
    }

    public final boolean oZ7qYn(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            i10 += i12;
            i11 += 4 - ((i12 + 4) & 7);
        }
        if (i11 < 0) {
            i11 += i13;
            i10 += 4 - ((i13 + 4) & 7);
        }
        this.aXYSYCVY.rJCQt16(i11, i10);
        return this.eszJ2B0a.ivfTYNl(i11, i10);
    }

    public final int osx7Pl0E(int i10, int i11) {
        int i12 = i10 - 1;
        int i13 = (oZ7qYn(i12, 0, i10, i11) ? 1 : 0) << 1;
        int i14 = i11 - 1;
        if (oZ7qYn(i12, i14, i10, i11)) {
            i13 |= 1;
        }
        int i15 = i13 << 1;
        int i16 = i11 - 3;
        if (oZ7qYn(0, i16, i10, i11)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        int i18 = i11 - 2;
        if (oZ7qYn(0, i18, i10, i11)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        if (oZ7qYn(0, i14, i10, i11)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        if (oZ7qYn(1, i16, i10, i11)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (oZ7qYn(1, i18, i10, i11)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        return oZ7qYn(1, i14, i10, i11) ? i22 | 1 : i22;
    }

    public final int rjljd6i(int i10, int i11, int i12, int i13) {
        int i14 = i10 - 2;
        int i15 = i11 - 2;
        int i16 = (oZ7qYn(i14, i15, i12, i13) ? 1 : 0) << 1;
        int i17 = i11 - 1;
        if (oZ7qYn(i14, i17, i12, i13)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        int i19 = i10 - 1;
        if (oZ7qYn(i19, i15, i12, i13)) {
            i18 |= 1;
        }
        int i20 = i18 << 1;
        if (oZ7qYn(i19, i17, i12, i13)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (oZ7qYn(i19, i11, i12, i13)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        if (oZ7qYn(i10, i15, i12, i13)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        if (oZ7qYn(i10, i17, i12, i13)) {
            i23 |= 1;
        }
        int i24 = i23 << 1;
        return oZ7qYn(i10, i11, i12, i13) ? i24 | 1 : i24;
    }

    public final int zDWsfFRp(int i10, int i11) {
        int i12 = i10 - 1;
        int i13 = (oZ7qYn(i12, 0, i10, i11) ? 1 : 0) << 1;
        if (oZ7qYn(i12, 1, i10, i11)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (oZ7qYn(i12, 2, i10, i11)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (oZ7qYn(0, i11 - 2, i10, i11)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        int i17 = i11 - 1;
        if (oZ7qYn(0, i17, i10, i11)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        if (oZ7qYn(1, i17, i10, i11)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        if (oZ7qYn(2, i17, i10, i11)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        return oZ7qYn(3, i17, i10, i11) ? i20 | 1 : i20;
    }
}
