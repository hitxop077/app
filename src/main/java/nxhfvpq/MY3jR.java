package nxhfvpq;

import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR extends JQAVH {
    public int k85yoboL = 0;
    public boolean pjLCAo = true;
    public int ixFdeR = 0;
    public boolean yeAakhkZ = false;

    @Override // nxhfvpq.N1vNRFSd
    public void dUI84(olb60wb.LNd998w lNd998w, boolean z10) {
        LNd998w[] lNd998wArr;
        boolean z11;
        int i10;
        int i11;
        int i12;
        LNd998w[] lNd998wArr2 = this.kOOHmYh;
        lNd998wArr2[0] = this.sVizei;
        lNd998wArr2[2] = this.m7KrVcu;
        lNd998wArr2[1] = this.rrOpSI;
        lNd998wArr2[3] = this.hOK23P5;
        int i13 = 0;
        while (true) {
            lNd998wArr = this.kOOHmYh;
            if (i13 >= lNd998wArr.length) {
                break;
            }
            LNd998w lNd998w2 = lNd998wArr[i13];
            lNd998w2.rjljd6i = lNd998w.rJCQt16(lNd998w2);
            i13++;
        }
        int i14 = this.k85yoboL;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        LNd998w lNd998w3 = lNd998wArr[i14];
        if (!this.yeAakhkZ) {
            iH2Sq1o7();
        }
        if (this.yeAakhkZ) {
            this.yeAakhkZ = false;
            int i15 = this.k85yoboL;
            if (i15 == 0 || i15 == 1) {
                lNd998w.osx7Pl0E(this.sVizei.rjljd6i, this.oFBLnx7);
                lNd998w.osx7Pl0E(this.rrOpSI.rjljd6i, this.oFBLnx7);
                return;
            } else {
                if (i15 == 2 || i15 == 3) {
                    lNd998w.osx7Pl0E(this.m7KrVcu.rjljd6i, this.gbFHS2);
                    lNd998w.osx7Pl0E(this.hOK23P5.rjljd6i, this.gbFHS2);
                    return;
                }
                return;
            }
        }
        int i16 = 0;
        while (true) {
            if (i16 >= this.jQ1un5PA) {
                z11 = false;
                break;
            }
            N1vNRFSd n1vNRFSd = this.rxiMtKDl[i16];
            if ((this.pjLCAo || n1vNRFSd.oZ7qYn()) && ((((i11 = this.k85yoboL) == 0 || i11 == 1) && n1vNRFSd.wtGiK9b() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && n1vNRFSd.sVizei.osx7Pl0E != null && n1vNRFSd.rrOpSI.osx7Pl0E != null) || (((i12 = this.k85yoboL) == 2 || i12 == 3) && n1vNRFSd.jNLC3lHE() == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && n1vNRFSd.m7KrVcu.osx7Pl0E != null && n1vNRFSd.hOK23P5.osx7Pl0E != null))) {
                z11 = true;
                break;
            }
            i16++;
        }
        boolean z12 = this.sVizei.q1ORKN() || this.rrOpSI.q1ORKN();
        boolean z13 = this.m7KrVcu.q1ORKN() || this.hOK23P5.q1ORKN();
        int i17 = !(!z11 && (((i10 = this.k85yoboL) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
        for (int i18 = 0; i18 < this.jQ1un5PA; i18++) {
            N1vNRFSd n1vNRFSd2 = this.rxiMtKDl[i18];
            if (this.pjLCAo || n1vNRFSd2.oZ7qYn()) {
                olb60wb.HicDZW hicDZWRJCQt16 = lNd998w.rJCQt16(n1vNRFSd2.kOOHmYh[this.k85yoboL]);
                LNd998w[] lNd998wArr3 = n1vNRFSd2.kOOHmYh;
                int i19 = this.k85yoboL;
                LNd998w lNd998w4 = lNd998wArr3[i19];
                lNd998w4.rjljd6i = hicDZWRJCQt16;
                LNd998w lNd998w5 = lNd998w4.osx7Pl0E;
                int i20 = (lNd998w5 == null || lNd998w5.zDWsfFRp != this) ? 0 : lNd998w4.dUI84;
                if (i19 == 0 || i19 == 2) {
                    lNd998w.rjljd6i(lNd998w3.rjljd6i, hicDZWRJCQt16, this.ixFdeR - i20, z11);
                } else {
                    lNd998w.dUI84(lNd998w3.rjljd6i, hicDZWRJCQt16, this.ixFdeR + i20, z11);
                }
                lNd998w.ivfTYNl(lNd998w3.rjljd6i, hicDZWRJCQt16, this.ixFdeR + i20, i17);
            }
        }
        int i21 = this.k85yoboL;
        if (i21 == 0) {
            lNd998w.ivfTYNl(this.rrOpSI.rjljd6i, this.sVizei.rjljd6i, 0, 8);
            lNd998w.ivfTYNl(this.sVizei.rjljd6i, this.htsFy.rrOpSI.rjljd6i, 0, 4);
            lNd998w.ivfTYNl(this.sVizei.rjljd6i, this.htsFy.sVizei.rjljd6i, 0, 0);
            return;
        }
        if (i21 == 1) {
            lNd998w.ivfTYNl(this.sVizei.rjljd6i, this.rrOpSI.rjljd6i, 0, 8);
            lNd998w.ivfTYNl(this.sVizei.rjljd6i, this.htsFy.sVizei.rjljd6i, 0, 4);
            lNd998w.ivfTYNl(this.sVizei.rjljd6i, this.htsFy.rrOpSI.rjljd6i, 0, 0);
        } else if (i21 == 2) {
            lNd998w.ivfTYNl(this.hOK23P5.rjljd6i, this.m7KrVcu.rjljd6i, 0, 8);
            lNd998w.ivfTYNl(this.m7KrVcu.rjljd6i, this.htsFy.hOK23P5.rjljd6i, 0, 4);
            lNd998w.ivfTYNl(this.m7KrVcu.rjljd6i, this.htsFy.m7KrVcu.rjljd6i, 0, 0);
        } else if (i21 == 3) {
            lNd998w.ivfTYNl(this.m7KrVcu.rjljd6i, this.hOK23P5.rjljd6i, 0, 8);
            lNd998w.ivfTYNl(this.m7KrVcu.rjljd6i, this.htsFy.m7KrVcu.rjljd6i, 0, 4);
            lNd998w.ivfTYNl(this.m7KrVcu.rjljd6i, this.htsFy.hOK23P5.rjljd6i, 0, 0);
        }
    }

    public int hdY4U1I() {
        int i10 = this.k85yoboL;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    public boolean hykDcAq() {
        return this.pjLCAo;
    }

    public boolean iH2Sq1o7() {
        int i10;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.jQ1un5PA;
            if (i13 >= i10) {
                break;
            }
            N1vNRFSd n1vNRFSd = this.rxiMtKDl[i13];
            if ((this.pjLCAo || n1vNRFSd.oZ7qYn()) && ((((i11 = this.k85yoboL) == 0 || i11 == 1) && !n1vNRFSd.pGHyP()) || (((i12 = this.k85yoboL) == 2 || i12 == 3) && !n1vNRFSd.zgyCN88q()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < this.jQ1un5PA; i14++) {
            N1vNRFSd n1vNRFSd2 = this.rxiMtKDl[i14];
            if (this.pjLCAo || n1vNRFSd2.oZ7qYn()) {
                if (!z11) {
                    int i15 = this.k85yoboL;
                    if (i15 == 0) {
                        iMax = n1vNRFSd2.rJCQt16(LNd998w.AAnYcst.LEFT).ivfTYNl();
                    } else if (i15 == 1) {
                        iMax = n1vNRFSd2.rJCQt16(LNd998w.AAnYcst.RIGHT).ivfTYNl();
                    } else if (i15 == 2) {
                        iMax = n1vNRFSd2.rJCQt16(LNd998w.AAnYcst.TOP).ivfTYNl();
                    } else if (i15 == 3) {
                        iMax = n1vNRFSd2.rJCQt16(LNd998w.AAnYcst.BOTTOM).ivfTYNl();
                    }
                    z11 = true;
                }
                int i16 = this.k85yoboL;
                if (i16 == 0) {
                    iMax = Math.min(iMax, n1vNRFSd2.rJCQt16(LNd998w.AAnYcst.LEFT).ivfTYNl());
                } else if (i16 == 1) {
                    iMax = Math.max(iMax, n1vNRFSd2.rJCQt16(LNd998w.AAnYcst.RIGHT).ivfTYNl());
                } else if (i16 == 2) {
                    iMax = Math.min(iMax, n1vNRFSd2.rJCQt16(LNd998w.AAnYcst.TOP).ivfTYNl());
                } else if (i16 == 3) {
                    iMax = Math.max(iMax, n1vNRFSd2.rJCQt16(LNd998w.AAnYcst.BOTTOM).ivfTYNl());
                }
            }
        }
        int i17 = iMax + this.ixFdeR;
        int i18 = this.k85yoboL;
        if (i18 == 0 || i18 == 1) {
            bJd1xA(i17, i17);
        } else {
            pwNLHN6(i17, i17);
        }
        this.yeAakhkZ = true;
        return true;
    }

    public int ksKCnVS() {
        return this.k85yoboL;
    }

    public void mdZSo(int i10) {
        this.k85yoboL = i10;
    }

    @Override // nxhfvpq.N1vNRFSd
    public boolean oZ7qYn() {
        return true;
    }

    @Override // nxhfvpq.N1vNRFSd
    public boolean pGHyP() {
        return this.yeAakhkZ;
    }

    public void pRC4y(int i10) {
        this.ixFdeR = i10;
    }

    public void q621agW() {
        for (int i10 = 0; i10 < this.jQ1un5PA; i10++) {
            N1vNRFSd n1vNRFSd = this.rxiMtKDl[i10];
            if (this.pjLCAo || n1vNRFSd.oZ7qYn()) {
                int i11 = this.k85yoboL;
                if (i11 == 0 || i11 == 1) {
                    n1vNRFSd.pjLCAo(0, true);
                } else if (i11 == 2 || i11 == 3) {
                    n1vNRFSd.pjLCAo(1, true);
                }
            }
        }
    }

    @Override // nxhfvpq.N1vNRFSd
    public String toString() {
        String str = "[Barrier] " + bsO5Vo() + " {";
        for (int i10 = 0; i10 < this.jQ1un5PA; i10++) {
            N1vNRFSd n1vNRFSd = this.rxiMtKDl[i10];
            if (i10 > 0) {
                str = str + ", ";
            }
            str = str + n1vNRFSd.bsO5Vo();
        }
        return str + "}";
    }

    @Override // nxhfvpq.JQAVH, nxhfvpq.N1vNRFSd
    public void uYRSwDm(N1vNRFSd n1vNRFSd, HashMap map) {
        super.uYRSwDm(n1vNRFSd, map);
        MY3jR mY3jR = (MY3jR) n1vNRFSd;
        this.k85yoboL = mY3jR.k85yoboL;
        this.pjLCAo = mY3jR.pjLCAo;
        this.ixFdeR = mY3jR.ixFdeR;
    }

    public int vBYu1() {
        return this.ixFdeR;
    }

    public void wsnPLH(boolean z10) {
        this.pjLCAo = z10;
    }

    @Override // nxhfvpq.N1vNRFSd
    public boolean zgyCN88q() {
        return this.yeAakhkZ;
    }
}
