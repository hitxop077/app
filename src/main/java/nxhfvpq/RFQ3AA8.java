package nxhfvpq;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public N1vNRFSd aXYSYCVY;
    public boolean bsO5Vo;
    public N1vNRFSd dUI84;
    public N1vNRFSd eLbhX59K;
    public N1vNRFSd eszJ2B0a;
    public N1vNRFSd ivfTYNl;
    public boolean jAM6dcNA;
    public int mTWLV;
    public boolean n84TFkA9;
    public ArrayList oZ7qYn;
    public N1vNRFSd osx7Pl0E;
    public boolean oyaOvpOs;
    public int q1ORKN;
    public float qLLw0g = 0.0f;
    public boolean rJCQt16;
    public int rjljd6i;
    public boolean rtsRj;
    public int uTIfLNK0;
    public int uYRSwDm;
    public boolean yxejkub;
    public N1vNRFSd zDWsfFRp;
    public int zPJpxWz;

    public RFQ3AA8(N1vNRFSd n1vNRFSd, int i10, boolean z10) {
        this.eszJ2B0a = n1vNRFSd;
        this.mTWLV = i10;
        this.rJCQt16 = z10;
    }

    public static boolean eLbhX59K(N1vNRFSd n1vNRFSd, int i10) {
        if (n1vNRFSd.wZvYQ() == 8 || n1vNRFSd.oqgjooY[i10] != N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = n1vNRFSd.eImdmIyv[i10];
        return i11 == 0 || i11 == 3;
    }

    public final void aXYSYCVY() {
        int i10 = this.mTWLV * 2;
        N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        this.yxejkub = true;
        N1vNRFSd n1vNRFSd2 = n1vNRFSd;
        boolean z10 = false;
        while (!z10) {
            this.rjljd6i++;
            N1vNRFSd[] n1vNRFSdArr = n1vNRFSd.h50zL1N;
            int i11 = this.mTWLV;
            N1vNRFSd n1vNRFSd3 = null;
            n1vNRFSdArr[i11] = null;
            n1vNRFSd.pwNLHN6[i11] = null;
            if (n1vNRFSd.wZvYQ() != 8) {
                this.q1ORKN++;
                N1vNRFSd.AAnYcst aAnYcstSMxPLer = n1vNRFSd.sMxPLer(this.mTWLV);
                N1vNRFSd.AAnYcst aAnYcst = N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                if (aAnYcstSMxPLer != aAnYcst) {
                    this.uTIfLNK0 += n1vNRFSd.egsKh(this.mTWLV);
                }
                int iOsx7Pl0E = this.uTIfLNK0 + n1vNRFSd.kOOHmYh[i10].osx7Pl0E();
                this.uTIfLNK0 = iOsx7Pl0E;
                int i12 = i10 + 1;
                this.uTIfLNK0 = iOsx7Pl0E + n1vNRFSd.kOOHmYh[i12].osx7Pl0E();
                int iOsx7Pl0E2 = this.uYRSwDm + n1vNRFSd.kOOHmYh[i10].osx7Pl0E();
                this.uYRSwDm = iOsx7Pl0E2;
                this.uYRSwDm = iOsx7Pl0E2 + n1vNRFSd.kOOHmYh[i12].osx7Pl0E();
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = n1vNRFSd;
                }
                this.zDWsfFRp = n1vNRFSd;
                N1vNRFSd.AAnYcst[] aAnYcstArr = n1vNRFSd.oqgjooY;
                int i13 = this.mTWLV;
                if (aAnYcstArr[i13] == aAnYcst) {
                    int i14 = n1vNRFSd.eImdmIyv[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.zPJpxWz++;
                        float f10 = n1vNRFSd.rD35B[i13];
                        if (f10 > 0.0f) {
                            this.qLLw0g += f10;
                        }
                        if (eLbhX59K(n1vNRFSd, i13)) {
                            if (f10 < 0.0f) {
                                this.jAM6dcNA = true;
                            } else {
                                this.rtsRj = true;
                            }
                            if (this.oZ7qYn == null) {
                                this.oZ7qYn = new ArrayList();
                            }
                            this.oZ7qYn.add(n1vNRFSd);
                        }
                        if (this.osx7Pl0E == null) {
                            this.osx7Pl0E = n1vNRFSd;
                        }
                        N1vNRFSd n1vNRFSd4 = this.dUI84;
                        if (n1vNRFSd4 != null) {
                            n1vNRFSd4.pwNLHN6[this.mTWLV] = n1vNRFSd;
                        }
                        this.dUI84 = n1vNRFSd;
                    }
                    if (this.mTWLV == 0) {
                        if (n1vNRFSd.sMxPLer != 0 || n1vNRFSd.mK94T != 0 || n1vNRFSd.eTQUrp != 0) {
                            this.yxejkub = false;
                        }
                    } else if (n1vNRFSd.c1pvtY != 0 || n1vNRFSd.wtGiK9b != 0 || n1vNRFSd.jdF33N != 0) {
                        this.yxejkub = false;
                    }
                    if (n1vNRFSd.baBvqf != 0.0f) {
                        this.yxejkub = false;
                        this.n84TFkA9 = true;
                    }
                }
            }
            if (n1vNRFSd2 != n1vNRFSd) {
                n1vNRFSd2.h50zL1N[this.mTWLV] = n1vNRFSd;
            }
            LNd998w lNd998w = n1vNRFSd.kOOHmYh[i10 + 1].osx7Pl0E;
            if (lNd998w != null) {
                N1vNRFSd n1vNRFSd5 = lNd998w.zDWsfFRp;
                LNd998w lNd998w2 = n1vNRFSd5.kOOHmYh[i10].osx7Pl0E;
                if (lNd998w2 != null && lNd998w2.zDWsfFRp == n1vNRFSd) {
                    n1vNRFSd3 = n1vNRFSd5;
                }
            }
            if (n1vNRFSd3 == null) {
                n1vNRFSd3 = n1vNRFSd;
                z10 = true;
            }
            n1vNRFSd2 = n1vNRFSd;
            n1vNRFSd = n1vNRFSd3;
        }
        N1vNRFSd n1vNRFSd6 = this.aXYSYCVY;
        if (n1vNRFSd6 != null) {
            this.uTIfLNK0 -= n1vNRFSd6.kOOHmYh[i10].osx7Pl0E();
        }
        N1vNRFSd n1vNRFSd7 = this.zDWsfFRp;
        if (n1vNRFSd7 != null) {
            this.uTIfLNK0 -= n1vNRFSd7.kOOHmYh[i10 + 1].osx7Pl0E();
        }
        this.eLbhX59K = n1vNRFSd;
        if (this.mTWLV == 0 && this.rJCQt16) {
            this.ivfTYNl = n1vNRFSd;
        } else {
            this.ivfTYNl = this.eszJ2B0a;
        }
        this.oyaOvpOs = this.rtsRj && this.jAM6dcNA;
    }

    public void eszJ2B0a() {
        if (!this.bsO5Vo) {
            aXYSYCVY();
        }
        this.bsO5Vo = true;
    }
}
