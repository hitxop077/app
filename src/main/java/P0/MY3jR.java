package P0;

import Ac.RFQ3AA8;
import com.google.zxing.GU39Hcg;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.Arrays;
import ku.XbU7b;
import p155f1.N1vNRFSd;
import p176fn.XDu.zkhTrzmEWKTQ;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public O0.MY3jR eszJ2B0a;
    public static final String[] aXYSYCVY = {"CTRL_PS", " ", PaymentBankConstants.EXTRA_ALL_SLFD, "B", SFMiYa.CREDIT_BANK, SFMiYa.DEBIT_BANK, "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] eLbhX59K = {"CTRL_PS", " ", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", SFMiYa.CHANNELS_MERCHANT_TYPE, "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] zDWsfFRp = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", zkhTrzmEWKTQ.ckHYyMTBRbGaa, "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};
    public static final String[] ivfTYNl = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", RFQ3AA8.GTM_LABEL_PERCENTAGE, "&", "'", "(", ")", XbU7b.ANY_MARKER, XbU7b.ANY_NON_NULL_MARKER, ",", RFQ3AA8.GTM_CONSTANTS_SEPERATER, ".", "/", SFMiYa.COLON, ";", "<", SFMiYa.EQUAL_TO, ">", "?", "[", "]", "{", "}", "CTRL_UL"};
    public static final String[] osx7Pl0E = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* JADX INFO: renamed from: P0.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class C0152MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[AAnYcst.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[AAnYcst.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[AAnYcst.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[AAnYcst.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[AAnYcst.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static AAnYcst dUI84(char c10) {
        if (c10 == 'B') {
            return AAnYcst.BINARY;
        }
        if (c10 == 'D') {
            return AAnYcst.DIGIT;
        }
        if (c10 == 'P') {
            return AAnYcst.PUNCT;
        }
        if (c10 != 'L') {
            return c10 != 'M' ? AAnYcst.UPPER : AAnYcst.MIXED;
        }
        return AAnYcst.LOWER;
    }

    public static byte[] eszJ2B0a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = oZ7qYn(zArr, i10 << 3);
        }
        return bArr;
    }

    public static String ivfTYNl(AAnYcst aAnYcst, int i10) {
        int i11 = C0152MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i11 == 1) {
            return aXYSYCVY[i10];
        }
        if (i11 == 2) {
            return eLbhX59K[i10];
        }
        if (i11 == 3) {
            return zDWsfFRp[i10];
        }
        if (i11 == 4) {
            return ivfTYNl[i10];
        }
        if (i11 == 5) {
            return osx7Pl0E[i10];
        }
        throw new IllegalStateException("Bad table");
    }

    public static byte oZ7qYn(boolean[] zArr, int i10) {
        int length = zArr.length - i10;
        return (byte) (length >= 8 ? rjljd6i(zArr, i10, 8) : rjljd6i(zArr, i10, length) << (8 - length));
    }

    public static String osx7Pl0E(boolean[] zArr) {
        int length = zArr.length;
        AAnYcst aAnYcst = AAnYcst.UPPER;
        StringBuilder sb2 = new StringBuilder(20);
        AAnYcst aAnYcstDUI84 = aAnYcst;
        int i10 = 0;
        while (i10 < length) {
            if (aAnYcst != AAnYcst.BINARY) {
                int i11 = aAnYcst == AAnYcst.DIGIT ? 4 : 5;
                if (length - i10 < i11) {
                    break;
                }
                int iRjljd6i = rjljd6i(zArr, i10, i11);
                i10 += i11;
                String strIvfTYNl = ivfTYNl(aAnYcst, iRjljd6i);
                if (strIvfTYNl.startsWith("CTRL_")) {
                    aAnYcstDUI84 = dUI84(strIvfTYNl.charAt(5));
                    if (strIvfTYNl.charAt(6) != 'L') {
                        aAnYcstDUI84 = aAnYcst;
                        aAnYcst = aAnYcstDUI84;
                    }
                } else {
                    sb2.append(strIvfTYNl);
                }
                aAnYcst = aAnYcstDUI84;
            } else {
                if (length - i10 < 5) {
                    break;
                }
                int iRjljd6i2 = rjljd6i(zArr, i10, 5);
                int i12 = i10 + 5;
                if (iRjljd6i2 == 0) {
                    if (length - i12 < 11) {
                        break;
                    }
                    iRjljd6i2 = rjljd6i(zArr, i12, 11) + 31;
                    i12 = i10 + 16;
                }
                int i13 = 0;
                while (true) {
                    if (i13 >= iRjljd6i2) {
                        i10 = i12;
                        break;
                    }
                    if (length - i12 < 8) {
                        i10 = length;
                        break;
                    }
                    sb2.append((char) rjljd6i(zArr, i12, 8));
                    i12 += 8;
                    i13++;
                }
                aAnYcst = aAnYcstDUI84;
            }
        }
        return sb2.toString();
    }

    public static int rjljd6i(boolean[] zArr, int i10, int i11) {
        int i12 = 0;
        for (int i13 = i10; i13 < i10 + i11; i13++) {
            i12 <<= 1;
            if (zArr[i13]) {
                i12 |= 1;
            }
        }
        return i12;
    }

    public static int zPJpxWz(int i10, boolean z10) {
        return ((z10 ? 88 : 112) + (i10 << 4)) * i10;
    }

    public final boolean[] aXYSYCVY(boolean[] zArr) throws GU39Hcg {
        int i10;
        p155f1.MY3jR mY3jR;
        if (this.eszJ2B0a.zDWsfFRp() <= 2) {
            mY3jR = p155f1.MY3jR.zPJpxWz;
            i10 = 6;
        } else {
            i10 = 8;
            if (this.eszJ2B0a.zDWsfFRp() <= 8) {
                mY3jR = p155f1.MY3jR.uYRSwDm;
            } else if (this.eszJ2B0a.zDWsfFRp() <= 22) {
                mY3jR = p155f1.MY3jR.rjljd6i;
                i10 = 10;
            } else {
                mY3jR = p155f1.MY3jR.oZ7qYn;
                i10 = 12;
            }
        }
        int iELbhX59K = this.eszJ2B0a.eLbhX59K();
        int length = zArr.length / i10;
        if (length < iELbhX59K) {
            throw GU39Hcg.getFormatInstance();
        }
        int length2 = zArr.length % i10;
        int[] iArr = new int[length];
        int i11 = 0;
        while (i11 < length) {
            iArr[i11] = rjljd6i(zArr, length2, i10);
            i11++;
            length2 += i10;
        }
        try {
            new p155f1.RFQ3AA8(mY3jR).eszJ2B0a(iArr, length - iELbhX59K);
            int i12 = 1 << i10;
            int i13 = i12 - 1;
            int i14 = 0;
            for (int i15 = 0; i15 < iELbhX59K; i15++) {
                int i16 = iArr[i15];
                if (i16 == 0 || i16 == i13) {
                    throw GU39Hcg.getFormatInstance();
                }
                if (i16 == 1 || i16 == i12 - 2) {
                    i14++;
                }
            }
            boolean[] zArr2 = new boolean[(iELbhX59K * i10) - i14];
            int i17 = 0;
            for (int i18 = 0; i18 < iELbhX59K; i18++) {
                int i19 = iArr[i18];
                if (i19 == 1 || i19 == i12 - 2) {
                    Arrays.fill(zArr2, i17, (i17 + i10) - 1, i19 > 1);
                    i17 += i10 - 1;
                } else {
                    int i20 = i10 - 1;
                    while (i20 >= 0) {
                        int i21 = i17 + 1;
                        zArr2[i17] = ((1 << i20) & i19) != 0;
                        i20--;
                        i17 = i21;
                    }
                }
            }
            return zArr2;
        } catch (N1vNRFSd e10) {
            throw GU39Hcg.getFormatInstance(e10);
        }
    }

    public p095d1.N1vNRFSd eLbhX59K(O0.MY3jR mY3jR) throws GU39Hcg {
        this.eszJ2B0a = mY3jR;
        boolean[] zArrAXYSYCVY = aXYSYCVY(zDWsfFRp(mY3jR.eszJ2B0a()));
        p095d1.N1vNRFSd n1vNRFSd = new p095d1.N1vNRFSd(eszJ2B0a(zArrAXYSYCVY), osx7Pl0E(zArrAXYSYCVY), null, null);
        n1vNRFSd.q1ORKN(zArrAXYSYCVY.length);
        return n1vNRFSd;
    }

    public final boolean[] zDWsfFRp(p095d1.AAnYcst aAnYcst) {
        boolean zIvfTYNl = this.eszJ2B0a.ivfTYNl();
        int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        int i10 = (zIvfTYNl ? 11 : 14) + (iZDWsfFRp << 2);
        int[] iArr = new int[i10];
        boolean[] zArr = new boolean[zPJpxWz(iZDWsfFRp, zIvfTYNl)];
        int i11 = 2;
        if (zIvfTYNl) {
            for (int i12 = 0; i12 < i10; i12++) {
                iArr[i12] = i12;
            }
        } else {
            int i13 = i10 / 2;
            int i14 = ((i10 + 1) + (((i13 - 1) / 15) * 2)) / 2;
            for (int i15 = 0; i15 < i13; i15++) {
                int i16 = (i15 / 15) + i15;
                iArr[(i13 - i15) - 1] = (i14 - i16) - 1;
                iArr[i13 + i15] = i16 + i14 + 1;
            }
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < iZDWsfFRp) {
            int i19 = ((iZDWsfFRp - i17) << i11) + (zIvfTYNl ? 9 : 12);
            int i20 = i17 << 1;
            int i21 = (i10 - 1) - i20;
            int i22 = 0;
            while (i22 < i19) {
                int i23 = i22 << 1;
                int i24 = 0;
                while (i24 < i11) {
                    int i25 = i20 + i24;
                    int i26 = i20 + i22;
                    zArr[i18 + i23 + i24] = aAnYcst.ivfTYNl(iArr[i25], iArr[i26]);
                    int i27 = i21 - i24;
                    zArr[(i19 * 2) + i18 + i23 + i24] = aAnYcst.ivfTYNl(iArr[i26], iArr[i27]);
                    int i28 = iArr[i27];
                    int i29 = i21 - i22;
                    zArr[(i19 * 4) + i18 + i23 + i24] = aAnYcst.ivfTYNl(i28, iArr[i29]);
                    zArr[(i19 * 6) + i18 + i23 + i24] = aAnYcst.ivfTYNl(iArr[i29], iArr[i25]);
                    i24++;
                    i11 = 2;
                }
                i22++;
                i11 = 2;
            }
            i18 += i19 << 3;
            i17++;
            i11 = 2;
        }
        return zArr;
    }
}
