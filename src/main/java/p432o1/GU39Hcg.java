package p432o1;

import com.google.zxing.MY3jR;
import java.util.Map;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg extends O5Z56VT6 {
    public static int dUI84(String str, int i10) {
        int iIndexOf = 0;
        int i11 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i11;
            i11++;
            if (i11 > i10) {
                i11 = 1;
            }
        }
        return iIndexOf % 47;
    }

    private static void oZ7qYn(int i10, int[] iArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = 1;
            if (((1 << (8 - i11)) & i10) == 0) {
                i12 = 0;
            }
            iArr[i11] = i12;
        }
    }

    public static int osx7Pl0E(boolean[] zArr, int i10, int[] iArr) {
        int length = iArr.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i10 + 1;
            zArr[i10] = iArr[i11] != 0;
            i11++;
            i10 = i12;
        }
        return 9;
    }

    @Override // p432o1.O5Z56VT6
    public boolean[] eLbhX59K(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        int[] iArr = new int[9];
        int length2 = ((str.length() + 4) * 9) + 1;
        oZ7qYn(W7Cnq5.zDWsfFRp[47], iArr);
        boolean[] zArr = new boolean[length2];
        int iOsx7Pl0E = osx7Pl0E(zArr, 0, iArr);
        for (int i10 = 0; i10 < length; i10++) {
            oZ7qYn(W7Cnq5.zDWsfFRp["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i10))], iArr);
            iOsx7Pl0E += osx7Pl0E(zArr, iOsx7Pl0E, iArr);
        }
        int iDUI84 = dUI84(str, 20);
        int[] iArr2 = W7Cnq5.zDWsfFRp;
        oZ7qYn(iArr2[iDUI84], iArr);
        int iOsx7Pl0E2 = iOsx7Pl0E + osx7Pl0E(zArr, iOsx7Pl0E, iArr);
        oZ7qYn(iArr2[dUI84(str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iDUI84), 15)], iArr);
        int iOsx7Pl0E3 = iOsx7Pl0E2 + osx7Pl0E(zArr, iOsx7Pl0E2, iArr);
        oZ7qYn(iArr2[47], iArr);
        zArr[iOsx7Pl0E3 + osx7Pl0E(zArr, iOsx7Pl0E3, iArr)] = true;
        return zArr;
    }

    @Override // p432o1.O5Z56VT6, com.google.zxing.AXWzg4r
    public AAnYcst eszJ2B0a(String str, MY3jR mY3jR, int i10, int i11, Map map) {
        if (mY3jR == MY3jR.CODE_93) {
            return super.eszJ2B0a(str, mY3jR, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(mY3jR)));
    }
}
