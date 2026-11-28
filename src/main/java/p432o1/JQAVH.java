package p432o1;

import com.google.zxing.GU39Hcg;
import com.google.zxing.MY3jR;
import java.util.Map;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends RkdvoZ {
    @Override // p432o1.O5Z56VT6
    public boolean[] eLbhX59K(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + LksRT6.rJCQt16(str);
            } catch (GU39Hcg e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 13) {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
            }
            try {
                if (!LksRT6.oZ7qYn(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (GU39Hcg unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        int i10 = HicDZW.zPJpxWz[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iAXYSYCVY = O5Z56VT6.aXYSYCVY(zArr, 0, LksRT6.zDWsfFRp, true);
        for (int i11 = 1; i11 <= 6; i11++) {
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (((i10 >> (6 - i11)) & 1) == 1) {
                iDigit += 10;
            }
            iAXYSYCVY += O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY, LksRT6.oZ7qYn[iDigit], false);
        }
        int iAXYSYCVY2 = iAXYSYCVY + O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY, LksRT6.ivfTYNl, false);
        for (int i12 = 7; i12 <= 12; i12++) {
            iAXYSYCVY2 += O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY2, LksRT6.dUI84[Character.digit(str.charAt(i12), 10)], true);
        }
        O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY2, LksRT6.zDWsfFRp, true);
        return zArr;
    }

    @Override // p432o1.O5Z56VT6, com.google.zxing.AXWzg4r
    public AAnYcst eszJ2B0a(String str, MY3jR mY3jR, int i10, int i11, Map map) {
        if (mY3jR == MY3jR.EAN_13) {
            return super.eszJ2B0a(str, mY3jR, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(mY3jR)));
    }
}
