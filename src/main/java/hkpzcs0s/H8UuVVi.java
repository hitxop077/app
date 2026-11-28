package hkpzcs0s;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class H8UuVVi {
    public static gvghbx0k.HicDZW eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        rfq3aa8.osx7Pl0E();
        gvghbx0k.HicDZW.MY3jR mY3jR = null;
        ue0wz.GU39Hcg gU39HcgQLLw0g = null;
        ue0wz.LNd998w lNd998wOZ7qYn = null;
        boolean zZPJpxWz = false;
        while (rfq3aa8.rjljd6i()) {
            String strUTIfLNK0 = rfq3aa8.uTIfLNK0();
            strUTIfLNK0.getClass();
            switch (strUTIfLNK0) {
                case "o":
                    lNd998wOZ7qYn = LNd998w.oZ7qYn(rfq3aa8, hicDZW);
                    break;
                case "pt":
                    gU39HcgQLLw0g = LNd998w.qLLw0g(rfq3aa8, hicDZW);
                    break;
                case "inv":
                    zZPJpxWz = rfq3aa8.zPJpxWz();
                    break;
                case "mode":
                    String strUYRSwDm = rfq3aa8.uYRSwDm();
                    strUYRSwDm.getClass();
                    switch (strUYRSwDm) {
                        case "a":
                            mY3jR = gvghbx0k.HicDZW.MY3jR.MASK_MODE_ADD;
                            break;
                        case "i":
                            hicDZW.eszJ2B0a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            mY3jR = gvghbx0k.HicDZW.MY3jR.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            mY3jR = gvghbx0k.HicDZW.MY3jR.MASK_MODE_NONE;
                            break;
                        case "s":
                            mY3jR = gvghbx0k.HicDZW.MY3jR.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            j05nfv3.XbU7b.eLbhX59K("Unknown mask mode " + strUTIfLNK0 + ". Defaulting to Add.");
                            mY3jR = gvghbx0k.HicDZW.MY3jR.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    rfq3aa8.n84TFkA9();
                    break;
            }
        }
        rfq3aa8.oZ7qYn();
        return new gvghbx0k.HicDZW(mY3jR, gU39HcgQLLw0g, lNd998wOZ7qYn, zZPJpxWz);
    }
}
