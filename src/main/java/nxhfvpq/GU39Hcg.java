package nxhfvpq;

import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg extends N1vNRFSd {
    public boolean wzitIAJ8;
    public float rxiMtKDl = -1.0f;
    public int jQ1un5PA = -1;
    public int k85yoboL = -1;
    public boolean pjLCAo = true;
    public LNd998w ixFdeR = this.m7KrVcu;
    public int yeAakhkZ = 0;
    public int nCkWf = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[LNd998w.AAnYcst.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public GU39Hcg() {
        this.wZvYQ.clear();
        this.wZvYQ.add(this.ixFdeR);
        int length = this.kOOHmYh.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.kOOHmYh[i10] = this.ixFdeR;
        }
    }

    @Override // nxhfvpq.N1vNRFSd
    public void dSqtT(olb60wb.LNd998w lNd998w, boolean z10) {
        if (ydGaB1bU() == null) {
            return;
        }
        int iEImdmIyv = lNd998w.eImdmIyv(this.ixFdeR);
        if (this.yeAakhkZ == 1) {
            qTUhfZ(iEImdmIyv);
            eS7gMnr(0);
            tV9jQB5(ydGaB1bU().mK94T());
            tF6en9aP(0);
            return;
        }
        qTUhfZ(0);
        eS7gMnr(iEImdmIyv);
        tF6en9aP(ydGaB1bU().akPTh9t());
        tV9jQB5(0);
    }

    @Override // nxhfvpq.N1vNRFSd
    public void dUI84(olb60wb.LNd998w lNd998w, boolean z10) {
        XbU7b xbU7b = (XbU7b) ydGaB1bU();
        if (xbU7b == null) {
            return;
        }
        LNd998w lNd998wRJCQt16 = xbU7b.rJCQt16(LNd998w.AAnYcst.LEFT);
        LNd998w lNd998wRJCQt17 = xbU7b.rJCQt16(LNd998w.AAnYcst.RIGHT);
        N1vNRFSd n1vNRFSd = this.htsFy;
        boolean z11 = n1vNRFSd != null && n1vNRFSd.oqgjooY[0] == N1vNRFSd.AAnYcst.WRAP_CONTENT;
        if (this.yeAakhkZ == 0) {
            lNd998wRJCQt16 = xbU7b.rJCQt16(LNd998w.AAnYcst.TOP);
            lNd998wRJCQt17 = xbU7b.rJCQt16(LNd998w.AAnYcst.BOTTOM);
            N1vNRFSd n1vNRFSd2 = this.htsFy;
            z11 = n1vNRFSd2 != null && n1vNRFSd2.oqgjooY[1] == N1vNRFSd.AAnYcst.WRAP_CONTENT;
        }
        if (this.wzitIAJ8 && this.ixFdeR.uYRSwDm()) {
            olb60wb.HicDZW hicDZWRJCQt16 = lNd998w.rJCQt16(this.ixFdeR);
            lNd998w.osx7Pl0E(hicDZWRJCQt16, this.ixFdeR.ivfTYNl());
            if (this.jQ1un5PA != -1) {
                if (z11) {
                    lNd998w.oZ7qYn(lNd998w.rJCQt16(lNd998wRJCQt17), hicDZWRJCQt16, 0, 5);
                }
            } else if (this.k85yoboL != -1 && z11) {
                olb60wb.HicDZW hicDZWRJCQt17 = lNd998w.rJCQt16(lNd998wRJCQt17);
                lNd998w.oZ7qYn(hicDZWRJCQt16, lNd998w.rJCQt16(lNd998wRJCQt16), 0, 5);
                lNd998w.oZ7qYn(hicDZWRJCQt17, hicDZWRJCQt16, 0, 5);
            }
            this.wzitIAJ8 = false;
            return;
        }
        if (this.jQ1un5PA != -1) {
            olb60wb.HicDZW hicDZWRJCQt18 = lNd998w.rJCQt16(this.ixFdeR);
            lNd998w.ivfTYNl(hicDZWRJCQt18, lNd998w.rJCQt16(lNd998wRJCQt16), this.jQ1un5PA, 8);
            if (z11) {
                lNd998w.oZ7qYn(lNd998w.rJCQt16(lNd998wRJCQt17), hicDZWRJCQt18, 0, 5);
                return;
            }
            return;
        }
        if (this.k85yoboL == -1) {
            if (this.rxiMtKDl != -1.0f) {
                lNd998w.zDWsfFRp(olb60wb.LNd998w.rtsRj(lNd998w, lNd998w.rJCQt16(this.ixFdeR), lNd998w.rJCQt16(lNd998wRJCQt17), this.rxiMtKDl));
                return;
            }
            return;
        }
        olb60wb.HicDZW hicDZWRJCQt19 = lNd998w.rJCQt16(this.ixFdeR);
        olb60wb.HicDZW hicDZWRJCQt110 = lNd998w.rJCQt16(lNd998wRJCQt17);
        lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt110, -this.k85yoboL, 8);
        if (z11) {
            lNd998w.oZ7qYn(hicDZWRJCQt19, lNd998w.rJCQt16(lNd998wRJCQt16), 0, 5);
            lNd998w.oZ7qYn(hicDZWRJCQt110, hicDZWRJCQt19, 0, 5);
        }
    }

    public void hdY4U1I(int i10) {
        if (i10 > -1) {
            this.rxiMtKDl = -1.0f;
            this.jQ1un5PA = i10;
            this.k85yoboL = -1;
        }
    }

    public int hykDcAq() {
        return this.k85yoboL;
    }

    public int iH2Sq1o7() {
        return this.jQ1un5PA;
    }

    public int jAMNa31d() {
        return this.yeAakhkZ;
    }

    public float ksKCnVS() {
        return this.rxiMtKDl;
    }

    public void mdZSo(int i10) {
        if (this.yeAakhkZ == i10) {
            return;
        }
        this.yeAakhkZ = i10;
        this.wZvYQ.clear();
        if (this.yeAakhkZ == 1) {
            this.ixFdeR = this.sVizei;
        } else {
            this.ixFdeR = this.m7KrVcu;
        }
        this.wZvYQ.add(this.ixFdeR);
        int length = this.kOOHmYh.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.kOOHmYh[i11] = this.ixFdeR;
        }
    }

    @Override // nxhfvpq.N1vNRFSd
    public boolean oZ7qYn() {
        return true;
    }

    public LNd998w owktvLvb() {
        return this.ixFdeR;
    }

    @Override // nxhfvpq.N1vNRFSd
    public boolean pGHyP() {
        return this.wzitIAJ8;
    }

    public void q621agW(int i10) {
        if (i10 > -1) {
            this.rxiMtKDl = -1.0f;
            this.jQ1un5PA = -1;
            this.k85yoboL = i10;
        }
    }

    @Override // nxhfvpq.N1vNRFSd
    public LNd998w rJCQt16(LNd998w.AAnYcst aAnYcst) {
        int i10 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (this.yeAakhkZ == 1) {
                return this.ixFdeR;
            }
            return null;
        }
        if ((i10 == 3 || i10 == 4) && this.yeAakhkZ == 0) {
            return this.ixFdeR;
        }
        return null;
    }

    @Override // nxhfvpq.N1vNRFSd
    public void uYRSwDm(N1vNRFSd n1vNRFSd, HashMap map) {
        super.uYRSwDm(n1vNRFSd, map);
        GU39Hcg gU39Hcg = (GU39Hcg) n1vNRFSd;
        this.rxiMtKDl = gU39Hcg.rxiMtKDl;
        this.jQ1un5PA = gU39Hcg.jQ1un5PA;
        this.k85yoboL = gU39Hcg.k85yoboL;
        this.pjLCAo = gU39Hcg.pjLCAo;
        mdZSo(gU39Hcg.yeAakhkZ);
    }

    public void vBYu1(int i10) {
        this.ixFdeR.oyaOvpOs(i10);
        this.wzitIAJ8 = true;
    }

    public void wsnPLH(float f10) {
        if (f10 > -1.0f) {
            this.rxiMtKDl = f10;
            this.jQ1un5PA = -1;
            this.k85yoboL = -1;
        }
    }

    @Override // nxhfvpq.N1vNRFSd
    public boolean zgyCN88q() {
        return this.wzitIAJ8;
    }
}
