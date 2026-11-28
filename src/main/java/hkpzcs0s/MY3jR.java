package hkpzcs0s;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("k", "x", "y");

    public static ue0wz.U080F aXYSYCVY(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        rfq3aa8.osx7Pl0E();
        ue0wz.N1vNRFSd n1vNRFSdEszJ2B0a = null;
        ue0wz.AAnYcst aAnYcstIvfTYNl = null;
        boolean z10 = false;
        ue0wz.AAnYcst aAnYcstIvfTYNl2 = null;
        while (rfq3aa8.rJCQt16() != vl88n6.RFQ3AA8.AAnYcst.END_OBJECT) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                n1vNRFSdEszJ2B0a = eszJ2B0a(rfq3aa8, hicDZW);
            } else if (iRtsRj != 1) {
                if (iRtsRj != 2) {
                    rfq3aa8.oyaOvpOs();
                    rfq3aa8.n84TFkA9();
                } else if (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.STRING) {
                    rfq3aa8.n84TFkA9();
                    z10 = true;
                } else {
                    aAnYcstIvfTYNl = LNd998w.ivfTYNl(rfq3aa8, hicDZW);
                }
            } else if (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.STRING) {
                rfq3aa8.n84TFkA9();
                z10 = true;
            } else {
                aAnYcstIvfTYNl2 = LNd998w.ivfTYNl(rfq3aa8, hicDZW);
            }
        }
        rfq3aa8.oZ7qYn();
        if (z10) {
            hicDZW.eszJ2B0a("Lottie doesn't support expressions.");
        }
        return n1vNRFSdEszJ2B0a != null ? n1vNRFSdEszJ2B0a : new ue0wz.HicDZW(aAnYcstIvfTYNl2, aAnYcstIvfTYNl);
    }

    public static ue0wz.N1vNRFSd eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        ArrayList arrayList = new ArrayList();
        if (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.BEGIN_ARRAY) {
            rfq3aa8.ivfTYNl();
            while (rfq3aa8.rjljd6i()) {
                arrayList.add(RkdvoZ.eszJ2B0a(rfq3aa8, hicDZW));
            }
            rfq3aa8.dUI84();
            JmXmcSi.aXYSYCVY(arrayList);
        } else {
            arrayList.add(new j87p84j.MY3jR(O5Z56VT6.ivfTYNl(rfq3aa8, j05nfv3.Bv3FS.ivfTYNl())));
        }
        return new ue0wz.N1vNRFSd(arrayList);
    }
}
