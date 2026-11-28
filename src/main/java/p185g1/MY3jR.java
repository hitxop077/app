package p185g1;

import com.google.zxing.Bv3FS;
import com.google.zxing.Gyx10a;
import com.google.zxing.NUIvmoc;
import com.google.zxing.RFQ3AA8;
import com.google.zxing.SFMiYa;
import com.google.zxing.VI3TfJlk;
import java.util.List;
import java.util.Map;
import p095d1.AAnYcst;
import p095d1.N1vNRFSd;
import p095d1.W7Cnq5;
import p216h1.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements SFMiYa {
    public static final NUIvmoc[] aXYSYCVY = new NUIvmoc[0];
    public final LNd998w eszJ2B0a = new LNd998w();

    public static AAnYcst aXYSYCVY(AAnYcst aAnYcst) throws Bv3FS {
        int[] iArrUTIfLNK0 = aAnYcst.uTIfLNK0();
        int[] iArrOsx7Pl0E = aAnYcst.osx7Pl0E();
        if (iArrUTIfLNK0 == null || iArrOsx7Pl0E == null) {
            throw Bv3FS.getNotFoundInstance();
        }
        int iELbhX59K = eLbhX59K(iArrUTIfLNK0, aAnYcst);
        int i10 = iArrUTIfLNK0[1];
        int i11 = iArrOsx7Pl0E[1];
        int i12 = iArrUTIfLNK0[0];
        int i13 = ((iArrOsx7Pl0E[0] - i12) + 1) / iELbhX59K;
        int i14 = ((i11 - i10) + 1) / iELbhX59K;
        if (i13 <= 0 || i14 <= 0) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i15 = iELbhX59K / 2;
        int i16 = i10 + i15;
        int i17 = i12 + i15;
        AAnYcst aAnYcst2 = new AAnYcst(i13, i14);
        for (int i18 = 0; i18 < i14; i18++) {
            int i19 = (i18 * iELbhX59K) + i16;
            for (int i20 = 0; i20 < i13; i20++) {
                if (aAnYcst.ivfTYNl((i20 * iELbhX59K) + i17, i19)) {
                    aAnYcst2.rJCQt16(i20, i18);
                }
            }
        }
        return aAnYcst2;
    }

    public static int eLbhX59K(int[] iArr, AAnYcst aAnYcst) throws Bv3FS {
        int iUYRSwDm = aAnYcst.uYRSwDm();
        int i10 = iArr[0];
        int i11 = iArr[1];
        while (i10 < iUYRSwDm && aAnYcst.ivfTYNl(i10, i11)) {
            i10++;
        }
        if (i10 == iUYRSwDm) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i12 = i10 - iArr[0];
        if (i12 != 0) {
            return i12;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    @Override // com.google.zxing.SFMiYa
    public VI3TfJlk eszJ2B0a(RFQ3AA8 rfq3aa8, Map map) throws com.google.zxing.LNd998w, Bv3FS {
        NUIvmoc[] nUIvmocArrAXYSYCVY;
        N1vNRFSd n1vNRFSdAXYSYCVY;
        if (map == null || !map.containsKey(com.google.zxing.N1vNRFSd.PURE_BARCODE)) {
            W7Cnq5 w7Cnq5ELbhX59K = new p247i1.MY3jR(rfq3aa8.eszJ2B0a()).eLbhX59K();
            N1vNRFSd n1vNRFSdAXYSYCVY2 = this.eszJ2B0a.aXYSYCVY(w7Cnq5ELbhX59K.eszJ2B0a());
            nUIvmocArrAXYSYCVY = w7Cnq5ELbhX59K.aXYSYCVY();
            n1vNRFSdAXYSYCVY = n1vNRFSdAXYSYCVY2;
        } else {
            n1vNRFSdAXYSYCVY = this.eszJ2B0a.aXYSYCVY(aXYSYCVY(rfq3aa8.eszJ2B0a()));
            nUIvmocArrAXYSYCVY = aXYSYCVY;
        }
        VI3TfJlk vI3TfJlk = new VI3TfJlk(n1vNRFSdAXYSYCVY.oZ7qYn(), n1vNRFSdAXYSYCVY.ivfTYNl(), nUIvmocArrAXYSYCVY, com.google.zxing.MY3jR.DATA_MATRIX);
        List listEszJ2B0a = n1vNRFSdAXYSYCVY.eszJ2B0a();
        if (listEszJ2B0a != null) {
            vI3TfJlk.oZ7qYn(Gyx10a.BYTE_SEGMENTS, listEszJ2B0a);
        }
        String strAXYSYCVY = n1vNRFSdAXYSYCVY.aXYSYCVY();
        if (strAXYSYCVY != null) {
            vI3TfJlk.oZ7qYn(Gyx10a.ERROR_CORRECTION_LEVEL, strAXYSYCVY);
        }
        return vI3TfJlk;
    }

    @Override // com.google.zxing.SFMiYa
    public void reset() {
    }
}
