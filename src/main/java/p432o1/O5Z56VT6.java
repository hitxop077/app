package p432o1;

import com.google.zxing.AXWzg4r;
import com.google.zxing.MY3jR;
import com.google.zxing.W7Cnq5;
import java.util.Map;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class O5Z56VT6 implements AXWzg4r {
    public static int aXYSYCVY(boolean[] zArr, int i10, int[] iArr, boolean z10) {
        int i11 = 0;
        for (int i12 : iArr) {
            int i13 = 0;
            while (i13 < i12) {
                zArr[i10] = z10;
                i13++;
                i10++;
            }
            i11 += i12;
            z10 = !z10;
        }
        return i11;
    }

    public static AAnYcst ivfTYNl(boolean[] zArr, int i10, int i11, int i12) {
        int length = zArr.length;
        int i13 = i12 + length;
        int iMax = Math.max(i10, i13);
        int iMax2 = Math.max(1, i11);
        int i14 = iMax / i13;
        int i15 = (iMax - (length * i14)) / 2;
        AAnYcst aAnYcst = new AAnYcst(iMax, iMax2);
        int i16 = 0;
        while (i16 < length) {
            if (zArr[i16]) {
                aAnYcst.jAM6dcNA(i15, 0, i14, iMax2);
            }
            i16++;
            i15 += i14;
        }
        return aAnYcst;
    }

    public abstract boolean[] eLbhX59K(String str);

    @Override // com.google.zxing.AXWzg4r
    public AAnYcst eszJ2B0a(String str, MY3jR mY3jR, int i10, int i11, Map map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i10 + 'x' + i11);
        }
        int iZDWsfFRp = zDWsfFRp();
        if (map != null) {
            W7Cnq5 w7Cnq5 = W7Cnq5.MARGIN;
            if (map.containsKey(w7Cnq5)) {
                iZDWsfFRp = Integer.parseInt(map.get(w7Cnq5).toString());
            }
        }
        return ivfTYNl(eLbhX59K(str), i10, i11, iZDWsfFRp);
    }

    public int zDWsfFRp() {
        return 10;
    }
}
