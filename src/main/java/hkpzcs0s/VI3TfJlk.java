package hkpzcs0s;

import android.graphics.Path;
import java.util.Collections;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("nm", "g", "o", "t", "s", "e", "r", "hd");
    public static final vl88n6.RFQ3AA8.MY3jR aXYSYCVY = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("p", "k");

    public static gvghbx0k.N1vNRFSd eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        ue0wz.LNd998w lNd998w = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strUYRSwDm = null;
        gvghbx0k.W7Cnq5 w7Cnq5 = null;
        ue0wz.RFQ3AA8 rfq3aa8DUI84 = null;
        ue0wz.XbU7b xbU7bRjljd6i = null;
        ue0wz.XbU7b xbU7bRjljd6i2 = null;
        boolean zZPJpxWz = false;
        while (rfq3aa8.rjljd6i()) {
            switch (rfq3aa8.rtsRj(eszJ2B0a)) {
                case 0:
                    strUYRSwDm = rfq3aa8.uYRSwDm();
                    break;
                case 1:
                    rfq3aa8.osx7Pl0E();
                    int iQ1ORKN = -1;
                    while (rfq3aa8.rjljd6i()) {
                        int iRtsRj = rfq3aa8.rtsRj(aXYSYCVY);
                        if (iRtsRj == 0) {
                            iQ1ORKN = rfq3aa8.q1ORKN();
                        } else if (iRtsRj != 1) {
                            rfq3aa8.oyaOvpOs();
                            rfq3aa8.n84TFkA9();
                        } else {
                            rfq3aa8DUI84 = LNd998w.dUI84(rfq3aa8, hicDZW, iQ1ORKN);
                        }
                    }
                    rfq3aa8.oZ7qYn();
                    break;
                case 2:
                    lNd998w = LNd998w.oZ7qYn(rfq3aa8, hicDZW);
                    break;
                case 3:
                    w7Cnq5 = rfq3aa8.q1ORKN() == 1 ? gvghbx0k.W7Cnq5.LINEAR : gvghbx0k.W7Cnq5.RADIAL;
                    break;
                case 4:
                    xbU7bRjljd6i = LNd998w.rjljd6i(rfq3aa8, hicDZW);
                    break;
                case 5:
                    xbU7bRjljd6i2 = LNd998w.rjljd6i(rfq3aa8, hicDZW);
                    break;
                case 6:
                    fillType = rfq3aa8.q1ORKN() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zZPJpxWz = rfq3aa8.zPJpxWz();
                    break;
                default:
                    rfq3aa8.oyaOvpOs();
                    rfq3aa8.n84TFkA9();
                    break;
            }
        }
        if (lNd998w == null) {
            lNd998w = new ue0wz.LNd998w(Collections.singletonList(new j87p84j.MY3jR(100)));
        }
        return new gvghbx0k.N1vNRFSd(strUYRSwDm, w7Cnq5, fillType, rfq3aa8DUI84, lNd998w, xbU7bRjljd6i, xbU7bRjljd6i2, null, null, zZPJpxWz);
    }
}
