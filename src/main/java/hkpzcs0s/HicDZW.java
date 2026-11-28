package hkpzcs0s;

import android.graphics.PointF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW implements UvR31Td {
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static final vl88n6.RFQ3AA8.MY3jR aXYSYCVY = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // hkpzcs0s.UvR31Td
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public h7sblt.AAnYcst eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        h7sblt.AAnYcst.MY3jR mY3jR = h7sblt.AAnYcst.MY3jR.CENTER;
        rfq3aa8.osx7Pl0E();
        h7sblt.AAnYcst.MY3jR mY3jR2 = mY3jR;
        String strUYRSwDm = null;
        String strUYRSwDm2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fQLLw0g = 0.0f;
        float fQLLw0g2 = 0.0f;
        float fQLLw0g3 = 0.0f;
        float fQLLw0g4 = 0.0f;
        int iQ1ORKN = 0;
        int iZDWsfFRp = 0;
        int iZDWsfFRp2 = 0;
        boolean zZPJpxWz = true;
        while (rfq3aa8.rjljd6i()) {
            switch (rfq3aa8.rtsRj(aXYSYCVY)) {
                case 0:
                    strUYRSwDm = rfq3aa8.uYRSwDm();
                    break;
                case 1:
                    strUYRSwDm2 = rfq3aa8.uYRSwDm();
                    break;
                case 2:
                    fQLLw0g = (float) rfq3aa8.qLLw0g();
                    break;
                case 3:
                    int iQ1ORKN2 = rfq3aa8.q1ORKN();
                    mY3jR2 = h7sblt.AAnYcst.MY3jR.CENTER;
                    if (iQ1ORKN2 <= mY3jR2.ordinal() && iQ1ORKN2 >= 0) {
                        mY3jR2 = h7sblt.AAnYcst.MY3jR.values()[iQ1ORKN2];
                    }
                    break;
                case 4:
                    iQ1ORKN = rfq3aa8.q1ORKN();
                    break;
                case 5:
                    fQLLw0g2 = (float) rfq3aa8.qLLw0g();
                    break;
                case 6:
                    fQLLw0g3 = (float) rfq3aa8.qLLw0g();
                    break;
                case 7:
                    iZDWsfFRp = O5Z56VT6.zDWsfFRp(rfq3aa8);
                    break;
                case 8:
                    iZDWsfFRp2 = O5Z56VT6.zDWsfFRp(rfq3aa8);
                    break;
                case 9:
                    fQLLw0g4 = (float) rfq3aa8.qLLw0g();
                    break;
                case 10:
                    zZPJpxWz = rfq3aa8.zPJpxWz();
                    break;
                case 11:
                    rfq3aa8.ivfTYNl();
                    PointF pointF3 = new PointF(((float) rfq3aa8.qLLw0g()) * f10, ((float) rfq3aa8.qLLw0g()) * f10);
                    rfq3aa8.dUI84();
                    pointF = pointF3;
                    break;
                case 12:
                    rfq3aa8.ivfTYNl();
                    PointF pointF4 = new PointF(((float) rfq3aa8.qLLw0g()) * f10, ((float) rfq3aa8.qLLw0g()) * f10);
                    rfq3aa8.dUI84();
                    pointF2 = pointF4;
                    break;
                default:
                    rfq3aa8.oyaOvpOs();
                    rfq3aa8.n84TFkA9();
                    break;
            }
        }
        rfq3aa8.oZ7qYn();
        return new h7sblt.AAnYcst(strUYRSwDm, strUYRSwDm2, fQLLw0g, mY3jR2, iQ1ORKN, fQLLw0g2, fQLLw0g3, iZDWsfFRp, iZDWsfFRp2, fQLLw0g4, zZPJpxWz, pointF, pointF2);
    }
}
