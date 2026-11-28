package hkpzcs0s;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VVpVRy {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("ch", "size", "w", "style", "fFamily", "data");
    public static final vl88n6.RFQ3AA8.MY3jR aXYSYCVY = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("shapes");

    public static h7sblt.LNd998w eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        ArrayList arrayList = new ArrayList();
        rfq3aa8.osx7Pl0E();
        double dQLLw0g = 0.0d;
        String strUYRSwDm = null;
        String strUYRSwDm2 = null;
        char cCharAt = 0;
        double dQLLw0g2 = 0.0d;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                cCharAt = rfq3aa8.uYRSwDm().charAt(0);
            } else if (iRtsRj == 1) {
                dQLLw0g2 = rfq3aa8.qLLw0g();
            } else if (iRtsRj == 2) {
                dQLLw0g = rfq3aa8.qLLw0g();
            } else if (iRtsRj == 3) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 4) {
                strUYRSwDm2 = rfq3aa8.uYRSwDm();
            } else if (iRtsRj != 5) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                rfq3aa8.osx7Pl0E();
                while (rfq3aa8.rjljd6i()) {
                    if (rfq3aa8.rtsRj(aXYSYCVY) != 0) {
                        rfq3aa8.oyaOvpOs();
                        rfq3aa8.n84TFkA9();
                    } else {
                        rfq3aa8.ivfTYNl();
                        while (rfq3aa8.rjljd6i()) {
                            arrayList.add((gvghbx0k.Gyx10a) GU39Hcg.eszJ2B0a(rfq3aa8, hicDZW));
                        }
                        rfq3aa8.dUI84();
                    }
                }
                rfq3aa8.oZ7qYn();
            }
        }
        rfq3aa8.oZ7qYn();
        return new h7sblt.LNd998w(arrayList, cCharAt, dQLLw0g2, dQLLw0g, strUYRSwDm, strUYRSwDm2);
    }
}
