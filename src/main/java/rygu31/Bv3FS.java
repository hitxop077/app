package rygu31;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS extends VI3TfJlk {
    public static int[] qLLw0g = new int[2];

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

    public Bv3FS(nxhfvpq.N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        this.oZ7qYn.ivfTYNl = XbU7b.MY3jR.LEFT;
        this.rjljd6i.ivfTYNl = XbU7b.MY3jR.RIGHT;
        this.osx7Pl0E = 0;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // rygu31.VI3TfJlk, rygu31.LNd998w
    public void eszJ2B0a(LNd998w lNd998w) {
        int iDUI84;
        int i10;
        int iDUI85;
        float f10;
        float fC1pvtY;
        float fC1pvtY2;
        int i11;
        int i12 = MY3jR.eszJ2B0a[this.zPJpxWz.ordinal()];
        if (i12 == 1) {
            mTWLV(lNd998w);
        } else if (i12 == 2) {
            yxejkub(lNd998w);
        } else if (i12 == 3) {
            nxhfvpq.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
            uYRSwDm(lNd998w, n1vNRFSd.sVizei, n1vNRFSd.rrOpSI, 0);
            return;
        }
        if (!this.ivfTYNl.zPJpxWz && this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
            nxhfvpq.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY;
            int i13 = n1vNRFSd2.sMxPLer;
            if (i13 == 2) {
                nxhfvpq.N1vNRFSd n1vNRFSdYdGaB1bU = n1vNRFSd2.ydGaB1bU();
                if (n1vNRFSdYdGaB1bU != null) {
                    W7Cnq5 w7Cnq5 = n1vNRFSdYdGaB1bU.ivfTYNl.ivfTYNl;
                    if (w7Cnq5.zPJpxWz) {
                        this.ivfTYNl.zDWsfFRp((int) ((w7Cnq5.dUI84 * this.aXYSYCVY.nyeBEo) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = n1vNRFSd2.c1pvtY;
                if (i14 == 0 || i14 == 3) {
                    SFMiYa sFMiYa = n1vNRFSd2.osx7Pl0E;
                    XbU7b xbU7b = sFMiYa.oZ7qYn;
                    XbU7b xbU7b2 = sFMiYa.rjljd6i;
                    boolean z10 = n1vNRFSd2.sVizei.osx7Pl0E != null;
                    boolean z11 = n1vNRFSd2.m7KrVcu.osx7Pl0E != null;
                    boolean z12 = n1vNRFSd2.rrOpSI.osx7Pl0E != null;
                    boolean z13 = n1vNRFSd2.hOK23P5.osx7Pl0E != null;
                    int iEImdmIyv = n1vNRFSd2.eImdmIyv();
                    if (z10 && z11 && z12 && z13) {
                        float fC1pvtY3 = this.aXYSYCVY.c1pvtY();
                        if (xbU7b.zPJpxWz && xbU7b2.zPJpxWz) {
                            XbU7b xbU7b3 = this.oZ7qYn;
                            if (xbU7b3.eLbhX59K && this.rjljd6i.eLbhX59K) {
                                rJCQt16(qLLw0g, this.oZ7qYn.osx7Pl0E + ((XbU7b) xbU7b3.q1ORKN.get(0)).dUI84, ((XbU7b) this.rjljd6i.q1ORKN.get(0)).dUI84 - this.rjljd6i.osx7Pl0E, xbU7b.osx7Pl0E + xbU7b.dUI84, xbU7b2.dUI84 - xbU7b2.osx7Pl0E, fC1pvtY3, iEImdmIyv);
                                this.ivfTYNl.zDWsfFRp(qLLw0g[0]);
                                this.aXYSYCVY.osx7Pl0E.ivfTYNl.zDWsfFRp(qLLw0g[1]);
                                return;
                            }
                            return;
                        }
                        XbU7b xbU7b4 = this.oZ7qYn;
                        if (xbU7b4.zPJpxWz) {
                            XbU7b xbU7b5 = this.rjljd6i;
                            if (xbU7b5.zPJpxWz) {
                                if (!xbU7b.eLbhX59K || !xbU7b2.eLbhX59K) {
                                    return;
                                }
                                rJCQt16(qLLw0g, xbU7b4.dUI84 + xbU7b4.osx7Pl0E, xbU7b5.dUI84 - xbU7b5.osx7Pl0E, xbU7b.osx7Pl0E + ((XbU7b) xbU7b.q1ORKN.get(0)).dUI84, ((XbU7b) xbU7b2.q1ORKN.get(0)).dUI84 - xbU7b2.osx7Pl0E, fC1pvtY3, iEImdmIyv);
                                this.ivfTYNl.zDWsfFRp(qLLw0g[0]);
                                this.aXYSYCVY.osx7Pl0E.ivfTYNl.zDWsfFRp(qLLw0g[1]);
                            }
                        }
                        XbU7b xbU7b6 = this.oZ7qYn;
                        if (!xbU7b6.eLbhX59K || !this.rjljd6i.eLbhX59K || !xbU7b.eLbhX59K || !xbU7b2.eLbhX59K) {
                            return;
                        }
                        rJCQt16(qLLw0g, this.oZ7qYn.osx7Pl0E + ((XbU7b) xbU7b6.q1ORKN.get(0)).dUI84, ((XbU7b) this.rjljd6i.q1ORKN.get(0)).dUI84 - this.rjljd6i.osx7Pl0E, xbU7b.osx7Pl0E + ((XbU7b) xbU7b.q1ORKN.get(0)).dUI84, ((XbU7b) xbU7b2.q1ORKN.get(0)).dUI84 - xbU7b2.osx7Pl0E, fC1pvtY3, iEImdmIyv);
                        this.ivfTYNl.zDWsfFRp(qLLw0g[0]);
                        this.aXYSYCVY.osx7Pl0E.ivfTYNl.zDWsfFRp(qLLw0g[1]);
                    } else if (z10 && z12) {
                        if (!this.oZ7qYn.eLbhX59K || !this.rjljd6i.eLbhX59K) {
                            return;
                        }
                        float fC1pvtY4 = this.aXYSYCVY.c1pvtY();
                        int i15 = ((XbU7b) this.oZ7qYn.q1ORKN.get(0)).dUI84 + this.oZ7qYn.osx7Pl0E;
                        int i16 = ((XbU7b) this.rjljd6i.q1ORKN.get(0)).dUI84 - this.rjljd6i.osx7Pl0E;
                        if (iEImdmIyv == -1 || iEImdmIyv == 0) {
                            int iDUI86 = dUI84(i16 - i15, 0);
                            int i17 = (int) ((iDUI86 * fC1pvtY4) + 0.5f);
                            int iDUI87 = dUI84(i17, 1);
                            if (i17 != iDUI87) {
                                iDUI86 = (int) ((iDUI87 / fC1pvtY4) + 0.5f);
                            }
                            this.ivfTYNl.zDWsfFRp(iDUI86);
                            this.aXYSYCVY.osx7Pl0E.ivfTYNl.zDWsfFRp(iDUI87);
                        } else if (iEImdmIyv == 1) {
                            int iDUI88 = dUI84(i16 - i15, 0);
                            int i18 = (int) ((iDUI88 / fC1pvtY4) + 0.5f);
                            int iDUI89 = dUI84(i18, 1);
                            if (i18 != iDUI89) {
                                iDUI88 = (int) ((iDUI89 * fC1pvtY4) + 0.5f);
                            }
                            this.ivfTYNl.zDWsfFRp(iDUI88);
                            this.aXYSYCVY.osx7Pl0E.ivfTYNl.zDWsfFRp(iDUI89);
                        }
                    } else if (z11 && z13) {
                        if (!xbU7b.eLbhX59K || !xbU7b2.eLbhX59K) {
                            return;
                        }
                        float fC1pvtY5 = this.aXYSYCVY.c1pvtY();
                        int i19 = ((XbU7b) xbU7b.q1ORKN.get(0)).dUI84 + xbU7b.osx7Pl0E;
                        int i20 = ((XbU7b) xbU7b2.q1ORKN.get(0)).dUI84 - xbU7b2.osx7Pl0E;
                        if (iEImdmIyv == -1) {
                            iDUI84 = dUI84(i20 - i19, 1);
                            i10 = (int) ((iDUI84 / fC1pvtY5) + 0.5f);
                            iDUI85 = dUI84(i10, 0);
                            if (i10 != iDUI85) {
                                iDUI84 = (int) ((iDUI85 * fC1pvtY5) + 0.5f);
                            }
                            this.ivfTYNl.zDWsfFRp(iDUI85);
                            this.aXYSYCVY.osx7Pl0E.ivfTYNl.zDWsfFRp(iDUI84);
                        } else if (iEImdmIyv == 0) {
                            int iDUI810 = dUI84(i20 - i19, 1);
                            int i21 = (int) ((iDUI810 * fC1pvtY5) + 0.5f);
                            int iDUI811 = dUI84(i21, 0);
                            if (i21 != iDUI811) {
                                iDUI810 = (int) ((iDUI811 / fC1pvtY5) + 0.5f);
                            }
                            this.ivfTYNl.zDWsfFRp(iDUI811);
                            this.aXYSYCVY.osx7Pl0E.ivfTYNl.zDWsfFRp(iDUI810);
                        } else if (iEImdmIyv == 1) {
                            iDUI84 = dUI84(i20 - i19, 1);
                            i10 = (int) ((iDUI84 / fC1pvtY5) + 0.5f);
                            iDUI85 = dUI84(i10, 0);
                            if (i10 != iDUI85) {
                                iDUI84 = (int) ((iDUI85 * fC1pvtY5) + 0.5f);
                            }
                            this.ivfTYNl.zDWsfFRp(iDUI85);
                            this.aXYSYCVY.osx7Pl0E.ivfTYNl.zDWsfFRp(iDUI84);
                        }
                    }
                } else {
                    int iEImdmIyv2 = n1vNRFSd2.eImdmIyv();
                    if (iEImdmIyv2 != -1) {
                        if (iEImdmIyv2 == 0) {
                            nxhfvpq.N1vNRFSd n1vNRFSd3 = this.aXYSYCVY;
                            fC1pvtY2 = n1vNRFSd3.osx7Pl0E.ivfTYNl.dUI84 / n1vNRFSd3.c1pvtY();
                            i11 = (int) (fC1pvtY2 + 0.5f);
                        } else if (iEImdmIyv2 != 1) {
                            i11 = 0;
                        } else {
                            nxhfvpq.N1vNRFSd n1vNRFSd4 = this.aXYSYCVY;
                            f10 = n1vNRFSd4.osx7Pl0E.ivfTYNl.dUI84;
                            fC1pvtY = n1vNRFSd4.c1pvtY();
                        }
                        this.ivfTYNl.zDWsfFRp(i11);
                    } else {
                        nxhfvpq.N1vNRFSd n1vNRFSd5 = this.aXYSYCVY;
                        f10 = n1vNRFSd5.osx7Pl0E.ivfTYNl.dUI84;
                        fC1pvtY = n1vNRFSd5.c1pvtY();
                    }
                    fC1pvtY2 = f10 * fC1pvtY;
                    i11 = (int) (fC1pvtY2 + 0.5f);
                    this.ivfTYNl.zDWsfFRp(i11);
                }
            }
        }
        XbU7b xbU7b7 = this.oZ7qYn;
        if (xbU7b7.eLbhX59K) {
            XbU7b xbU7b8 = this.rjljd6i;
            if (xbU7b8.eLbhX59K) {
                if (xbU7b7.zPJpxWz && xbU7b8.zPJpxWz && this.ivfTYNl.zPJpxWz) {
                    return;
                }
                if (!this.ivfTYNl.zPJpxWz && this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    nxhfvpq.N1vNRFSd n1vNRFSd6 = this.aXYSYCVY;
                    if (n1vNRFSd6.sMxPLer == 0 && !n1vNRFSd6.e13FQ6()) {
                        XbU7b xbU7b9 = (XbU7b) this.oZ7qYn.q1ORKN.get(0);
                        XbU7b xbU7b10 = (XbU7b) this.rjljd6i.q1ORKN.get(0);
                        int i22 = xbU7b9.dUI84;
                        XbU7b xbU7b11 = this.oZ7qYn;
                        int i23 = i22 + xbU7b11.osx7Pl0E;
                        int i24 = xbU7b10.dUI84 + this.rjljd6i.osx7Pl0E;
                        xbU7b11.zDWsfFRp(i23);
                        this.rjljd6i.zDWsfFRp(i24);
                        this.ivfTYNl.zDWsfFRp(i24 - i23);
                        return;
                    }
                }
                if (!this.ivfTYNl.zPJpxWz && this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && this.eszJ2B0a == 1 && this.oZ7qYn.q1ORKN.size() > 0 && this.rjljd6i.q1ORKN.size() > 0) {
                    int iMin = Math.min((((XbU7b) this.rjljd6i.q1ORKN.get(0)).dUI84 + this.rjljd6i.osx7Pl0E) - (((XbU7b) this.oZ7qYn.q1ORKN.get(0)).dUI84 + this.oZ7qYn.osx7Pl0E), this.ivfTYNl.uTIfLNK0);
                    nxhfvpq.N1vNRFSd n1vNRFSd7 = this.aXYSYCVY;
                    int i25 = n1vNRFSd7.eTQUrp;
                    int iMax = Math.max(n1vNRFSd7.mK94T, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.ivfTYNl.zDWsfFRp(iMax);
                }
                if (this.ivfTYNl.zPJpxWz) {
                    XbU7b xbU7b12 = (XbU7b) this.oZ7qYn.q1ORKN.get(0);
                    XbU7b xbU7b13 = (XbU7b) this.rjljd6i.q1ORKN.get(0);
                    int i26 = xbU7b12.dUI84 + this.oZ7qYn.osx7Pl0E;
                    int i27 = xbU7b13.dUI84 + this.rjljd6i.osx7Pl0E;
                    float fETQUrp = this.aXYSYCVY.eTQUrp();
                    if (xbU7b12 == xbU7b13) {
                        i26 = xbU7b12.dUI84;
                        i27 = xbU7b13.dUI84;
                        fETQUrp = 0.5f;
                    }
                    this.oZ7qYn.zDWsfFRp((int) (i26 + 0.5f + (((i27 - i26) - this.ivfTYNl.dUI84) * fETQUrp)));
                    this.rjljd6i.zDWsfFRp(this.oZ7qYn.dUI84 + this.ivfTYNl.dUI84);
                }
            }
        }
    }

    @Override // rygu31.VI3TfJlk
    public void ivfTYNl() {
        XbU7b xbU7b = this.oZ7qYn;
        if (xbU7b.zPJpxWz) {
            this.aXYSYCVY.qTUhfZ(xbU7b.dUI84);
        }
    }

    public void jAM6dcNA() {
        this.dUI84 = false;
        this.oZ7qYn.eLbhX59K();
        this.oZ7qYn.zPJpxWz = false;
        this.rjljd6i.eLbhX59K();
        this.rjljd6i.zPJpxWz = false;
        this.ivfTYNl.zPJpxWz = false;
    }

    @Override // rygu31.VI3TfJlk
    public void osx7Pl0E() {
        this.eLbhX59K = null;
        this.oZ7qYn.eLbhX59K();
        this.rjljd6i.eLbhX59K();
        this.ivfTYNl.eLbhX59K();
        this.dUI84 = false;
    }

    public final void rJCQt16(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    public String toString() {
        return "HorizontalRun " + this.aXYSYCVY.bsO5Vo();
    }

    @Override // rygu31.VI3TfJlk
    public boolean uTIfLNK0() {
        return this.zDWsfFRp != nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT || this.aXYSYCVY.sMxPLer == 0;
    }

    @Override // rygu31.VI3TfJlk
    public void zDWsfFRp() {
        nxhfvpq.N1vNRFSd n1vNRFSdYdGaB1bU;
        nxhfvpq.N1vNRFSd n1vNRFSdYdGaB1bU2;
        nxhfvpq.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd.eszJ2B0a) {
            this.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
        }
        if (this.ivfTYNl.zPJpxWz) {
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = this.zDWsfFRp;
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT;
            if (aAnYcst == aAnYcst2 && (n1vNRFSdYdGaB1bU = this.aXYSYCVY.ydGaB1bU()) != null && (n1vNRFSdYdGaB1bU.wtGiK9b() == nxhfvpq.N1vNRFSd.AAnYcst.FIXED || n1vNRFSdYdGaB1bU.wtGiK9b() == aAnYcst2)) {
                aXYSYCVY(this.oZ7qYn, n1vNRFSdYdGaB1bU.ivfTYNl.oZ7qYn, this.aXYSYCVY.sVizei.osx7Pl0E());
                aXYSYCVY(this.rjljd6i, n1vNRFSdYdGaB1bU.ivfTYNl.rjljd6i, -this.aXYSYCVY.rrOpSI.osx7Pl0E());
                return;
            }
        } else {
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcstWtGiK9b = this.aXYSYCVY.wtGiK9b();
            this.zDWsfFRp = aAnYcstWtGiK9b;
            if (aAnYcstWtGiK9b != nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT;
                if (aAnYcstWtGiK9b == aAnYcst3 && (n1vNRFSdYdGaB1bU2 = this.aXYSYCVY.ydGaB1bU()) != null && (n1vNRFSdYdGaB1bU2.wtGiK9b() == nxhfvpq.N1vNRFSd.AAnYcst.FIXED || n1vNRFSdYdGaB1bU2.wtGiK9b() == aAnYcst3)) {
                    int iAkPTh9t = (n1vNRFSdYdGaB1bU2.akPTh9t() - this.aXYSYCVY.sVizei.osx7Pl0E()) - this.aXYSYCVY.rrOpSI.osx7Pl0E();
                    aXYSYCVY(this.oZ7qYn, n1vNRFSdYdGaB1bU2.ivfTYNl.oZ7qYn, this.aXYSYCVY.sVizei.osx7Pl0E());
                    aXYSYCVY(this.rjljd6i, n1vNRFSdYdGaB1bU2.ivfTYNl.rjljd6i, -this.aXYSYCVY.rrOpSI.osx7Pl0E());
                    this.ivfTYNl.zDWsfFRp(iAkPTh9t);
                    return;
                }
                if (this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.FIXED) {
                    this.ivfTYNl.zDWsfFRp(this.aXYSYCVY.akPTh9t());
                }
            }
        }
        W7Cnq5 w7Cnq5 = this.ivfTYNl;
        if (w7Cnq5.zPJpxWz) {
            nxhfvpq.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY;
            if (n1vNRFSd2.eszJ2B0a) {
                nxhfvpq.LNd998w[] lNd998wArr = n1vNRFSd2.kOOHmYh;
                nxhfvpq.LNd998w lNd998w = lNd998wArr[0];
                nxhfvpq.LNd998w lNd998w2 = lNd998w.osx7Pl0E;
                if (lNd998w2 != null && lNd998wArr[1].osx7Pl0E != null) {
                    if (n1vNRFSd2.e13FQ6()) {
                        this.oZ7qYn.osx7Pl0E = this.aXYSYCVY.kOOHmYh[0].osx7Pl0E();
                        this.rjljd6i.osx7Pl0E = -this.aXYSYCVY.kOOHmYh[1].osx7Pl0E();
                        return;
                    }
                    XbU7b xbU7bOZ7qYn = oZ7qYn(this.aXYSYCVY.kOOHmYh[0]);
                    if (xbU7bOZ7qYn != null) {
                        aXYSYCVY(this.oZ7qYn, xbU7bOZ7qYn, this.aXYSYCVY.kOOHmYh[0].osx7Pl0E());
                    }
                    XbU7b xbU7bOZ7qYn2 = oZ7qYn(this.aXYSYCVY.kOOHmYh[1]);
                    if (xbU7bOZ7qYn2 != null) {
                        aXYSYCVY(this.rjljd6i, xbU7bOZ7qYn2, -this.aXYSYCVY.kOOHmYh[1].osx7Pl0E());
                    }
                    this.oZ7qYn.aXYSYCVY = true;
                    this.rjljd6i.aXYSYCVY = true;
                    return;
                }
                if (lNd998w2 != null) {
                    XbU7b xbU7bOZ7qYn3 = oZ7qYn(lNd998w);
                    if (xbU7bOZ7qYn3 != null) {
                        aXYSYCVY(this.oZ7qYn, xbU7bOZ7qYn3, this.aXYSYCVY.kOOHmYh[0].osx7Pl0E());
                        aXYSYCVY(this.rjljd6i, this.oZ7qYn, this.ivfTYNl.dUI84);
                        return;
                    }
                    return;
                }
                nxhfvpq.LNd998w lNd998w3 = lNd998wArr[1];
                if (lNd998w3.osx7Pl0E != null) {
                    XbU7b xbU7bOZ7qYn4 = oZ7qYn(lNd998w3);
                    if (xbU7bOZ7qYn4 != null) {
                        aXYSYCVY(this.rjljd6i, xbU7bOZ7qYn4, -this.aXYSYCVY.kOOHmYh[1].osx7Pl0E());
                        aXYSYCVY(this.oZ7qYn, this.rjljd6i, -this.ivfTYNl.dUI84);
                        return;
                    }
                    return;
                }
                if ((n1vNRFSd2 instanceof nxhfvpq.HicDZW) || n1vNRFSd2.ydGaB1bU() == null || this.aXYSYCVY.rJCQt16(nxhfvpq.LNd998w.AAnYcst.CENTER).osx7Pl0E != null) {
                    return;
                }
                aXYSYCVY(this.oZ7qYn, this.aXYSYCVY.ydGaB1bU().ivfTYNl.oZ7qYn, this.aXYSYCVY.oqgjooY());
                aXYSYCVY(this.rjljd6i, this.oZ7qYn, this.ivfTYNl.dUI84);
                return;
            }
        }
        if (this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
            nxhfvpq.N1vNRFSd n1vNRFSd3 = this.aXYSYCVY;
            int i10 = n1vNRFSd3.sMxPLer;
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
            } else if (i10 == 3) {
                if (n1vNRFSd3.c1pvtY == 3) {
                    this.oZ7qYn.eszJ2B0a = this;
                    this.rjljd6i.eszJ2B0a = this;
                    SFMiYa sFMiYa = n1vNRFSd3.osx7Pl0E;
                    sFMiYa.oZ7qYn.eszJ2B0a = this;
                    sFMiYa.rjljd6i.eszJ2B0a = this;
                    w7Cnq5.eszJ2B0a = this;
                    if (n1vNRFSd3.yRhi0ouT()) {
                        this.ivfTYNl.q1ORKN.add(this.aXYSYCVY.osx7Pl0E.ivfTYNl);
                        this.aXYSYCVY.osx7Pl0E.ivfTYNl.qLLw0g.add(this.ivfTYNl);
                        SFMiYa sFMiYa2 = this.aXYSYCVY.osx7Pl0E;
                        sFMiYa2.ivfTYNl.eszJ2B0a = this;
                        this.ivfTYNl.q1ORKN.add(sFMiYa2.oZ7qYn);
                        this.ivfTYNl.q1ORKN.add(this.aXYSYCVY.osx7Pl0E.rjljd6i);
                        this.aXYSYCVY.osx7Pl0E.oZ7qYn.qLLw0g.add(this.ivfTYNl);
                        this.aXYSYCVY.osx7Pl0E.rjljd6i.qLLw0g.add(this.ivfTYNl);
                    } else if (this.aXYSYCVY.e13FQ6()) {
                        this.aXYSYCVY.osx7Pl0E.ivfTYNl.q1ORKN.add(this.ivfTYNl);
                        this.ivfTYNl.qLLw0g.add(this.aXYSYCVY.osx7Pl0E.ivfTYNl);
                    } else {
                        this.aXYSYCVY.osx7Pl0E.ivfTYNl.q1ORKN.add(this.ivfTYNl);
                    }
                } else {
                    W7Cnq5 w7Cnq8 = n1vNRFSd3.osx7Pl0E.ivfTYNl;
                    w7Cnq5.q1ORKN.add(w7Cnq8);
                    w7Cnq8.qLLw0g.add(this.ivfTYNl);
                    this.aXYSYCVY.osx7Pl0E.oZ7qYn.qLLw0g.add(this.ivfTYNl);
                    this.aXYSYCVY.osx7Pl0E.rjljd6i.qLLw0g.add(this.ivfTYNl);
                    W7Cnq5 w7Cnq9 = this.ivfTYNl;
                    w7Cnq9.aXYSYCVY = true;
                    w7Cnq9.qLLw0g.add(this.oZ7qYn);
                    this.ivfTYNl.qLLw0g.add(this.rjljd6i);
                    this.oZ7qYn.q1ORKN.add(this.ivfTYNl);
                    this.rjljd6i.q1ORKN.add(this.ivfTYNl);
                }
            }
        }
        nxhfvpq.N1vNRFSd n1vNRFSd4 = this.aXYSYCVY;
        nxhfvpq.LNd998w[] lNd998wArr2 = n1vNRFSd4.kOOHmYh;
        nxhfvpq.LNd998w lNd998w4 = lNd998wArr2[0];
        nxhfvpq.LNd998w lNd998w5 = lNd998w4.osx7Pl0E;
        if (lNd998w5 != null && lNd998wArr2[1].osx7Pl0E != null) {
            if (n1vNRFSd4.e13FQ6()) {
                this.oZ7qYn.osx7Pl0E = this.aXYSYCVY.kOOHmYh[0].osx7Pl0E();
                this.rjljd6i.osx7Pl0E = -this.aXYSYCVY.kOOHmYh[1].osx7Pl0E();
                return;
            }
            XbU7b xbU7bOZ7qYn5 = oZ7qYn(this.aXYSYCVY.kOOHmYh[0]);
            XbU7b xbU7bOZ7qYn6 = oZ7qYn(this.aXYSYCVY.kOOHmYh[1]);
            if (xbU7bOZ7qYn5 != null) {
                xbU7bOZ7qYn5.aXYSYCVY(this);
            }
            if (xbU7bOZ7qYn6 != null) {
                xbU7bOZ7qYn6.aXYSYCVY(this);
            }
            this.zPJpxWz = VI3TfJlk.AAnYcst.CENTER;
            return;
        }
        if (lNd998w5 != null) {
            XbU7b xbU7bOZ7qYn7 = oZ7qYn(lNd998w4);
            if (xbU7bOZ7qYn7 != null) {
                aXYSYCVY(this.oZ7qYn, xbU7bOZ7qYn7, this.aXYSYCVY.kOOHmYh[0].osx7Pl0E());
                eLbhX59K(this.rjljd6i, this.oZ7qYn, 1, this.ivfTYNl);
                return;
            }
            return;
        }
        nxhfvpq.LNd998w lNd998w6 = lNd998wArr2[1];
        if (lNd998w6.osx7Pl0E != null) {
            XbU7b xbU7bOZ7qYn8 = oZ7qYn(lNd998w6);
            if (xbU7bOZ7qYn8 != null) {
                aXYSYCVY(this.rjljd6i, xbU7bOZ7qYn8, -this.aXYSYCVY.kOOHmYh[1].osx7Pl0E());
                eLbhX59K(this.oZ7qYn, this.rjljd6i, -1, this.ivfTYNl);
                return;
            }
            return;
        }
        if ((n1vNRFSd4 instanceof nxhfvpq.HicDZW) || n1vNRFSd4.ydGaB1bU() == null) {
            return;
        }
        aXYSYCVY(this.oZ7qYn, this.aXYSYCVY.ydGaB1bU().ivfTYNl.oZ7qYn, this.aXYSYCVY.oqgjooY());
        eLbhX59K(this.rjljd6i, this.oZ7qYn, 1, this.ivfTYNl);
    }
}
