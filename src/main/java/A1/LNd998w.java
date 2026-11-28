package A1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public static int aXYSYCVY(AAnYcst aAnYcst, boolean z10) {
        int iZDWsfFRp = z10 ? aAnYcst.zDWsfFRp() : aAnYcst.ivfTYNl();
        int iIvfTYNl = z10 ? aAnYcst.ivfTYNl() : aAnYcst.zDWsfFRp();
        byte[][] bArrELbhX59K = aAnYcst.eLbhX59K();
        int i10 = 0;
        for (int i11 = 0; i11 < iZDWsfFRp; i11++) {
            byte b10 = -1;
            int i12 = 0;
            for (int i13 = 0; i13 < iIvfTYNl; i13++) {
                byte b11 = z10 ? bArrELbhX59K[i11][i13] : bArrELbhX59K[i13][i11];
                if (b11 == b10) {
                    i12++;
                } else {
                    if (i12 >= 5) {
                        i10 += i12 - 2;
                    }
                    i12 = 1;
                    b10 = b11;
                }
            }
            if (i12 >= 5) {
                i10 += i12 - 2;
            }
        }
        return i10;
    }

    public static boolean dUI84(byte[] bArr, int i10, int i11) {
        int iMin = Math.min(i11, bArr.length);
        for (int iMax = Math.max(i10, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    public static int eLbhX59K(AAnYcst aAnYcst) {
        byte[][] bArrELbhX59K = aAnYcst.eLbhX59K();
        int iIvfTYNl = aAnYcst.ivfTYNl();
        int iZDWsfFRp = aAnYcst.zDWsfFRp();
        int i10 = 0;
        for (int i11 = 0; i11 < iZDWsfFRp - 1; i11++) {
            byte[] bArr = bArrELbhX59K[i11];
            int i12 = 0;
            while (i12 < iIvfTYNl - 1) {
                byte b10 = bArr[i12];
                int i13 = i12 + 1;
                if (b10 == bArr[i13]) {
                    byte[] bArr2 = bArrELbhX59K[i11 + 1];
                    if (b10 == bArr2[i12] && b10 == bArr2[i13]) {
                        i10++;
                    }
                }
                i12 = i13;
            }
        }
        return i10 * 3;
    }

    public static int eszJ2B0a(AAnYcst aAnYcst) {
        return aXYSYCVY(aAnYcst, true) + aXYSYCVY(aAnYcst, false);
    }

    public static int ivfTYNl(AAnYcst aAnYcst) {
        byte[][] bArrELbhX59K = aAnYcst.eLbhX59K();
        int iIvfTYNl = aAnYcst.ivfTYNl();
        int iZDWsfFRp = aAnYcst.zDWsfFRp();
        int i10 = 0;
        for (int i11 = 0; i11 < iZDWsfFRp; i11++) {
            byte[] bArr = bArrELbhX59K[i11];
            for (int i12 = 0; i12 < iIvfTYNl; i12++) {
                if (bArr[i12] == 1) {
                    i10++;
                }
            }
        }
        int iZDWsfFRp2 = aAnYcst.zDWsfFRp() * aAnYcst.ivfTYNl();
        return ((Math.abs((i10 << 1) - iZDWsfFRp2) * 10) / iZDWsfFRp2) * 10;
    }

    public static boolean oZ7qYn(byte[][] bArr, int i10, int i11, int i12) {
        int iMin = Math.min(i12, bArr.length);
        for (int iMax = Math.max(i11, 0); iMax < iMin; iMax++) {
            if (bArr[iMax][i10] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x003d A[RETURN] */
    public static boolean osx7Pl0E(int i10, int i11, int i12) {
        int i13;
        int i14;
        switch (i10) {
            case 0:
                i12 += i11;
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 1:
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 2:
                i13 = i11 % 3;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 3:
                i13 = (i12 + i11) % 3;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 4:
                i12 /= 2;
                i11 /= 3;
                i12 += i11;
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i15 = i12 * i11;
                i13 = (i15 & 1) + (i15 % 3);
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i16 = i12 * i11;
                i14 = (i16 & 1) + (i16 % 3);
                i13 = i14 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 7:
                i14 = ((i12 * i11) % 3) + ((i12 + i11) & 1);
                i13 = i14 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i10)));
        }
    }

    public static int zDWsfFRp(AAnYcst aAnYcst) {
        byte[][] bArrELbhX59K = aAnYcst.eLbhX59K();
        int iIvfTYNl = aAnYcst.ivfTYNl();
        int iZDWsfFRp = aAnYcst.zDWsfFRp();
        int i10 = 0;
        for (int i11 = 0; i11 < iZDWsfFRp; i11++) {
            for (int i12 = 0; i12 < iIvfTYNl; i12++) {
                byte[] bArr = bArrELbhX59K[i11];
                int i13 = i12 + 6;
                if (i13 < iIvfTYNl && bArr[i12] == 1 && bArr[i12 + 1] == 0 && bArr[i12 + 2] == 1 && bArr[i12 + 3] == 1 && bArr[i12 + 4] == 1 && bArr[i12 + 5] == 0 && bArr[i13] == 1 && (dUI84(bArr, i12 - 4, i12) || dUI84(bArr, i12 + 7, i12 + 11))) {
                    i10++;
                }
                int i14 = i11 + 6;
                if (i14 < iZDWsfFRp && bArrELbhX59K[i11][i12] == 1 && bArrELbhX59K[i11 + 1][i12] == 0 && bArrELbhX59K[i11 + 2][i12] == 1 && bArrELbhX59K[i11 + 3][i12] == 1 && bArrELbhX59K[i11 + 4][i12] == 1 && bArrELbhX59K[i11 + 5][i12] == 0 && bArrELbhX59K[i14][i12] == 1 && (oZ7qYn(bArrELbhX59K, i12, i11 - 4, i11) || oZ7qYn(bArrELbhX59K, i12, i11 + 7, i11 + 11))) {
                    i10++;
                }
            }
        }
        return i10 * 40;
    }
}
