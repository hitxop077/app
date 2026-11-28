package p308k1;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.google.zxing.Gyx10a;
import com.google.zxing.LNd998w;
import com.google.zxing.N1vNRFSd;
import com.google.zxing.NUIvmoc;
import com.google.zxing.SFMiYa;
import com.google.zxing.VI3TfJlk;
import java.util.Map;
import p095d1.AAnYcst;
import p339l1.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements SFMiYa {
    public static final NUIvmoc[] aXYSYCVY = new NUIvmoc[0];
    public final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    private static AAnYcst aXYSYCVY(AAnYcst aAnYcst) throws Bv3FS {
        int[] iArrOZ7qYn = aAnYcst.oZ7qYn();
        if (iArrOZ7qYn == null) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i10 = iArrOZ7qYn[0];
        int i11 = iArrOZ7qYn[1];
        int i12 = iArrOZ7qYn[2];
        int i13 = iArrOZ7qYn[3];
        AAnYcst aAnYcst2 = new AAnYcst(30, 33);
        for (int i14 = 0; i14 < 33; i14++) {
            int i15 = (((i14 * i13) + (i13 / 2)) / 33) + i11;
            for (int i16 = 0; i16 < 30; i16++) {
                if (aAnYcst.ivfTYNl(((((i16 * i12) + (i12 / 2)) + (((i14 & 1) * i12) / 2)) / 30) + i10, i15)) {
                    aAnYcst2.rJCQt16(i16, i14);
                }
            }
        }
        return aAnYcst2;
    }

    @Override // com.google.zxing.SFMiYa
    public VI3TfJlk eszJ2B0a(com.google.zxing.RFQ3AA8 rfq3aa8, Map map) throws GU39Hcg, LNd998w, Bv3FS {
        if (map == null || !map.containsKey(N1vNRFSd.PURE_BARCODE)) {
            throw Bv3FS.getNotFoundInstance();
        }
        p095d1.N1vNRFSd n1vNRFSdAXYSYCVY = this.eszJ2B0a.aXYSYCVY(aXYSYCVY(rfq3aa8.eszJ2B0a()), map);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(n1vNRFSdAXYSYCVY.oZ7qYn(), n1vNRFSdAXYSYCVY.ivfTYNl(), aXYSYCVY, com.google.zxing.MY3jR.MAXICODE);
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
