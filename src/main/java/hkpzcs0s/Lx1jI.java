package hkpzcs0s;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Lx1jI {
    public ue0wz.AAnYcst aXYSYCVY;
    public ue0wz.AAnYcst eLbhX59K;
    public ue0wz.MY3jR eszJ2B0a;
    public ue0wz.AAnYcst ivfTYNl;
    public ue0wz.AAnYcst zDWsfFRp;
    public static final vl88n6.RFQ3AA8.MY3jR osx7Pl0E = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("ef");
    public static final vl88n6.RFQ3AA8.MY3jR dUI84 = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("nm", "v");

    public JQAVH aXYSYCVY(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        ue0wz.AAnYcst aAnYcst;
        ue0wz.AAnYcst aAnYcst2;
        ue0wz.AAnYcst aAnYcst3;
        ue0wz.AAnYcst aAnYcst4;
        while (rfq3aa8.rjljd6i()) {
            if (rfq3aa8.rtsRj(osx7Pl0E) != 0) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                rfq3aa8.ivfTYNl();
                while (rfq3aa8.rjljd6i()) {
                    eszJ2B0a(rfq3aa8, hicDZW);
                }
                rfq3aa8.dUI84();
            }
        }
        ue0wz.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR == null || (aAnYcst = this.aXYSYCVY) == null || (aAnYcst2 = this.eLbhX59K) == null || (aAnYcst3 = this.zDWsfFRp) == null || (aAnYcst4 = this.ivfTYNl) == null) {
            return null;
        }
        return new JQAVH(mY3jR, aAnYcst, aAnYcst2, aAnYcst3, aAnYcst4);
    }

    public final void eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        rfq3aa8.osx7Pl0E();
        String strUYRSwDm = "";
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(dUI84);
            if (iRtsRj == 0) {
                strUYRSwDm = rfq3aa8.uYRSwDm();
            } else if (iRtsRj == 1) {
                strUYRSwDm.getClass();
                switch (strUYRSwDm) {
                    case "Distance":
                        this.zDWsfFRp = LNd998w.ivfTYNl(rfq3aa8, hicDZW);
                        break;
                    case "Opacity":
                        this.aXYSYCVY = LNd998w.osx7Pl0E(rfq3aa8, hicDZW, false);
                        break;
                    case "Direction":
                        this.eLbhX59K = LNd998w.osx7Pl0E(rfq3aa8, hicDZW, false);
                        break;
                    case "Shadow Color":
                        this.eszJ2B0a = LNd998w.eLbhX59K(rfq3aa8, hicDZW);
                        break;
                    case "Softness":
                        this.ivfTYNl = LNd998w.ivfTYNl(rfq3aa8, hicDZW);
                        break;
                    default:
                        rfq3aa8.n84TFkA9();
                        break;
                }
            } else {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            }
        }
        rfq3aa8.oZ7qYn();
    }
}
