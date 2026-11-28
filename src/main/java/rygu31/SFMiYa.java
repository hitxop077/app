package rygu31;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SFMiYa extends VI3TfJlk {
    public W7Cnq5 q1ORKN;
    public XbU7b qLLw0g;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[VI3TfJlk.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[VI3TfJlk.AAnYcst.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[VI3TfJlk.AAnYcst.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[VI3TfJlk.AAnYcst.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SFMiYa(nxhfvpq.N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        XbU7b xbU7b = new XbU7b(this);
        this.qLLw0g = xbU7b;
        this.q1ORKN = null;
        this.oZ7qYn.ivfTYNl = XbU7b.MY3jR.TOP;
        this.rjljd6i.ivfTYNl = XbU7b.MY3jR.BOTTOM;
        xbU7b.ivfTYNl = XbU7b.MY3jR.BASELINE;
        this.osx7Pl0E = 1;
    }

    @Override // rygu31.VI3TfJlk, rygu31.LNd998w
    public void eszJ2B0a(LNd998w lNd998w) {
        float f10;
        float fC1pvtY;
        float fC1pvtY2;
        int i10;
        int i11 = MY3jR.eszJ2B0a[this.zPJpxWz.ordinal()];
        if (i11 == 1) {
            mTWLV(lNd998w);
        } else if (i11 == 2) {
            yxejkub(lNd998w);
        } else if (i11 == 3) {
            nxhfvpq.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
            uYRSwDm(lNd998w, n1vNRFSd.m7KrVcu, n1vNRFSd.hOK23P5, 1);
            return;
        }
        W7Cnq5 w7Cnq5 = this.ivfTYNl;
        if (w7Cnq5.eLbhX59K && !w7Cnq5.zPJpxWz && this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
            nxhfvpq.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY;
            int i12 = n1vNRFSd2.c1pvtY;
            if (i12 == 2) {
                nxhfvpq.N1vNRFSd n1vNRFSdYdGaB1bU = n1vNRFSd2.ydGaB1bU();
                if (n1vNRFSdYdGaB1bU != null) {
                    W7Cnq5 w7Cnq6 = n1vNRFSdYdGaB1bU.osx7Pl0E.ivfTYNl;
                    if (w7Cnq6.zPJpxWz) {
                        this.ivfTYNl.zDWsfFRp((int) ((w7Cnq6.dUI84 * this.aXYSYCVY.gA0EO) + 0.5f));
                    }
                }
            } else if (i12 == 3 && n1vNRFSd2.ivfTYNl.ivfTYNl.zPJpxWz) {
                int iEImdmIyv = n1vNRFSd2.eImdmIyv();
                if (iEImdmIyv != -1) {
                    if (iEImdmIyv == 0) {
                        nxhfvpq.N1vNRFSd n1vNRFSd3 = this.aXYSYCVY;
                        fC1pvtY2 = n1vNRFSd3.ivfTYNl.ivfTYNl.dUI84 * n1vNRFSd3.c1pvtY();
                        i10 = (int) (fC1pvtY2 + 0.5f);
                    } else if (iEImdmIyv != 1) {
                        i10 = 0;
                    } else {
                        nxhfvpq.N1vNRFSd n1vNRFSd4 = this.aXYSYCVY;
                        f10 = n1vNRFSd4.ivfTYNl.ivfTYNl.dUI84;
                        fC1pvtY = n1vNRFSd4.c1pvtY();
                    }
                    this.ivfTYNl.zDWsfFRp(i10);
                } else {
                    nxhfvpq.N1vNRFSd n1vNRFSd5 = this.aXYSYCVY;
                    f10 = n1vNRFSd5.ivfTYNl.ivfTYNl.dUI84;
                    fC1pvtY = n1vNRFSd5.c1pvtY();
                }
                fC1pvtY2 = f10 / fC1pvtY;
                i10 = (int) (fC1pvtY2 + 0.5f);
                this.ivfTYNl.zDWsfFRp(i10);
            }
        }
        XbU7b xbU7b = this.oZ7qYn;
        if (xbU7b.eLbhX59K) {
            XbU7b xbU7b2 = this.rjljd6i;
            if (xbU7b2.eLbhX59K) {
                if (xbU7b.zPJpxWz && xbU7b2.zPJpxWz && this.ivfTYNl.zPJpxWz) {
                    return;
                }
                if (!this.ivfTYNl.zPJpxWz && this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    nxhfvpq.N1vNRFSd n1vNRFSd6 = this.aXYSYCVY;
                    if (n1vNRFSd6.sMxPLer == 0 && !n1vNRFSd6.yRhi0ouT()) {
                        XbU7b xbU7b3 = (XbU7b) this.oZ7qYn.q1ORKN.get(0);
                        XbU7b xbU7b4 = (XbU7b) this.rjljd6i.q1ORKN.get(0);
                        int i13 = xbU7b3.dUI84;
                        XbU7b xbU7b5 = this.oZ7qYn;
                        int i14 = i13 + xbU7b5.osx7Pl0E;
                        int i15 = xbU7b4.dUI84 + this.rjljd6i.osx7Pl0E;
                        xbU7b5.zDWsfFRp(i14);
                        this.rjljd6i.zDWsfFRp(i15);
                        this.ivfTYNl.zDWsfFRp(i15 - i14);
                        return;
                    }
                }
                if (!this.ivfTYNl.zPJpxWz && this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && this.eszJ2B0a == 1 && this.oZ7qYn.q1ORKN.size() > 0 && this.rjljd6i.q1ORKN.size() > 0) {
                    XbU7b xbU7b6 = (XbU7b) this.oZ7qYn.q1ORKN.get(0);
                    int i16 = (((XbU7b) this.rjljd6i.q1ORKN.get(0)).dUI84 + this.rjljd6i.osx7Pl0E) - (xbU7b6.dUI84 + this.oZ7qYn.osx7Pl0E);
                    W7Cnq5 w7Cnq7 = this.ivfTYNl;
                    int i17 = w7Cnq7.uTIfLNK0;
                    if (i16 < i17) {
                        w7Cnq7.zDWsfFRp(i16);
                    } else {
                        w7Cnq7.zDWsfFRp(i17);
                    }
                }
                if (this.ivfTYNl.zPJpxWz && this.oZ7qYn.q1ORKN.size() > 0 && this.rjljd6i.q1ORKN.size() > 0) {
                    XbU7b xbU7b7 = (XbU7b) this.oZ7qYn.q1ORKN.get(0);
                    XbU7b xbU7b8 = (XbU7b) this.rjljd6i.q1ORKN.get(0);
                    int i18 = xbU7b7.dUI84 + this.oZ7qYn.osx7Pl0E;
                    int i19 = xbU7b8.dUI84 + this.rjljd6i.osx7Pl0E;
                    float fGOqrBax = this.aXYSYCVY.gOqrBax();
                    if (xbU7b7 == xbU7b8) {
                        i18 = xbU7b7.dUI84;
                        i19 = xbU7b8.dUI84;
                        fGOqrBax = 0.5f;
                    }
                    this.oZ7qYn.zDWsfFRp((int) (i18 + 0.5f + (((i19 - i18) - this.ivfTYNl.dUI84) * fGOqrBax)));
                    this.rjljd6i.zDWsfFRp(this.oZ7qYn.dUI84 + this.ivfTYNl.dUI84);
                }
            }
        }
    }

    @Override // rygu31.VI3TfJlk
    public void ivfTYNl() {
        XbU7b xbU7b = this.oZ7qYn;
        if (xbU7b.zPJpxWz) {
            this.aXYSYCVY.eS7gMnr(xbU7b.dUI84);
        }
    }

    @Override // rygu31.VI3TfJlk
    public void osx7Pl0E() {
        this.eLbhX59K = null;
        this.oZ7qYn.eLbhX59K();
        this.rjljd6i.eLbhX59K();
        this.qLLw0g.eLbhX59K();
        this.ivfTYNl.eLbhX59K();
        this.dUI84 = false;
    }

    public void rJCQt16() {
        this.dUI84 = false;
        this.oZ7qYn.eLbhX59K();
        this.oZ7qYn.zPJpxWz = false;
        this.rjljd6i.eLbhX59K();
        this.rjljd6i.zPJpxWz = false;
        this.qLLw0g.eLbhX59K();
        this.qLLw0g.zPJpxWz = false;
        this.ivfTYNl.zPJpxWz = false;
    }

    public String toString() {
        return "VerticalRun " + this.aXYSYCVY.bsO5Vo();
    }

    @Override // rygu31.VI3TfJlk
    public boolean uTIfLNK0() {
        return this.zDWsfFRp != nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT || this.aXYSYCVY.c1pvtY == 0;
    }

    @Override // rygu31.VI3TfJlk
    public void zDWsfFRp() {
        nxhfvpq.N1vNRFSd n1vNRFSdYdGaB1bU;
        nxhfvpq.N1vNRFSd n1vNRFSdYdGaB1bU2;
        nxhfvpq.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd.eszJ2B0a) {
            this.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
        }
        if (!this.ivfTYNl.zPJpxWz) {
            this.zDWsfFRp = this.aXYSYCVY.jNLC3lHE();
            if (this.aXYSYCVY.dhljW()) {
                this.q1ORKN = new rygu31.MY3jR(this);
            }
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = this.zDWsfFRp;
            if (aAnYcst != nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                if (aAnYcst == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT && (n1vNRFSdYdGaB1bU2 = this.aXYSYCVY.ydGaB1bU()) != null && n1vNRFSdYdGaB1bU2.jNLC3lHE() == nxhfvpq.N1vNRFSd.AAnYcst.FIXED) {
                    int iMK94T = (n1vNRFSdYdGaB1bU2.mK94T() - this.aXYSYCVY.m7KrVcu.osx7Pl0E()) - this.aXYSYCVY.hOK23P5.osx7Pl0E();
                    aXYSYCVY(this.oZ7qYn, n1vNRFSdYdGaB1bU2.osx7Pl0E.oZ7qYn, this.aXYSYCVY.m7KrVcu.osx7Pl0E());
                    aXYSYCVY(this.rjljd6i, n1vNRFSdYdGaB1bU2.osx7Pl0E.rjljd6i, -this.aXYSYCVY.hOK23P5.osx7Pl0E());
                    this.ivfTYNl.zDWsfFRp(iMK94T);
                    return;
                }
                if (this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.FIXED) {
                    this.ivfTYNl.zDWsfFRp(this.aXYSYCVY.mK94T());
                }
            }
        } else if (this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT && (n1vNRFSdYdGaB1bU = this.aXYSYCVY.ydGaB1bU()) != null && n1vNRFSdYdGaB1bU.jNLC3lHE() == nxhfvpq.N1vNRFSd.AAnYcst.FIXED) {
            aXYSYCVY(this.oZ7qYn, n1vNRFSdYdGaB1bU.osx7Pl0E.oZ7qYn, this.aXYSYCVY.m7KrVcu.osx7Pl0E());
            aXYSYCVY(this.rjljd6i, n1vNRFSdYdGaB1bU.osx7Pl0E.rjljd6i, -this.aXYSYCVY.hOK23P5.osx7Pl0E());
            return;
        }
        W7Cnq5 w7Cnq5 = this.ivfTYNl;
        boolean z10 = w7Cnq5.zPJpxWz;
        if (z10) {
            nxhfvpq.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY;
            if (n1vNRFSd2.eszJ2B0a) {
                nxhfvpq.LNd998w[] lNd998wArr = n1vNRFSd2.kOOHmYh;
                nxhfvpq.LNd998w lNd998w = lNd998wArr[2];
                nxhfvpq.LNd998w lNd998w2 = lNd998w.osx7Pl0E;
                if (lNd998w2 != null && lNd998wArr[3].osx7Pl0E != null) {
                    if (n1vNRFSd2.yRhi0ouT()) {
                        this.oZ7qYn.osx7Pl0E = this.aXYSYCVY.kOOHmYh[2].osx7Pl0E();
                        this.rjljd6i.osx7Pl0E = -this.aXYSYCVY.kOOHmYh[3].osx7Pl0E();
                    } else {
                        XbU7b xbU7bOZ7qYn = oZ7qYn(this.aXYSYCVY.kOOHmYh[2]);
                        if (xbU7bOZ7qYn != null) {
                            aXYSYCVY(this.oZ7qYn, xbU7bOZ7qYn, this.aXYSYCVY.kOOHmYh[2].osx7Pl0E());
                        }
                        XbU7b xbU7bOZ7qYn2 = oZ7qYn(this.aXYSYCVY.kOOHmYh[3]);
                        if (xbU7bOZ7qYn2 != null) {
                            aXYSYCVY(this.rjljd6i, xbU7bOZ7qYn2, -this.aXYSYCVY.kOOHmYh[3].osx7Pl0E());
                        }
                        this.oZ7qYn.aXYSYCVY = true;
                        this.rjljd6i.aXYSYCVY = true;
                    }
                    if (this.aXYSYCVY.dhljW()) {
                        aXYSYCVY(this.qLLw0g, this.oZ7qYn, this.aXYSYCVY.jAM6dcNA());
                        return;
                    }
                    return;
                }
                if (lNd998w2 != null) {
                    XbU7b xbU7bOZ7qYn3 = oZ7qYn(lNd998w);
                    if (xbU7bOZ7qYn3 != null) {
                        aXYSYCVY(this.oZ7qYn, xbU7bOZ7qYn3, this.aXYSYCVY.kOOHmYh[2].osx7Pl0E());
                        aXYSYCVY(this.rjljd6i, this.oZ7qYn, this.ivfTYNl.dUI84);
                        if (this.aXYSYCVY.dhljW()) {
                            aXYSYCVY(this.qLLw0g, this.oZ7qYn, this.aXYSYCVY.jAM6dcNA());
                            return;
                        }
                        return;
                    }
                    return;
                }
                nxhfvpq.LNd998w lNd998w3 = lNd998wArr[3];
                if (lNd998w3.osx7Pl0E != null) {
                    XbU7b xbU7bOZ7qYn4 = oZ7qYn(lNd998w3);
                    if (xbU7bOZ7qYn4 != null) {
                        aXYSYCVY(this.rjljd6i, xbU7bOZ7qYn4, -this.aXYSYCVY.kOOHmYh[3].osx7Pl0E());
                        aXYSYCVY(this.oZ7qYn, this.rjljd6i, -this.ivfTYNl.dUI84);
                    }
                    if (this.aXYSYCVY.dhljW()) {
                        aXYSYCVY(this.qLLw0g, this.oZ7qYn, this.aXYSYCVY.jAM6dcNA());
                        return;
                    }
                    return;
                }
                nxhfvpq.LNd998w lNd998w4 = lNd998wArr[4];
                if (lNd998w4.osx7Pl0E != null) {
                    XbU7b xbU7bOZ7qYn5 = oZ7qYn(lNd998w4);
                    if (xbU7bOZ7qYn5 != null) {
                        aXYSYCVY(this.qLLw0g, xbU7bOZ7qYn5, 0);
                        aXYSYCVY(this.oZ7qYn, this.qLLw0g, -this.aXYSYCVY.jAM6dcNA());
                        aXYSYCVY(this.rjljd6i, this.oZ7qYn, this.ivfTYNl.dUI84);
                        return;
                    }
                    return;
                }
                if ((n1vNRFSd2 instanceof nxhfvpq.HicDZW) || n1vNRFSd2.ydGaB1bU() == null || this.aXYSYCVY.rJCQt16(nxhfvpq.LNd998w.AAnYcst.CENTER).osx7Pl0E != null) {
                    return;
                }
                aXYSYCVY(this.oZ7qYn, this.aXYSYCVY.ydGaB1bU().osx7Pl0E.oZ7qYn, this.aXYSYCVY.htsFy());
                aXYSYCVY(this.rjljd6i, this.oZ7qYn, this.ivfTYNl.dUI84);
                if (this.aXYSYCVY.dhljW()) {
                    aXYSYCVY(this.qLLw0g, this.oZ7qYn, this.aXYSYCVY.jAM6dcNA());
                    return;
                }
                return;
            }
        }
        if (z10 || this.zDWsfFRp != nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
            w7Cnq5.aXYSYCVY(this);
        } else {
            nxhfvpq.N1vNRFSd n1vNRFSd3 = this.aXYSYCVY;
            int i10 = n1vNRFSd3.c1pvtY;
            if (i10 == 2) {
                nxhfvpq.N1vNRFSd n1vNRFSdYdGaB1bU3 = n1vNRFSd3.ydGaB1bU();
                if (n1vNRFSdYdGaB1bU3 != null) {
                    W7Cnq5 w7Cnq6 = n1vNRFSdYdGaB1bU3.osx7Pl0E.ivfTYNl;
                    this.ivfTYNl.q1ORKN.add(w7Cnq6);
                    w7Cnq6.qLLw0g.add(this.ivfTYNl);
                    W7Cnq5 w7Cnq7 = this.ivfTYNl;
                    w7Cnq7.aXYSYCVY = true;
                    w7Cnq7.qLLw0g.add(this.oZ7qYn);
                    this.ivfTYNl.qLLw0g.add(this.rjljd6i);
                }
            } else if (i10 == 3 && !n1vNRFSd3.yRhi0ouT()) {
                nxhfvpq.N1vNRFSd n1vNRFSd4 = this.aXYSYCVY;
                if (n1vNRFSd4.sMxPLer != 3) {
                    W7Cnq5 w7Cnq8 = n1vNRFSd4.ivfTYNl.ivfTYNl;
                    this.ivfTYNl.q1ORKN.add(w7Cnq8);
                    w7Cnq8.qLLw0g.add(this.ivfTYNl);
                    W7Cnq5 w7Cnq9 = this.ivfTYNl;
                    w7Cnq9.aXYSYCVY = true;
                    w7Cnq9.qLLw0g.add(this.oZ7qYn);
                    this.ivfTYNl.qLLw0g.add(this.rjljd6i);
                }
            }
        }
        nxhfvpq.N1vNRFSd n1vNRFSd5 = this.aXYSYCVY;
        nxhfvpq.LNd998w[] lNd998wArr2 = n1vNRFSd5.kOOHmYh;
        nxhfvpq.LNd998w lNd998w5 = lNd998wArr2[2];
        nxhfvpq.LNd998w lNd998w6 = lNd998w5.osx7Pl0E;
        if (lNd998w6 != null && lNd998wArr2[3].osx7Pl0E != null) {
            if (n1vNRFSd5.yRhi0ouT()) {
                this.oZ7qYn.osx7Pl0E = this.aXYSYCVY.kOOHmYh[2].osx7Pl0E();
                this.rjljd6i.osx7Pl0E = -this.aXYSYCVY.kOOHmYh[3].osx7Pl0E();
            } else {
                XbU7b xbU7bOZ7qYn6 = oZ7qYn(this.aXYSYCVY.kOOHmYh[2]);
                XbU7b xbU7bOZ7qYn7 = oZ7qYn(this.aXYSYCVY.kOOHmYh[3]);
                if (xbU7bOZ7qYn6 != null) {
                    xbU7bOZ7qYn6.aXYSYCVY(this);
                }
                if (xbU7bOZ7qYn7 != null) {
                    xbU7bOZ7qYn7.aXYSYCVY(this);
                }
                this.zPJpxWz = VI3TfJlk.AAnYcst.CENTER;
            }
            if (this.aXYSYCVY.dhljW()) {
                eLbhX59K(this.qLLw0g, this.oZ7qYn, 1, this.q1ORKN);
            }
        } else if (lNd998w6 != null) {
            XbU7b xbU7bOZ7qYn8 = oZ7qYn(lNd998w5);
            if (xbU7bOZ7qYn8 != null) {
                aXYSYCVY(this.oZ7qYn, xbU7bOZ7qYn8, this.aXYSYCVY.kOOHmYh[2].osx7Pl0E());
                eLbhX59K(this.rjljd6i, this.oZ7qYn, 1, this.ivfTYNl);
                if (this.aXYSYCVY.dhljW()) {
                    eLbhX59K(this.qLLw0g, this.oZ7qYn, 1, this.q1ORKN);
                }
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = this.zDWsfFRp;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                if (aAnYcst2 == aAnYcst3 && this.aXYSYCVY.c1pvtY() > 0.0f) {
                    Bv3FS bv3FS = this.aXYSYCVY.ivfTYNl;
                    if (bv3FS.zDWsfFRp == aAnYcst3) {
                        bv3FS.ivfTYNl.qLLw0g.add(this.ivfTYNl);
                        this.ivfTYNl.q1ORKN.add(this.aXYSYCVY.ivfTYNl.ivfTYNl);
                        this.ivfTYNl.eszJ2B0a = this;
                    }
                }
            }
        } else {
            nxhfvpq.LNd998w lNd998w7 = lNd998wArr2[3];
            if (lNd998w7.osx7Pl0E != null) {
                XbU7b xbU7bOZ7qYn9 = oZ7qYn(lNd998w7);
                if (xbU7bOZ7qYn9 != null) {
                    aXYSYCVY(this.rjljd6i, xbU7bOZ7qYn9, -this.aXYSYCVY.kOOHmYh[3].osx7Pl0E());
                    eLbhX59K(this.oZ7qYn, this.rjljd6i, -1, this.ivfTYNl);
                    if (this.aXYSYCVY.dhljW()) {
                        eLbhX59K(this.qLLw0g, this.oZ7qYn, 1, this.q1ORKN);
                    }
                }
            } else {
                nxhfvpq.LNd998w lNd998w8 = lNd998wArr2[4];
                if (lNd998w8.osx7Pl0E != null) {
                    XbU7b xbU7bOZ7qYn10 = oZ7qYn(lNd998w8);
                    if (xbU7bOZ7qYn10 != null) {
                        aXYSYCVY(this.qLLw0g, xbU7bOZ7qYn10, 0);
                        eLbhX59K(this.oZ7qYn, this.qLLw0g, -1, this.q1ORKN);
                        eLbhX59K(this.rjljd6i, this.oZ7qYn, 1, this.ivfTYNl);
                    }
                } else if (!(n1vNRFSd5 instanceof nxhfvpq.HicDZW) && n1vNRFSd5.ydGaB1bU() != null) {
                    aXYSYCVY(this.oZ7qYn, this.aXYSYCVY.ydGaB1bU().osx7Pl0E.oZ7qYn, this.aXYSYCVY.htsFy());
                    eLbhX59K(this.rjljd6i, this.oZ7qYn, 1, this.ivfTYNl);
                    if (this.aXYSYCVY.dhljW()) {
                        eLbhX59K(this.qLLw0g, this.oZ7qYn, 1, this.q1ORKN);
                    }
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst4 = this.zDWsfFRp;
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst5 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                    if (aAnYcst4 == aAnYcst5 && this.aXYSYCVY.c1pvtY() > 0.0f) {
                        Bv3FS bv3FS2 = this.aXYSYCVY.ivfTYNl;
                        if (bv3FS2.zDWsfFRp == aAnYcst5) {
                            bv3FS2.ivfTYNl.qLLw0g.add(this.ivfTYNl);
                            this.ivfTYNl.q1ORKN.add(this.aXYSYCVY.ivfTYNl.ivfTYNl);
                            this.ivfTYNl.eszJ2B0a = this;
                        }
                    }
                }
            }
        }
        if (this.ivfTYNl.q1ORKN.size() == 0) {
            this.ivfTYNl.eLbhX59K = true;
        }
    }
}
