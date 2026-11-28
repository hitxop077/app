package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.google.zxing.LNd998w;
import com.google.zxing.NUIvmoc;
import com.google.zxing.VI3TfJlk;
import java.util.Arrays;
import java.util.Map;
import p095d1.MY3jR;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends NUIvmoc {
    public static final char[] eLbhX59K = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();
    public static final int ivfTYNl;
    public static final int[] zDWsfFRp;
    public final StringBuilder eszJ2B0a = new StringBuilder(20);
    public final int[] aXYSYCVY = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, SFMiYa.ERROR_CODE_424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, SFMiYa.REQUEST_CODE_INSURANCE_PG, 332, 326, 300, 278, 436, 434, 428, 422, SFMiYa.ERROR_CODE_406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        zDWsfFRp = iArr;
        ivfTYNl = iArr[47];
    }

    public static void dUI84(CharSequence charSequence) throws LNd998w {
        int length = charSequence.length();
        oZ7qYn(charSequence, length - 2, 20);
        oZ7qYn(charSequence, length - 1, 15);
    }

    public static void oZ7qYn(CharSequence charSequence, int i10, int i11) throws LNd998w {
        int iIndexOf = 0;
        int i12 = 1;
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i13)) * i12;
            i12++;
            if (i12 > i11) {
                i12 = 1;
            }
        }
        if (charSequence.charAt(i10) != eLbhX59K[iIndexOf % 47]) {
            throw LNd998w.getChecksumInstance();
        }
    }

    public static int q1ORKN(int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int iRound = Math.round((iArr[i13] * 9.0f) / i10);
            if (iRound <= 0 || iRound > 4) {
                return -1;
            }
            if ((i13 & 1) == 0) {
                for (int i14 = 0; i14 < iRound; i14++) {
                    i12 = (i12 << 1) | 1;
                }
            } else {
                i12 <<= iRound;
            }
        }
        return i12;
    }

    private static char qLLw0g(int i10) throws Bv3FS {
        int i11 = 0;
        while (true) {
            int[] iArr = zDWsfFRp;
            if (i11 >= iArr.length) {
                throw Bv3FS.getNotFoundInstance();
            }
            if (iArr[i11] == i10) {
                return eLbhX59K[i11];
            }
            i11++;
        }
    }

    private static String rjljd6i(CharSequence charSequence) throws GU39Hcg {
        int i10;
        char c10;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i11 >= length - 1) {
                    throw GU39Hcg.getFormatInstance();
                }
                i11++;
                char cCharAt2 = charSequence.charAt(i11);
                switch (cCharAt) {
                    case 'a':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw GU39Hcg.getFormatInstance();
                        }
                        i10 = cCharAt2 - '@';
                        c10 = (char) i10;
                        sb2.append(c10);
                        break;
                    case 'b':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                            i10 = cCharAt2 - '&';
                        } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                            i10 = cCharAt2 - 11;
                        } else if (cCharAt2 < 'K' || cCharAt2 > 'O') {
                            if (cCharAt2 >= 'P' && cCharAt2 <= 'S') {
                                i10 = cCharAt2 + '+';
                            } else {
                                if (cCharAt2 < 'T' || cCharAt2 > 'Z') {
                                    throw GU39Hcg.getFormatInstance();
                                }
                                c10 = 127;
                            }
                            sb2.append(c10);
                        } else {
                            i10 = cCharAt2 + 16;
                        }
                        c10 = (char) i10;
                        sb2.append(c10);
                        break;
                    case 'c':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                            i10 = cCharAt2 - ' ';
                            c10 = (char) i10;
                        } else {
                            if (cCharAt2 != 'Z') {
                                throw GU39Hcg.getFormatInstance();
                            }
                            c10 = ':';
                        }
                        sb2.append(c10);
                        break;
                    case 'd':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw GU39Hcg.getFormatInstance();
                        }
                        i10 = cCharAt2 + ' ';
                        c10 = (char) i10;
                        sb2.append(c10);
                        break;
                    default:
                        c10 = 0;
                        sb2.append(c10);
                        break;
                }
            } else {
                sb2.append(cCharAt);
            }
            i11++;
        }
        return sb2.toString();
    }

    @Override // p432o1.NUIvmoc
    public VI3TfJlk aXYSYCVY(int i10, MY3jR mY3jR, Map map) throws LNd998w, Bv3FS {
        int[] iArrZPJpxWz = zPJpxWz(mY3jR);
        int iZPJpxWz = mY3jR.zPJpxWz(iArrZPJpxWz[1]);
        int iUYRSwDm = mY3jR.uYRSwDm();
        int[] iArr = this.aXYSYCVY;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.eszJ2B0a;
        sb2.setLength(0);
        while (true) {
            NUIvmoc.ivfTYNl(mY3jR, iZPJpxWz, iArr);
            int iQ1ORKN = q1ORKN(iArr);
            if (iQ1ORKN < 0) {
                throw Bv3FS.getNotFoundInstance();
            }
            char cQLLw0g = qLLw0g(iQ1ORKN);
            sb2.append(cQLLw0g);
            int i11 = iZPJpxWz;
            for (int i12 : iArr) {
                i11 += i12;
            }
            int iZPJpxWz2 = mY3jR.zPJpxWz(i11);
            if (cQLLw0g == '*') {
                sb2.deleteCharAt(sb2.length() - 1);
                int i13 = 0;
                for (int i14 : iArr) {
                    i13 += i14;
                }
                if (iZPJpxWz2 == iUYRSwDm || !mY3jR.oZ7qYn(iZPJpxWz2)) {
                    throw Bv3FS.getNotFoundInstance();
                }
                if (sb2.length() < 2) {
                    throw Bv3FS.getNotFoundInstance();
                }
                dUI84(sb2);
                sb2.setLength(sb2.length() - 2);
                float f10 = i10;
                return new VI3TfJlk(rjljd6i(sb2), null, new NUIvmoc[]{new NUIvmoc((iArrZPJpxWz[1] + iArrZPJpxWz[0]) / 2.0f, f10), new NUIvmoc(iZPJpxWz + (i13 / 2.0f), f10)}, com.google.zxing.MY3jR.CODE_93);
            }
            iZPJpxWz = iZPJpxWz2;
        }
    }

    public final int[] zPJpxWz(MY3jR mY3jR) throws Bv3FS {
        int iUYRSwDm = mY3jR.uYRSwDm();
        int iZPJpxWz = mY3jR.zPJpxWz(0);
        Arrays.fill(this.aXYSYCVY, 0);
        int[] iArr = this.aXYSYCVY;
        int length = iArr.length;
        boolean z10 = false;
        int i10 = 0;
        int i11 = iZPJpxWz;
        while (iZPJpxWz < iUYRSwDm) {
            if (mY3jR.oZ7qYn(iZPJpxWz) != z10) {
                iArr[i10] = iArr[i10] + 1;
            } else {
                if (i10 != length - 1) {
                    i10++;
                } else {
                    if (q1ORKN(iArr) == ivfTYNl) {
                        return new int[]{i11, iZPJpxWz};
                    }
                    i11 += iArr[0] + iArr[1];
                    int i12 = i10 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i12);
                    iArr[i12] = 0;
                    iArr[i10] = 0;
                    i10--;
                }
                iArr[i10] = 1;
                z10 = !z10;
            }
            iZPJpxWz++;
        }
        throw Bv3FS.getNotFoundInstance();
    }
}
