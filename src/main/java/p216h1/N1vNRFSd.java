package p216h1;

import com.google.zxing.GU39Hcg;
import easypay.manager.Constants;
import net.one97.paytm.scannpay.BR;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd[] oZ7qYn = eszJ2B0a();
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final RFQ3AA8 osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public AAnYcst(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }
    }

    public N1vNRFSd(int i10, int i11, int i12, int i13, int i14, RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
        this.ivfTYNl = i14;
        this.osx7Pl0E = rfq3aa8;
        int iAXYSYCVY = rfq3aa8.aXYSYCVY();
        int iEszJ2B0a = 0;
        for (AAnYcst aAnYcst : rfq3aa8.eszJ2B0a()) {
            iEszJ2B0a += aAnYcst.eszJ2B0a() * (aAnYcst.aXYSYCVY() + iAXYSYCVY);
        }
        this.dUI84 = iEszJ2B0a;
    }

    public static N1vNRFSd[] eszJ2B0a() {
        int i10 = 1;
        int i11 = 5;
        N1vNRFSd n1vNRFSd = new N1vNRFSd(1, 10, 10, 8, 8, new RFQ3AA8(i11, new AAnYcst(i10, 3)));
        N1vNRFSd n1vNRFSd2 = new N1vNRFSd(2, 12, 12, 10, 10, new RFQ3AA8(7, new AAnYcst(i10, i11)));
        N1vNRFSd n1vNRFSd3 = new N1vNRFSd(3, 14, 14, 12, 12, new RFQ3AA8(10, new AAnYcst(i10, 8)));
        int i12 = 12;
        N1vNRFSd n1vNRFSd4 = new N1vNRFSd(4, 16, 16, 14, 14, new RFQ3AA8(i12, new AAnYcst(i10, i12)));
        int i13 = 18;
        N1vNRFSd n1vNRFSd5 = new N1vNRFSd(5, 18, 18, 16, 16, new RFQ3AA8(14, new AAnYcst(i10, i13)));
        N1vNRFSd n1vNRFSd6 = new N1vNRFSd(6, 20, 20, 18, 18, new RFQ3AA8(i13, new AAnYcst(i10, 22)));
        N1vNRFSd n1vNRFSd7 = new N1vNRFSd(7, 22, 22, 20, 20, new RFQ3AA8(20, new AAnYcst(i10, 30)));
        int i14 = 36;
        N1vNRFSd n1vNRFSd8 = new N1vNRFSd(8, 24, 24, 22, 22, new RFQ3AA8(24, new AAnYcst(i10, i14)));
        N1vNRFSd n1vNRFSd9 = new N1vNRFSd(9, 26, 26, 24, 24, new RFQ3AA8(28, new AAnYcst(i10, 44)));
        N1vNRFSd n1vNRFSd10 = new N1vNRFSd(10, 32, 32, 14, 14, new RFQ3AA8(i14, new AAnYcst(i10, 62)));
        int i15 = 42;
        N1vNRFSd n1vNRFSd11 = new N1vNRFSd(11, 36, 36, 16, 16, new RFQ3AA8(i15, new AAnYcst(i10, 86)));
        int i16 = 114;
        N1vNRFSd n1vNRFSd12 = new N1vNRFSd(12, 40, 40, 18, 18, new RFQ3AA8(48, new AAnYcst(i10, i16)));
        int i17 = 56;
        N1vNRFSd n1vNRFSd13 = new N1vNRFSd(13, 44, 44, 20, 20, new RFQ3AA8(i17, new AAnYcst(i10, 144)));
        N1vNRFSd n1vNRFSd14 = new N1vNRFSd(14, 48, 48, 22, 22, new RFQ3AA8(68, new AAnYcst(i10, 174)));
        int i18 = 2;
        N1vNRFSd n1vNRFSd15 = new N1vNRFSd(15, 52, 52, 24, 24, new RFQ3AA8(i15, new AAnYcst(i18, 102)));
        N1vNRFSd n1vNRFSd16 = new N1vNRFSd(16, 64, 64, 14, 14, new RFQ3AA8(i17, new AAnYcst(i18, BR.viewModel)));
        int i19 = 4;
        N1vNRFSd n1vNRFSd17 = new N1vNRFSd(17, 72, 72, 16, 16, new RFQ3AA8(i14, new AAnYcst(i19, 92)));
        N1vNRFSd n1vNRFSd18 = new N1vNRFSd(18, 80, 80, 18, 18, new RFQ3AA8(48, new AAnYcst(i19, i16)));
        N1vNRFSd n1vNRFSd19 = new N1vNRFSd(19, 88, 88, 20, 20, new RFQ3AA8(i17, new AAnYcst(i19, 144)));
        N1vNRFSd n1vNRFSd20 = new N1vNRFSd(20, 96, 96, 22, 22, new RFQ3AA8(68, new AAnYcst(i19, 174)));
        N1vNRFSd n1vNRFSd21 = new N1vNRFSd(21, 104, 104, 24, 24, new RFQ3AA8(i17, new AAnYcst(6, 136)));
        int i20 = 1;
        int i21 = 1;
        return new N1vNRFSd[]{n1vNRFSd, n1vNRFSd2, n1vNRFSd3, n1vNRFSd4, n1vNRFSd5, n1vNRFSd6, n1vNRFSd7, n1vNRFSd8, n1vNRFSd9, n1vNRFSd10, n1vNRFSd11, n1vNRFSd12, n1vNRFSd13, n1vNRFSd14, n1vNRFSd15, n1vNRFSd16, n1vNRFSd17, n1vNRFSd18, n1vNRFSd19, n1vNRFSd20, n1vNRFSd21, new N1vNRFSd(22, 120, 120, 18, 18, new RFQ3AA8(68, new AAnYcst(6, 175))), new N1vNRFSd(23, 132, 132, 20, 20, new RFQ3AA8(62, new AAnYcst(8, SFConstants.STATIC_COMBO_48_RATIO_WIDTH))), new N1vNRFSd(24, 144, 144, 22, 22, new RFQ3AA8(62, new AAnYcst(8, Constants.ACTION_DELAY_PASSWORD_FOUND), new AAnYcst(i18, Constants.ACTION_START_NB_OTP))), new N1vNRFSd(25, 8, 18, 6, 16, new RFQ3AA8(7, new AAnYcst(i20, 5))), new N1vNRFSd(26, 8, 32, 6, 14, new RFQ3AA8(11, new AAnYcst(i20, 10))), new N1vNRFSd(27, 12, 26, 10, 24, new RFQ3AA8(14, new AAnYcst(i21, 16))), new N1vNRFSd(28, 12, 36, 10, 16, new RFQ3AA8(18, new AAnYcst(i21, 22))), new N1vNRFSd(29, 16, 36, 14, 16, new RFQ3AA8(24, new AAnYcst(1, 32))), new N1vNRFSd(30, 16, 48, 14, 22, new RFQ3AA8(28, new AAnYcst(1, 49)))};
    }

    public static N1vNRFSd oZ7qYn(int i10, int i11) throws GU39Hcg {
        if ((i10 & 1) != 0 || (i11 & 1) != 0) {
            throw GU39Hcg.getFormatInstance();
        }
        for (N1vNRFSd n1vNRFSd : oZ7qYn) {
            if (n1vNRFSd.aXYSYCVY == i10 && n1vNRFSd.eLbhX59K == i11) {
                return n1vNRFSd;
            }
        }
        throw GU39Hcg.getFormatInstance();
    }

    public int aXYSYCVY() {
        return this.ivfTYNl;
    }

    public int dUI84() {
        return this.dUI84;
    }

    public int eLbhX59K() {
        return this.zDWsfFRp;
    }

    public int ivfTYNl() {
        return this.eLbhX59K;
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public int rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return String.valueOf(this.eszJ2B0a);
    }

    public RFQ3AA8 zDWsfFRp() {
        return this.osx7Pl0E;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final AAnYcst[] aXYSYCVY;
        public final int eszJ2B0a;

        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public AAnYcst[] eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public RFQ3AA8(int i10, AAnYcst aAnYcst) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = new AAnYcst[]{aAnYcst};
        }

        public RFQ3AA8(int i10, AAnYcst aAnYcst, AAnYcst aAnYcst2) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = new AAnYcst[]{aAnYcst, aAnYcst2};
        }
    }
}
