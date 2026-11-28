package p432o1;

import com.google.zxing.MY3jR;
import java.util.Map;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F extends O5Z56VT6 {
    public static final int[] eszJ2B0a = {1, 1, 1, 1};
    public static final int[] aXYSYCVY = {3, 1, 1};
    public static final int[][] eLbhX59K = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // p432o1.O5Z56VT6
    public boolean[] eLbhX59K(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iAXYSYCVY = O5Z56VT6.aXYSYCVY(zArr, 0, eszJ2B0a, true);
        for (int i10 = 0; i10 < length; i10 += 2) {
            int iDigit = Character.digit(str.charAt(i10), 10);
            int iDigit2 = Character.digit(str.charAt(i10 + 1), 10);
            int[] iArr = new int[10];
            for (int i11 = 0; i11 < 5; i11++) {
                int i12 = i11 * 2;
                int[][] iArr2 = eLbhX59K;
                iArr[i12] = iArr2[iDigit][i11];
                iArr[i12 + 1] = iArr2[iDigit2][i11];
            }
            iAXYSYCVY += O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY, iArr, true);
        }
        O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY, aXYSYCVY, true);
        return zArr;
    }

    @Override // p432o1.O5Z56VT6, com.google.zxing.AXWzg4r
    public AAnYcst eszJ2B0a(String str, MY3jR mY3jR, int i10, int i11, Map map) {
        if (mY3jR == MY3jR.ITF) {
            return super.eszJ2B0a(str, mY3jR, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got ".concat(String.valueOf(mY3jR)));
    }
}
