package hkpzcs0s;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LksRT6 {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("nm", "mm", "hd");

    public static gvghbx0k.JQAVH eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8) {
        String strUYRSwDm = null;
        boolean zZPJpxWz = false;
        gvghbx0k.JQAVH.MY3jR mY3jRForId = null;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 1) {
                mY3jRForId = gvghbx0k.JQAVH.MY3jR.forId(rfq3aa8.q1ORKN());
            } else if (iRtsRj != 2) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                zZPJpxWz = rfq3aa8.zPJpxWz();
            }
        }
        return new gvghbx0k.JQAVH(strUYRSwDm, mY3jRForId, zZPJpxWz);
    }
}
