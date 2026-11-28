package St;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class GU39Hcg extends JmXmcSi implements Rt.LNd998w {
    public GU39Hcg(byte b10) {
        super(b10);
    }

    @Override // Rt.LNd998w
    public byte[] aXYSYCVY() throws Rt.N1vNRFSd {
        try {
            if (getClass() != VI3TfJlk.class || mTWLV().qLLw0g() == null) {
                return qLLw0g();
            }
            Lx1jI lx1jIMTWLV = mTWLV();
            Integer numQLLw0g = lx1jIMTWLV.qLLw0g();
            lx1jIMTWLV.mK94T(null);
            byte[] bArrQLLw0g = qLLw0g();
            lx1jIMTWLV.mK94T(numQLLw0g);
            this.aXYSYCVY = lx1jIMTWLV;
            return bArrQLLw0g;
        } catch (Rt.AAnYcst e10) {
            throw new Rt.N1vNRFSd(e10.getCause());
        }
    }

    @Override // Rt.LNd998w
    public int eLbhX59K() {
        return aXYSYCVY().length;
    }

    @Override // Rt.LNd998w
    public int eszJ2B0a() {
        return 0;
    }

    @Override // Rt.LNd998w
    public int ivfTYNl() {
        return 0;
    }

    @Override // Rt.LNd998w
    public byte[] osx7Pl0E() throws Rt.N1vNRFSd {
        try {
            return yxejkub();
        } catch (Rt.AAnYcst e10) {
            throw new Rt.N1vNRFSd(e10.getCause());
        }
    }

    @Override // Rt.LNd998w
    public int zDWsfFRp() {
        return 0;
    }
}
