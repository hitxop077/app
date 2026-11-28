package p700x1;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.google.zxing.Gyx10a;
import com.google.zxing.LNd998w;
import com.google.zxing.NUIvmoc;
import com.google.zxing.RFQ3AA8;
import com.google.zxing.SFMiYa;
import com.google.zxing.VI3TfJlk;
import java.util.List;
import java.util.Map;
import p095d1.AAnYcst;
import p095d1.W7Cnq5;
import p729y1.HicDZW;
import p729y1.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements SFMiYa {
    public static final NUIvmoc[] aXYSYCVY = new NUIvmoc[0];
    public final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    private static AAnYcst aXYSYCVY(AAnYcst aAnYcst) throws Bv3FS {
        int[] iArrUTIfLNK0 = aAnYcst.uTIfLNK0();
        int[] iArrOsx7Pl0E = aAnYcst.osx7Pl0E();
        if (iArrUTIfLNK0 == null || iArrOsx7Pl0E == null) {
            throw Bv3FS.getNotFoundInstance();
        }
        float fZDWsfFRp = zDWsfFRp(iArrUTIfLNK0, aAnYcst);
        int i10 = iArrUTIfLNK0[1];
        int i11 = iArrOsx7Pl0E[1];
        int i12 = iArrUTIfLNK0[0];
        int i13 = iArrOsx7Pl0E[0];
        if (i12 >= i13 || i10 >= i11) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i14 = i11 - i10;
        if (i14 != i13 - i12 && (i13 = i12 + i14) >= aAnYcst.uYRSwDm()) {
            throw Bv3FS.getNotFoundInstance();
        }
        int iRound = Math.round(((i13 - i12) + 1) / fZDWsfFRp);
        int iRound2 = Math.round((i14 + 1) / fZDWsfFRp);
        if (iRound <= 0 || iRound2 <= 0) {
            throw Bv3FS.getNotFoundInstance();
        }
        if (iRound2 != iRound) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i15 = (int) (fZDWsfFRp / 2.0f);
        int i16 = i10 + i15;
        int i17 = i12 + i15;
        int i18 = (((int) ((iRound - 1) * fZDWsfFRp)) + i17) - i13;
        if (i18 > 0) {
            if (i18 > i15) {
                throw Bv3FS.getNotFoundInstance();
            }
            i17 -= i18;
        }
        int i19 = (((int) ((iRound2 - 1) * fZDWsfFRp)) + i16) - i11;
        if (i19 > 0) {
            if (i19 > i15) {
                throw Bv3FS.getNotFoundInstance();
            }
            i16 -= i19;
        }
        AAnYcst aAnYcst2 = new AAnYcst(iRound, iRound2);
        for (int i20 = 0; i20 < iRound2; i20++) {
            int i21 = ((int) (i20 * fZDWsfFRp)) + i16;
            for (int i22 = 0; i22 < iRound; i22++) {
                if (aAnYcst.ivfTYNl(((int) (i22 * fZDWsfFRp)) + i17, i21)) {
                    aAnYcst2.rJCQt16(i22, i20);
                }
            }
        }
        return aAnYcst2;
    }

    public static float zDWsfFRp(int[] iArr, AAnYcst aAnYcst) throws Bv3FS {
        int iRjljd6i = aAnYcst.rjljd6i();
        int iUYRSwDm = aAnYcst.uYRSwDm();
        int i10 = iArr[0];
        boolean z10 = true;
        int i11 = iArr[1];
        int i12 = 0;
        while (i10 < iUYRSwDm && i11 < iRjljd6i) {
            if (z10 != aAnYcst.ivfTYNl(i10, i11)) {
                i12++;
                if (i12 == 5) {
                    break;
                }
                z10 = !z10;
            }
            i10++;
            i11++;
        }
        if (i10 == iUYRSwDm || i11 == iRjljd6i) {
            throw Bv3FS.getNotFoundInstance();
        }
        return (i10 - iArr[0]) / 7.0f;
    }

    public final N1vNRFSd eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // com.google.zxing.SFMiYa
    public final VI3TfJlk eszJ2B0a(RFQ3AA8 rfq3aa8, Map map) throws GU39Hcg, LNd998w, Bv3FS {
        NUIvmoc[] nUIvmocArrAXYSYCVY;
        p095d1.N1vNRFSd n1vNRFSdAXYSYCVY;
        if (map == null || !map.containsKey(com.google.zxing.N1vNRFSd.PURE_BARCODE)) {
            W7Cnq5 w7Cnq5IvfTYNl = new p758z1.RFQ3AA8(rfq3aa8.eszJ2B0a()).ivfTYNl(map);
            p095d1.N1vNRFSd n1vNRFSdAXYSYCVY2 = this.eszJ2B0a.aXYSYCVY(w7Cnq5IvfTYNl.eszJ2B0a(), map);
            nUIvmocArrAXYSYCVY = w7Cnq5IvfTYNl.aXYSYCVY();
            n1vNRFSdAXYSYCVY = n1vNRFSdAXYSYCVY2;
        } else {
            n1vNRFSdAXYSYCVY = this.eszJ2B0a.aXYSYCVY(aXYSYCVY(rfq3aa8.eszJ2B0a()), map);
            nUIvmocArrAXYSYCVY = aXYSYCVY;
        }
        if (n1vNRFSdAXYSYCVY.zDWsfFRp() instanceof HicDZW) {
            ((HicDZW) n1vNRFSdAXYSYCVY.zDWsfFRp()).eszJ2B0a(nUIvmocArrAXYSYCVY);
        }
        VI3TfJlk vI3TfJlk = new VI3TfJlk(n1vNRFSdAXYSYCVY.oZ7qYn(), n1vNRFSdAXYSYCVY.ivfTYNl(), nUIvmocArrAXYSYCVY, com.google.zxing.MY3jR.QR_CODE);
        List listEszJ2B0a = n1vNRFSdAXYSYCVY.eszJ2B0a();
        if (listEszJ2B0a != null) {
            vI3TfJlk.oZ7qYn(Gyx10a.BYTE_SEGMENTS, listEszJ2B0a);
        }
        String strAXYSYCVY = n1vNRFSdAXYSYCVY.aXYSYCVY();
        if (strAXYSYCVY != null) {
            vI3TfJlk.oZ7qYn(Gyx10a.ERROR_CORRECTION_LEVEL, strAXYSYCVY);
        }
        if (n1vNRFSdAXYSYCVY.rjljd6i()) {
            vI3TfJlk.oZ7qYn(Gyx10a.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(n1vNRFSdAXYSYCVY.dUI84()));
            vI3TfJlk.oZ7qYn(Gyx10a.STRUCTURED_APPEND_PARITY, Integer.valueOf(n1vNRFSdAXYSYCVY.osx7Pl0E()));
        }
        return vI3TfJlk;
    }

    @Override // com.google.zxing.SFMiYa
    public void reset() {
    }
}
