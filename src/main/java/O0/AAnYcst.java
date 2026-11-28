package O0;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.google.zxing.Gyx10a;
import com.google.zxing.NUIvmoc;
import com.google.zxing.O5Z56VT6;
import com.google.zxing.SFMiYa;
import com.google.zxing.VI3TfJlk;
import java.util.List;
import java.util.Map;
import p095d1.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements SFMiYa {
    @Override // com.google.zxing.SFMiYa
    public VI3TfJlk eszJ2B0a(com.google.zxing.RFQ3AA8 rfq3aa8, Map map) throws GU39Hcg, Bv3FS {
        NUIvmoc[] nUIvmocArrAXYSYCVY;
        GU39Hcg gU39Hcg;
        NUIvmoc[] nUIvmocArr;
        Bv3FS bv3FS;
        NUIvmoc[] nUIvmocArr2;
        O5Z56VT6 o5z56vt6;
        Q0.MY3jR mY3jR = new Q0.MY3jR(rfq3aa8.eszJ2B0a());
        N1vNRFSd n1vNRFSdELbhX59K = null;
        try {
            MY3jR mY3jREszJ2B0a = mY3jR.eszJ2B0a(false);
            nUIvmocArrAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY();
            try {
                gU39Hcg = null;
                n1vNRFSdELbhX59K = new P0.MY3jR().eLbhX59K(mY3jREszJ2B0a);
                nUIvmocArr = nUIvmocArrAXYSYCVY;
                bv3FS = null;
            } catch (Bv3FS e10) {
                e = e10;
                NUIvmoc[] nUIvmocArr3 = nUIvmocArrAXYSYCVY;
                bv3FS = e;
                nUIvmocArr = nUIvmocArr3;
                gU39Hcg = null;
            } catch (GU39Hcg e11) {
                e = e11;
                gU39Hcg = e;
                nUIvmocArr = nUIvmocArrAXYSYCVY;
                bv3FS = null;
            }
        } catch (Bv3FS e12) {
            e = e12;
            nUIvmocArrAXYSYCVY = null;
        } catch (GU39Hcg e13) {
            e = e13;
            nUIvmocArrAXYSYCVY = null;
        }
        if (n1vNRFSdELbhX59K == null) {
            try {
                MY3jR mY3jREszJ2B0a2 = mY3jR.eszJ2B0a(true);
                NUIvmoc[] nUIvmocArrAXYSYCVY2 = mY3jREszJ2B0a2.aXYSYCVY();
                n1vNRFSdELbhX59K = new P0.MY3jR().eLbhX59K(mY3jREszJ2B0a2);
                nUIvmocArr2 = nUIvmocArrAXYSYCVY2;
            } catch (Bv3FS | GU39Hcg e14) {
                if (bv3FS != null) {
                    throw bv3FS;
                }
                if (gU39Hcg != null) {
                    throw gU39Hcg;
                }
                throw e14;
            }
        } else {
            nUIvmocArr2 = nUIvmocArr;
        }
        if (map != null && (o5z56vt6 = (O5Z56VT6) map.get(com.google.zxing.N1vNRFSd.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (NUIvmoc nUIvmoc : nUIvmocArr2) {
                o5z56vt6.eszJ2B0a(nUIvmoc);
            }
        }
        VI3TfJlk vI3TfJlk = new VI3TfJlk(n1vNRFSdELbhX59K.oZ7qYn(), n1vNRFSdELbhX59K.ivfTYNl(), n1vNRFSdELbhX59K.eLbhX59K(), nUIvmocArr2, com.google.zxing.MY3jR.AZTEC, System.currentTimeMillis());
        List listEszJ2B0a = n1vNRFSdELbhX59K.eszJ2B0a();
        if (listEszJ2B0a != null) {
            vI3TfJlk.oZ7qYn(Gyx10a.BYTE_SEGMENTS, listEszJ2B0a);
        }
        String strAXYSYCVY = n1vNRFSdELbhX59K.aXYSYCVY();
        if (strAXYSYCVY != null) {
            vI3TfJlk.oZ7qYn(Gyx10a.ERROR_CORRECTION_LEVEL, strAXYSYCVY);
        }
        return vI3TfJlk;
    }

    @Override // com.google.zxing.SFMiYa
    public void reset() {
    }
}
