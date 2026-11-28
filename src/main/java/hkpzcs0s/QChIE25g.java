package hkpzcs0s;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QChIE25g {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("s", "e", "o", "nm", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "hd");

    public static gvghbx0k.AXWzg4r eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        String strUYRSwDm = null;
        gvghbx0k.AXWzg4r.MY3jR mY3jRForId = null;
        ue0wz.AAnYcst aAnYcstOsx7Pl0E = null;
        ue0wz.AAnYcst aAnYcstOsx7Pl0E2 = null;
        ue0wz.AAnYcst aAnYcstOsx7Pl0E3 = null;
        boolean zZPJpxWz = false;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                aAnYcstOsx7Pl0E = LNd998w.osx7Pl0E(rfq3aa8, hicDZW, false);
            } else if (iRtsRj == 1) {
                aAnYcstOsx7Pl0E2 = LNd998w.osx7Pl0E(rfq3aa8, hicDZW, false);
            } else if (iRtsRj == 2) {
                aAnYcstOsx7Pl0E3 = LNd998w.osx7Pl0E(rfq3aa8, hicDZW, false);
            } else if (iRtsRj == 3) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 4) {
                mY3jRForId = gvghbx0k.AXWzg4r.MY3jR.forId(rfq3aa8.q1ORKN());
            } else if (iRtsRj != 5) {
                rfq3aa8.n84TFkA9();
            } else {
                zZPJpxWz = rfq3aa8.zPJpxWz();
            }
        }
        return new gvghbx0k.AXWzg4r(strUYRSwDm, mY3jRForId, aAnYcstOsx7Pl0E, aAnYcstOsx7Pl0E2, aAnYcstOsx7Pl0E3, zZPJpxWz);
    }
}
