package hkpzcs0s;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("ty", "d");

    public static gvghbx0k.RFQ3AA8 eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        gvghbx0k.RFQ3AA8 rfq3aa8EszJ2B0a;
        String strUYRSwDm;
        byte b10 = 1;
        rfq3aa8.osx7Pl0E();
        int iQ1ORKN = 2;
        while (true) {
            rfq3aa8EszJ2B0a = null;
            if (!rfq3aa8.rjljd6i()) {
                strUYRSwDm = null;
                break;
            }
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
                break;
            }
            if (iRtsRj != 1) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                iQ1ORKN = rfq3aa8.q1ORKN();
            }
        }
        if (strUYRSwDm == null) {
            return null;
        }
        switch (strUYRSwDm.hashCode()) {
            case 3239:
                b10 = !strUYRSwDm.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                if (!strUYRSwDm.equals("fl")) {
                    b10 = -1;
                }
                break;
            case 3295:
                b10 = !strUYRSwDm.equals("gf") ? (byte) -1 : (byte) 2;
                break;
            case 3307:
                b10 = !strUYRSwDm.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b10 = !strUYRSwDm.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b10 = !strUYRSwDm.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b10 = !strUYRSwDm.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b10 = !strUYRSwDm.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b10 = !strUYRSwDm.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b10 = !strUYRSwDm.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b10 = !strUYRSwDm.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b10 = !strUYRSwDm.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b10 = !strUYRSwDm.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b10 = !strUYRSwDm.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                rfq3aa8EszJ2B0a = XbU7b.eszJ2B0a(rfq3aa8, hicDZW, iQ1ORKN);
                break;
            case 1:
                rfq3aa8EszJ2B0a = AfGFIA.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 2:
                rfq3aa8EszJ2B0a = VI3TfJlk.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 3:
                rfq3aa8EszJ2B0a = RNKsLmd.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 4:
                rfq3aa8EszJ2B0a = Gyx10a.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 5:
                rfq3aa8EszJ2B0a = LksRT6.eszJ2B0a(rfq3aa8);
                hicDZW.eszJ2B0a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                rfq3aa8EszJ2B0a = ItX6BnZf.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 7:
                rfq3aa8EszJ2B0a = ZKBAd.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 8:
                rfq3aa8EszJ2B0a = GMtmhHQ.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 9:
                rfq3aa8EszJ2B0a = I1KGSb0S.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 10:
                rfq3aa8EszJ2B0a = AliKj1I.eszJ2B0a(rfq3aa8, hicDZW, iQ1ORKN);
                break;
            case 11:
                rfq3aa8EszJ2B0a = UjGBKKw.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 12:
                rfq3aa8EszJ2B0a = QChIE25g.eszJ2B0a(rfq3aa8, hicDZW);
                break;
            case 13:
                rfq3aa8EszJ2B0a = RFQ3AA8.dUI84(rfq3aa8, hicDZW);
                break;
            default:
                j05nfv3.XbU7b.eLbhX59K("Unknown shape type " + strUYRSwDm);
                break;
        }
        while (rfq3aa8.rjljd6i()) {
            rfq3aa8.n84TFkA9();
        }
        rfq3aa8.oZ7qYn();
        return rfq3aa8EszJ2B0a;
    }
}
