package hkpzcs0s;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class UjGBKKw {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");
    public static final vl88n6.RFQ3AA8.MY3jR aXYSYCVY = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("n", "v");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    public static gvghbx0k.O5Z56VT6 eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        ArrayList arrayList = new ArrayList();
        float fQLLw0g = 0.0f;
        boolean zZPJpxWz = false;
        ue0wz.LNd998w lNd998w = null;
        gvghbx0k.O5Z56VT6.AAnYcst aAnYcst = null;
        gvghbx0k.O5Z56VT6.RFQ3AA8 rfq3aa9 = null;
        String strUYRSwDm = null;
        ue0wz.AAnYcst aAnYcst2 = null;
        ue0wz.MY3jR mY3jRELbhX59K = null;
        ue0wz.AAnYcst aAnYcstIvfTYNl = null;
        while (rfq3aa8.rjljd6i()) {
            switch (rfq3aa8.rtsRj(eszJ2B0a)) {
                case 0:
                    strUYRSwDm = rfq3aa8.uYRSwDm();
                    break;
                case 1:
                    mY3jRELbhX59K = LNd998w.eLbhX59K(rfq3aa8, hicDZW);
                    break;
                case 2:
                    aAnYcstIvfTYNl = LNd998w.ivfTYNl(rfq3aa8, hicDZW);
                    break;
                case 3:
                    lNd998w = LNd998w.oZ7qYn(rfq3aa8, hicDZW);
                    break;
                case 4:
                    aAnYcst = gvghbx0k.O5Z56VT6.AAnYcst.values()[rfq3aa8.q1ORKN() - 1];
                    break;
                case 5:
                    rfq3aa9 = gvghbx0k.O5Z56VT6.RFQ3AA8.values()[rfq3aa8.q1ORKN() - 1];
                    break;
                case 6:
                    fQLLw0g = (float) rfq3aa8.qLLw0g();
                    break;
                case 7:
                    zZPJpxWz = rfq3aa8.zPJpxWz();
                    break;
                case 8:
                    rfq3aa8.ivfTYNl();
                    while (rfq3aa8.rjljd6i()) {
                        rfq3aa8.osx7Pl0E();
                        String strUYRSwDm2 = null;
                        ue0wz.AAnYcst aAnYcstIvfTYNl2 = null;
                        while (rfq3aa8.rjljd6i()) {
                            int iRtsRj = rfq3aa8.rtsRj(aXYSYCVY);
                            if (iRtsRj == 0) {
                                strUYRSwDm2 = rfq3aa8.uYRSwDm();
                            } else if (iRtsRj != 1) {
                                rfq3aa8.oyaOvpOs();
                                rfq3aa8.n84TFkA9();
                            } else {
                                aAnYcstIvfTYNl2 = LNd998w.ivfTYNl(rfq3aa8, hicDZW);
                            }
                        }
                        rfq3aa8.oZ7qYn();
                        strUYRSwDm2.getClass();
                        switch (strUYRSwDm2) {
                            case "d":
                            case "g":
                                hicDZW.sMxPLer(true);
                                arrayList.add(aAnYcstIvfTYNl2);
                                break;
                            case "o":
                                aAnYcst2 = aAnYcstIvfTYNl2;
                                break;
                        }
                    }
                    rfq3aa8.dUI84();
                    if (arrayList.size() == 1) {
                        arrayList.add((ue0wz.AAnYcst) arrayList.get(0));
                    }
                    break;
                default:
                    rfq3aa8.n84TFkA9();
                    break;
            }
        }
        if (lNd998w == null) {
            lNd998w = new ue0wz.LNd998w(Collections.singletonList(new j87p84j.MY3jR(100)));
        }
        if (aAnYcst == null) {
            aAnYcst = gvghbx0k.O5Z56VT6.AAnYcst.BUTT;
        }
        if (rfq3aa9 == null) {
            rfq3aa9 = gvghbx0k.O5Z56VT6.RFQ3AA8.MITER;
        }
        ue0wz.AAnYcst aAnYcst3 = aAnYcst2;
        gvghbx0k.O5Z56VT6.AAnYcst aAnYcst4 = aAnYcst;
        return new gvghbx0k.O5Z56VT6(strUYRSwDm, aAnYcst3, arrayList, mY3jRELbhX59K, lNd998w, aAnYcstIvfTYNl, aAnYcst4, rfq3aa9, fQLLw0g, zZPJpxWz);
    }
}
