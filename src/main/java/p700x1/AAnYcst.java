package p700x1;

import A1.RFQ3AA8;
import A1.XbU7b;
import com.google.zxing.AXWzg4r;
import com.google.zxing.MY3jR;
import com.google.zxing.W7Cnq5;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements AXWzg4r {
    public static p095d1.AAnYcst aXYSYCVY(XbU7b xbU7b, int i10, int i11, int i12) {
        A1.AAnYcst aAnYcstEszJ2B0a = xbU7b.eszJ2B0a();
        if (aAnYcstEszJ2B0a == null) {
            throw new IllegalStateException();
        }
        int iIvfTYNl = aAnYcstEszJ2B0a.ivfTYNl();
        int iZDWsfFRp = aAnYcstEszJ2B0a.zDWsfFRp();
        int i13 = i12 << 1;
        int i14 = iIvfTYNl + i13;
        int i15 = i13 + iZDWsfFRp;
        int iMax = Math.max(i10, i14);
        int iMax2 = Math.max(i11, i15);
        int iMin = Math.min(iMax / i14, iMax2 / i15);
        int i16 = (iMax - (iIvfTYNl * iMin)) / 2;
        int i17 = (iMax2 - (iZDWsfFRp * iMin)) / 2;
        p095d1.AAnYcst aAnYcst = new p095d1.AAnYcst(iMax, iMax2);
        int i18 = 0;
        while (i18 < iZDWsfFRp) {
            int i19 = 0;
            int i20 = i16;
            while (i19 < iIvfTYNl) {
                if (aAnYcstEszJ2B0a.aXYSYCVY(i19, i18) == 1) {
                    aAnYcst.jAM6dcNA(i20, i17, iMin, iMin);
                }
                i19++;
                i20 += iMin;
            }
            i18++;
            i17 += iMin;
        }
        return aAnYcst;
    }

    @Override // com.google.zxing.AXWzg4r
    public p095d1.AAnYcst eszJ2B0a(String str, MY3jR mY3jR, int i10, int i11, Map map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (mY3jR != MY3jR.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(mY3jR)));
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i10 + 'x' + i11);
        }
        p729y1.XbU7b xbU7bValueOf = p729y1.XbU7b.L;
        int i12 = 4;
        if (map != null) {
            W7Cnq5 w7Cnq5 = W7Cnq5.ERROR_CORRECTION;
            if (map.containsKey(w7Cnq5)) {
                xbU7bValueOf = p729y1.XbU7b.valueOf(map.get(w7Cnq5).toString());
            }
            W7Cnq5 w7Cnq6 = W7Cnq5.MARGIN;
            if (map.containsKey(w7Cnq6)) {
                i12 = Integer.parseInt(map.get(w7Cnq6).toString());
            }
        }
        return aXYSYCVY(RFQ3AA8.uYRSwDm(str, xbU7bValueOf, map), i10, i11, i12);
    }
}
