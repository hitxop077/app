package hkpzcs0s;

import android.graphics.Color;
import android.graphics.Rect;
import com.paytm.contactsSdk.constant.ContactsConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Jg4Z0Io9 {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", ContactsConstant.IP, "op", "tm", "cl", "hd", "ao", ThreatDetectionStatus.TYPE_BLOCK_MODE);
    public static final vl88n6.RFQ3AA8.MY3jR aXYSYCVY = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("d", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A);
    public static final vl88n6.RFQ3AA8.MY3jR eLbhX59K = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("ty", "nm");

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[qj7xas.N1vNRFSd.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[qj7xas.N1vNRFSd.AAnYcst.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[qj7xas.N1vNRFSd.AAnYcst.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static qj7xas.N1vNRFSd aXYSYCVY(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        boolean z10;
        float f10;
        float f11;
        qj7xas.N1vNRFSd.AAnYcst aAnYcst = qj7xas.N1vNRFSd.AAnYcst.NONE;
        gvghbx0k.GU39Hcg gU39Hcg = gvghbx0k.GU39Hcg.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        rfq3aa8.osx7Pl0E();
        boolean z11 = false;
        float f12 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        float fQLLw0g = 1.0f;
        Float fValueOf2 = Float.valueOf(1.0f);
        gvghbx0k.GU39Hcg gU39Hcg2 = gU39Hcg;
        ue0wz.JQAVH jqavhZDWsfFRp = null;
        ue0wz.Lx1jI lx1jIEszJ2B0a = null;
        ue0wz.AAnYcst aAnYcstOsx7Pl0E = null;
        gvghbx0k.MY3jR mY3jRAXYSYCVY = null;
        JQAVH jqavhAXYSYCVY = null;
        boolean z12 = false;
        int iQ1ORKN = 0;
        int iQ1ORKN2 = 0;
        int color = 0;
        boolean zZPJpxWz = false;
        long jQ1ORKN = 0;
        float fQLLw0g2 = 0.0f;
        float fOsx7Pl0E = 0.0f;
        float fQLLw0g3 = 0.0f;
        float fQLLw0g4 = 0.0f;
        qj7xas.N1vNRFSd.AAnYcst aAnYcst2 = aAnYcst;
        long jQ1ORKN2 = -1;
        String strUYRSwDm = "UNSET";
        String strUYRSwDm2 = null;
        ue0wz.SFMiYa sFMiYa = null;
        qj7xas.N1vNRFSd.MY3jR mY3jR = null;
        String strUYRSwDm3 = null;
        float fQLLw0g5 = 0.0f;
        while (rfq3aa8.rjljd6i()) {
            switch (rfq3aa8.rtsRj(eszJ2B0a)) {
                case 0:
                    strUYRSwDm = rfq3aa8.uYRSwDm();
                    z11 = false;
                    break;
                case 1:
                    jQ1ORKN = rfq3aa8.q1ORKN();
                    z11 = false;
                    break;
                case 2:
                    strUYRSwDm3 = rfq3aa8.uYRSwDm();
                    z11 = false;
                    break;
                case 3:
                    f10 = f12;
                    int iQ1ORKN3 = rfq3aa8.q1ORKN();
                    mY3jR = qj7xas.N1vNRFSd.MY3jR.UNKNOWN;
                    if (iQ1ORKN3 < mY3jR.ordinal()) {
                        mY3jR = qj7xas.N1vNRFSd.MY3jR.values()[iQ1ORKN3];
                    }
                    f12 = f10;
                    z11 = false;
                    break;
                case 4:
                    jQ1ORKN2 = rfq3aa8.q1ORKN();
                    z11 = false;
                    break;
                case 5:
                    iQ1ORKN = (int) (rfq3aa8.q1ORKN() * j05nfv3.Bv3FS.ivfTYNl());
                    z11 = false;
                    break;
                case 6:
                    iQ1ORKN2 = (int) (rfq3aa8.q1ORKN() * j05nfv3.Bv3FS.ivfTYNl());
                    z11 = false;
                    break;
                case 7:
                    color = Color.parseColor(rfq3aa8.uYRSwDm());
                    z11 = false;
                    break;
                case 8:
                    sFMiYa = RFQ3AA8.dUI84(rfq3aa8, hicDZW);
                    z11 = false;
                    break;
                case 9:
                    f10 = f12;
                    int iQ1ORKN4 = rfq3aa8.q1ORKN();
                    if (iQ1ORKN4 >= qj7xas.N1vNRFSd.AAnYcst.values().length) {
                        hicDZW.eszJ2B0a("Unsupported matte type: " + iQ1ORKN4);
                    } else {
                        aAnYcst2 = qj7xas.N1vNRFSd.AAnYcst.values()[iQ1ORKN4];
                        int i10 = MY3jR.eszJ2B0a[aAnYcst2.ordinal()];
                        if (i10 == 1) {
                            hicDZW.eszJ2B0a("Unsupported matte type: Luma");
                        } else if (i10 == 2) {
                            hicDZW.eszJ2B0a("Unsupported matte type: Luma Inverted");
                        }
                        hicDZW.oyaOvpOs(1);
                    }
                    f12 = f10;
                    z11 = false;
                    break;
                case 10:
                    f10 = f12;
                    rfq3aa8.ivfTYNl();
                    while (rfq3aa8.rjljd6i()) {
                        arrayList.add(H8UuVVi.eszJ2B0a(rfq3aa8, hicDZW));
                    }
                    hicDZW.oyaOvpOs(arrayList.size());
                    rfq3aa8.dUI84();
                    f12 = f10;
                    z11 = false;
                    break;
                case 11:
                    ArrayList arrayList3 = arrayList2;
                    f10 = f12;
                    rfq3aa8.ivfTYNl();
                    while (rfq3aa8.rjljd6i()) {
                        gvghbx0k.RFQ3AA8 rfq3aa8EszJ2B0a = GU39Hcg.eszJ2B0a(rfq3aa8, hicDZW);
                        ArrayList arrayList4 = arrayList3;
                        if (rfq3aa8EszJ2B0a != null) {
                            arrayList4.add(rfq3aa8EszJ2B0a);
                        }
                        arrayList3 = arrayList4;
                    }
                    arrayList2 = arrayList3;
                    rfq3aa8.dUI84();
                    f12 = f10;
                    z11 = false;
                    break;
                case 12:
                    rfq3aa8.osx7Pl0E();
                    while (rfq3aa8.rjljd6i()) {
                        int iRtsRj = rfq3aa8.rtsRj(aXYSYCVY);
                        if (iRtsRj == 0) {
                            jqavhZDWsfFRp = LNd998w.zDWsfFRp(rfq3aa8, hicDZW);
                        } else if (iRtsRj != 1) {
                            rfq3aa8.oyaOvpOs();
                            rfq3aa8.n84TFkA9();
                        } else {
                            rfq3aa8.ivfTYNl();
                            if (rfq3aa8.rjljd6i()) {
                                lx1jIEszJ2B0a = AAnYcst.eszJ2B0a(rfq3aa8, hicDZW);
                            }
                            while (rfq3aa8.rjljd6i()) {
                                rfq3aa8.n84TFkA9();
                            }
                            rfq3aa8.dUI84();
                        }
                    }
                    rfq3aa8.oZ7qYn();
                    f12 = f12;
                    arrayList2 = arrayList2;
                    z11 = false;
                    break;
                case 13:
                    rfq3aa8.ivfTYNl();
                    ArrayList arrayList5 = new ArrayList();
                    while (rfq3aa8.rjljd6i()) {
                        rfq3aa8.osx7Pl0E();
                        while (rfq3aa8.rjljd6i()) {
                            int iRtsRj2 = rfq3aa8.rtsRj(eLbhX59K);
                            if (iRtsRj2 == 0) {
                                int iQ1ORKN5 = rfq3aa8.q1ORKN();
                                if (iQ1ORKN5 == 29) {
                                    mY3jRAXYSYCVY = N1vNRFSd.aXYSYCVY(rfq3aa8, hicDZW);
                                } else if (iQ1ORKN5 == 25) {
                                    jqavhAXYSYCVY = new Lx1jI().aXYSYCVY(rfq3aa8, hicDZW);
                                }
                            } else if (iRtsRj2 != 1) {
                                rfq3aa8.oyaOvpOs();
                                rfq3aa8.n84TFkA9();
                            } else {
                                arrayList5.add(rfq3aa8.uYRSwDm());
                            }
                        }
                        rfq3aa8.oZ7qYn();
                    }
                    rfq3aa8.dUI84();
                    hicDZW.eszJ2B0a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    f12 = f12;
                    arrayList2 = arrayList2;
                    z11 = false;
                    break;
                case 14:
                    fQLLw0g = (float) rfq3aa8.qLLw0g();
                    z11 = false;
                    break;
                case 15:
                    fQLLw0g5 = (float) rfq3aa8.qLLw0g();
                    z11 = false;
                    break;
                case 16:
                    arrayList2 = arrayList2;
                    fQLLw0g3 = (float) (rfq3aa8.qLLw0g() * ((double) j05nfv3.Bv3FS.ivfTYNl()));
                    arrayList2 = arrayList2;
                    z11 = false;
                    break;
                case 17:
                    fQLLw0g4 = (float) (rfq3aa8.qLLw0g() * ((double) j05nfv3.Bv3FS.ivfTYNl()));
                    f12 = f12;
                    arrayList2 = arrayList2;
                    z11 = false;
                    break;
                case 18:
                    fQLLw0g2 = (float) rfq3aa8.qLLw0g();
                    break;
                case 19:
                    fOsx7Pl0E = (float) rfq3aa8.qLLw0g();
                    break;
                case 20:
                    aAnYcstOsx7Pl0E = LNd998w.osx7Pl0E(rfq3aa8, hicDZW, z11);
                    break;
                case 21:
                    strUYRSwDm2 = rfq3aa8.uYRSwDm();
                    break;
                case 22:
                    zZPJpxWz = rfq3aa8.zPJpxWz();
                    break;
                case 23:
                    f11 = f12;
                    z12 = rfq3aa8.q1ORKN() == 1 ? true : z11;
                    f12 = f11;
                    break;
                case 24:
                    int iQ1ORKN6 = rfq3aa8.q1ORKN();
                    if (iQ1ORKN6 < gvghbx0k.GU39Hcg.values().length) {
                        gU39Hcg2 = gvghbx0k.GU39Hcg.values()[iQ1ORKN6];
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        f11 = f12;
                        sb2.append("Unsupported Blend Mode: ");
                        sb2.append(iQ1ORKN6);
                        hicDZW.eszJ2B0a(sb2.toString());
                        gU39Hcg2 = gvghbx0k.GU39Hcg.NORMAL;
                        f12 = f11;
                    }
                    break;
                default:
                    rfq3aa8.oyaOvpOs();
                    rfq3aa8.n84TFkA9();
                    f10 = f12;
                    f12 = f10;
                    z11 = false;
                    break;
            }
        }
        float f13 = f12;
        rfq3aa8.oZ7qYn();
        ArrayList arrayList6 = new ArrayList();
        if (fQLLw0g2 > f13) {
            z10 = z12;
            arrayList6.add(new j87p84j.MY3jR(hicDZW, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fQLLw0g2)));
        } else {
            z10 = z12;
        }
        if (fOsx7Pl0E <= f13) {
            fOsx7Pl0E = hicDZW.osx7Pl0E();
        }
        arrayList6.add(new j87p84j.MY3jR(hicDZW, fValueOf2, fValueOf2, null, fQLLw0g2, Float.valueOf(fOsx7Pl0E)));
        arrayList6.add(new j87p84j.MY3jR(hicDZW, fValueOf, fValueOf, null, fOsx7Pl0E, Float.valueOf(Float.MAX_VALUE)));
        if (strUYRSwDm.endsWith(".ai") || "ai".equals(strUYRSwDm2)) {
            hicDZW.eszJ2B0a("Convert your Illustrator layers to shape layers.");
        }
        if (z10) {
            if (sFMiYa == null) {
                sFMiYa = new ue0wz.SFMiYa();
            }
            sFMiYa.uTIfLNK0(z10);
        }
        return new qj7xas.N1vNRFSd(arrayList2, hicDZW, strUYRSwDm, jQ1ORKN, mY3jR, jQ1ORKN2, strUYRSwDm3, arrayList, sFMiYa, iQ1ORKN, iQ1ORKN2, color, fQLLw0g, fQLLw0g5, fQLLw0g3, fQLLw0g4, jqavhZDWsfFRp, lx1jIEszJ2B0a, arrayList6, aAnYcst2, aAnYcstOsx7Pl0E, zZPJpxWz, mY3jRAXYSYCVY, jqavhAXYSYCVY, gU39Hcg2);
    }

    public static qj7xas.N1vNRFSd eszJ2B0a(com.airbnb.lottie.HicDZW hicDZW) {
        Rect rectAXYSYCVY = hicDZW.aXYSYCVY();
        List list = Collections.EMPTY_LIST;
        return new qj7xas.N1vNRFSd(list, hicDZW, "__container", -1L, qj7xas.N1vNRFSd.MY3jR.PRE_COMP, -1L, null, list, new ue0wz.SFMiYa(), 0, 0, 0, 0.0f, 0.0f, rectAXYSYCVY.width(), rectAXYSYCVY.height(), null, null, list, qj7xas.N1vNRFSd.AAnYcst.NONE, null, false, null, null, gvghbx0k.GU39Hcg.NORMAL);
    }
}
