package hkpzcs0s;

import android.graphics.Path;
import java.util.Collections;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AfGFIA {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("nm", "c", "o", "fillEnabled", "r", "hd");

    public static gvghbx0k.VI3TfJlk eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        ue0wz.LNd998w lNd998w = null;
        String strUYRSwDm = null;
        ue0wz.MY3jR mY3jRELbhX59K = null;
        boolean zZPJpxWz = false;
        boolean zZPJpxWz2 = false;
        int iQ1ORKN = 1;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 1) {
                mY3jRELbhX59K = LNd998w.eLbhX59K(rfq3aa8, hicDZW);
            } else if (iRtsRj == 2) {
                lNd998w = LNd998w.oZ7qYn(rfq3aa8, hicDZW);
            } else if (iRtsRj == 3) {
                zZPJpxWz = rfq3aa8.zPJpxWz();
            } else if (iRtsRj == 4) {
                iQ1ORKN = rfq3aa8.q1ORKN();
            } else if (iRtsRj != 5) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                zZPJpxWz2 = rfq3aa8.zPJpxWz();
            }
        }
        if (lNd998w == null) {
            lNd998w = new ue0wz.LNd998w(Collections.singletonList(new j87p84j.MY3jR(100)));
        }
        return new gvghbx0k.VI3TfJlk(strUYRSwDm, zZPJpxWz, iQ1ORKN == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, mY3jRELbhX59K, lNd998w, zZPJpxWz2);
    }
}
