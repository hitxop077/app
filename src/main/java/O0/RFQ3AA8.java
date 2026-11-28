package O0;

import com.google.zxing.AXWzg4r;
import com.google.zxing.W7Cnq5;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements AXWzg4r {
    public static p095d1.AAnYcst aXYSYCVY(String str, com.google.zxing.MY3jR mY3jR, int i10, int i11, Charset charset, int i12, int i13) {
        if (mY3jR == com.google.zxing.MY3jR.AZTEC) {
            return eLbhX59K(R0.RFQ3AA8.zDWsfFRp(str.getBytes(charset), i12, i13), i10, i11);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(mY3jR)));
    }

    public static p095d1.AAnYcst eLbhX59K(R0.MY3jR mY3jR, int i10, int i11) {
        p095d1.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a();
        if (aAnYcstEszJ2B0a == null) {
            throw new IllegalStateException();
        }
        int iUYRSwDm = aAnYcstEszJ2B0a.uYRSwDm();
        int iRjljd6i = aAnYcstEszJ2B0a.rjljd6i();
        int iMax = Math.max(i10, iUYRSwDm);
        int iMax2 = Math.max(i11, iRjljd6i);
        int iMin = Math.min(iMax / iUYRSwDm, iMax2 / iRjljd6i);
        int i12 = (iMax - (iUYRSwDm * iMin)) / 2;
        int i13 = (iMax2 - (iRjljd6i * iMin)) / 2;
        p095d1.AAnYcst aAnYcst = new p095d1.AAnYcst(iMax, iMax2);
        int i14 = 0;
        while (i14 < iRjljd6i) {
            int i15 = 0;
            int i16 = i12;
            while (i15 < iUYRSwDm) {
                if (aAnYcstEszJ2B0a.ivfTYNl(i15, i14)) {
                    aAnYcst.jAM6dcNA(i16, i13, iMin, iMin);
                }
                i15++;
                i16 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return aAnYcst;
    }

    @Override // com.google.zxing.AXWzg4r
    public p095d1.AAnYcst eszJ2B0a(String str, com.google.zxing.MY3jR mY3jR, int i10, int i11, Map map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i12 = 33;
        int i13 = 0;
        if (map != null) {
            W7Cnq5 w7Cnq5 = W7Cnq5.CHARACTER_SET;
            if (map.containsKey(w7Cnq5)) {
                charsetForName = Charset.forName(map.get(w7Cnq5).toString());
            }
            W7Cnq5 w7Cnq6 = W7Cnq5.ERROR_CORRECTION;
            i12 = map.containsKey(w7Cnq6) ? Integer.parseInt(map.get(w7Cnq6).toString()) : 33;
            W7Cnq5 w7Cnq7 = W7Cnq5.AZTEC_LAYERS;
            if (map.containsKey(w7Cnq7)) {
                i13 = Integer.parseInt(map.get(w7Cnq7).toString());
            }
        }
        return aXYSYCVY(str, mY3jR, i10, i11, charsetForName, i12, i13);
    }
}
