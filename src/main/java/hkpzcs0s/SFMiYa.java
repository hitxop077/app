package hkpzcs0s;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("fFamily", "fName", "fStyle", "ascent");

    public static h7sblt.RFQ3AA8 eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8) {
        rfq3aa8.osx7Pl0E();
        String strUYRSwDm = null;
        String strUYRSwDm2 = null;
        float fQLLw0g = 0.0f;
        String strUYRSwDm3 = null;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 1) {
                strUYRSwDm3 = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 2) {
                strUYRSwDm2 = rfq3aa8.uYRSwDm();
            } else if (iRtsRj != 3) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                fQLLw0g = (float) rfq3aa8.qLLw0g();
            }
        }
        rfq3aa8.oZ7qYn();
        return new h7sblt.RFQ3AA8(strUYRSwDm, strUYRSwDm3, strUYRSwDm2, fQLLw0g);
    }
}
