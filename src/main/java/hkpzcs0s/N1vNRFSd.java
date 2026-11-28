package hkpzcs0s;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("ef");
    public static final vl88n6.RFQ3AA8.MY3jR aXYSYCVY = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("ty", "v");

    public static gvghbx0k.MY3jR aXYSYCVY(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        gvghbx0k.MY3jR mY3jR = null;
        while (rfq3aa8.rjljd6i()) {
            if (rfq3aa8.rtsRj(eszJ2B0a) != 0) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                rfq3aa8.ivfTYNl();
                while (rfq3aa8.rjljd6i()) {
                    gvghbx0k.MY3jR mY3jREszJ2B0a = eszJ2B0a(rfq3aa8, hicDZW);
                    if (mY3jREszJ2B0a != null) {
                        mY3jR = mY3jREszJ2B0a;
                    }
                }
                rfq3aa8.dUI84();
            }
        }
        return mY3jR;
    }

    public static gvghbx0k.MY3jR eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        rfq3aa8.osx7Pl0E();
        gvghbx0k.MY3jR mY3jR = null;
        while (true) {
            boolean z10 = false;
            while (true) {
                if (!rfq3aa8.rjljd6i()) {
                    rfq3aa8.oZ7qYn();
                    return mY3jR;
                }
                int iRtsRj = rfq3aa8.rtsRj(aXYSYCVY);
                if (iRtsRj != 0) {
                    if (iRtsRj != 1) {
                        rfq3aa8.oyaOvpOs();
                        rfq3aa8.n84TFkA9();
                    } else if (z10) {
                        mY3jR = new gvghbx0k.MY3jR(LNd998w.ivfTYNl(rfq3aa8, hicDZW));
                    } else {
                        rfq3aa8.n84TFkA9();
                    }
                } else if (rfq3aa8.q1ORKN() == 0) {
                    z10 = true;
                }
            }
        }
    }
}
