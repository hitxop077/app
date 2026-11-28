package rygu31;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk implements LNd998w {
    public nxhfvpq.N1vNRFSd aXYSYCVY;
    public VVpVRy eLbhX59K;
    public int eszJ2B0a;
    public nxhfvpq.N1vNRFSd.AAnYcst zDWsfFRp;
    public W7Cnq5 ivfTYNl = new W7Cnq5(this);
    public int osx7Pl0E = 0;
    public boolean dUI84 = false;
    public XbU7b oZ7qYn = new XbU7b(this);
    public XbU7b rjljd6i = new XbU7b(this);
    public AAnYcst zPJpxWz = AAnYcst.NONE;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public enum AAnYcst {
        NONE,
        START,
        END,
        CENTER
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[nxhfvpq.LNd998w.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[nxhfvpq.LNd998w.AAnYcst.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[nxhfvpq.LNd998w.AAnYcst.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[nxhfvpq.LNd998w.AAnYcst.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[nxhfvpq.LNd998w.AAnYcst.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[nxhfvpq.LNd998w.AAnYcst.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public VI3TfJlk(nxhfvpq.N1vNRFSd n1vNRFSd) {
        this.aXYSYCVY = n1vNRFSd;
    }

    public final void aXYSYCVY(XbU7b xbU7b, XbU7b xbU7b2, int i10) {
        xbU7b.q1ORKN.add(xbU7b2);
        xbU7b.osx7Pl0E = i10;
        xbU7b2.qLLw0g.add(xbU7b);
    }

    public final int dUI84(int i10, int i11) {
        if (i11 == 0) {
            nxhfvpq.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
            int i12 = n1vNRFSd.eTQUrp;
            int iMax = Math.max(n1vNRFSd.mK94T, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            nxhfvpq.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY;
            int i13 = n1vNRFSd2.jdF33N;
            int iMax2 = Math.max(n1vNRFSd2.wtGiK9b, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    public final void eLbhX59K(XbU7b xbU7b, XbU7b xbU7b2, int i10, W7Cnq5 w7Cnq5) {
        xbU7b.q1ORKN.add(xbU7b2);
        xbU7b.q1ORKN.add(this.ivfTYNl);
        xbU7b.oZ7qYn = i10;
        xbU7b.rjljd6i = w7Cnq5;
        xbU7b2.qLLw0g.add(xbU7b);
        w7Cnq5.qLLw0g.add(xbU7b);
    }

    @Override // rygu31.LNd998w
    public abstract void eszJ2B0a(LNd998w lNd998w);

    public abstract void ivfTYNl();

    public final XbU7b oZ7qYn(nxhfvpq.LNd998w lNd998w) {
        nxhfvpq.LNd998w lNd998w2 = lNd998w.osx7Pl0E;
        if (lNd998w2 == null) {
            return null;
        }
        nxhfvpq.N1vNRFSd n1vNRFSd = lNd998w2.zDWsfFRp;
        int i10 = MY3jR.eszJ2B0a[lNd998w2.ivfTYNl.ordinal()];
        if (i10 == 1) {
            return n1vNRFSd.ivfTYNl.oZ7qYn;
        }
        if (i10 == 2) {
            return n1vNRFSd.ivfTYNl.rjljd6i;
        }
        if (i10 == 3) {
            return n1vNRFSd.osx7Pl0E.oZ7qYn;
        }
        if (i10 == 4) {
            return n1vNRFSd.osx7Pl0E.qLLw0g;
        }
        if (i10 != 5) {
            return null;
        }
        return n1vNRFSd.osx7Pl0E.rjljd6i;
    }

    public abstract void osx7Pl0E();

    public final void q1ORKN(int i10, int i11) {
        int i12 = this.eszJ2B0a;
        if (i12 == 0) {
            this.ivfTYNl.zDWsfFRp(dUI84(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.ivfTYNl.zDWsfFRp(Math.min(dUI84(this.ivfTYNl.uTIfLNK0, i10), i11));
            return;
        }
        if (i12 == 2) {
            nxhfvpq.N1vNRFSd n1vNRFSdYdGaB1bU = this.aXYSYCVY.ydGaB1bU();
            if (n1vNRFSdYdGaB1bU != null) {
                W7Cnq5 w7Cnq5 = (i10 == 0 ? n1vNRFSdYdGaB1bU.ivfTYNl : n1vNRFSdYdGaB1bU.osx7Pl0E).ivfTYNl;
                if (w7Cnq5.zPJpxWz) {
                    nxhfvpq.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
                    this.ivfTYNl.zDWsfFRp(dUI84((int) ((w7Cnq5.dUI84 * (i10 == 0 ? n1vNRFSd.nyeBEo : n1vNRFSd.gA0EO)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        nxhfvpq.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY;
        VI3TfJlk vI3TfJlk = n1vNRFSd2.ivfTYNl;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = vI3TfJlk.zDWsfFRp;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
        if (aAnYcst == aAnYcst2 && vI3TfJlk.eszJ2B0a == 3) {
            SFMiYa sFMiYa = n1vNRFSd2.osx7Pl0E;
            if (sFMiYa.zDWsfFRp == aAnYcst2 && sFMiYa.eszJ2B0a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            vI3TfJlk = n1vNRFSd2.osx7Pl0E;
        }
        if (vI3TfJlk.ivfTYNl.zPJpxWz) {
            float fC1pvtY = n1vNRFSd2.c1pvtY();
            this.ivfTYNl.zDWsfFRp(i10 == 1 ? (int) ((vI3TfJlk.ivfTYNl.dUI84 / fC1pvtY) + 0.5f) : (int) ((fC1pvtY * vI3TfJlk.ivfTYNl.dUI84) + 0.5f));
        }
    }

    public boolean qLLw0g() {
        return this.dUI84;
    }

    public final XbU7b rjljd6i(nxhfvpq.LNd998w lNd998w, int i10) {
        nxhfvpq.LNd998w lNd998w2 = lNd998w.osx7Pl0E;
        if (lNd998w2 == null) {
            return null;
        }
        nxhfvpq.N1vNRFSd n1vNRFSd = lNd998w2.zDWsfFRp;
        VI3TfJlk vI3TfJlk = i10 == 0 ? n1vNRFSd.ivfTYNl : n1vNRFSd.osx7Pl0E;
        int i11 = MY3jR.eszJ2B0a[lNd998w2.ivfTYNl.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return vI3TfJlk.rjljd6i;
        }
        return vI3TfJlk.oZ7qYn;
    }

    public abstract boolean uTIfLNK0();

    public void uYRSwDm(LNd998w lNd998w, nxhfvpq.LNd998w lNd998w2, nxhfvpq.LNd998w lNd998w3, int i10) {
        XbU7b xbU7bOZ7qYn = oZ7qYn(lNd998w2);
        XbU7b xbU7bOZ7qYn2 = oZ7qYn(lNd998w3);
        if (xbU7bOZ7qYn.zPJpxWz && xbU7bOZ7qYn2.zPJpxWz) {
            int iOsx7Pl0E = xbU7bOZ7qYn.dUI84 + lNd998w2.osx7Pl0E();
            int iOsx7Pl0E2 = xbU7bOZ7qYn2.dUI84 - lNd998w3.osx7Pl0E();
            int i11 = iOsx7Pl0E2 - iOsx7Pl0E;
            if (!this.ivfTYNl.zPJpxWz && this.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                q1ORKN(i10, i11);
            }
            W7Cnq5 w7Cnq5 = this.ivfTYNl;
            if (w7Cnq5.zPJpxWz) {
                if (w7Cnq5.dUI84 == i11) {
                    this.oZ7qYn.zDWsfFRp(iOsx7Pl0E);
                    this.rjljd6i.zDWsfFRp(iOsx7Pl0E2);
                    return;
                }
                nxhfvpq.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
                float fETQUrp = i10 == 0 ? n1vNRFSd.eTQUrp() : n1vNRFSd.gOqrBax();
                if (xbU7bOZ7qYn == xbU7bOZ7qYn2) {
                    iOsx7Pl0E = xbU7bOZ7qYn.dUI84;
                    iOsx7Pl0E2 = xbU7bOZ7qYn2.dUI84;
                    fETQUrp = 0.5f;
                }
                this.oZ7qYn.zDWsfFRp((int) (iOsx7Pl0E + 0.5f + (((iOsx7Pl0E2 - iOsx7Pl0E) - this.ivfTYNl.dUI84) * fETQUrp)));
                this.rjljd6i.zDWsfFRp(this.oZ7qYn.dUI84 + this.ivfTYNl.dUI84);
            }
        }
    }

    public abstract void zDWsfFRp();

    public long zPJpxWz() {
        W7Cnq5 w7Cnq5 = this.ivfTYNl;
        if (w7Cnq5.zPJpxWz) {
            return w7Cnq5.dUI84;
        }
        return 0L;
    }

    public void mTWLV(LNd998w lNd998w) {
    }

    public void yxejkub(LNd998w lNd998w) {
    }
}
