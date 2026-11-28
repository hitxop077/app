package p551s1;

import com.google.zxing.Bv3FS;
import com.google.zxing.Gyx10a;
import com.google.zxing.NUIvmoc;
import com.google.zxing.RFQ3AA8;
import com.google.zxing.SFMiYa;
import com.google.zxing.VI3TfJlk;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;
import p095d1.N1vNRFSd;
import p581t1.JQAVH;
import p642v1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements SFMiYa {
    public static VI3TfJlk[] aXYSYCVY(RFQ3AA8 rfq3aa8, Map map, boolean z10) throws Bv3FS {
        ArrayList arrayList = new ArrayList();
        p642v1.AAnYcst aAnYcstELbhX59K = MY3jR.eLbhX59K(rfq3aa8, map, z10);
        for (NUIvmoc[] nUIvmocArr : aAnYcstELbhX59K.aXYSYCVY()) {
            N1vNRFSd n1vNRFSdRjljd6i = JQAVH.rjljd6i(aAnYcstELbhX59K.eszJ2B0a(), nUIvmocArr[4], nUIvmocArr[5], nUIvmocArr[6], nUIvmocArr[7], ivfTYNl(nUIvmocArr), eLbhX59K(nUIvmocArr));
            VI3TfJlk vI3TfJlk = new VI3TfJlk(n1vNRFSdRjljd6i.oZ7qYn(), n1vNRFSdRjljd6i.ivfTYNl(), nUIvmocArr, com.google.zxing.MY3jR.PDF_417);
            vI3TfJlk.oZ7qYn(Gyx10a.ERROR_CORRECTION_LEVEL, n1vNRFSdRjljd6i.aXYSYCVY());
            RFQ3AA8 rfq3aa9 = (RFQ3AA8) n1vNRFSdRjljd6i.zDWsfFRp();
            if (rfq3aa9 != null) {
                vI3TfJlk.oZ7qYn(Gyx10a.PDF417_EXTRA_METADATA, rfq3aa9);
            }
            arrayList.add(vI3TfJlk);
        }
        return (VI3TfJlk[]) arrayList.toArray(new VI3TfJlk[arrayList.size()]);
    }

    public static int eLbhX59K(NUIvmoc[] nUIvmocArr) {
        return Math.max(Math.max(zDWsfFRp(nUIvmocArr[0], nUIvmocArr[4]), (zDWsfFRp(nUIvmocArr[6], nUIvmocArr[2]) * 17) / 18), Math.max(zDWsfFRp(nUIvmocArr[1], nUIvmocArr[5]), (zDWsfFRp(nUIvmocArr[7], nUIvmocArr[3]) * 17) / 18));
    }

    public static int ivfTYNl(NUIvmoc[] nUIvmocArr) {
        return Math.min(Math.min(osx7Pl0E(nUIvmocArr[0], nUIvmocArr[4]), (osx7Pl0E(nUIvmocArr[6], nUIvmocArr[2]) * 17) / 18), Math.min(osx7Pl0E(nUIvmocArr[1], nUIvmocArr[5]), (osx7Pl0E(nUIvmocArr[7], nUIvmocArr[3]) * 17) / 18));
    }

    public static int osx7Pl0E(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2) {
        return (nUIvmoc == null || nUIvmoc2 == null) ? IntCompanionObject.MAX_VALUE : (int) Math.abs(nUIvmoc.eLbhX59K() - nUIvmoc2.eLbhX59K());
    }

    public static int zDWsfFRp(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2) {
        if (nUIvmoc == null || nUIvmoc2 == null) {
            return 0;
        }
        return (int) Math.abs(nUIvmoc.eLbhX59K() - nUIvmoc2.eLbhX59K());
    }

    @Override // com.google.zxing.SFMiYa
    public VI3TfJlk eszJ2B0a(RFQ3AA8 rfq3aa8, Map map) throws Bv3FS {
        VI3TfJlk vI3TfJlk;
        VI3TfJlk[] vI3TfJlkArrAXYSYCVY = aXYSYCVY(rfq3aa8, map, false);
        if (vI3TfJlkArrAXYSYCVY == null || vI3TfJlkArrAXYSYCVY.length == 0 || (vI3TfJlk = vI3TfJlkArrAXYSYCVY[0]) == null) {
            throw Bv3FS.getNotFoundInstance();
        }
        return vI3TfJlk;
    }

    @Override // com.google.zxing.SFMiYa
    public void reset() {
    }
}
