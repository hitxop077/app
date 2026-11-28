package p185g1;

import com.google.zxing.AXWzg4r;
import com.google.zxing.MY3jR;
import com.google.zxing.W7Cnq5;
import java.util.Map;
import p277j1.Bv3FS;
import p277j1.HicDZW;
import p277j1.JQAVH;
import p277j1.Lx1jI;
import p277j1.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements AXWzg4r {
    public static p095d1.AAnYcst aXYSYCVY(A1.AAnYcst aAnYcst, int i10, int i11) {
        p095d1.AAnYcst aAnYcst2;
        int iIvfTYNl = aAnYcst.ivfTYNl();
        int iZDWsfFRp = aAnYcst.zDWsfFRp();
        int iMax = Math.max(i10, iIvfTYNl);
        int iMax2 = Math.max(i11, iZDWsfFRp);
        int iMin = Math.min(iMax / iIvfTYNl, iMax2 / iZDWsfFRp);
        int i12 = (iMax - (iIvfTYNl * iMin)) / 2;
        int i13 = (iMax2 - (iZDWsfFRp * iMin)) / 2;
        if (i11 < iZDWsfFRp || i10 < iIvfTYNl) {
            aAnYcst2 = new p095d1.AAnYcst(iIvfTYNl, iZDWsfFRp);
            i12 = 0;
            i13 = 0;
        } else {
            aAnYcst2 = new p095d1.AAnYcst(i10, i11);
        }
        aAnYcst2.aXYSYCVY();
        int i14 = 0;
        while (i14 < iZDWsfFRp) {
            int i15 = i12;
            int i16 = 0;
            while (i16 < iIvfTYNl) {
                if (aAnYcst.aXYSYCVY(i16, i14) == 1) {
                    aAnYcst2.jAM6dcNA(i15, i13, iMin, iMin);
                }
                i16++;
                i15 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return aAnYcst2;
    }

    public static p095d1.AAnYcst eLbhX59K(N1vNRFSd n1vNRFSd, Lx1jI lx1jI, int i10, int i11) {
        int iOZ7qYn = lx1jI.oZ7qYn();
        int iDUI84 = lx1jI.dUI84();
        A1.AAnYcst aAnYcst = new A1.AAnYcst(lx1jI.zPJpxWz(), lx1jI.rjljd6i());
        int i12 = 0;
        for (int i13 = 0; i13 < iDUI84; i13++) {
            if (i13 % lx1jI.ivfTYNl == 0) {
                int i14 = 0;
                for (int i15 = 0; i15 < lx1jI.zPJpxWz(); i15++) {
                    aAnYcst.dUI84(i14, i12, i15 % 2 == 0);
                    i14++;
                }
                i12++;
            }
            int i16 = 0;
            for (int i17 = 0; i17 < iOZ7qYn; i17++) {
                if (i17 % lx1jI.zDWsfFRp == 0) {
                    aAnYcst.dUI84(i16, i12, true);
                    i16++;
                }
                aAnYcst.dUI84(i16, i12, n1vNRFSd.ivfTYNl(i17, i13));
                int i18 = i16 + 1;
                int i19 = lx1jI.zDWsfFRp;
                if (i17 % i19 == i19 - 1) {
                    aAnYcst.dUI84(i18, i12, i13 % 2 == 0);
                    i16 += 2;
                } else {
                    i16 = i18;
                }
            }
            int i20 = i12 + 1;
            int i21 = lx1jI.ivfTYNl;
            if (i13 % i21 == i21 - 1) {
                int i22 = 0;
                for (int i23 = 0; i23 < lx1jI.zPJpxWz(); i23++) {
                    aAnYcst.dUI84(i22, i20, true);
                    i22++;
                }
                i12 += 2;
            } else {
                i12 = i20;
            }
        }
        return aXYSYCVY(aAnYcst, i10, i11);
    }

    @Override // com.google.zxing.AXWzg4r
    public p095d1.AAnYcst eszJ2B0a(String str, MY3jR mY3jR, int i10, int i11, Map map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (mY3jR != MY3jR.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(mY3jR)));
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i10 + 'x' + i11);
        }
        Bv3FS bv3FS = Bv3FS.FORCE_NONE;
        if (map != null) {
            Bv3FS bv3FS2 = (Bv3FS) map.get(W7Cnq5.DATA_MATRIX_SHAPE);
            if (bv3FS2 != null) {
                bv3FS = bv3FS2;
            }
            android.support.v4.media.MY3jR.eszJ2B0a(map.get(W7Cnq5.MIN_SIZE));
            android.support.v4.media.MY3jR.eszJ2B0a(map.get(W7Cnq5.MAX_SIZE));
        }
        String strAXYSYCVY = JQAVH.aXYSYCVY(str, bv3FS, null, null);
        Lx1jI lx1jIQ1ORKN = Lx1jI.q1ORKN(strAXYSYCVY.length(), bv3FS, null, null, true);
        N1vNRFSd n1vNRFSd = new N1vNRFSd(HicDZW.eLbhX59K(strAXYSYCVY, lx1jIQ1ORKN), lx1jIQ1ORKN.oZ7qYn(), lx1jIQ1ORKN.dUI84());
        n1vNRFSd.oZ7qYn();
        return eLbhX59K(n1vNRFSd, lx1jIQ1ORKN, i10, i11);
    }
}
