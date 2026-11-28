package p491q1;

import com.google.zxing.Bv3FS;
import com.google.zxing.NUIvmoc;
import com.google.zxing.VI3TfJlk;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.scannpay.BR;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import p461p1.AAnYcst;
import p461p1.MY3jR;
import p461p1.RFQ3AA8;
import p461p1.XbU7b;
import p497q7.SFMiYa;
import p521r1.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends MY3jR {
    public final List dUI84 = new ArrayList(11);
    public final List oZ7qYn = new ArrayList();
    public final int[] rjljd6i = new int[2];
    public boolean zPJpxWz;
    public static final int[] qLLw0g = {7, 5, 4, 3, 1};
    public static final int[] q1ORKN = {4, 20, 52, 104, 204};
    public static final int[] uTIfLNK0 = {0, 348, 1388, 2948, 3988};
    public static final int[][] uYRSwDm = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] yxejkub = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{SFMiYa.PP_GOLD_PAYMENT_REQUEST_CODE, 145, 13, 39, 117, BR.viewModel, 209, 205}, new int[]{193, Constants.ACTION_SAVE_CUST_ID, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 28, 84, 41, 123, Constants.ACTION_INCORRECT_OTP, 52, Constants.ACTION_DELAY_PASSWORD_FOUND}, new int[]{46, BR.view, 203, UpiCollectViewNew.REQUEST_CODE_UPI_APP, 139, 206, 196, 166}, new int[]{76, 17, 51, Constants.ACTION_REMOVE_NB_LAYOUT, 37, 111, 122, Constants.ACTION_START_NB_OTP}, new int[]{43, 129, SFConstants.STATIC_COMBO_52_RATIO_WIDTH, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, HomeRevampV3.BANNER_2XN_CELL_HEIGHT_DP}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, Constants.ACTION_PASSWORD_VIEWER, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, SFMiYa.INTENT_PASSWORD_RESET, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, Constants.ACTION_PASSWORD_FOUND, 40}, new int[]{120, Constants.ACTION_CAPTCHA_VIEWER, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, SFMiYa.PP_SAVED_CARD_REQUEST_CODE, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{Constants.ACTION_NB_WV_LOGIN_CLICKED, 61, 183, 127, 170, 88, 53, Constants.ACTION_NB_NEXT_BTN_CLICKED}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, 58, 174, 100, 89}};
    public static final int[][] mTWLV = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    public static int eImdmIyv(p095d1.MY3jR mY3jR, int i10) {
        return mY3jR.oZ7qYn(i10) ? mY3jR.zPJpxWz(mY3jR.uTIfLNK0(i10)) : mY3jR.uTIfLNK0(mY3jR.zPJpxWz(i10));
    }

    public static boolean eTQUrp(Iterable iterable, Iterable iterable2) {
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) it2.next();
            Iterator it3 = iterable.iterator();
            while (it3.hasNext()) {
                AAnYcst aAnYcst = (AAnYcst) it3.next();
                Iterator it4 = rfq3aa8.eszJ2B0a().iterator();
                while (true) {
                    if (it4.hasNext()) {
                        if (aAnYcst.equals((AAnYcst) it4.next())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static void fk0tr(int[] iArr) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length / 2; i10++) {
            int i11 = iArr[i10];
            int i12 = (length - i10) - 1;
            iArr[i10] = iArr[i12];
            iArr[i12] = i11;
        }
    }

    public static void jdF33N(List list, List list2) {
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) it2.next();
            if (rfq3aa8.eszJ2B0a().size() != list.size()) {
                Iterator it3 = rfq3aa8.eszJ2B0a().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        it2.remove();
                        break;
                    }
                    AAnYcst aAnYcst = (AAnYcst) it3.next();
                    Iterator it4 = list.iterator();
                    do {
                        if (!it4.hasNext()) {
                            break;
                        }
                    } while (!aAnYcst.equals((AAnYcst) it4.next()));
                }
            }
        }
    }

    public static boolean mK94T(RFQ3AA8 rfq3aa8, boolean z10, boolean z11) {
        return (rfq3aa8.eLbhX59K() == 0 && z10 && z11) ? false : true;
    }

    public static VI3TfJlk n84TFkA9(List list) {
        String strZDWsfFRp = JQAVH.eszJ2B0a(MY3jR.eszJ2B0a(list)).zDWsfFRp();
        NUIvmoc[] nUIvmocArrEszJ2B0a = ((AAnYcst) list.get(0)).aXYSYCVY().eszJ2B0a();
        NUIvmoc[] nUIvmocArrEszJ2B0a2 = ((AAnYcst) list.get(list.size() - 1)).aXYSYCVY().eszJ2B0a();
        return new VI3TfJlk(strZDWsfFRp, null, new NUIvmoc[]{nUIvmocArrEszJ2B0a[0], nUIvmocArrEszJ2B0a[1], nUIvmocArrEszJ2B0a2[0], nUIvmocArrEszJ2B0a2[1]}, com.google.zxing.MY3jR.RSS_EXPANDED);
    }

    public static boolean nyeBEo(List list) {
        for (int[] iArr : mTWLV) {
            if (list.size() <= iArr.length) {
                for (int i10 = 0; i10 < list.size(); i10++) {
                    if (((AAnYcst) list.get(i10)).aXYSYCVY().eLbhX59K() == iArr[i10]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p432o1.NUIvmoc
    public VI3TfJlk aXYSYCVY(int i10, p095d1.MY3jR mY3jR, Map map) {
        this.dUI84.clear();
        this.zPJpxWz = false;
        try {
            return n84TFkA9(sMxPLer(i10, mY3jR));
        } catch (Bv3FS unused) {
            this.dUI84.clear();
            this.zPJpxWz = true;
            return n84TFkA9(sMxPLer(i10, mY3jR));
        }
    }

    public AAnYcst bsO5Vo(p095d1.MY3jR mY3jR, RFQ3AA8 rfq3aa8, boolean z10, boolean z11) throws Bv3FS {
        int[] iArrOZ7qYn = oZ7qYn();
        for (int i10 = 0; i10 < iArrOZ7qYn.length; i10++) {
            iArrOZ7qYn[i10] = 0;
        }
        if (z11) {
            p432o1.NUIvmoc.osx7Pl0E(mY3jR, rfq3aa8.aXYSYCVY()[0], iArrOZ7qYn);
        } else {
            p432o1.NUIvmoc.ivfTYNl(mY3jR, rfq3aa8.aXYSYCVY()[1], iArrOZ7qYn);
            int i11 = 0;
            for (int length = iArrOZ7qYn.length - 1; i11 < length; length--) {
                int i12 = iArrOZ7qYn[i11];
                iArrOZ7qYn[i11] = iArrOZ7qYn[length];
                iArrOZ7qYn[length] = i12;
                i11++;
            }
        }
        float fZDWsfFRp = p124e1.MY3jR.zDWsfFRp(iArrOZ7qYn) / 17.0f;
        float f10 = (rfq3aa8.aXYSYCVY()[1] - rfq3aa8.aXYSYCVY()[0]) / 15.0f;
        if (Math.abs(fZDWsfFRp - f10) / f10 > 0.3f) {
            throw Bv3FS.getNotFoundInstance();
        }
        int[] iArrQ1ORKN = q1ORKN();
        int[] iArrZPJpxWz = zPJpxWz();
        float[] fArrUTIfLNK0 = uTIfLNK0();
        float[] fArrQLLw0g = qLLw0g();
        for (int i13 = 0; i13 < iArrOZ7qYn.length; i13++) {
            float f11 = (iArrOZ7qYn[i13] * 1.0f) / fZDWsfFRp;
            int i14 = (int) (0.5f + f11);
            if (i14 <= 0) {
                if (f11 < 0.3f) {
                    throw Bv3FS.getNotFoundInstance();
                }
                i14 = 1;
            } else if (i14 > 8) {
                if (f11 > 8.7f) {
                    throw Bv3FS.getNotFoundInstance();
                }
                i14 = 8;
            }
            int i15 = i13 / 2;
            if ((i13 & 1) == 0) {
                iArrQ1ORKN[i15] = i14;
                fArrUTIfLNK0[i15] = f11 - i14;
            } else {
                iArrZPJpxWz[i15] = i14;
                fArrQLLw0g[i15] = f11 - i14;
            }
        }
        rJCQt16(17);
        int iELbhX59K = (((rfq3aa8.eLbhX59K() * 4) + (z10 ? 0 : 2)) + (!z11 ? 1 : 0)) - 1;
        int i16 = 0;
        int i17 = 0;
        for (int length2 = iArrQ1ORKN.length - 1; length2 >= 0; length2--) {
            if (mK94T(rfq3aa8, z10, z11)) {
                i16 += iArrQ1ORKN[length2] * yxejkub[iELbhX59K][length2 * 2];
            }
            i17 += iArrQ1ORKN[length2];
        }
        int i18 = 0;
        for (int length3 = iArrZPJpxWz.length - 1; length3 >= 0; length3--) {
            if (mK94T(rfq3aa8, z10, z11)) {
                i18 += iArrZPJpxWz[length3] * yxejkub[iELbhX59K][(length3 * 2) + 1];
            }
        }
        int i19 = i16 + i18;
        if ((i17 & 1) != 0 || i17 > 13 || i17 < 4) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i20 = (13 - i17) / 2;
        int i21 = qLLw0g[i20];
        return new AAnYcst((XbU7b.aXYSYCVY(iArrQ1ORKN, i21, true) * q1ORKN[i20]) + XbU7b.aXYSYCVY(iArrZPJpxWz, 9 - i21, false) + uTIfLNK0[i20], i19);
    }

    public final void c1pvtY(p095d1.MY3jR mY3jR, List list, int i10) throws Bv3FS {
        int[] iArrRjljd6i = rjljd6i();
        iArrRjljd6i[0] = 0;
        iArrRjljd6i[1] = 0;
        iArrRjljd6i[2] = 0;
        iArrRjljd6i[3] = 0;
        int iUYRSwDm = mY3jR.uYRSwDm();
        if (i10 < 0) {
            i10 = list.isEmpty() ? 0 : ((AAnYcst) list.get(list.size() - 1)).aXYSYCVY().aXYSYCVY()[1];
        }
        boolean z10 = list.size() % 2 != 0;
        if (this.zPJpxWz) {
            z10 = !z10;
        }
        boolean z11 = false;
        while (i10 < iUYRSwDm) {
            boolean zOZ7qYn = mY3jR.oZ7qYn(i10);
            boolean z12 = !zOZ7qYn;
            if (zOZ7qYn) {
                z11 = z12;
                break;
            } else {
                i10++;
                z11 = z12;
            }
        }
        int i11 = 0;
        boolean z13 = z11;
        int i12 = i10;
        while (i10 < iUYRSwDm) {
            if (mY3jR.oZ7qYn(i10) != z13) {
                iArrRjljd6i[i11] = iArrRjljd6i[i11] + 1;
            } else {
                if (i11 == 3) {
                    if (z10) {
                        fk0tr(iArrRjljd6i);
                    }
                    if (MY3jR.yxejkub(iArrRjljd6i)) {
                        int[] iArr = this.rjljd6i;
                        iArr[0] = i12;
                        iArr[1] = i10;
                        return;
                    }
                    if (z10) {
                        fk0tr(iArrRjljd6i);
                    }
                    i12 += iArrRjljd6i[0] + iArrRjljd6i[1];
                    iArrRjljd6i[0] = iArrRjljd6i[2];
                    iArrRjljd6i[1] = iArrRjljd6i[3];
                    iArrRjljd6i[2] = 0;
                    iArrRjljd6i[3] = 0;
                    i11--;
                } else {
                    i11++;
                }
                iArrRjljd6i[i11] = 1;
                z13 = !z13;
            }
            i10++;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public AAnYcst gA0EO(p095d1.MY3jR mY3jR, List list, int i10) throws Bv3FS {
        RFQ3AA8 rfq3aa8WtGiK9b;
        AAnYcst aAnYcstBsO5Vo;
        boolean z10 = list.size() % 2 == 0;
        if (this.zPJpxWz) {
            z10 = !z10;
        }
        int iEImdmIyv = -1;
        boolean z11 = true;
        do {
            c1pvtY(mY3jR, list, iEImdmIyv);
            rfq3aa8WtGiK9b = wtGiK9b(mY3jR, i10, z10);
            if (rfq3aa8WtGiK9b == null) {
                iEImdmIyv = eImdmIyv(mY3jR, this.rjljd6i[0]);
            } else {
                z11 = false;
            }
        } while (z11);
        AAnYcst aAnYcstBsO5Vo2 = bsO5Vo(mY3jR, rfq3aa8WtGiK9b, z10, true);
        if (!list.isEmpty() && ((AAnYcst) list.get(list.size() - 1)).osx7Pl0E()) {
            throw Bv3FS.getNotFoundInstance();
        }
        try {
            aAnYcstBsO5Vo = bsO5Vo(mY3jR, rfq3aa8WtGiK9b, z10, false);
        } catch (Bv3FS unused) {
            aAnYcstBsO5Vo = null;
        }
        return new AAnYcst(aAnYcstBsO5Vo2, aAnYcstBsO5Vo, rfq3aa8WtGiK9b, true);
    }

    public final boolean jAM6dcNA() {
        AAnYcst aAnYcst = (AAnYcst) this.dUI84.get(0);
        AAnYcst aAnYcstELbhX59K = aAnYcst.eLbhX59K();
        AAnYcst aAnYcstZDWsfFRp = aAnYcst.zDWsfFRp();
        if (aAnYcstZDWsfFRp == null) {
            return false;
        }
        int iEszJ2B0a = aAnYcstZDWsfFRp.eszJ2B0a();
        int i10 = 2;
        for (int i11 = 1; i11 < this.dUI84.size(); i11++) {
            AAnYcst aAnYcst2 = (AAnYcst) this.dUI84.get(i11);
            iEszJ2B0a += aAnYcst2.eLbhX59K().eszJ2B0a();
            int i12 = i10 + 1;
            AAnYcst aAnYcstZDWsfFRp2 = aAnYcst2.zDWsfFRp();
            if (aAnYcstZDWsfFRp2 != null) {
                iEszJ2B0a += aAnYcstZDWsfFRp2.eszJ2B0a();
                i10 += 2;
            } else {
                i10 = i12;
            }
        }
        return ((i10 + (-4)) * 211) + (iEszJ2B0a % 211) == aAnYcstELbhX59K.aXYSYCVY();
    }

    public final List oyaOvpOs(boolean z10) {
        List listRtsRj = null;
        if (this.oZ7qYn.size() > 25) {
            this.oZ7qYn.clear();
            return null;
        }
        this.dUI84.clear();
        if (z10) {
            Collections.reverse(this.oZ7qYn);
        }
        try {
            listRtsRj = rtsRj(new ArrayList(), 0);
        } catch (Bv3FS unused) {
        }
        if (z10) {
            Collections.reverse(this.oZ7qYn);
        }
        return listRtsRj;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0082  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public final void rJCQt16(int i10) throws Bv3FS {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int iZDWsfFRp = p124e1.MY3jR.zDWsfFRp(q1ORKN());
        int iZDWsfFRp2 = p124e1.MY3jR.zDWsfFRp(zPJpxWz());
        boolean z14 = true;
        if (iZDWsfFRp > 13) {
            z11 = true;
            z10 = false;
        } else if (iZDWsfFRp < 4) {
            z10 = true;
            z11 = false;
        } else {
            z10 = false;
            z11 = false;
        }
        if (iZDWsfFRp2 > 13) {
            z13 = true;
            z12 = false;
        } else if (iZDWsfFRp2 < 4) {
            z12 = true;
            z13 = false;
        } else {
            z12 = false;
            z13 = false;
        }
        int i11 = (iZDWsfFRp + iZDWsfFRp2) - i10;
        boolean z15 = (iZDWsfFRp & 1) == 1;
        boolean z16 = (iZDWsfFRp2 & 1) == 0;
        if (i11 != 1) {
            if (i11 == -1) {
                if (z15) {
                    if (z16) {
                        throw Bv3FS.getNotFoundInstance();
                    }
                } else {
                    if (!z16) {
                        throw Bv3FS.getNotFoundInstance();
                    }
                    z12 = true;
                }
            } else {
                if (i11 != 0) {
                    throw Bv3FS.getNotFoundInstance();
                }
                if (z15) {
                    if (!z16) {
                        throw Bv3FS.getNotFoundInstance();
                    }
                    if (iZDWsfFRp < iZDWsfFRp2) {
                        z13 = true;
                    } else {
                        z12 = true;
                        z11 = true;
                    }
                } else if (z16) {
                    throw Bv3FS.getNotFoundInstance();
                }
            }
            if (z14) {
                if (!z11) {
                    throw Bv3FS.getNotFoundInstance();
                }
                MY3jR.uYRSwDm(q1ORKN(), uTIfLNK0());
            }
            if (z11) {
                MY3jR.dUI84(q1ORKN(), uTIfLNK0());
            }
            if (z12) {
                if (!z13) {
                    throw Bv3FS.getNotFoundInstance();
                }
                MY3jR.uYRSwDm(zPJpxWz(), uTIfLNK0());
            }
            if (z13) {
                MY3jR.dUI84(zPJpxWz(), qLLw0g());
            }
        }
        if (z15) {
            if (z16) {
                throw Bv3FS.getNotFoundInstance();
            }
            z11 = true;
        } else {
            if (!z16) {
                throw Bv3FS.getNotFoundInstance();
            }
            z13 = true;
        }
        z14 = z10;
        if (z14) {
            if (!z11) {
                throw Bv3FS.getNotFoundInstance();
            }
            MY3jR.uYRSwDm(q1ORKN(), uTIfLNK0());
        }
        if (z11) {
            MY3jR.dUI84(q1ORKN(), uTIfLNK0());
        }
        if (z12) {
            if (!z13) {
                throw Bv3FS.getNotFoundInstance();
            }
            MY3jR.uYRSwDm(zPJpxWz(), uTIfLNK0());
        }
        if (z13) {
            MY3jR.dUI84(zPJpxWz(), qLLw0g());
        }
    }

    @Override // p432o1.NUIvmoc, com.google.zxing.SFMiYa
    public void reset() {
        this.dUI84.clear();
        this.oZ7qYn.clear();
    }

    public final List rtsRj(List list, int i10) throws Bv3FS {
        while (i10 < this.oZ7qYn.size()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.oZ7qYn.get(i10);
            this.dUI84.clear();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.dUI84.addAll(((RFQ3AA8) it2.next()).eszJ2B0a());
            }
            this.dUI84.addAll(rfq3aa8.eszJ2B0a());
            if (nyeBEo(this.dUI84)) {
                if (jAM6dcNA()) {
                    return this.dUI84;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(rfq3aa8);
                try {
                    return rtsRj(arrayList, i10 + 1);
                } catch (Bv3FS unused) {
                    continue;
                }
            }
            i10++;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public List sMxPLer(int i10, p095d1.MY3jR mY3jR) throws Bv3FS {
        boolean z10 = false;
        while (!z10) {
            try {
                List list = this.dUI84;
                list.add(gA0EO(mY3jR, list, i10));
            } catch (Bv3FS e10) {
                if (this.dUI84.isEmpty()) {
                    throw e10;
                }
                z10 = true;
            }
        }
        if (jAM6dcNA()) {
            return this.dUI84;
        }
        boolean zIsEmpty = this.oZ7qYn.isEmpty();
        z3luKc(i10, false);
        if (!zIsEmpty) {
            List listOyaOvpOs = oyaOvpOs(false);
            if (listOyaOvpOs != null) {
                return listOyaOvpOs;
            }
            List listOyaOvpOs2 = oyaOvpOs(true);
            if (listOyaOvpOs2 != null) {
                return listOyaOvpOs2;
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public final RFQ3AA8 wtGiK9b(p095d1.MY3jR mY3jR, int i10, boolean z10) {
        int iUTIfLNK0;
        int i11;
        int i12;
        if (z10) {
            int i13 = this.rjljd6i[0] - 1;
            while (i13 >= 0 && !mY3jR.oZ7qYn(i13)) {
                i13--;
            }
            int i14 = i13 + 1;
            int[] iArr = this.rjljd6i;
            i12 = iArr[0] - i14;
            iUTIfLNK0 = iArr[1];
            i11 = i14;
        } else {
            int[] iArr2 = this.rjljd6i;
            int i15 = iArr2[0];
            iUTIfLNK0 = mY3jR.uTIfLNK0(iArr2[1] + 1);
            i11 = i15;
            i12 = iUTIfLNK0 - this.rjljd6i[1];
        }
        int i16 = iUTIfLNK0;
        int[] iArrRjljd6i = rjljd6i();
        System.arraycopy(iArrRjljd6i, 0, iArrRjljd6i, 1, iArrRjljd6i.length - 1);
        iArrRjljd6i[0] = i12;
        try {
            return new RFQ3AA8(MY3jR.mTWLV(iArrRjljd6i, uYRSwDm), new int[]{i11, i16}, i11, i16, i10);
        } catch (Bv3FS unused) {
            return null;
        }
    }

    public final void z3luKc(int i10, boolean z10) {
        boolean zELbhX59K = false;
        int i11 = 0;
        boolean zELbhX59K2 = false;
        while (i11 < this.oZ7qYn.size()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.oZ7qYn.get(i11);
            if (rfq3aa8.aXYSYCVY() > i10) {
                zELbhX59K = rfq3aa8.eLbhX59K(this.dUI84);
                break;
            } else {
                zELbhX59K2 = rfq3aa8.eLbhX59K(this.dUI84);
                i11++;
            }
        }
        if (zELbhX59K || zELbhX59K2 || eTQUrp(this.dUI84, this.oZ7qYn)) {
            return;
        }
        this.oZ7qYn.add(i11, new RFQ3AA8(this.dUI84, i10, z10));
        jdF33N(this.dUI84, this.oZ7qYn);
    }
}
