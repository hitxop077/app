package sa7qfgf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd {
    public static final N1vNRFSd dUI84;
    public static final N1vNRFSd ivfTYNl;
    public static final N1vNRFSd oZ7qYn;
    public static final N1vNRFSd osx7Pl0E;
    public static final N1vNRFSd qLLw0g;
    public static final N1vNRFSd rjljd6i;
    public static final N1vNRFSd zPJpxWz;
    public AAnYcst aXYSYCVY;
    public MY3jR eszJ2B0a;
    public static final N1vNRFSd eLbhX59K = new N1vNRFSd(null, null);
    public static final N1vNRFSd zDWsfFRp = new N1vNRFSd(MY3jR.none, null);

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        meet,
        slice
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    static {
        MY3jR mY3jR = MY3jR.xMidYMid;
        AAnYcst aAnYcst = AAnYcst.meet;
        ivfTYNl = new N1vNRFSd(mY3jR, aAnYcst);
        MY3jR mY3jR2 = MY3jR.xMinYMin;
        osx7Pl0E = new N1vNRFSd(mY3jR2, aAnYcst);
        dUI84 = new N1vNRFSd(MY3jR.xMaxYMax, aAnYcst);
        oZ7qYn = new N1vNRFSd(MY3jR.xMidYMin, aAnYcst);
        rjljd6i = new N1vNRFSd(MY3jR.xMidYMax, aAnYcst);
        AAnYcst aAnYcst2 = AAnYcst.slice;
        zPJpxWz = new N1vNRFSd(mY3jR, aAnYcst2);
        qLLw0g = new N1vNRFSd(mY3jR2, aAnYcst2);
    }

    public N1vNRFSd(MY3jR mY3jR, AAnYcst aAnYcst) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = aAnYcst;
    }

    public AAnYcst aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && this.aXYSYCVY == n1vNRFSd.aXYSYCVY;
    }

    public MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return this.eszJ2B0a + " " + this.aXYSYCVY;
    }
}
