package hkpzcs0s;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZKBAd {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("nm", "r", "hd");

    public static gvghbx0k.SFMiYa eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        boolean zZPJpxWz = false;
        String strUYRSwDm = null;
        ue0wz.AAnYcst aAnYcstOsx7Pl0E = null;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 1) {
                aAnYcstOsx7Pl0E = LNd998w.osx7Pl0E(rfq3aa8, hicDZW, true);
            } else if (iRtsRj != 2) {
                rfq3aa8.n84TFkA9();
            } else {
                zZPJpxWz = rfq3aa8.zPJpxWz();
            }
        }
        if (zZPJpxWz) {
            return null;
        }
        return new gvghbx0k.SFMiYa(strUYRSwDm, aAnYcstOsx7Pl0E);
    }
}
