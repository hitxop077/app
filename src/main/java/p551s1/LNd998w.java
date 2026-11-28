package p551s1;

import com.google.zxing.AXWzg4r;
import com.google.zxing.JmXmcSi;
import com.google.zxing.MY3jR;
import com.google.zxing.W7Cnq5;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import p095d1.AAnYcst;
import p671w1.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements AXWzg4r {
    public static AAnYcst aXYSYCVY(byte[][] bArr, int i10) {
        int i11 = i10 * 2;
        AAnYcst aAnYcst = new AAnYcst(bArr[0].length + i11, bArr.length + i11);
        aAnYcst.aXYSYCVY();
        int iRjljd6i = (aAnYcst.rjljd6i() - i10) - 1;
        int i12 = 0;
        while (i12 < bArr.length) {
            byte[] bArr2 = bArr[i12];
            for (int i13 = 0; i13 < bArr[0].length; i13++) {
                if (bArr2[i13] == 1) {
                    aAnYcst.rJCQt16(i13 + i10, iRjljd6i);
                }
            }
            i12++;
            iRjljd6i--;
        }
        return aAnYcst;
    }

    public static AAnYcst eLbhX59K(p671w1.LNd998w lNd998w, String str, int i10, int i11, int i12, int i13) throws JmXmcSi {
        boolean z10;
        lNd998w.ivfTYNl(str, i10);
        byte[][] bArrAXYSYCVY = lNd998w.osx7Pl0E().aXYSYCVY(1, 4);
        if ((i12 > i11) != (bArrAXYSYCVY[0].length < bArrAXYSYCVY.length)) {
            bArrAXYSYCVY = zDWsfFRp(bArrAXYSYCVY);
            z10 = true;
        } else {
            z10 = false;
        }
        int length = i11 / bArrAXYSYCVY[0].length;
        int length2 = i12 / bArrAXYSYCVY.length;
        if (length >= length2) {
            length = length2;
        }
        if (length <= 1) {
            return aXYSYCVY(bArrAXYSYCVY, i13);
        }
        byte[][] bArrAXYSYCVY2 = lNd998w.osx7Pl0E().aXYSYCVY(length, length << 2);
        if (z10) {
            bArrAXYSYCVY2 = zDWsfFRp(bArrAXYSYCVY2);
        }
        return aXYSYCVY(bArrAXYSYCVY2, i13);
    }

    public static byte[][] zDWsfFRp(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int length = (bArr.length - i10) - 1;
            for (int i11 = 0; i11 < bArr[0].length; i11++) {
                bArr2[i11][length] = bArr[i10][i11];
            }
        }
        return bArr2;
    }

    @Override // com.google.zxing.AXWzg4r
    public AAnYcst eszJ2B0a(String str, MY3jR mY3jR, int i10, int i11, Map map) {
        if (mY3jR != MY3jR.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(mY3jR)));
        }
        p671w1.LNd998w lNd998w = new p671w1.LNd998w();
        int i12 = 30;
        int i13 = 2;
        if (map != null) {
            W7Cnq5 w7Cnq5 = W7Cnq5.PDF417_COMPACT;
            if (map.containsKey(w7Cnq5)) {
                lNd998w.oZ7qYn(Boolean.valueOf(map.get(w7Cnq5).toString()).booleanValue());
            }
            W7Cnq5 w7Cnq6 = W7Cnq5.PDF417_COMPACTION;
            if (map.containsKey(w7Cnq6)) {
                lNd998w.rjljd6i(RFQ3AA8.valueOf(map.get(w7Cnq6).toString()));
            }
            W7Cnq5 w7Cnq7 = W7Cnq5.PDF417_DIMENSIONS;
            if (map.containsKey(w7Cnq7)) {
                android.support.v4.media.MY3jR.eszJ2B0a(map.get(w7Cnq7));
                throw null;
            }
            W7Cnq5 w7Cnq8 = W7Cnq5.MARGIN;
            i12 = map.containsKey(w7Cnq8) ? Integer.parseInt(map.get(w7Cnq8).toString()) : 30;
            W7Cnq5 w7Cnq9 = W7Cnq5.ERROR_CORRECTION;
            i13 = map.containsKey(w7Cnq9) ? Integer.parseInt(map.get(w7Cnq9).toString()) : 2;
            W7Cnq5 w7Cnq10 = W7Cnq5.CHARACTER_SET;
            if (map.containsKey(w7Cnq10)) {
                lNd998w.zPJpxWz(Charset.forName(map.get(w7Cnq10).toString()));
            }
        }
        return eLbhX59K(lNd998w, str, i13, i10, i11, i12);
    }
}
