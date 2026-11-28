package p581t1;

import java.util.Formatter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public final W7Cnq5[] aXYSYCVY;
    public RFQ3AA8 eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final int zDWsfFRp;

    public XbU7b(MY3jR mY3jR, RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = mY3jR;
        int iEszJ2B0a = mY3jR.eszJ2B0a();
        this.zDWsfFRp = iEszJ2B0a;
        this.eLbhX59K = rfq3aa8;
        this.aXYSYCVY = new W7Cnq5[iEszJ2B0a + 2];
    }

    public static boolean aXYSYCVY(LNd998w lNd998w, LNd998w lNd998w2) {
        if (lNd998w2 == null || !lNd998w2.dUI84() || lNd998w2.eszJ2B0a() != lNd998w.eszJ2B0a()) {
            return false;
        }
        lNd998w.rjljd6i(lNd998w2.eLbhX59K());
        return true;
    }

    public static int eLbhX59K(int i10, int i11, LNd998w lNd998w) {
        if (lNd998w == null || lNd998w.dUI84()) {
            return i11;
        }
        if (!lNd998w.oZ7qYn(i10)) {
            return i11 + 1;
        }
        lNd998w.rjljd6i(i10);
        return 0;
    }

    public final void dUI84() {
        W7Cnq5[] w7Cnq5Arr = this.aXYSYCVY;
        W7Cnq5 w7Cnq5 = w7Cnq5Arr[0];
        if (w7Cnq5 == null || w7Cnq5Arr[this.zDWsfFRp + 1] == null) {
            return;
        }
        LNd998w[] lNd998wArrZDWsfFRp = w7Cnq5.zDWsfFRp();
        LNd998w[] lNd998wArrZDWsfFRp2 = this.aXYSYCVY[this.zDWsfFRp + 1].zDWsfFRp();
        for (int i10 = 0; i10 < lNd998wArrZDWsfFRp.length; i10++) {
            LNd998w lNd998w = lNd998wArrZDWsfFRp[i10];
            if (lNd998w != null && lNd998wArrZDWsfFRp2[i10] != null && lNd998w.eLbhX59K() == lNd998wArrZDWsfFRp2[i10].eLbhX59K()) {
                for (int i11 = 1; i11 <= this.zDWsfFRp; i11++) {
                    LNd998w lNd998w2 = this.aXYSYCVY[i11].zDWsfFRp()[i10];
                    if (lNd998w2 != null) {
                        lNd998w2.rjljd6i(lNd998wArrZDWsfFRp[i10].eLbhX59K());
                        if (!lNd998w2.dUI84()) {
                            this.aXYSYCVY[i11].zDWsfFRp()[i10] = null;
                        }
                    }
                }
            }
        }
    }

    public final void eszJ2B0a(W7Cnq5 w7Cnq5) {
        if (w7Cnq5 != null) {
            ((GU39Hcg) w7Cnq5).dUI84(this.eszJ2B0a);
        }
    }

    public final void ivfTYNl(int i10, int i11, LNd998w[] lNd998wArr) {
        LNd998w lNd998w = lNd998wArr[i11];
        LNd998w[] lNd998wArrZDWsfFRp = this.aXYSYCVY[i10 - 1].zDWsfFRp();
        W7Cnq5 w7Cnq5 = this.aXYSYCVY[i10 + 1];
        LNd998w[] lNd998wArrZDWsfFRp2 = w7Cnq5 != null ? w7Cnq5.zDWsfFRp() : lNd998wArrZDWsfFRp;
        LNd998w[] lNd998wArr2 = new LNd998w[14];
        lNd998wArr2[2] = lNd998wArrZDWsfFRp[i11];
        lNd998wArr2[3] = lNd998wArrZDWsfFRp2[i11];
        if (i11 > 0) {
            int i12 = i11 - 1;
            lNd998wArr2[0] = lNd998wArr[i12];
            lNd998wArr2[4] = lNd998wArrZDWsfFRp[i12];
            lNd998wArr2[5] = lNd998wArrZDWsfFRp2[i12];
        }
        if (i11 > 1) {
            int i13 = i11 - 2;
            lNd998wArr2[8] = lNd998wArr[i13];
            lNd998wArr2[10] = lNd998wArrZDWsfFRp[i13];
            lNd998wArr2[11] = lNd998wArrZDWsfFRp2[i13];
        }
        if (i11 < lNd998wArr.length - 1) {
            int i14 = i11 + 1;
            lNd998wArr2[1] = lNd998wArr[i14];
            lNd998wArr2[6] = lNd998wArrZDWsfFRp[i14];
            lNd998wArr2[7] = lNd998wArrZDWsfFRp2[i14];
        }
        if (i11 < lNd998wArr.length - 2) {
            int i15 = i11 + 2;
            lNd998wArr2[9] = lNd998wArr[i15];
            lNd998wArr2[12] = lNd998wArrZDWsfFRp[i15];
            lNd998wArr2[13] = lNd998wArrZDWsfFRp2[i15];
        }
        for (int i16 = 0; i16 < 14 && !aXYSYCVY(lNd998w, lNd998wArr2[i16]); i16++) {
        }
    }

    public void mTWLV(RFQ3AA8 rfq3aa8) {
        this.eLbhX59K = rfq3aa8;
    }

    public final int oZ7qYn() {
        W7Cnq5 w7Cnq5 = this.aXYSYCVY[0];
        if (w7Cnq5 == null) {
            return 0;
        }
        LNd998w[] lNd998wArrZDWsfFRp = w7Cnq5.zDWsfFRp();
        int i10 = 0;
        for (int i11 = 0; i11 < lNd998wArrZDWsfFRp.length; i11++) {
            LNd998w lNd998w = lNd998wArrZDWsfFRp[i11];
            if (lNd998w != null) {
                int iELbhX59K = lNd998w.eLbhX59K();
                int iELbhX59K2 = 0;
                for (int i12 = 1; i12 < this.zDWsfFRp + 1 && iELbhX59K2 < 2; i12++) {
                    LNd998w lNd998w2 = this.aXYSYCVY[i12].zDWsfFRp()[i11];
                    if (lNd998w2 != null) {
                        iELbhX59K2 = eLbhX59K(iELbhX59K, iELbhX59K2, lNd998w2);
                        if (!lNd998w2.dUI84()) {
                            i10++;
                        }
                    }
                }
            }
        }
        return i10;
    }

    public final int osx7Pl0E() {
        dUI84();
        return oZ7qYn() + rjljd6i();
    }

    public int q1ORKN() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public int qLLw0g() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public void rJCQt16(int i10, W7Cnq5 w7Cnq5) {
        this.aXYSYCVY[i10] = w7Cnq5;
    }

    public final int rjljd6i() {
        W7Cnq5[] w7Cnq5Arr = this.aXYSYCVY;
        int i10 = this.zDWsfFRp;
        if (w7Cnq5Arr[i10 + 1] == null) {
            return 0;
        }
        LNd998w[] lNd998wArrZDWsfFRp = w7Cnq5Arr[i10 + 1].zDWsfFRp();
        int i11 = 0;
        for (int i12 = 0; i12 < lNd998wArrZDWsfFRp.length; i12++) {
            LNd998w lNd998w = lNd998wArrZDWsfFRp[i12];
            if (lNd998w != null) {
                int iELbhX59K = lNd998w.eLbhX59K();
                int iELbhX59K2 = 0;
                for (int i13 = this.zDWsfFRp + 1; i13 > 0 && iELbhX59K2 < 2; i13--) {
                    LNd998w lNd998w2 = this.aXYSYCVY[i13].zDWsfFRp()[i12];
                    if (lNd998w2 != null) {
                        iELbhX59K2 = eLbhX59K(iELbhX59K, iELbhX59K2, lNd998w2);
                        if (!lNd998w2.dUI84()) {
                            i11++;
                        }
                    }
                }
            }
        }
        return i11;
    }

    public String toString() {
        W7Cnq5[] w7Cnq5Arr = this.aXYSYCVY;
        W7Cnq5 w7Cnq5 = w7Cnq5Arr[0];
        if (w7Cnq5 == null) {
            w7Cnq5 = w7Cnq5Arr[this.zDWsfFRp + 1];
        }
        Formatter formatter = new Formatter();
        for (int i10 = 0; i10 < w7Cnq5.zDWsfFRp().length; i10++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i10));
                for (int i11 = 0; i11 < this.zDWsfFRp + 2; i11++) {
                    W7Cnq5 w7Cnq6 = this.aXYSYCVY[i11];
                    if (w7Cnq6 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        LNd998w lNd998w = w7Cnq6.zDWsfFRp()[i10];
                        if (lNd998w == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(lNd998w.eLbhX59K()), Integer.valueOf(lNd998w.ivfTYNl()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        formatter.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    public RFQ3AA8 uTIfLNK0() {
        return this.eLbhX59K;
    }

    public W7Cnq5 uYRSwDm(int i10) {
        return this.aXYSYCVY[i10];
    }

    public W7Cnq5[] yxejkub() {
        eszJ2B0a(this.aXYSYCVY[0]);
        eszJ2B0a(this.aXYSYCVY[this.zDWsfFRp + 1]);
        int i10 = 928;
        while (true) {
            int iZDWsfFRp = zDWsfFRp();
            if (iZDWsfFRp <= 0 || iZDWsfFRp >= i10) {
                break;
            }
            i10 = iZDWsfFRp;
        }
        return this.aXYSYCVY;
    }

    public final int zDWsfFRp() {
        int iOsx7Pl0E = osx7Pl0E();
        if (iOsx7Pl0E == 0) {
            return 0;
        }
        for (int i10 = 1; i10 < this.zDWsfFRp + 1; i10++) {
            LNd998w[] lNd998wArrZDWsfFRp = this.aXYSYCVY[i10].zDWsfFRp();
            for (int i11 = 0; i11 < lNd998wArrZDWsfFRp.length; i11++) {
                LNd998w lNd998w = lNd998wArrZDWsfFRp[i11];
                if (lNd998w != null && !lNd998w.dUI84()) {
                    ivfTYNl(i10, i11, lNd998wArrZDWsfFRp);
                }
            }
        }
        return iOsx7Pl0E;
    }

    public int zPJpxWz() {
        return this.zDWsfFRp;
    }
}
