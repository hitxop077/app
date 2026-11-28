package nxhfvpq;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 extends VVpVRy {
    public N1vNRFSd[] pRC4y;
    public int k3b39g5 = -1;
    public int r1Qlf = -1;
    public int iQJlO = -1;
    public int pe41HzYS = -1;
    public int iqeJCB = -1;
    public int yRR2N = -1;
    public float tF6en9aP = 0.5f;
    public float leZeY = 0.5f;
    public float qTUhfZ = 0.5f;
    public float eS7gMnr = 0.5f;
    public float pCNha = 0.5f;
    public float tLvuDX9 = 0.5f;
    public int dSqtT = 0;
    public int owktvLvb = 0;
    public int jAMNa31d = 2;
    public int iH2Sq1o7 = 2;
    public int hykDcAq = 0;
    public int ksKCnVS = -1;
    public int vBYu1 = 0;
    public ArrayList hdY4U1I = new ArrayList();
    public N1vNRFSd[] q621agW = null;
    public N1vNRFSd[] wsnPLH = null;
    public int[] mdZSo = null;
    public int n40GqHTQ = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public LNd998w dUI84;
        public int eszJ2B0a;
        public LNd998w ivfTYNl;
        public int oZ7qYn;
        public LNd998w osx7Pl0E;
        public int qLLw0g;
        public int rJCQt16;
        public int rjljd6i;
        public LNd998w zDWsfFRp;
        public int zPJpxWz;
        public N1vNRFSd aXYSYCVY = null;
        public int eLbhX59K = 0;
        public int q1ORKN = 0;
        public int uTIfLNK0 = 0;
        public int uYRSwDm = 0;
        public int yxejkub = 0;
        public int mTWLV = 0;

        public MY3jR(int i10, LNd998w lNd998w, LNd998w lNd998w2, LNd998w lNd998w3, LNd998w lNd998w4, int i11) {
            this.oZ7qYn = 0;
            this.rjljd6i = 0;
            this.zPJpxWz = 0;
            this.qLLw0g = 0;
            this.rJCQt16 = 0;
            this.eszJ2B0a = i10;
            this.zDWsfFRp = lNd998w;
            this.ivfTYNl = lNd998w2;
            this.osx7Pl0E = lNd998w3;
            this.dUI84 = lNd998w4;
            this.oZ7qYn = W7Cnq5.this.wsnPLH();
            this.rjljd6i = W7Cnq5.this.pRC4y();
            this.zPJpxWz = W7Cnq5.this.mdZSo();
            this.qLLw0g = W7Cnq5.this.q621agW();
            this.rJCQt16 = i11;
        }

        public void aXYSYCVY(N1vNRFSd n1vNRFSd) {
            if (this.eszJ2B0a == 0) {
                int iUGNMI = W7Cnq5.this.uGNMI(n1vNRFSd, this.rJCQt16);
                if (n1vNRFSd.wtGiK9b() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    this.mTWLV++;
                    iUGNMI = 0;
                }
                this.q1ORKN += iUGNMI + (n1vNRFSd.wZvYQ() != 8 ? W7Cnq5.this.dSqtT : 0);
                int iEeGvX4e = W7Cnq5.this.eeGvX4e(n1vNRFSd, this.rJCQt16);
                if (this.aXYSYCVY == null || this.eLbhX59K < iEeGvX4e) {
                    this.aXYSYCVY = n1vNRFSd;
                    this.eLbhX59K = iEeGvX4e;
                    this.uTIfLNK0 = iEeGvX4e;
                }
            } else {
                int iUGNMI2 = W7Cnq5.this.uGNMI(n1vNRFSd, this.rJCQt16);
                int iEeGvX4e2 = W7Cnq5.this.eeGvX4e(n1vNRFSd, this.rJCQt16);
                if (n1vNRFSd.jNLC3lHE() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    this.mTWLV++;
                    iEeGvX4e2 = 0;
                }
                this.uTIfLNK0 += iEeGvX4e2 + (n1vNRFSd.wZvYQ() != 8 ? W7Cnq5.this.owktvLvb : 0);
                if (this.aXYSYCVY == null || this.eLbhX59K < iUGNMI2) {
                    this.aXYSYCVY = n1vNRFSd;
                    this.eLbhX59K = iUGNMI2;
                    this.q1ORKN = iUGNMI2;
                }
            }
            this.yxejkub++;
        }

        public void dUI84(int i10) {
            int i11 = this.mTWLV;
            if (i11 == 0) {
                return;
            }
            int i12 = this.yxejkub;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12 && this.uYRSwDm + i14 < W7Cnq5.this.n40GqHTQ; i14++) {
                N1vNRFSd n1vNRFSd = W7Cnq5.this.pRC4y[this.uYRSwDm + i14];
                if (this.eszJ2B0a == 0) {
                    if (n1vNRFSd != null && n1vNRFSd.wtGiK9b() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && n1vNRFSd.sMxPLer == 0) {
                        W7Cnq5.this.ueK9oLv(n1vNRFSd, N1vNRFSd.AAnYcst.FIXED, i13, n1vNRFSd.jNLC3lHE(), n1vNRFSd.mK94T());
                    }
                } else if (n1vNRFSd != null && n1vNRFSd.jNLC3lHE() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && n1vNRFSd.c1pvtY == 0) {
                    int i15 = i13;
                    W7Cnq5.this.ueK9oLv(n1vNRFSd, n1vNRFSd.wtGiK9b(), n1vNRFSd.akPTh9t(), N1vNRFSd.AAnYcst.FIXED, i15);
                    i13 = i15;
                }
            }
            oZ7qYn();
        }

        public void eLbhX59K() {
            this.eLbhX59K = 0;
            this.aXYSYCVY = null;
            this.q1ORKN = 0;
            this.uTIfLNK0 = 0;
            this.uYRSwDm = 0;
            this.yxejkub = 0;
            this.mTWLV = 0;
        }

        public int ivfTYNl() {
            return this.eszJ2B0a == 1 ? this.uTIfLNK0 - W7Cnq5.this.owktvLvb : this.uTIfLNK0;
        }

        public final void oZ7qYn() {
            this.q1ORKN = 0;
            this.uTIfLNK0 = 0;
            this.aXYSYCVY = null;
            this.eLbhX59K = 0;
            int i10 = this.yxejkub;
            for (int i11 = 0; i11 < i10 && this.uYRSwDm + i11 < W7Cnq5.this.n40GqHTQ; i11++) {
                N1vNRFSd n1vNRFSd = W7Cnq5.this.pRC4y[this.uYRSwDm + i11];
                if (this.eszJ2B0a == 0) {
                    int iAkPTh9t = n1vNRFSd.akPTh9t();
                    int i12 = W7Cnq5.this.dSqtT;
                    if (n1vNRFSd.wZvYQ() == 8) {
                        i12 = 0;
                    }
                    this.q1ORKN += iAkPTh9t + i12;
                    int iEeGvX4e = W7Cnq5.this.eeGvX4e(n1vNRFSd, this.rJCQt16);
                    if (this.aXYSYCVY == null || this.eLbhX59K < iEeGvX4e) {
                        this.aXYSYCVY = n1vNRFSd;
                        this.eLbhX59K = iEeGvX4e;
                        this.uTIfLNK0 = iEeGvX4e;
                    }
                } else {
                    int iUGNMI = W7Cnq5.this.uGNMI(n1vNRFSd, this.rJCQt16);
                    int iEeGvX4e2 = W7Cnq5.this.eeGvX4e(n1vNRFSd, this.rJCQt16);
                    int i13 = W7Cnq5.this.owktvLvb;
                    if (n1vNRFSd.wZvYQ() == 8) {
                        i13 = 0;
                    }
                    this.uTIfLNK0 += iEeGvX4e2 + i13;
                    if (this.aXYSYCVY == null || this.eLbhX59K < iUGNMI) {
                        this.aXYSYCVY = n1vNRFSd;
                        this.eLbhX59K = iUGNMI;
                        this.q1ORKN = iUGNMI;
                    }
                }
            }
        }

        public int osx7Pl0E() {
            return this.eszJ2B0a == 0 ? this.q1ORKN - W7Cnq5.this.dSqtT : this.q1ORKN;
        }

        public void rjljd6i(int i10) {
            this.uYRSwDm = i10;
        }

        public void zDWsfFRp(boolean z10, int i10, boolean z11) {
            N1vNRFSd n1vNRFSd;
            int i11;
            char c10;
            float f10;
            float f11;
            int i12 = this.yxejkub;
            for (int i13 = 0; i13 < i12 && this.uYRSwDm + i13 < W7Cnq5.this.n40GqHTQ; i13++) {
                N1vNRFSd n1vNRFSd2 = W7Cnq5.this.pRC4y[this.uYRSwDm + i13];
                if (n1vNRFSd2 != null) {
                    n1vNRFSd2.aB0u11();
                }
            }
            if (i12 == 0 || this.aXYSYCVY == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i14 = -1;
            int i15 = -1;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = z10 ? (i12 - 1) - i16 : i16;
                if (this.uYRSwDm + i17 >= W7Cnq5.this.n40GqHTQ) {
                    break;
                }
                N1vNRFSd n1vNRFSd3 = W7Cnq5.this.pRC4y[this.uYRSwDm + i17];
                if (n1vNRFSd3 != null && n1vNRFSd3.wZvYQ() == 0) {
                    if (i14 == -1) {
                        i14 = i16;
                    }
                    i15 = i16;
                }
            }
            N1vNRFSd n1vNRFSd4 = null;
            if (this.eszJ2B0a != 0) {
                N1vNRFSd n1vNRFSd5 = this.aXYSYCVY;
                n1vNRFSd5.hFmLjv(W7Cnq5.this.k3b39g5);
                int i18 = this.oZ7qYn;
                if (i10 > 0) {
                    i18 += W7Cnq5.this.dSqtT;
                }
                if (z10) {
                    n1vNRFSd5.rrOpSI.eszJ2B0a(this.osx7Pl0E, i18);
                    if (z11) {
                        n1vNRFSd5.sVizei.eszJ2B0a(this.zDWsfFRp, this.zPJpxWz);
                    }
                    if (i10 > 0) {
                        this.osx7Pl0E.zDWsfFRp.sVizei.eszJ2B0a(n1vNRFSd5.rrOpSI, 0);
                    }
                } else {
                    n1vNRFSd5.sVizei.eszJ2B0a(this.zDWsfFRp, i18);
                    if (z11) {
                        n1vNRFSd5.rrOpSI.eszJ2B0a(this.osx7Pl0E, this.zPJpxWz);
                    }
                    if (i10 > 0) {
                        this.zDWsfFRp.zDWsfFRp.rrOpSI.eszJ2B0a(n1vNRFSd5.sVizei, 0);
                    }
                }
                for (int i19 = 0; i19 < i12 && this.uYRSwDm + i19 < W7Cnq5.this.n40GqHTQ; i19++) {
                    N1vNRFSd n1vNRFSd6 = W7Cnq5.this.pRC4y[this.uYRSwDm + i19];
                    if (n1vNRFSd6 != null) {
                        if (i19 == 0) {
                            n1vNRFSd6.q1ORKN(n1vNRFSd6.m7KrVcu, this.ivfTYNl, this.rjljd6i);
                            int i20 = W7Cnq5.this.r1Qlf;
                            float f12 = W7Cnq5.this.leZeY;
                            if (this.uYRSwDm == 0 && W7Cnq5.this.pe41HzYS != -1) {
                                i20 = W7Cnq5.this.pe41HzYS;
                                f12 = W7Cnq5.this.eS7gMnr;
                            } else if (z11 && W7Cnq5.this.yRR2N != -1) {
                                i20 = W7Cnq5.this.yRR2N;
                                f12 = W7Cnq5.this.tLvuDX9;
                            }
                            n1vNRFSd6.k3b39g5(i20);
                            n1vNRFSd6.kuaYnerb(f12);
                        }
                        if (i19 == i12 - 1) {
                            n1vNRFSd6.q1ORKN(n1vNRFSd6.hOK23P5, this.dUI84, this.qLLw0g);
                        }
                        if (n1vNRFSd4 != null) {
                            n1vNRFSd6.m7KrVcu.eszJ2B0a(n1vNRFSd4.hOK23P5, W7Cnq5.this.owktvLvb);
                            if (i19 == i14) {
                                n1vNRFSd6.m7KrVcu.n84TFkA9(this.rjljd6i);
                            }
                            n1vNRFSd4.hOK23P5.eszJ2B0a(n1vNRFSd6.m7KrVcu, 0);
                            if (i19 == i15 + 1) {
                                n1vNRFSd4.hOK23P5.n84TFkA9(this.qLLw0g);
                            }
                        }
                        if (n1vNRFSd6 != n1vNRFSd5) {
                            if (z10) {
                                int i21 = W7Cnq5.this.jAMNa31d;
                                if (i21 == 0) {
                                    n1vNRFSd6.rrOpSI.eszJ2B0a(n1vNRFSd5.rrOpSI, 0);
                                } else if (i21 == 1) {
                                    n1vNRFSd6.sVizei.eszJ2B0a(n1vNRFSd5.sVizei, 0);
                                } else if (i21 == 2) {
                                    n1vNRFSd6.sVizei.eszJ2B0a(n1vNRFSd5.sVizei, 0);
                                    n1vNRFSd6.rrOpSI.eszJ2B0a(n1vNRFSd5.rrOpSI, 0);
                                }
                            } else {
                                int i22 = W7Cnq5.this.jAMNa31d;
                                if (i22 == 0) {
                                    n1vNRFSd6.sVizei.eszJ2B0a(n1vNRFSd5.sVizei, 0);
                                } else if (i22 == 1) {
                                    n1vNRFSd6.rrOpSI.eszJ2B0a(n1vNRFSd5.rrOpSI, 0);
                                } else if (i22 == 2) {
                                    if (z12) {
                                        n1vNRFSd6.sVizei.eszJ2B0a(this.zDWsfFRp, this.oZ7qYn);
                                        n1vNRFSd6.rrOpSI.eszJ2B0a(this.osx7Pl0E, this.zPJpxWz);
                                    } else {
                                        n1vNRFSd6.sVizei.eszJ2B0a(n1vNRFSd5.sVizei, 0);
                                        n1vNRFSd6.rrOpSI.eszJ2B0a(n1vNRFSd5.rrOpSI, 0);
                                    }
                                }
                            }
                        }
                        n1vNRFSd4 = n1vNRFSd6;
                    }
                }
                return;
            }
            N1vNRFSd n1vNRFSd7 = this.aXYSYCVY;
            n1vNRFSd7.k3b39g5(W7Cnq5.this.r1Qlf);
            int i23 = this.rjljd6i;
            if (i10 > 0) {
                i23 += W7Cnq5.this.owktvLvb;
            }
            n1vNRFSd7.m7KrVcu.eszJ2B0a(this.ivfTYNl, i23);
            if (z11) {
                n1vNRFSd7.hOK23P5.eszJ2B0a(this.dUI84, this.qLLw0g);
            }
            if (i10 > 0) {
                this.ivfTYNl.zDWsfFRp.hOK23P5.eszJ2B0a(n1vNRFSd7.m7KrVcu, 0);
            }
            char c11 = 3;
            if (W7Cnq5.this.iH2Sq1o7 != 3 || n1vNRFSd7.dhljW()) {
                n1vNRFSd = n1vNRFSd7;
                break;
            }
            int i24 = 0;
            while (true) {
                if (i24 < i12) {
                    int i25 = z10 ? (i12 - 1) - i24 : i24;
                    if (this.uYRSwDm + i25 < W7Cnq5.this.n40GqHTQ) {
                        n1vNRFSd = W7Cnq5.this.pRC4y[this.uYRSwDm + i25];
                        if (n1vNRFSd.dhljW()) {
                            break;
                        } else {
                            i24++;
                        }
                    }
                }
                n1vNRFSd = n1vNRFSd7;
                break;
            }
            int i26 = 0;
            while (i26 < i12) {
                int i27 = z10 ? (i12 - 1) - i26 : i26;
                if (this.uYRSwDm + i27 >= W7Cnq5.this.n40GqHTQ) {
                    return;
                }
                N1vNRFSd n1vNRFSd8 = W7Cnq5.this.pRC4y[this.uYRSwDm + i27];
                if (n1vNRFSd8 == null) {
                    n1vNRFSd8 = n1vNRFSd4;
                    c10 = c11;
                } else {
                    if (i26 == 0) {
                        i11 = 1;
                        n1vNRFSd8.q1ORKN(n1vNRFSd8.sVizei, this.zDWsfFRp, this.oZ7qYn);
                    } else {
                        i11 = 1;
                    }
                    if (i27 == 0) {
                        int i28 = W7Cnq5.this.k3b39g5;
                        float f13 = W7Cnq5.this.tF6en9aP;
                        if (z10) {
                            f13 = 1.0f - f13;
                        }
                        if (this.uYRSwDm == 0 && W7Cnq5.this.iQJlO != -1) {
                            i28 = W7Cnq5.this.iQJlO;
                            if (z10) {
                                f11 = W7Cnq5.this.qTUhfZ;
                                f10 = 1.0f - f11;
                            } else {
                                f10 = W7Cnq5.this.qTUhfZ;
                            }
                            f13 = f10;
                        } else if (z11 && W7Cnq5.this.iqeJCB != -1) {
                            i28 = W7Cnq5.this.iqeJCB;
                            if (z10) {
                                f11 = W7Cnq5.this.pCNha;
                                f10 = 1.0f - f11;
                            } else {
                                f10 = W7Cnq5.this.pCNha;
                            }
                            f13 = f10;
                        }
                        n1vNRFSd8.hFmLjv(i28);
                        n1vNRFSd8.sxIF4R1(f13);
                    }
                    if (i26 == i12 - 1) {
                        n1vNRFSd8.q1ORKN(n1vNRFSd8.rrOpSI, this.osx7Pl0E, this.zPJpxWz);
                    }
                    if (n1vNRFSd4 != null) {
                        n1vNRFSd8.sVizei.eszJ2B0a(n1vNRFSd4.rrOpSI, W7Cnq5.this.dSqtT);
                        if (i26 == i14) {
                            n1vNRFSd8.sVizei.n84TFkA9(this.oZ7qYn);
                        }
                        n1vNRFSd4.rrOpSI.eszJ2B0a(n1vNRFSd8.sVizei, 0);
                        if (i26 == i15 + 1) {
                            n1vNRFSd4.rrOpSI.n84TFkA9(this.zPJpxWz);
                        }
                    }
                    if (n1vNRFSd8 != n1vNRFSd7) {
                        c10 = 3;
                        if (W7Cnq5.this.iH2Sq1o7 == 3 && n1vNRFSd.dhljW() && n1vNRFSd8 != n1vNRFSd && n1vNRFSd8.dhljW()) {
                            n1vNRFSd8.yiLiUsMh.eszJ2B0a(n1vNRFSd.yiLiUsMh, 0);
                        } else {
                            int i29 = W7Cnq5.this.iH2Sq1o7;
                            if (i29 == 0) {
                                n1vNRFSd8.m7KrVcu.eszJ2B0a(n1vNRFSd7.m7KrVcu, 0);
                            } else if (i29 == i11) {
                                n1vNRFSd8.hOK23P5.eszJ2B0a(n1vNRFSd7.hOK23P5, 0);
                            } else if (z12) {
                                n1vNRFSd8.m7KrVcu.eszJ2B0a(this.ivfTYNl, this.rjljd6i);
                                n1vNRFSd8.hOK23P5.eszJ2B0a(this.dUI84, this.qLLw0g);
                            } else {
                                n1vNRFSd8.m7KrVcu.eszJ2B0a(n1vNRFSd7.m7KrVcu, 0);
                                n1vNRFSd8.hOK23P5.eszJ2B0a(n1vNRFSd7.hOK23P5, 0);
                            }
                        }
                    } else {
                        c10 = 3;
                    }
                }
                i26++;
                c11 = c10;
                n1vNRFSd4 = n1vNRFSd8;
            }
        }

        public void zPJpxWz(int i10, LNd998w lNd998w, LNd998w lNd998w2, LNd998w lNd998w3, LNd998w lNd998w4, int i11, int i12, int i13, int i14, int i15) {
            this.eszJ2B0a = i10;
            this.zDWsfFRp = lNd998w;
            this.ivfTYNl = lNd998w2;
            this.osx7Pl0E = lNd998w3;
            this.dUI84 = lNd998w4;
            this.oZ7qYn = i11;
            this.rjljd6i = i12;
            this.zPJpxWz = i13;
            this.qLLw0g = i14;
            this.rJCQt16 = i15;
        }
    }

    public void aJzbOa5L(int i10) {
        this.pe41HzYS = i10;
    }

    public void ahxwvx7(float f10) {
        this.qTUhfZ = f10;
    }

    @Override // nxhfvpq.N1vNRFSd
    public void dUI84(olb60wb.LNd998w lNd998w, boolean z10) {
        super.dUI84(lNd998w, z10);
        boolean z11 = ydGaB1bU() != null && ((XbU7b) ydGaB1bU()).fxjjp3L();
        int i10 = this.hykDcAq;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.hdY4U1I.size();
                int i11 = 0;
                while (i11 < size) {
                    ((MY3jR) this.hdY4U1I.get(i11)).zDWsfFRp(z11, i11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2) {
                kwniG(z11);
            } else if (i10 == 3) {
                int size2 = this.hdY4U1I.size();
                int i12 = 0;
                while (i12 < size2) {
                    ((MY3jR) this.hdY4U1I.get(i12)).zDWsfFRp(z11, i12, i12 == size2 + (-1));
                    i12++;
                }
            }
        } else if (this.hdY4U1I.size() > 0) {
            ((MY3jR) this.hdY4U1I.get(0)).zDWsfFRp(z11, 0, true);
        }
        vZ7b2(false);
    }

    public void e6rmnLZn(int i10) {
        this.hykDcAq = i10;
    }

    public final int eeGvX4e(N1vNRFSd n1vNRFSd, int i10) {
        N1vNRFSd n1vNRFSd2;
        if (n1vNRFSd == null) {
            return 0;
        }
        if (n1vNRFSd.jNLC3lHE() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
            int i11 = n1vNRFSd.c1pvtY;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (n1vNRFSd.gA0EO * i10);
                if (i12 != n1vNRFSd.mK94T()) {
                    n1vNRFSd.bYzRfh(true);
                    ueK9oLv(n1vNRFSd, n1vNRFSd.wtGiK9b(), n1vNRFSd.akPTh9t(), N1vNRFSd.AAnYcst.FIXED, i12);
                }
                return i12;
            }
            n1vNRFSd2 = n1vNRFSd;
            if (i11 == 1) {
                return n1vNRFSd2.mK94T();
            }
            if (i11 == 3) {
                return (int) ((n1vNRFSd2.akPTh9t() * n1vNRFSd2.baBvqf) + 0.5f);
            }
        } else {
            n1vNRFSd2 = n1vNRFSd;
        }
        return n1vNRFSd2.mK94T();
    }

    public void j7Fl83(int i10) {
        this.iqeJCB = i10;
    }

    public void jG8vLKI(float f10) {
        this.leZeY = f10;
    }

    public final void jcL6PiUV(N1vNRFSd[] n1vNRFSdArr, int i10, int i11, int i12, int[] iArr) {
        MY3jR mY3jR;
        if (i10 == 0) {
            return;
        }
        if (this.hdY4U1I.size() == 0) {
            mY3jR = new MY3jR(i11, this.sVizei, this.m7KrVcu, this.rrOpSI, this.hOK23P5, i12);
            this.hdY4U1I.add(mY3jR);
        } else {
            MY3jR mY3jR2 = (MY3jR) this.hdY4U1I.get(0);
            mY3jR2.eLbhX59K();
            mY3jR2.zPJpxWz(i11, this.sVizei, this.m7KrVcu, this.rrOpSI, this.hOK23P5, wsnPLH(), pRC4y(), mdZSo(), q621agW(), i12);
            mY3jR = mY3jR2;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            mY3jR.aXYSYCVY(n1vNRFSdArr[i13]);
        }
        iArr[0] = mY3jR.osx7Pl0E();
        iArr[1] = mY3jR.ivfTYNl();
    }

    public final void kwniG(boolean z10) {
        N1vNRFSd n1vNRFSd;
        float f10;
        int i10;
        if (this.mdZSo == null || this.wsnPLH == null || this.q621agW == null) {
            return;
        }
        for (int i11 = 0; i11 < this.n40GqHTQ; i11++) {
            this.pRC4y[i11].aB0u11();
        }
        int[] iArr = this.mdZSo;
        int i12 = iArr[0];
        int i13 = iArr[1];
        float f11 = this.tF6en9aP;
        N1vNRFSd n1vNRFSd2 = null;
        int i14 = 0;
        while (i14 < i12) {
            if (z10) {
                i10 = (i12 - i14) - 1;
                f10 = 1.0f - this.tF6en9aP;
            } else {
                f10 = f11;
                i10 = i14;
            }
            N1vNRFSd n1vNRFSd3 = this.wsnPLH[i10];
            if (n1vNRFSd3 != null && n1vNRFSd3.wZvYQ() != 8) {
                if (i14 == 0) {
                    n1vNRFSd3.q1ORKN(n1vNRFSd3.sVizei, this.sVizei, wsnPLH());
                    n1vNRFSd3.hFmLjv(this.k3b39g5);
                    n1vNRFSd3.sxIF4R1(f10);
                }
                if (i14 == i12 - 1) {
                    n1vNRFSd3.q1ORKN(n1vNRFSd3.rrOpSI, this.rrOpSI, mdZSo());
                }
                if (i14 > 0 && n1vNRFSd2 != null) {
                    n1vNRFSd3.q1ORKN(n1vNRFSd3.sVizei, n1vNRFSd2.rrOpSI, this.dSqtT);
                    n1vNRFSd2.q1ORKN(n1vNRFSd2.rrOpSI, n1vNRFSd3.sVizei, 0);
                }
                n1vNRFSd2 = n1vNRFSd3;
            }
            i14++;
            f11 = f10;
        }
        for (int i15 = 0; i15 < i13; i15++) {
            N1vNRFSd n1vNRFSd4 = this.q621agW[i15];
            if (n1vNRFSd4 != null && n1vNRFSd4.wZvYQ() != 8) {
                if (i15 == 0) {
                    n1vNRFSd4.q1ORKN(n1vNRFSd4.m7KrVcu, this.m7KrVcu, pRC4y());
                    n1vNRFSd4.k3b39g5(this.r1Qlf);
                    n1vNRFSd4.kuaYnerb(this.leZeY);
                }
                if (i15 == i13 - 1) {
                    n1vNRFSd4.q1ORKN(n1vNRFSd4.hOK23P5, this.hOK23P5, q621agW());
                }
                if (i15 > 0 && n1vNRFSd2 != null) {
                    n1vNRFSd4.q1ORKN(n1vNRFSd4.m7KrVcu, n1vNRFSd2.hOK23P5, this.owktvLvb);
                    n1vNRFSd2.q1ORKN(n1vNRFSd2.hOK23P5, n1vNRFSd4.m7KrVcu, 0);
                }
                n1vNRFSd2 = n1vNRFSd4;
            }
        }
        for (int i16 = 0; i16 < i12; i16++) {
            for (int i17 = 0; i17 < i13; i17++) {
                int i18 = (i17 * i12) + i16;
                if (this.vBYu1 == 1) {
                    i18 = (i16 * i13) + i17;
                }
                N1vNRFSd[] n1vNRFSdArr = this.pRC4y;
                if (i18 < n1vNRFSdArr.length && (n1vNRFSd = n1vNRFSdArr[i18]) != null && n1vNRFSd.wZvYQ() != 8) {
                    N1vNRFSd n1vNRFSd5 = this.wsnPLH[i16];
                    N1vNRFSd n1vNRFSd6 = this.q621agW[i17];
                    if (n1vNRFSd != n1vNRFSd5) {
                        n1vNRFSd.q1ORKN(n1vNRFSd.sVizei, n1vNRFSd5.sVizei, 0);
                        n1vNRFSd.q1ORKN(n1vNRFSd.rrOpSI, n1vNRFSd5.rrOpSI, 0);
                    }
                    if (n1vNRFSd != n1vNRFSd6) {
                        n1vNRFSd.q1ORKN(n1vNRFSd.m7KrVcu, n1vNRFSd6.m7KrVcu, 0);
                        n1vNRFSd.q1ORKN(n1vNRFSd.hOK23P5, n1vNRFSd6.hOK23P5, 0);
                    }
                }
            }
        }
    }

    public void lfkSI(int i10) {
        this.ksKCnVS = i10;
    }

    public void mbqfW(float f10) {
        this.eS7gMnr = f10;
    }

    public void mnnFu(int i10) {
        this.iQJlO = i10;
    }

    public void mpAwBV(float f10) {
        this.tF6en9aP = f10;
    }

    public void mtvoSHYx(int i10) {
        this.k3b39g5 = i10;
    }

    @Override // nxhfvpq.VVpVRy
    public void n40GqHTQ(int i10, int i11, int i12, int i13) {
        int i14;
        N1vNRFSd[] n1vNRFSdArr;
        if (this.jQ1un5PA > 0 && !vY04b()) {
            hk3cm(0, 0);
            vZ7b2(false);
            return;
        }
        int iWsnPLH = wsnPLH();
        int iMdZSo = mdZSo();
        int iPRC4y = pRC4y();
        int iQ621agW = q621agW();
        int[] iArr = new int[2];
        int i15 = (i11 - iWsnPLH) - iMdZSo;
        int i16 = this.vBYu1;
        if (i16 == 1) {
            i15 = (i13 - iPRC4y) - iQ621agW;
        }
        int i17 = i15;
        if (i16 == 0) {
            if (this.k3b39g5 == -1) {
                this.k3b39g5 = 0;
            }
            if (this.r1Qlf == -1) {
                this.r1Qlf = 0;
            }
        } else {
            if (this.k3b39g5 == -1) {
                this.k3b39g5 = 0;
            }
            if (this.r1Qlf == -1) {
                this.r1Qlf = 0;
            }
        }
        N1vNRFSd[] n1vNRFSdArr2 = this.rxiMtKDl;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            i14 = this.jQ1un5PA;
            if (i18 >= i14) {
                break;
            }
            if (this.rxiMtKDl[i18].wZvYQ() == 8) {
                i19++;
            }
            i18++;
        }
        if (i19 > 0) {
            N1vNRFSd[] n1vNRFSdArr3 = new N1vNRFSd[i14 - i19];
            int i20 = 0;
            i14 = 0;
            while (i20 < this.jQ1un5PA) {
                N1vNRFSd n1vNRFSd = this.rxiMtKDl[i20];
                N1vNRFSd[] n1vNRFSdArr4 = n1vNRFSdArr3;
                if (n1vNRFSd.wZvYQ() != 8) {
                    n1vNRFSdArr4[i14] = n1vNRFSd;
                    i14++;
                }
                i20++;
                n1vNRFSdArr3 = n1vNRFSdArr4;
            }
            n1vNRFSdArr = n1vNRFSdArr3;
        } else {
            n1vNRFSdArr = n1vNRFSdArr2;
        }
        int i21 = i14;
        this.pRC4y = n1vNRFSdArr;
        this.n40GqHTQ = i21;
        int i22 = this.hykDcAq;
        if (i22 == 0) {
            jcL6PiUV(n1vNRFSdArr, i21, this.vBYu1, i17, iArr);
        } else if (i22 == 1) {
            zqwV0(n1vNRFSdArr, i21, this.vBYu1, i17, iArr);
        } else if (i22 == 2) {
            o8XBpFs(n1vNRFSdArr, i21, this.vBYu1, i17, iArr);
        } else if (i22 == 3) {
            ouycaSm(n1vNRFSdArr, i21, this.vBYu1, i17, iArr);
        }
        int iMin = iArr[0] + iWsnPLH + iMdZSo;
        int iMin2 = iArr[1] + iPRC4y + iQ621agW;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = 0;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = 0;
        }
        hk3cm(iMin, iMin2);
        tF6en9aP(iMin);
        tV9jQB5(iMin2);
        vZ7b2(this.jQ1un5PA > 0);
    }

    public void nuVNgEgU(int i10) {
        this.vBYu1 = i10;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void o8XBpFs(nxhfvpq.N1vNRFSd[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nxhfvpq.W7Cnq5.o8XBpFs(nxhfvpq.N1vNRFSd[], int, int, int, int[]):void");
    }

    public final void ouycaSm(N1vNRFSd[] n1vNRFSdArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        W7Cnq5 w7Cnq5;
        int i14;
        LNd998w lNd998w;
        int i15;
        W7Cnq5 w7Cnq6 = this;
        if (i10 == 0) {
            return;
        }
        w7Cnq6.hdY4U1I.clear();
        int i16 = i12;
        MY3jR mY3jR = w7Cnq6.new MY3jR(i11, w7Cnq6.sVizei, w7Cnq6.m7KrVcu, w7Cnq6.rrOpSI, w7Cnq6.hOK23P5, i16);
        w7Cnq6.hdY4U1I.add(mY3jR);
        boolean z10 = true;
        if (i11 == 0) {
            int i17 = 0;
            i13 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i19 < i10) {
                int i20 = i17 + 1;
                N1vNRFSd n1vNRFSd = n1vNRFSdArr[i19];
                int iUGNMI = w7Cnq6.uGNMI(n1vNRFSd, i16);
                if (n1vNRFSd.wtGiK9b() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i21 = i13;
                boolean z11 = (i18 == i16 || (w7Cnq6.dSqtT + i18) + iUGNMI > i16) && mY3jR.aXYSYCVY != null;
                if (!z11 && i19 > 0 && (i15 = w7Cnq6.ksKCnVS) > 0 && i20 > i15) {
                    z11 = true;
                }
                if (z11) {
                    mY3jR = w7Cnq6.new MY3jR(i11, w7Cnq6.sVizei, w7Cnq6.m7KrVcu, w7Cnq6.rrOpSI, w7Cnq6.hOK23P5, i16);
                    mY3jR.rjljd6i(i19);
                    w7Cnq6.hdY4U1I.add(mY3jR);
                    i17 = i20;
                    i18 = iUGNMI;
                } else {
                    i18 = i19 > 0 ? i18 + w7Cnq6.dSqtT + iUGNMI : iUGNMI;
                    i17 = 0;
                }
                mY3jR.aXYSYCVY(n1vNRFSd);
                i19++;
                i13 = i21;
            }
        } else {
            int i22 = 0;
            i13 = 0;
            int i23 = 0;
            while (i23 < i10) {
                N1vNRFSd n1vNRFSd2 = n1vNRFSdArr[i23];
                int iEeGvX4e = w7Cnq6.eeGvX4e(n1vNRFSd2, i16);
                if (n1vNRFSd2.jNLC3lHE() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i24 = i13;
                boolean z12 = (i22 == i16 || (w7Cnq6.owktvLvb + i22) + iEeGvX4e > i16) && mY3jR.aXYSYCVY != null;
                if (!z12 && i23 > 0 && (i14 = w7Cnq6.ksKCnVS) > 0 && i14 < 0) {
                    z12 = true;
                }
                if (z12) {
                    mY3jR = w7Cnq6.new MY3jR(i11, w7Cnq6.sVizei, w7Cnq6.m7KrVcu, w7Cnq6.rrOpSI, w7Cnq6.hOK23P5, i16);
                    w7Cnq5 = w7Cnq6;
                    mY3jR.rjljd6i(i23);
                    w7Cnq5.hdY4U1I.add(mY3jR);
                } else {
                    w7Cnq5 = w7Cnq6;
                    if (i23 > 0) {
                        i22 += w7Cnq5.owktvLvb + iEeGvX4e;
                    }
                    mY3jR.aXYSYCVY(n1vNRFSd2);
                    i23++;
                    i16 = i12;
                    i13 = i24;
                    w7Cnq6 = w7Cnq5;
                }
                i22 = iEeGvX4e;
                mY3jR.aXYSYCVY(n1vNRFSd2);
                i23++;
                i16 = i12;
                i13 = i24;
                w7Cnq6 = w7Cnq5;
            }
        }
        W7Cnq5 w7Cnq7 = w7Cnq6;
        int size = w7Cnq7.hdY4U1I.size();
        LNd998w lNd998w2 = w7Cnq7.sVizei;
        LNd998w lNd998w3 = w7Cnq7.m7KrVcu;
        LNd998w lNd998w4 = w7Cnq7.rrOpSI;
        LNd998w lNd998w5 = w7Cnq7.hOK23P5;
        int iWsnPLH = w7Cnq7.wsnPLH();
        int iPRC4y = w7Cnq7.pRC4y();
        int iMdZSo = w7Cnq7.mdZSo();
        int iQ621agW = w7Cnq7.q621agW();
        N1vNRFSd.AAnYcst aAnYcstWtGiK9b = w7Cnq7.wtGiK9b();
        N1vNRFSd.AAnYcst aAnYcst = N1vNRFSd.AAnYcst.WRAP_CONTENT;
        boolean z13 = aAnYcstWtGiK9b == aAnYcst || w7Cnq7.jNLC3lHE() == aAnYcst;
        if (i13 > 0 && z13) {
            for (int i25 = 0; i25 < size; i25++) {
                MY3jR mY3jR2 = (MY3jR) w7Cnq7.hdY4U1I.get(i25);
                if (i11 == 0) {
                    mY3jR2.dUI84(i12 - mY3jR2.osx7Pl0E());
                } else {
                    mY3jR2.dUI84(i12 - mY3jR2.ivfTYNl());
                }
            }
        }
        LNd998w lNd998w6 = lNd998w3;
        int iQ621agW2 = iQ621agW;
        int i26 = 0;
        int i27 = 0;
        int iMdZSo2 = iMdZSo;
        int i28 = iPRC4y;
        int i29 = iWsnPLH;
        LNd998w lNd998w7 = lNd998w5;
        LNd998w lNd998w8 = lNd998w4;
        LNd998w lNd998w9 = lNd998w2;
        int i30 = 0;
        while (i27 < size) {
            MY3jR mY3jR3 = (MY3jR) w7Cnq7.hdY4U1I.get(i27);
            if (i11 == 0) {
                if (i27 < size - 1) {
                    lNd998w7 = ((MY3jR) w7Cnq7.hdY4U1I.get(i27 + 1)).aXYSYCVY.m7KrVcu;
                    iQ621agW2 = 0;
                } else {
                    lNd998w7 = w7Cnq7.hOK23P5;
                    iQ621agW2 = w7Cnq7.q621agW();
                }
                LNd998w lNd998w10 = mY3jR3.aXYSYCVY.hOK23P5;
                int i31 = i26;
                mY3jR3.zPJpxWz(i11, lNd998w9, lNd998w6, lNd998w8, lNd998w7, i29, i28, iMdZSo2, iQ621agW2, i12);
                int iMax = Math.max(i30, mY3jR3.osx7Pl0E());
                int iIvfTYNl = mY3jR3.ivfTYNl() + i31;
                if (i27 > 0) {
                    iIvfTYNl += w7Cnq7.owktvLvb;
                }
                i26 = iIvfTYNl;
                i30 = iMax;
                lNd998w6 = lNd998w10;
                i28 = 0;
            } else {
                int i32 = i30;
                int i33 = i26;
                if (i27 < size - 1) {
                    lNd998w = ((MY3jR) w7Cnq7.hdY4U1I.get(i27 + 1)).aXYSYCVY.sVizei;
                    iMdZSo2 = 0;
                } else {
                    lNd998w = w7Cnq7.rrOpSI;
                    iMdZSo2 = w7Cnq7.mdZSo();
                }
                lNd998w8 = lNd998w;
                LNd998w lNd998w11 = mY3jR3.aXYSYCVY.rrOpSI;
                mY3jR3.zPJpxWz(i11, lNd998w9, lNd998w6, lNd998w8, lNd998w7, i29, i28, iMdZSo2, iQ621agW2, i12);
                int iOsx7Pl0E = mY3jR3.osx7Pl0E() + i32;
                int iMax2 = Math.max(i33, mY3jR3.ivfTYNl());
                if (i27 > 0) {
                    iOsx7Pl0E += w7Cnq7.dSqtT;
                }
                int i34 = iOsx7Pl0E;
                i26 = iMax2;
                i30 = i34;
                i29 = 0;
                lNd998w9 = lNd998w11;
            }
            i27++;
            z10 = z10;
        }
        iArr[0] = i30;
        iArr[z10 ? 1 : 0] = i26;
    }

    public void rFPiQv6(int i10) {
        this.yRR2N = i10;
    }

    public void roOlr(int i10) {
        this.r1Qlf = i10;
    }

    public final int uGNMI(N1vNRFSd n1vNRFSd, int i10) {
        N1vNRFSd n1vNRFSd2;
        if (n1vNRFSd == null) {
            return 0;
        }
        if (n1vNRFSd.wtGiK9b() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
            int i11 = n1vNRFSd.sMxPLer;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (n1vNRFSd.nyeBEo * i10);
                if (i12 != n1vNRFSd.akPTh9t()) {
                    n1vNRFSd.bYzRfh(true);
                    ueK9oLv(n1vNRFSd, N1vNRFSd.AAnYcst.FIXED, i12, n1vNRFSd.jNLC3lHE(), n1vNRFSd.mK94T());
                }
                return i12;
            }
            n1vNRFSd2 = n1vNRFSd;
            if (i11 == 1) {
                return n1vNRFSd2.akPTh9t();
            }
            if (i11 == 3) {
                return (int) ((n1vNRFSd2.mK94T() * n1vNRFSd2.baBvqf) + 0.5f);
            }
        } else {
            n1vNRFSd2 = n1vNRFSd;
        }
        return n1vNRFSd2.akPTh9t();
    }

    @Override // nxhfvpq.JQAVH, nxhfvpq.N1vNRFSd
    public void uYRSwDm(N1vNRFSd n1vNRFSd, HashMap map) {
        super.uYRSwDm(n1vNRFSd, map);
        W7Cnq5 w7Cnq5 = (W7Cnq5) n1vNRFSd;
        this.k3b39g5 = w7Cnq5.k3b39g5;
        this.r1Qlf = w7Cnq5.r1Qlf;
        this.iQJlO = w7Cnq5.iQJlO;
        this.pe41HzYS = w7Cnq5.pe41HzYS;
        this.iqeJCB = w7Cnq5.iqeJCB;
        this.yRR2N = w7Cnq5.yRR2N;
        this.tF6en9aP = w7Cnq5.tF6en9aP;
        this.leZeY = w7Cnq5.leZeY;
        this.qTUhfZ = w7Cnq5.qTUhfZ;
        this.eS7gMnr = w7Cnq5.eS7gMnr;
        this.pCNha = w7Cnq5.pCNha;
        this.tLvuDX9 = w7Cnq5.tLvuDX9;
        this.dSqtT = w7Cnq5.dSqtT;
        this.owktvLvb = w7Cnq5.owktvLvb;
        this.jAMNa31d = w7Cnq5.jAMNa31d;
        this.iH2Sq1o7 = w7Cnq5.iH2Sq1o7;
        this.hykDcAq = w7Cnq5.hykDcAq;
        this.ksKCnVS = w7Cnq5.ksKCnVS;
        this.vBYu1 = w7Cnq5.vBYu1;
    }

    public void xh7Miikf(int i10) {
        this.iH2Sq1o7 = i10;
    }

    public void xtQACAHT(float f10) {
        this.pCNha = f10;
    }

    public void yFlnvGrD(int i10) {
        this.owktvLvb = i10;
    }

    public void ygu2r(int i10) {
        this.jAMNa31d = i10;
    }

    public void ytuWpJ(int i10) {
        this.dSqtT = i10;
    }

    public void ywA25jds(float f10) {
        this.tLvuDX9 = f10;
    }

    public final void zqwV0(N1vNRFSd[] n1vNRFSdArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        W7Cnq5 w7Cnq5;
        int i14;
        LNd998w lNd998w;
        int i15;
        W7Cnq5 w7Cnq6 = this;
        if (i10 == 0) {
            return;
        }
        w7Cnq6.hdY4U1I.clear();
        int i16 = i12;
        MY3jR mY3jR = w7Cnq6.new MY3jR(i11, w7Cnq6.sVizei, w7Cnq6.m7KrVcu, w7Cnq6.rrOpSI, w7Cnq6.hOK23P5, i16);
        w7Cnq6.hdY4U1I.add(mY3jR);
        if (i11 == 0) {
            i13 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i18 < i10) {
                N1vNRFSd n1vNRFSd = n1vNRFSdArr[i18];
                int iUGNMI = w7Cnq6.uGNMI(n1vNRFSd, i16);
                if (n1vNRFSd.wtGiK9b() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                boolean z10 = (i17 == i16 || (w7Cnq6.dSqtT + i17) + iUGNMI > i16) && mY3jR.aXYSYCVY != null;
                if (!z10 && i18 > 0 && (i15 = w7Cnq6.ksKCnVS) > 0 && i18 % i15 == 0) {
                    z10 = true;
                }
                if (z10) {
                    mY3jR = w7Cnq6.new MY3jR(i11, w7Cnq6.sVizei, w7Cnq6.m7KrVcu, w7Cnq6.rrOpSI, w7Cnq6.hOK23P5, i16);
                    mY3jR.rjljd6i(i18);
                    w7Cnq6.hdY4U1I.add(mY3jR);
                } else {
                    if (i18 > 0) {
                        i17 += w7Cnq6.dSqtT + iUGNMI;
                    }
                    mY3jR.aXYSYCVY(n1vNRFSd);
                    i18++;
                    i13 = i19;
                }
                i17 = iUGNMI;
                mY3jR.aXYSYCVY(n1vNRFSd);
                i18++;
                i13 = i19;
            }
        } else {
            i13 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i10) {
                N1vNRFSd n1vNRFSd2 = n1vNRFSdArr[i21];
                int iEeGvX4e = w7Cnq6.eeGvX4e(n1vNRFSd2, i16);
                if (n1vNRFSd2.jNLC3lHE() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i22 = i13;
                boolean z11 = (i20 == i16 || (w7Cnq6.owktvLvb + i20) + iEeGvX4e > i16) && mY3jR.aXYSYCVY != null;
                if (!z11 && i21 > 0 && (i14 = w7Cnq6.ksKCnVS) > 0 && i21 % i14 == 0) {
                    z11 = true;
                }
                if (z11) {
                    mY3jR = w7Cnq6.new MY3jR(i11, w7Cnq6.sVizei, w7Cnq6.m7KrVcu, w7Cnq6.rrOpSI, w7Cnq6.hOK23P5, i16);
                    w7Cnq5 = w7Cnq6;
                    mY3jR.rjljd6i(i21);
                    w7Cnq5.hdY4U1I.add(mY3jR);
                } else {
                    w7Cnq5 = w7Cnq6;
                    if (i21 > 0) {
                        i20 += w7Cnq5.owktvLvb + iEeGvX4e;
                    }
                    mY3jR.aXYSYCVY(n1vNRFSd2);
                    i21++;
                    i16 = i12;
                    i13 = i22;
                    w7Cnq6 = w7Cnq5;
                }
                i20 = iEeGvX4e;
                mY3jR.aXYSYCVY(n1vNRFSd2);
                i21++;
                i16 = i12;
                i13 = i22;
                w7Cnq6 = w7Cnq5;
            }
        }
        W7Cnq5 w7Cnq7 = w7Cnq6;
        int size = w7Cnq7.hdY4U1I.size();
        LNd998w lNd998w2 = w7Cnq7.sVizei;
        LNd998w lNd998w3 = w7Cnq7.m7KrVcu;
        LNd998w lNd998w4 = w7Cnq7.rrOpSI;
        LNd998w lNd998w5 = w7Cnq7.hOK23P5;
        int iWsnPLH = w7Cnq7.wsnPLH();
        int iPRC4y = w7Cnq7.pRC4y();
        int iMdZSo = w7Cnq7.mdZSo();
        int iQ621agW = w7Cnq7.q621agW();
        N1vNRFSd.AAnYcst aAnYcstWtGiK9b = w7Cnq7.wtGiK9b();
        N1vNRFSd.AAnYcst aAnYcst = N1vNRFSd.AAnYcst.WRAP_CONTENT;
        boolean z12 = aAnYcstWtGiK9b == aAnYcst || w7Cnq7.jNLC3lHE() == aAnYcst;
        if (i13 > 0 && z12) {
            for (int i23 = 0; i23 < size; i23++) {
                MY3jR mY3jR2 = (MY3jR) w7Cnq7.hdY4U1I.get(i23);
                if (i11 == 0) {
                    mY3jR2.dUI84(i12 - mY3jR2.osx7Pl0E());
                } else {
                    mY3jR2.dUI84(i12 - mY3jR2.ivfTYNl());
                }
            }
        }
        LNd998w lNd998w6 = lNd998w2;
        int iQ621agW2 = iQ621agW;
        int i24 = 0;
        int iMdZSo2 = iMdZSo;
        int i25 = iPRC4y;
        int i26 = iWsnPLH;
        LNd998w lNd998w7 = lNd998w5;
        LNd998w lNd998w8 = lNd998w4;
        LNd998w lNd998w9 = lNd998w3;
        int i27 = 0;
        for (int i28 = 0; i28 < size; i28++) {
            MY3jR mY3jR3 = (MY3jR) w7Cnq7.hdY4U1I.get(i28);
            if (i11 == 0) {
                if (i28 < size - 1) {
                    lNd998w7 = ((MY3jR) w7Cnq7.hdY4U1I.get(i28 + 1)).aXYSYCVY.m7KrVcu;
                    iQ621agW2 = 0;
                } else {
                    lNd998w7 = w7Cnq7.hOK23P5;
                    iQ621agW2 = w7Cnq7.q621agW();
                }
                LNd998w lNd998w10 = mY3jR3.aXYSYCVY.hOK23P5;
                int i29 = i27;
                mY3jR3.zPJpxWz(i11, lNd998w6, lNd998w9, lNd998w8, lNd998w7, i26, i25, iMdZSo2, iQ621agW2, i12);
                int iMax = Math.max(i24, mY3jR3.osx7Pl0E());
                int iIvfTYNl = mY3jR3.ivfTYNl() + i29;
                if (i28 > 0) {
                    iIvfTYNl += w7Cnq7.owktvLvb;
                }
                i27 = iIvfTYNl;
                i24 = iMax;
                lNd998w9 = lNd998w10;
                i25 = 0;
            } else {
                int i30 = i24;
                int i31 = i27;
                if (i28 < size - 1) {
                    lNd998w = ((MY3jR) w7Cnq7.hdY4U1I.get(i28 + 1)).aXYSYCVY.sVizei;
                    iMdZSo2 = 0;
                } else {
                    lNd998w = w7Cnq7.rrOpSI;
                    iMdZSo2 = w7Cnq7.mdZSo();
                }
                lNd998w8 = lNd998w;
                LNd998w lNd998w11 = mY3jR3.aXYSYCVY.rrOpSI;
                mY3jR3.zPJpxWz(i11, lNd998w6, lNd998w9, lNd998w8, lNd998w7, i26, i25, iMdZSo2, iQ621agW2, i12);
                int iOsx7Pl0E = mY3jR3.osx7Pl0E() + i30;
                int iMax2 = Math.max(i31, mY3jR3.ivfTYNl());
                if (i28 > 0) {
                    iOsx7Pl0E += w7Cnq7.dSqtT;
                }
                int i32 = iOsx7Pl0E;
                i27 = iMax2;
                i24 = i32;
                i26 = 0;
                lNd998w6 = lNd998w11;
            }
        }
        iArr[0] = i24;
        iArr[1] = i27;
    }
}
