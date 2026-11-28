package p521r1;

import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH {
    public final O5Z56VT6 aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public JQAVH(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = new O5Z56VT6(mY3jR);
    }

    public static JQAVH eszJ2B0a(MY3jR mY3jR) {
        if (mY3jR.oZ7qYn(1)) {
            return new W7Cnq5(mY3jR);
        }
        if (!mY3jR.oZ7qYn(2)) {
            return new Lx1jI(mY3jR);
        }
        int iDUI84 = O5Z56VT6.dUI84(mY3jR, 1, 4);
        if (iDUI84 == 4) {
            return new MY3jR(mY3jR);
        }
        if (iDUI84 == 5) {
            return new AAnYcst(mY3jR);
        }
        int iDUI85 = O5Z56VT6.dUI84(mY3jR, 1, 5);
        if (iDUI85 == 12) {
            return new RFQ3AA8(mY3jR);
        }
        if (iDUI85 == 13) {
            return new LNd998w(mY3jR);
        }
        switch (O5Z56VT6.dUI84(mY3jR, 1, 7)) {
            case 56:
                return new N1vNRFSd(mY3jR, "310", "11");
            case 57:
                return new N1vNRFSd(mY3jR, "320", "11");
            case 58:
                return new N1vNRFSd(mY3jR, "310", "13");
            case 59:
                return new N1vNRFSd(mY3jR, "320", "13");
            case 60:
                return new N1vNRFSd(mY3jR, "310", "15");
            case 61:
                return new N1vNRFSd(mY3jR, "320", "15");
            case 62:
                return new N1vNRFSd(mY3jR, "310", "17");
            case 63:
                return new N1vNRFSd(mY3jR, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(mY3jR)));
        }
    }

    public final O5Z56VT6 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final MY3jR eLbhX59K() {
        return this.eszJ2B0a;
    }

    public abstract String zDWsfFRp();
}
