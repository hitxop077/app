package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.google.zxing.LNd998w;
import com.google.zxing.NUIvmoc;
import com.google.zxing.VI3TfJlk;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scannpay.BR;
import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends NUIvmoc {
    public static final int[] ivfTYNl = {52, CJRConstants.REQUEST_CODE_UPI_CHANGE_PIN, 97, SDKConstants.REQUEST_CODE_UPI_ONBOARDING, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, BR.view, 42};
    public final boolean aXYSYCVY;
    public final StringBuilder eLbhX59K;
    public final boolean eszJ2B0a;
    public final int[] zDWsfFRp;

    public N1vNRFSd() {
        this(false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public static String dUI84(CharSequence charSequence) throws GU39Hcg {
        int i10;
        char c10;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt == '+' || cCharAt == '$' || cCharAt == '%' || cCharAt == '/') {
                i11++;
                char cCharAt2 = charSequence.charAt(i11);
                if (cCharAt != '$') {
                    if (cCharAt != '%') {
                        if (cCharAt != '+') {
                            if (cCharAt != '/') {
                                c10 = 0;
                            } else if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                                i10 = cCharAt2 - ' ';
                            } else {
                                if (cCharAt2 != 'Z') {
                                    throw GU39Hcg.getFormatInstance();
                                }
                                c10 = ':';
                            }
                        } else {
                            if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                                throw GU39Hcg.getFormatInstance();
                            }
                            i10 = cCharAt2 + ' ';
                        }
                    } else if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                        i10 = cCharAt2 - '&';
                    } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                        i10 = cCharAt2 - 11;
                    } else if (cCharAt2 >= 'K' && cCharAt2 <= 'O') {
                        i10 = cCharAt2 + 16;
                    } else if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                        i10 = cCharAt2 + '+';
                    } else if (cCharAt2 == 'U') {
                        c10 = 0;
                    } else if (cCharAt2 == 'V') {
                        c10 = '@';
                    } else if (cCharAt2 == 'W') {
                        c10 = '`';
                    } else {
                        if (cCharAt2 != 'X' && cCharAt2 != 'Y' && cCharAt2 != 'Z') {
                            throw GU39Hcg.getFormatInstance();
                        }
                        c10 = 127;
                    }
                    sb2.append(c10);
                } else {
                    if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                        throw GU39Hcg.getFormatInstance();
                    }
                    i10 = cCharAt2 - '@';
                }
                c10 = (char) i10;
                sb2.append(c10);
            } else {
                sb2.append(cCharAt);
            }
            i11++;
        }
        return sb2.toString();
    }

    public static int[] oZ7qYn(MY3jR mY3jR, int[] iArr) throws Bv3FS {
        int iUYRSwDm = mY3jR.uYRSwDm();
        int iZPJpxWz = mY3jR.zPJpxWz(0);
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
                    if (zPJpxWz(iArr) == 148 && mY3jR.rJCQt16(Math.max(0, i11 - ((iZPJpxWz - i11) / 2)), i11, false)) {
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

    public static char rjljd6i(int i10) throws Bv3FS {
        int i11 = 0;
        while (true) {
            int[] iArr = ivfTYNl;
            if (i11 >= iArr.length) {
                if (i10 == 148) {
                    return '*';
                }
                throw Bv3FS.getNotFoundInstance();
            }
            if (iArr[i11] == i10) {
                return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i11);
            }
            i11++;
        }
    }

    public static int zPJpxWz(int[] iArr) {
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            int i11 = IntCompanionObject.MAX_VALUE;
            for (int i12 : iArr) {
                if (i12 < i11 && i12 > i10) {
                    i11 = i12;
                }
            }
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = iArr[i16];
                if (i17 > i11) {
                    i14 |= 1 << ((length - 1) - i16);
                    i13++;
                    i15 += i17;
                }
            }
            if (i13 == 3) {
                for (int i18 = 0; i18 < length && i13 > 0; i18++) {
                    int i19 = iArr[i18];
                    if (i19 > i11) {
                        i13--;
                        if ((i19 << 1) >= i15) {
                            return -1;
                        }
                    }
                }
                return i14;
            }
            if (i13 <= 3) {
                return -1;
            }
            i10 = i11;
        }
    }

    @Override // p432o1.NUIvmoc
    public VI3TfJlk aXYSYCVY(int i10, MY3jR mY3jR, Map map) throws LNd998w, Bv3FS {
        int[] iArr = this.zDWsfFRp;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.eLbhX59K;
        sb2.setLength(0);
        int[] iArrOZ7qYn = oZ7qYn(mY3jR, iArr);
        int iZPJpxWz = mY3jR.zPJpxWz(iArrOZ7qYn[1]);
        int iUYRSwDm = mY3jR.uYRSwDm();
        while (true) {
            NUIvmoc.ivfTYNl(mY3jR, iZPJpxWz, iArr);
            int iZPJpxWz2 = zPJpxWz(iArr);
            if (iZPJpxWz2 < 0) {
                throw Bv3FS.getNotFoundInstance();
            }
            char cRjljd6i = rjljd6i(iZPJpxWz2);
            sb2.append(cRjljd6i);
            int i11 = iZPJpxWz;
            for (int i12 : iArr) {
                i11 += i12;
            }
            int iZPJpxWz3 = mY3jR.zPJpxWz(i11);
            if (cRjljd6i == '*') {
                sb2.setLength(sb2.length() - 1);
                int i13 = 0;
                for (int i14 : iArr) {
                    i13 += i14;
                }
                int i15 = (iZPJpxWz3 - iZPJpxWz) - i13;
                if (iZPJpxWz3 != iUYRSwDm && (i15 << 1) < i13) {
                    throw Bv3FS.getNotFoundInstance();
                }
                if (this.eszJ2B0a) {
                    int length = sb2.length() - 1;
                    int iIndexOf = 0;
                    for (int i16 = 0; i16 < length; i16++) {
                        iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.eLbhX59K.charAt(i16));
                    }
                    if (sb2.charAt(length) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                        throw LNd998w.getChecksumInstance();
                    }
                    sb2.setLength(length);
                }
                if (sb2.length() == 0) {
                    throw Bv3FS.getNotFoundInstance();
                }
                float f10 = i10;
                return new VI3TfJlk(this.aXYSYCVY ? dUI84(sb2) : sb2.toString(), null, new NUIvmoc[]{new NUIvmoc((iArrOZ7qYn[1] + iArrOZ7qYn[0]) / 2.0f, f10), new NUIvmoc(iZPJpxWz + (i13 / 2.0f), f10)}, com.google.zxing.MY3jR.CODE_39);
            }
            iZPJpxWz = iZPJpxWz3;
        }
    }

    public N1vNRFSd(boolean z10) {
        this(z10, false);
    }

    public N1vNRFSd(boolean z10, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = new StringBuilder(20);
        this.zDWsfFRp = new int[9];
    }
}
