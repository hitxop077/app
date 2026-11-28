package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.Gyx10a;
import com.google.zxing.NUIvmoc;
import com.google.zxing.VI3TfJlk;
import java.util.EnumMap;
import java.util.Map;
import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco {
    public static final int[] eLbhX59K = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};
    public final int[] eszJ2B0a = new int[4];
    public final StringBuilder aXYSYCVY = new StringBuilder();

    public static int eLbhX59K(int i10) throws Bv3FS {
        for (int i11 = 0; i11 < 10; i11++) {
            if (i10 == eLbhX59K[i11]) {
                return i11;
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public static String ivfTYNl(String str) {
        String str2;
        byte b10 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt != '5') {
            str2 = "";
            if (cCharAt == '9') {
                switch (str.hashCode()) {
                    case 54118329:
                        if (!str.equals("90000")) {
                            b10 = -1;
                        }
                        break;
                    case 54395376:
                        b10 = !str.equals("99990") ? (byte) -1 : (byte) 1;
                        break;
                    case 54395377:
                        b10 = !str.equals("99991") ? (byte) -1 : (byte) 2;
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                        return null;
                    case 1:
                        return "Used";
                    case 2:
                        return "0.00";
                }
            }
        } else {
            str2 = "$";
        }
        int i10 = Integer.parseInt(str.substring(1));
        String strValueOf = String.valueOf(i10 / 100);
        int i11 = i10 % 100;
        return str2 + strValueOf + '.' + (i11 < 10 ? "0".concat(String.valueOf(i11)) : String.valueOf(i11));
    }

    public static Map osx7Pl0E(String str) {
        String strIvfTYNl;
        if (str.length() != 5 || (strIvfTYNl = ivfTYNl(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(Gyx10a.class);
        enumMap.put(Gyx10a.SUGGESTED_PRICE, strIvfTYNl);
        return enumMap;
    }

    public static int zDWsfFRp(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i10 = length - 2; i10 >= 0; i10 -= 2) {
            iCharAt += charSequence.charAt(i10) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            iCharAt2 += charSequence.charAt(i11) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    public VI3TfJlk aXYSYCVY(int i10, MY3jR mY3jR, int[] iArr) throws Bv3FS {
        StringBuilder sb2 = this.aXYSYCVY;
        sb2.setLength(0);
        int iEszJ2B0a = eszJ2B0a(mY3jR, iArr, sb2);
        String string = sb2.toString();
        Map mapOsx7Pl0E = osx7Pl0E(string);
        float f10 = i10;
        VI3TfJlk vI3TfJlk = new VI3TfJlk(string, null, new NUIvmoc[]{new NUIvmoc((iArr[0] + iArr[1]) / 2.0f, f10), new NUIvmoc(iEszJ2B0a, f10)}, com.google.zxing.MY3jR.UPC_EAN_EXTENSION);
        if (mapOsx7Pl0E != null) {
            vI3TfJlk.dUI84(mapOsx7Pl0E);
        }
        return vI3TfJlk;
    }

    public final int eszJ2B0a(MY3jR mY3jR, int[] iArr, StringBuilder sb2) throws Bv3FS {
        int[] iArr2 = this.eszJ2B0a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iUYRSwDm = mY3jR.uYRSwDm();
        int iUTIfLNK0 = iArr[1];
        int i10 = 0;
        for (int i11 = 0; i11 < 5 && iUTIfLNK0 < iUYRSwDm; i11++) {
            int iRjljd6i = LksRT6.rjljd6i(mY3jR, iArr2, iUTIfLNK0, LksRT6.oZ7qYn);
            sb2.append((char) ((iRjljd6i % 10) + 48));
            for (int i12 : iArr2) {
                iUTIfLNK0 += i12;
            }
            if (iRjljd6i >= 10) {
                i10 |= 1 << (4 - i11);
            }
            if (i11 != 4) {
                iUTIfLNK0 = mY3jR.uTIfLNK0(mY3jR.zPJpxWz(iUTIfLNK0));
            }
        }
        if (sb2.length() != 5) {
            throw Bv3FS.getNotFoundInstance();
        }
        if (zDWsfFRp(sb2.toString()) == eLbhX59K(i10)) {
            return iUTIfLNK0;
        }
        throw Bv3FS.getNotFoundInstance();
    }
}
