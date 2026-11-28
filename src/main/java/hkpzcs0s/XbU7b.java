package hkpzcs0s;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("nm", "p", "s", "hd", "d");

    public static gvghbx0k.AAnYcst eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW, int i10) {
        boolean z10 = i10 == 3;
        boolean zZPJpxWz = false;
        String strUYRSwDm = null;
        ue0wz.U080F u080fAXYSYCVY = null;
        ue0wz.XbU7b xbU7bRjljd6i = null;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 1) {
                u080fAXYSYCVY = MY3jR.aXYSYCVY(rfq3aa8, hicDZW);
            } else if (iRtsRj == 2) {
                xbU7bRjljd6i = LNd998w.rjljd6i(rfq3aa8, hicDZW);
            } else if (iRtsRj == 3) {
                zZPJpxWz = rfq3aa8.zPJpxWz();
            } else if (iRtsRj != 4) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                z10 = rfq3aa8.q1ORKN() == 3;
            }
        }
        return new gvghbx0k.AAnYcst(strUYRSwDm, u080fAXYSYCVY, xbU7bRjljd6i, z10, zZPJpxWz);
    }
}
