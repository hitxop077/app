package p432o1;

import com.google.zxing.MY3jR;
import java.util.Map;
import kotlin.text.Typography;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends O5Z56VT6 {
    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    public static String dUI84(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == 0) {
                sb2.append("%U");
            } else if (cCharAt == ' ') {
                sb2.append(cCharAt);
            } else if (cCharAt == '@') {
                sb2.append("%V");
            } else if (cCharAt == '`') {
                sb2.append("%W");
            } else if (cCharAt == '-' || cCharAt == '.') {
                sb2.append(cCharAt);
            } else if (cCharAt <= 26) {
                sb2.append(Typography.dollar);
                sb2.append((char) (cCharAt + '@'));
            } else if (cCharAt < ' ') {
                sb2.append('%');
                sb2.append((char) (cCharAt + Typography.amp));
            } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                sb2.append('/');
                sb2.append((char) (cCharAt + ' '));
            } else if (cCharAt <= '9') {
                sb2.append(cCharAt);
            } else if (cCharAt <= '?') {
                sb2.append('%');
                sb2.append((char) (cCharAt + 11));
            } else if (cCharAt <= 'Z') {
                sb2.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb2.append('%');
                sb2.append((char) (cCharAt - 16));
            } else if (cCharAt <= 'z') {
                sb2.append('+');
                sb2.append((char) (cCharAt - ' '));
            } else {
                if (cCharAt > 127) {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i10) + "'");
                }
                sb2.append('%');
                sb2.append((char) (cCharAt - '+'));
            }
        }
        return sb2.toString();
    }

    public static void osx7Pl0E(int i10, int[] iArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = 1;
            if (((1 << (8 - i11)) & i10) != 0) {
                i12 = 2;
            }
            iArr[i11] = i12;
        }
    }

    @Override // p432o1.O5Z56VT6
    public boolean[] eLbhX59K(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        for (int i10 = 0; i10 < length; i10++) {
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i10)) < 0) {
                str = dUI84(str);
                length = str.length();
                if (length <= 80) {
                    break;
                }
                throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length + " (extended full ASCII mode)");
            }
        }
        int[] iArr = new int[9];
        int i11 = length + 25;
        for (int i12 = 0; i12 < length; i12++) {
            osx7Pl0E(N1vNRFSd.ivfTYNl["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i12))], iArr);
            for (int i13 = 0; i13 < 9; i13++) {
                i11 += iArr[i13];
            }
        }
        boolean[] zArr = new boolean[i11];
        osx7Pl0E(148, iArr);
        int iAXYSYCVY = O5Z56VT6.aXYSYCVY(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iAXYSYCVY2 = iAXYSYCVY + O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY, iArr2, false);
        for (int i14 = 0; i14 < length; i14++) {
            osx7Pl0E(N1vNRFSd.ivfTYNl["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i14))], iArr);
            int iAXYSYCVY3 = iAXYSYCVY2 + O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY2, iArr, true);
            iAXYSYCVY2 = iAXYSYCVY3 + O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY3, iArr2, false);
        }
        osx7Pl0E(148, iArr);
        O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY2, iArr, true);
        return zArr;
    }

    @Override // p432o1.O5Z56VT6, com.google.zxing.AXWzg4r
    public AAnYcst eszJ2B0a(String str, MY3jR mY3jR, int i10, int i11, Map map) {
        if (mY3jR == MY3jR.CODE_39) {
            return super.eszJ2B0a(str, mY3jR, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(String.valueOf(mY3jR)));
    }
}
