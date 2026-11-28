package A1;

import com.google.zxing.JmXmcSi;
import easypay.manager.Constants;
import net.one97.paytm.scannpay.BR;
import p729y1.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static final int[][] eszJ2B0a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] aXYSYCVY = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] eLbhX59K = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, BR.view, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN}, new int[]{6, 24, 50, 76, 102, 128, Constants.ACTION_PASSWORD_FOUND}, new int[]{6, 28, 54, 80, 106, 132, Constants.ACTION_INCORRECT_OTP}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, BR.view, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] zDWsfFRp = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    public static int aXYSYCVY(int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iUYRSwDm = uYRSwDm(i11);
        int iUYRSwDm2 = i10 << (iUYRSwDm - 1);
        while (uYRSwDm(iUYRSwDm2) >= iUYRSwDm) {
            iUYRSwDm2 ^= i11 << (uYRSwDm(iUYRSwDm2) - iUYRSwDm);
        }
        return iUYRSwDm2;
    }

    public static void dUI84(int i10, int i11, AAnYcst aAnYcst) throws JmXmcSi {
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = i10 + i12;
            if (!yxejkub(aAnYcst.aXYSYCVY(i13, i11))) {
                throw new JmXmcSi();
            }
            aAnYcst.osx7Pl0E(i13, i11, 0);
        }
    }

    public static void eLbhX59K(AAnYcst aAnYcst) {
        aAnYcst.eszJ2B0a((byte) -1);
    }

    public static void eszJ2B0a(p095d1.MY3jR mY3jR, p729y1.XbU7b xbU7b, JQAVH jqavh, int i10, AAnYcst aAnYcst) throws JmXmcSi {
        eLbhX59K(aAnYcst);
        zDWsfFRp(jqavh, aAnYcst);
        q1ORKN(xbU7b, i10, aAnYcst);
        rtsRj(jqavh, aAnYcst);
        osx7Pl0E(mY3jR, i10, aAnYcst);
    }

    public static void ivfTYNl(AAnYcst aAnYcst) throws JmXmcSi {
        if (aAnYcst.aXYSYCVY(8, aAnYcst.zDWsfFRp() - 8) == 0) {
            throw new JmXmcSi();
        }
        aAnYcst.osx7Pl0E(8, aAnYcst.zDWsfFRp() - 8, 1);
    }

    public static void jAM6dcNA(JQAVH jqavh, AAnYcst aAnYcst) {
        if (jqavh.zPJpxWz() < 2) {
            return;
        }
        int[] iArr = eLbhX59K[jqavh.zPJpxWz() - 1];
        for (int i10 : iArr) {
            if (i10 >= 0) {
                for (int i11 : iArr) {
                    if (i11 >= 0 && yxejkub(aAnYcst.aXYSYCVY(i11, i10))) {
                        oZ7qYn(i11 - 2, i10 - 2, aAnYcst);
                    }
                }
            }
        }
    }

    public static void mTWLV(p729y1.XbU7b xbU7b, int i10, p095d1.MY3jR mY3jR) throws JmXmcSi {
        if (!XbU7b.aXYSYCVY(i10)) {
            throw new JmXmcSi("Invalid mask pattern");
        }
        int bits = (xbU7b.getBits() << 3) | i10;
        mY3jR.eLbhX59K(bits, 5);
        mY3jR.eLbhX59K(aXYSYCVY(bits, 1335), 10);
        p095d1.MY3jR mY3jR2 = new p095d1.MY3jR();
        mY3jR2.eLbhX59K(21522, 15);
        mY3jR.sMxPLer(mY3jR2);
        if (mY3jR.uYRSwDm() == 15) {
            return;
        }
        throw new JmXmcSi("should not happen but we got: " + mY3jR.uYRSwDm());
    }

    public static void oZ7qYn(int i10, int i11, AAnYcst aAnYcst) {
        for (int i12 = 0; i12 < 5; i12++) {
            int[] iArr = aXYSYCVY[i12];
            for (int i13 = 0; i13 < 5; i13++) {
                aAnYcst.osx7Pl0E(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    public static void osx7Pl0E(p095d1.MY3jR mY3jR, int i10, AAnYcst aAnYcst) throws JmXmcSi {
        boolean zOZ7qYn;
        int iIvfTYNl = aAnYcst.ivfTYNl() - 1;
        int iZDWsfFRp = aAnYcst.zDWsfFRp() - 1;
        int i11 = 0;
        int i12 = -1;
        while (iIvfTYNl > 0) {
            if (iIvfTYNl == 6) {
                iIvfTYNl--;
            }
            while (iZDWsfFRp >= 0 && iZDWsfFRp < aAnYcst.zDWsfFRp()) {
                for (int i13 = 0; i13 < 2; i13++) {
                    int i14 = iIvfTYNl - i13;
                    if (yxejkub(aAnYcst.aXYSYCVY(i14, iZDWsfFRp))) {
                        if (i11 < mY3jR.uYRSwDm()) {
                            zOZ7qYn = mY3jR.oZ7qYn(i11);
                            i11++;
                        } else {
                            zOZ7qYn = false;
                        }
                        if (i10 != -1 && LNd998w.osx7Pl0E(i10, i14, iZDWsfFRp)) {
                            zOZ7qYn = !zOZ7qYn;
                        }
                        aAnYcst.dUI84(i14, iZDWsfFRp, zOZ7qYn);
                    }
                }
                iZDWsfFRp += i12;
            }
            i12 = -i12;
            iZDWsfFRp += i12;
            iIvfTYNl -= 2;
        }
        if (i11 == mY3jR.uYRSwDm()) {
            return;
        }
        throw new JmXmcSi("Not all bits consumed: " + i11 + '/' + mY3jR.uYRSwDm());
    }

    public static void q1ORKN(p729y1.XbU7b xbU7b, int i10, AAnYcst aAnYcst) throws JmXmcSi {
        p095d1.MY3jR mY3jR = new p095d1.MY3jR();
        mTWLV(xbU7b, i10, mY3jR);
        for (int i11 = 0; i11 < mY3jR.uYRSwDm(); i11++) {
            boolean zOZ7qYn = mY3jR.oZ7qYn((mY3jR.uYRSwDm() - 1) - i11);
            int[] iArr = zDWsfFRp[i11];
            aAnYcst.dUI84(iArr[0], iArr[1], zOZ7qYn);
            if (i11 < 8) {
                aAnYcst.dUI84((aAnYcst.ivfTYNl() - i11) - 1, 8, zOZ7qYn);
            } else {
                aAnYcst.dUI84(8, (aAnYcst.zDWsfFRp() - 7) + (i11 - 8), zOZ7qYn);
            }
        }
    }

    public static void qLLw0g(AAnYcst aAnYcst) {
        int i10 = 8;
        while (i10 < aAnYcst.ivfTYNl() - 8) {
            int i11 = i10 + 1;
            int i12 = i11 % 2;
            if (yxejkub(aAnYcst.aXYSYCVY(i10, 6))) {
                aAnYcst.osx7Pl0E(i10, 6, i12);
            }
            if (yxejkub(aAnYcst.aXYSYCVY(6, i10))) {
                aAnYcst.osx7Pl0E(6, i10, i12);
            }
            i10 = i11;
        }
    }

    public static void rJCQt16(JQAVH jqavh, p095d1.MY3jR mY3jR) throws JmXmcSi {
        mY3jR.eLbhX59K(jqavh.zPJpxWz(), 6);
        mY3jR.eLbhX59K(aXYSYCVY(jqavh.zPJpxWz(), 7973), 12);
        if (mY3jR.uYRSwDm() == 18) {
            return;
        }
        throw new JmXmcSi("should not happen but we got: " + mY3jR.uYRSwDm());
    }

    public static void rjljd6i(int i10, int i11, AAnYcst aAnYcst) {
        for (int i12 = 0; i12 < 7; i12++) {
            int[] iArr = eszJ2B0a[i12];
            for (int i13 = 0; i13 < 7; i13++) {
                aAnYcst.osx7Pl0E(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    public static void rtsRj(JQAVH jqavh, AAnYcst aAnYcst) throws JmXmcSi {
        if (jqavh.zPJpxWz() < 7) {
            return;
        }
        p095d1.MY3jR mY3jR = new p095d1.MY3jR();
        rJCQt16(jqavh, mY3jR);
        int i10 = 17;
        for (int i11 = 0; i11 < 6; i11++) {
            for (int i12 = 0; i12 < 3; i12++) {
                boolean zOZ7qYn = mY3jR.oZ7qYn(i10);
                i10--;
                aAnYcst.dUI84(i11, (aAnYcst.zDWsfFRp() - 11) + i12, zOZ7qYn);
                aAnYcst.dUI84((aAnYcst.zDWsfFRp() - 11) + i12, i11, zOZ7qYn);
            }
        }
    }

    public static void uTIfLNK0(int i10, int i11, AAnYcst aAnYcst) throws JmXmcSi {
        for (int i12 = 0; i12 < 7; i12++) {
            int i13 = i11 + i12;
            if (!yxejkub(aAnYcst.aXYSYCVY(i10, i13))) {
                throw new JmXmcSi();
            }
            aAnYcst.osx7Pl0E(i10, i13, 0);
        }
    }

    public static int uYRSwDm(int i10) {
        return 32 - Integer.numberOfLeadingZeros(i10);
    }

    public static boolean yxejkub(int i10) {
        return i10 == -1;
    }

    public static void zDWsfFRp(JQAVH jqavh, AAnYcst aAnYcst) throws JmXmcSi {
        zPJpxWz(aAnYcst);
        ivfTYNl(aAnYcst);
        jAM6dcNA(jqavh, aAnYcst);
        qLLw0g(aAnYcst);
    }

    public static void zPJpxWz(AAnYcst aAnYcst) throws JmXmcSi {
        int length = eszJ2B0a[0].length;
        rjljd6i(0, 0, aAnYcst);
        rjljd6i(aAnYcst.ivfTYNl() - length, 0, aAnYcst);
        rjljd6i(0, aAnYcst.ivfTYNl() - length, aAnYcst);
        dUI84(0, 7, aAnYcst);
        dUI84(aAnYcst.ivfTYNl() - 8, 7, aAnYcst);
        dUI84(0, aAnYcst.ivfTYNl() - 8, aAnYcst);
        uTIfLNK0(7, 0, aAnYcst);
        uTIfLNK0(aAnYcst.zDWsfFRp() - 8, 0, aAnYcst);
        uTIfLNK0(7, aAnYcst.zDWsfFRp() - 7, aAnYcst);
    }
}
