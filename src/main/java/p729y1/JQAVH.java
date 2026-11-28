package p729y1;

import com.google.zxing.GU39Hcg;
import easypay.manager.Constants;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.scannpay.BR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH {
    public static final int[] ivfTYNl = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final JQAVH[] osx7Pl0E = aXYSYCVY();
    public final int[] aXYSYCVY;
    public final AAnYcst[] eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final MY3jR[] aXYSYCVY;
        public final int eszJ2B0a;

        public AAnYcst(int i10, MY3jR... mY3jRArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = mY3jRArr;
        }

        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public int eLbhX59K() {
            int iEszJ2B0a = 0;
            for (MY3jR mY3jR : this.aXYSYCVY) {
                iEszJ2B0a += mY3jR.eszJ2B0a();
            }
            return iEszJ2B0a;
        }

        public MY3jR[] eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int zDWsfFRp() {
            return this.eszJ2B0a * eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public int eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public JQAVH(int i10, int[] iArr, AAnYcst... aAnYcstArr) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = iArr;
        this.eLbhX59K = aAnYcstArr;
        int iAXYSYCVY = aAnYcstArr[0].aXYSYCVY();
        int iEszJ2B0a = 0;
        for (MY3jR mY3jR : aAnYcstArr[0].eszJ2B0a()) {
            iEszJ2B0a += mY3jR.eszJ2B0a() * (mY3jR.aXYSYCVY() + iAXYSYCVY);
        }
        this.zDWsfFRp = iEszJ2B0a;
    }

    public static JQAVH[] aXYSYCVY() {
        return new JQAVH[]{new JQAVH(1, new int[0], new AAnYcst(7, new MY3jR(1, 19)), new AAnYcst(10, new MY3jR(1, 16)), new AAnYcst(13, new MY3jR(1, 13)), new AAnYcst(17, new MY3jR(1, 9))), new JQAVH(2, new int[]{6, 18}, new AAnYcst(10, new MY3jR(1, 34)), new AAnYcst(16, new MY3jR(1, 28)), new AAnYcst(22, new MY3jR(1, 22)), new AAnYcst(28, new MY3jR(1, 16))), new JQAVH(3, new int[]{6, 22}, new AAnYcst(15, new MY3jR(1, 55)), new AAnYcst(26, new MY3jR(1, 44)), new AAnYcst(18, new MY3jR(2, 17)), new AAnYcst(22, new MY3jR(2, 13))), new JQAVH(4, new int[]{6, 26}, new AAnYcst(20, new MY3jR(1, 80)), new AAnYcst(18, new MY3jR(2, 32)), new AAnYcst(26, new MY3jR(2, 24)), new AAnYcst(16, new MY3jR(4, 9))), new JQAVH(5, new int[]{6, 30}, new AAnYcst(26, new MY3jR(1, 108)), new AAnYcst(24, new MY3jR(2, 43)), new AAnYcst(18, new MY3jR(2, 15), new MY3jR(2, 16)), new AAnYcst(22, new MY3jR(2, 11), new MY3jR(2, 12))), new JQAVH(6, new int[]{6, 34}, new AAnYcst(18, new MY3jR(2, 68)), new AAnYcst(16, new MY3jR(4, 27)), new AAnYcst(24, new MY3jR(4, 19)), new AAnYcst(28, new MY3jR(4, 15))), new JQAVH(7, new int[]{6, 22, 38}, new AAnYcst(20, new MY3jR(2, 78)), new AAnYcst(18, new MY3jR(4, 31)), new AAnYcst(18, new MY3jR(2, 14), new MY3jR(4, 15)), new AAnYcst(26, new MY3jR(4, 13), new MY3jR(1, 14))), new JQAVH(8, new int[]{6, 24, 42}, new AAnYcst(24, new MY3jR(2, 97)), new AAnYcst(22, new MY3jR(2, 38), new MY3jR(2, 39)), new AAnYcst(22, new MY3jR(4, 18), new MY3jR(2, 19)), new AAnYcst(26, new MY3jR(4, 14), new MY3jR(2, 15))), new JQAVH(9, new int[]{6, 26, 46}, new AAnYcst(30, new MY3jR(2, 116)), new AAnYcst(22, new MY3jR(3, 36), new MY3jR(2, 37)), new AAnYcst(20, new MY3jR(4, 16), new MY3jR(4, 17)), new AAnYcst(24, new MY3jR(4, 12), new MY3jR(4, 13))), new JQAVH(10, new int[]{6, 28, 50}, new AAnYcst(18, new MY3jR(2, 68), new MY3jR(2, 69)), new AAnYcst(26, new MY3jR(4, 43), new MY3jR(1, 44)), new AAnYcst(24, new MY3jR(6, 19), new MY3jR(2, 20)), new AAnYcst(28, new MY3jR(6, 15), new MY3jR(2, 16))), new JQAVH(11, new int[]{6, 30, 54}, new AAnYcst(20, new MY3jR(4, 81)), new AAnYcst(30, new MY3jR(1, 50), new MY3jR(4, 51)), new AAnYcst(28, new MY3jR(4, 22), new MY3jR(4, 23)), new AAnYcst(24, new MY3jR(3, 12), new MY3jR(8, 13))), new JQAVH(12, new int[]{6, 32, 58}, new AAnYcst(24, new MY3jR(2, 92), new MY3jR(2, 93)), new AAnYcst(22, new MY3jR(6, 36), new MY3jR(2, 37)), new AAnYcst(26, new MY3jR(4, 20), new MY3jR(6, 21)), new AAnYcst(28, new MY3jR(7, 14), new MY3jR(4, 15))), new JQAVH(13, new int[]{6, 34, 62}, new AAnYcst(26, new MY3jR(4, 107)), new AAnYcst(22, new MY3jR(8, 37), new MY3jR(1, 38)), new AAnYcst(24, new MY3jR(8, 20), new MY3jR(4, 21)), new AAnYcst(22, new MY3jR(12, 11), new MY3jR(4, 12))), new JQAVH(14, new int[]{6, 26, 46, 66}, new AAnYcst(30, new MY3jR(3, 115), new MY3jR(1, 116)), new AAnYcst(24, new MY3jR(4, 40), new MY3jR(5, 41)), new AAnYcst(20, new MY3jR(11, 16), new MY3jR(5, 17)), new AAnYcst(24, new MY3jR(11, 12), new MY3jR(5, 13))), new JQAVH(15, new int[]{6, 26, 48, 70}, new AAnYcst(22, new MY3jR(5, 87), new MY3jR(1, 88)), new AAnYcst(24, new MY3jR(5, 41), new MY3jR(5, 42)), new AAnYcst(30, new MY3jR(5, 24), new MY3jR(7, 25)), new AAnYcst(24, new MY3jR(11, 12), new MY3jR(7, 13))), new JQAVH(16, new int[]{6, 26, 50, 74}, new AAnYcst(24, new MY3jR(5, 98), new MY3jR(1, 99)), new AAnYcst(28, new MY3jR(7, 45), new MY3jR(3, 46)), new AAnYcst(24, new MY3jR(15, 19), new MY3jR(2, 20)), new AAnYcst(30, new MY3jR(3, 15), new MY3jR(13, 16))), new JQAVH(17, new int[]{6, 30, 54, 78}, new AAnYcst(28, new MY3jR(1, 107), new MY3jR(5, 108)), new AAnYcst(28, new MY3jR(10, 46), new MY3jR(1, 47)), new AAnYcst(28, new MY3jR(1, 22), new MY3jR(15, 23)), new AAnYcst(28, new MY3jR(2, 14), new MY3jR(17, 15))), new JQAVH(18, new int[]{6, 30, 56, 82}, new AAnYcst(30, new MY3jR(5, 120), new MY3jR(1, 121)), new AAnYcst(26, new MY3jR(9, 43), new MY3jR(4, 44)), new AAnYcst(28, new MY3jR(17, 22), new MY3jR(1, 23)), new AAnYcst(28, new MY3jR(2, 14), new MY3jR(19, 15))), new JQAVH(19, new int[]{6, 30, 58, 86}, new AAnYcst(28, new MY3jR(3, 113), new MY3jR(4, 114)), new AAnYcst(26, new MY3jR(3, 44), new MY3jR(11, 45)), new AAnYcst(26, new MY3jR(17, 21), new MY3jR(4, 22)), new AAnYcst(26, new MY3jR(9, 13), new MY3jR(16, 14))), new JQAVH(20, new int[]{6, 34, 62, 90}, new AAnYcst(28, new MY3jR(3, 107), new MY3jR(5, 108)), new AAnYcst(26, new MY3jR(3, 41), new MY3jR(13, 42)), new AAnYcst(30, new MY3jR(15, 24), new MY3jR(5, 25)), new AAnYcst(28, new MY3jR(15, 15), new MY3jR(10, 16))), new JQAVH(21, new int[]{6, 28, 50, 72, 94}, new AAnYcst(28, new MY3jR(4, 116), new MY3jR(4, 117)), new AAnYcst(26, new MY3jR(17, 42)), new AAnYcst(28, new MY3jR(17, 22), new MY3jR(6, 23)), new AAnYcst(30, new MY3jR(19, 16), new MY3jR(6, 17))), new JQAVH(22, new int[]{6, 26, 50, 74, 98}, new AAnYcst(28, new MY3jR(2, 111), new MY3jR(7, 112)), new AAnYcst(28, new MY3jR(17, 46)), new AAnYcst(30, new MY3jR(7, 24), new MY3jR(16, 25)), new AAnYcst(24, new MY3jR(34, 13))), new JQAVH(23, new int[]{6, 30, 54, 78, 102}, new AAnYcst(30, new MY3jR(4, 121), new MY3jR(5, 122)), new AAnYcst(28, new MY3jR(4, 47), new MY3jR(14, 48)), new AAnYcst(30, new MY3jR(11, 24), new MY3jR(14, 25)), new AAnYcst(30, new MY3jR(16, 15), new MY3jR(14, 16))), new JQAVH(24, new int[]{6, 28, 54, 80, 106}, new AAnYcst(30, new MY3jR(6, 117), new MY3jR(4, 118)), new AAnYcst(28, new MY3jR(6, 45), new MY3jR(14, 46)), new AAnYcst(30, new MY3jR(11, 24), new MY3jR(16, 25)), new AAnYcst(30, new MY3jR(30, 16), new MY3jR(2, 17))), new JQAVH(25, new int[]{6, 32, 58, 84, 110}, new AAnYcst(26, new MY3jR(8, 106), new MY3jR(4, 107)), new AAnYcst(28, new MY3jR(8, 47), new MY3jR(13, 48)), new AAnYcst(30, new MY3jR(7, 24), new MY3jR(22, 25)), new AAnYcst(30, new MY3jR(22, 15), new MY3jR(13, 16))), new JQAVH(26, new int[]{6, 30, 58, 86, 114}, new AAnYcst(28, new MY3jR(10, 114), new MY3jR(2, 115)), new AAnYcst(28, new MY3jR(19, 46), new MY3jR(4, 47)), new AAnYcst(28, new MY3jR(28, 22), new MY3jR(6, 23)), new AAnYcst(30, new MY3jR(33, 16), new MY3jR(4, 17))), new JQAVH(27, new int[]{6, 34, 62, 90, 118}, new AAnYcst(30, new MY3jR(8, 122), new MY3jR(4, 123)), new AAnYcst(28, new MY3jR(22, 45), new MY3jR(3, 46)), new AAnYcst(30, new MY3jR(8, 23), new MY3jR(26, 24)), new AAnYcst(30, new MY3jR(12, 15), new MY3jR(28, 16))), new JQAVH(28, new int[]{6, 26, 50, 74, 98, 122}, new AAnYcst(30, new MY3jR(3, 117), new MY3jR(10, 118)), new AAnYcst(28, new MY3jR(3, 45), new MY3jR(23, 46)), new AAnYcst(30, new MY3jR(4, 24), new MY3jR(31, 25)), new AAnYcst(30, new MY3jR(11, 15), new MY3jR(31, 16))), new JQAVH(29, new int[]{6, 30, 54, 78, 102, 126}, new AAnYcst(30, new MY3jR(7, 116), new MY3jR(7, 117)), new AAnYcst(28, new MY3jR(21, 45), new MY3jR(7, 46)), new AAnYcst(30, new MY3jR(1, 23), new MY3jR(37, 24)), new AAnYcst(30, new MY3jR(19, 15), new MY3jR(26, 16))), new JQAVH(30, new int[]{6, 26, 52, 78, 104, 130}, new AAnYcst(30, new MY3jR(5, 115), new MY3jR(10, 116)), new AAnYcst(28, new MY3jR(19, 47), new MY3jR(10, 48)), new AAnYcst(30, new MY3jR(15, 24), new MY3jR(25, 25)), new AAnYcst(30, new MY3jR(23, 15), new MY3jR(25, 16))), new JQAVH(31, new int[]{6, 30, 56, 82, 108, 134}, new AAnYcst(30, new MY3jR(13, 115), new MY3jR(3, 116)), new AAnYcst(28, new MY3jR(2, 46), new MY3jR(29, 47)), new AAnYcst(30, new MY3jR(42, 24), new MY3jR(1, 25)), new AAnYcst(30, new MY3jR(23, 15), new MY3jR(28, 16))), new JQAVH(32, new int[]{6, 34, 60, 86, 112, BR.view}, new AAnYcst(30, new MY3jR(17, 115)), new AAnYcst(28, new MY3jR(10, 46), new MY3jR(23, 47)), new AAnYcst(30, new MY3jR(10, 24), new MY3jR(35, 25)), new AAnYcst(30, new MY3jR(19, 15), new MY3jR(35, 16))), new JQAVH(33, new int[]{6, 30, 58, 86, 114, 142}, new AAnYcst(30, new MY3jR(17, 115), new MY3jR(1, 116)), new AAnYcst(28, new MY3jR(14, 46), new MY3jR(21, 47)), new AAnYcst(30, new MY3jR(29, 24), new MY3jR(19, 25)), new AAnYcst(30, new MY3jR(11, 15), new MY3jR(46, 16))), new JQAVH(34, new int[]{6, 34, 62, 90, 118, 146}, new AAnYcst(30, new MY3jR(13, 115), new MY3jR(6, 116)), new AAnYcst(28, new MY3jR(14, 46), new MY3jR(23, 47)), new AAnYcst(30, new MY3jR(44, 24), new MY3jR(7, 25)), new AAnYcst(30, new MY3jR(59, 16), new MY3jR(1, 17))), new JQAVH(35, new int[]{6, 30, 54, 78, 102, 126, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN}, new AAnYcst(30, new MY3jR(12, 121), new MY3jR(7, 122)), new AAnYcst(28, new MY3jR(12, 47), new MY3jR(26, 48)), new AAnYcst(30, new MY3jR(39, 24), new MY3jR(14, 25)), new AAnYcst(30, new MY3jR(22, 15), new MY3jR(41, 16))), new JQAVH(36, new int[]{6, 24, 50, 76, 102, 128, Constants.ACTION_PASSWORD_FOUND}, new AAnYcst(30, new MY3jR(6, 121), new MY3jR(14, 122)), new AAnYcst(28, new MY3jR(6, 47), new MY3jR(34, 48)), new AAnYcst(30, new MY3jR(46, 24), new MY3jR(10, 25)), new AAnYcst(30, new MY3jR(2, 15), new MY3jR(64, 16))), new JQAVH(37, new int[]{6, 28, 54, 80, 106, 132, Constants.ACTION_INCORRECT_OTP}, new AAnYcst(30, new MY3jR(17, 122), new MY3jR(4, 123)), new AAnYcst(28, new MY3jR(29, 46), new MY3jR(14, 47)), new AAnYcst(30, new MY3jR(49, 24), new MY3jR(10, 25)), new AAnYcst(30, new MY3jR(24, 15), new MY3jR(46, 16))), new JQAVH(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new AAnYcst(30, new MY3jR(4, 122), new MY3jR(18, 123)), new AAnYcst(28, new MY3jR(13, 46), new MY3jR(32, 47)), new AAnYcst(30, new MY3jR(48, 24), new MY3jR(14, 25)), new AAnYcst(30, new MY3jR(42, 15), new MY3jR(32, 16))), new JQAVH(39, new int[]{6, 26, 54, 82, 110, BR.view, 166}, new AAnYcst(30, new MY3jR(20, 117), new MY3jR(4, 118)), new AAnYcst(28, new MY3jR(40, 47), new MY3jR(7, 48)), new AAnYcst(30, new MY3jR(43, 24), new MY3jR(22, 25)), new AAnYcst(30, new MY3jR(10, 15), new MY3jR(67, 16))), new JQAVH(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new AAnYcst(30, new MY3jR(19, 118), new MY3jR(6, 119)), new AAnYcst(28, new MY3jR(18, 47), new MY3jR(31, 48)), new AAnYcst(30, new MY3jR(34, 24), new MY3jR(34, 25)), new AAnYcst(30, new MY3jR(20, 15), new MY3jR(61, 16)))};
    }

    public static JQAVH dUI84(int i10) throws GU39Hcg {
        if (i10 % 4 != 1) {
            throw GU39Hcg.getFormatInstance();
        }
        try {
            return rjljd6i((i10 - 17) / 4);
        } catch (IllegalArgumentException unused) {
            throw GU39Hcg.getFormatInstance();
        }
    }

    public static JQAVH eLbhX59K(int i10) {
        int i11 = IntCompanionObject.MAX_VALUE;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = ivfTYNl;
            if (i12 >= iArr.length) {
                if (i11 <= 3) {
                    return rjljd6i(i13);
                }
                return null;
            }
            int i14 = iArr[i12];
            if (i14 == i10) {
                return rjljd6i(i12 + 7);
            }
            int iIvfTYNl = W7Cnq5.ivfTYNl(i10, i14);
            if (iIvfTYNl < i11) {
                i13 = i12 + 7;
                i11 = iIvfTYNl;
            }
            i12++;
        }
    }

    public static JQAVH rjljd6i(int i10) {
        if (i10 <= 0 || i10 > 40) {
            throw new IllegalArgumentException();
        }
        return osx7Pl0E[i10 - 1];
    }

    public p095d1.AAnYcst eszJ2B0a() {
        int iIvfTYNl = ivfTYNl();
        p095d1.AAnYcst aAnYcst = new p095d1.AAnYcst(iIvfTYNl);
        aAnYcst.jAM6dcNA(0, 0, 9, 9);
        int i10 = iIvfTYNl - 8;
        aAnYcst.jAM6dcNA(i10, 0, 8, 9);
        aAnYcst.jAM6dcNA(0, i10, 9, 8);
        int length = this.aXYSYCVY.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = this.aXYSYCVY[i11] - 2;
            for (int i13 = 0; i13 < length; i13++) {
                if ((i11 != 0 || (i13 != 0 && i13 != length - 1)) && (i11 != length - 1 || i13 != 0)) {
                    aAnYcst.jAM6dcNA(this.aXYSYCVY[i13] - 2, i12, 5, 5);
                }
            }
        }
        int i14 = iIvfTYNl - 17;
        aAnYcst.jAM6dcNA(6, 9, 1, i14);
        aAnYcst.jAM6dcNA(9, 6, i14, 1);
        if (this.eszJ2B0a > 6) {
            int i15 = iIvfTYNl - 11;
            aAnYcst.jAM6dcNA(i15, 0, 3, 6);
            aAnYcst.jAM6dcNA(0, i15, 6, 3);
        }
        return aAnYcst;
    }

    public int ivfTYNl() {
        return (this.eszJ2B0a * 4) + 17;
    }

    public int oZ7qYn() {
        return this.zDWsfFRp;
    }

    public AAnYcst osx7Pl0E(XbU7b xbU7b) {
        return this.eLbhX59K[xbU7b.ordinal()];
    }

    public String toString() {
        return String.valueOf(this.eszJ2B0a);
    }

    public int[] zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public int zPJpxWz() {
        return this.eszJ2B0a;
    }
}
