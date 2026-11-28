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
public final class Jg4Z0Io9 {
    public final int[] eszJ2B0a = new int[4];
    public final StringBuilder aXYSYCVY = new StringBuilder();

    public static Map eLbhX59K(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(Gyx10a.class);
        enumMap.put(Gyx10a.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    public VI3TfJlk aXYSYCVY(int i10, MY3jR mY3jR, int[] iArr) throws Bv3FS {
        StringBuilder sb2 = this.aXYSYCVY;
        sb2.setLength(0);
        int iEszJ2B0a = eszJ2B0a(mY3jR, iArr, sb2);
        String string = sb2.toString();
        Map mapELbhX59K = eLbhX59K(string);
        float f10 = i10;
        VI3TfJlk vI3TfJlk = new VI3TfJlk(string, null, new NUIvmoc[]{new NUIvmoc((iArr[0] + iArr[1]) / 2.0f, f10), new NUIvmoc(iEszJ2B0a, f10)}, com.google.zxing.MY3jR.UPC_EAN_EXTENSION);
        if (mapELbhX59K != null) {
            vI3TfJlk.dUI84(mapELbhX59K);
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
        for (int i11 = 0; i11 < 2 && iUTIfLNK0 < iUYRSwDm; i11++) {
            int iRjljd6i = LksRT6.rjljd6i(mY3jR, iArr2, iUTIfLNK0, LksRT6.oZ7qYn);
            sb2.append((char) ((iRjljd6i % 10) + 48));
            for (int i12 : iArr2) {
                iUTIfLNK0 += i12;
            }
            if (iRjljd6i >= 10) {
                i10 |= 1 << (1 - i11);
            }
            if (i11 != 1) {
                iUTIfLNK0 = mY3jR.uTIfLNK0(mY3jR.zPJpxWz(iUTIfLNK0));
            }
        }
        if (sb2.length() != 2) {
            throw Bv3FS.getNotFoundInstance();
        }
        if (Integer.parseInt(sb2.toString()) % 4 == i10) {
            return iUTIfLNK0;
        }
        throw Bv3FS.getNotFoundInstance();
    }
}
