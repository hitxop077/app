package hkpzcs0s;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RNKsLmd {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("nm", "hd", "it");

    public static gvghbx0k.Gyx10a eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        ArrayList arrayList = new ArrayList();
        String strUYRSwDm = null;
        boolean zZPJpxWz = false;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 1) {
                zZPJpxWz = rfq3aa8.zPJpxWz();
            } else if (iRtsRj != 2) {
                rfq3aa8.n84TFkA9();
            } else {
                rfq3aa8.ivfTYNl();
                while (rfq3aa8.rjljd6i()) {
                    gvghbx0k.RFQ3AA8 rfq3aa8EszJ2B0a = GU39Hcg.eszJ2B0a(rfq3aa8, hicDZW);
                    if (rfq3aa8EszJ2B0a != null) {
                        arrayList.add(rfq3aa8EszJ2B0a);
                    }
                }
                rfq3aa8.dUI84();
            }
        }
        return new gvghbx0k.Gyx10a(strUYRSwDm, arrayList, zZPJpxWz);
    }
}
