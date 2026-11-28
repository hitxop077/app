package p581t1;

import com.google.zxing.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends W7Cnq5 {
    public final boolean eLbhX59K;

    public GU39Hcg(RFQ3AA8 rfq3aa8, boolean z10) {
        super(rfq3aa8);
        this.eLbhX59K = z10;
    }

    public void dUI84(MY3jR mY3jR) {
        LNd998w[] lNd998wArrZDWsfFRp = zDWsfFRp();
        uTIfLNK0();
        q1ORKN(lNd998wArrZDWsfFRp, mY3jR);
        RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a();
        NUIvmoc nUIvmocOZ7qYn = this.eLbhX59K ? rfq3aa8EszJ2B0a.oZ7qYn() : rfq3aa8EszJ2B0a.rjljd6i();
        NUIvmoc nUIvmocAXYSYCVY = this.eLbhX59K ? rfq3aa8EszJ2B0a.aXYSYCVY() : rfq3aa8EszJ2B0a.eLbhX59K();
        int iIvfTYNl = ivfTYNl((int) nUIvmocOZ7qYn.zDWsfFRp());
        int iIvfTYNl2 = ivfTYNl((int) nUIvmocAXYSYCVY.zDWsfFRp());
        int iELbhX59K = -1;
        int i10 = 0;
        int iMax = 1;
        while (iIvfTYNl < iIvfTYNl2) {
            LNd998w lNd998w = lNd998wArrZDWsfFRp[iIvfTYNl];
            if (lNd998w != null) {
                int iELbhX59K2 = lNd998w.eLbhX59K() - iELbhX59K;
                if (iELbhX59K2 == 0) {
                    i10++;
                } else {
                    if (iELbhX59K2 == 1) {
                        iMax = Math.max(iMax, i10);
                        iELbhX59K = lNd998w.eLbhX59K();
                    } else if (iELbhX59K2 < 0 || lNd998w.eLbhX59K() >= mY3jR.eLbhX59K() || iELbhX59K2 > iIvfTYNl) {
                        lNd998wArrZDWsfFRp[iIvfTYNl] = null;
                    } else {
                        if (iMax > 2) {
                            iELbhX59K2 *= iMax - 2;
                        }
                        boolean z10 = iELbhX59K2 >= iIvfTYNl;
                        for (int i11 = 1; i11 <= iELbhX59K2 && !z10; i11++) {
                            z10 = lNd998wArrZDWsfFRp[iIvfTYNl - i11] != null;
                        }
                        if (z10) {
                            lNd998wArrZDWsfFRp[iIvfTYNl] = null;
                        } else {
                            iELbhX59K = lNd998w.eLbhX59K();
                        }
                    }
                    i10 = 1;
                }
            }
            iIvfTYNl++;
        }
    }

    public final void oZ7qYn(MY3jR mY3jR) {
        RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a();
        NUIvmoc nUIvmocOZ7qYn = this.eLbhX59K ? rfq3aa8EszJ2B0a.oZ7qYn() : rfq3aa8EszJ2B0a.rjljd6i();
        NUIvmoc nUIvmocAXYSYCVY = this.eLbhX59K ? rfq3aa8EszJ2B0a.aXYSYCVY() : rfq3aa8EszJ2B0a.eLbhX59K();
        int iIvfTYNl = ivfTYNl((int) nUIvmocAXYSYCVY.zDWsfFRp());
        LNd998w[] lNd998wArrZDWsfFRp = zDWsfFRp();
        int iELbhX59K = -1;
        int i10 = 0;
        int iMax = 1;
        for (int iIvfTYNl2 = ivfTYNl((int) nUIvmocOZ7qYn.zDWsfFRp()); iIvfTYNl2 < iIvfTYNl; iIvfTYNl2++) {
            LNd998w lNd998w = lNd998wArrZDWsfFRp[iIvfTYNl2];
            if (lNd998w != null) {
                lNd998w.zPJpxWz();
                int iELbhX59K2 = lNd998w.eLbhX59K() - iELbhX59K;
                if (iELbhX59K2 == 0) {
                    i10++;
                } else {
                    if (iELbhX59K2 == 1) {
                        iMax = Math.max(iMax, i10);
                        iELbhX59K = lNd998w.eLbhX59K();
                    } else if (lNd998w.eLbhX59K() >= mY3jR.eLbhX59K()) {
                        lNd998wArrZDWsfFRp[iIvfTYNl2] = null;
                    } else {
                        iELbhX59K = lNd998w.eLbhX59K();
                    }
                    i10 = 1;
                }
            }
        }
    }

    public final void q1ORKN(LNd998w[] lNd998wArr, MY3jR mY3jR) {
        for (int i10 = 0; i10 < lNd998wArr.length; i10++) {
            LNd998w lNd998w = lNd998wArr[i10];
            if (lNd998w != null) {
                int iIvfTYNl = lNd998w.ivfTYNl() % 30;
                int iELbhX59K = lNd998w.eLbhX59K();
                if (iELbhX59K > mY3jR.eLbhX59K()) {
                    lNd998wArr[i10] = null;
                } else {
                    if (!this.eLbhX59K) {
                        iELbhX59K += 2;
                    }
                    int i11 = iELbhX59K % 3;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 == 2 && iIvfTYNl + 1 != mY3jR.eszJ2B0a()) {
                                lNd998wArr[i10] = null;
                            }
                        } else if (iIvfTYNl / 3 != mY3jR.aXYSYCVY() || iIvfTYNl % 3 != mY3jR.zDWsfFRp()) {
                            lNd998wArr[i10] = null;
                        }
                    } else if ((iIvfTYNl * 3) + 1 != mY3jR.ivfTYNl()) {
                        lNd998wArr[i10] = null;
                    }
                }
            }
        }
    }

    public boolean qLLw0g() {
        return this.eLbhX59K;
    }

    public MY3jR rjljd6i() {
        LNd998w[] lNd998wArrZDWsfFRp = zDWsfFRp();
        AAnYcst aAnYcst = new AAnYcst();
        AAnYcst aAnYcst2 = new AAnYcst();
        AAnYcst aAnYcst3 = new AAnYcst();
        AAnYcst aAnYcst4 = new AAnYcst();
        for (LNd998w lNd998w : lNd998wArrZDWsfFRp) {
            if (lNd998w != null) {
                lNd998w.zPJpxWz();
                int iIvfTYNl = lNd998w.ivfTYNl() % 30;
                int iELbhX59K = lNd998w.eLbhX59K();
                if (!this.eLbhX59K) {
                    iELbhX59K += 2;
                }
                int i10 = iELbhX59K % 3;
                if (i10 == 0) {
                    aAnYcst2.aXYSYCVY((iIvfTYNl * 3) + 1);
                } else if (i10 == 1) {
                    aAnYcst4.aXYSYCVY(iIvfTYNl / 3);
                    aAnYcst3.aXYSYCVY(iIvfTYNl % 3);
                } else if (i10 == 2) {
                    aAnYcst.aXYSYCVY(iIvfTYNl + 1);
                }
            }
        }
        if (aAnYcst.eszJ2B0a().length == 0 || aAnYcst2.eszJ2B0a().length == 0 || aAnYcst3.eszJ2B0a().length == 0 || aAnYcst4.eszJ2B0a().length == 0 || aAnYcst.eszJ2B0a()[0] <= 0 || aAnYcst2.eszJ2B0a()[0] + aAnYcst3.eszJ2B0a()[0] < 3 || aAnYcst2.eszJ2B0a()[0] + aAnYcst3.eszJ2B0a()[0] > 90) {
            return null;
        }
        MY3jR mY3jR = new MY3jR(aAnYcst.eszJ2B0a()[0], aAnYcst2.eszJ2B0a()[0], aAnYcst3.eszJ2B0a()[0], aAnYcst4.eszJ2B0a()[0]);
        q1ORKN(lNd998wArrZDWsfFRp, mY3jR);
        return mY3jR;
    }

    @Override // p581t1.W7Cnq5
    public String toString() {
        return "IsLeft: " + this.eLbhX59K + '\n' + super.toString();
    }

    public final void uTIfLNK0() {
        for (LNd998w lNd998w : zDWsfFRp()) {
            if (lNd998w != null) {
                lNd998w.zPJpxWz();
            }
        }
    }

    public int[] zPJpxWz() {
        int iELbhX59K;
        MY3jR mY3jRRjljd6i = rjljd6i();
        if (mY3jRRjljd6i == null) {
            return null;
        }
        oZ7qYn(mY3jRRjljd6i);
        int iELbhX59K2 = mY3jRRjljd6i.eLbhX59K();
        int[] iArr = new int[iELbhX59K2];
        for (LNd998w lNd998w : zDWsfFRp()) {
            if (lNd998w != null && (iELbhX59K = lNd998w.eLbhX59K()) < iELbhX59K2) {
                iArr[iELbhX59K] = iArr[iELbhX59K] + 1;
            }
        }
        return iArr;
    }
}
