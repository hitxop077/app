package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PGzD6265 extends EY5bX {
    public final EY5bX.RFQ3AA8 aXYSYCVY;
    public final EY5bX.AAnYcst eLbhX59K;
    public final EY5bX.MY3jR eszJ2B0a;

    public PGzD6265(EY5bX.MY3jR mY3jR, EY5bX.RFQ3AA8 rfq3aa8, EY5bX.AAnYcst aAnYcst) {
        if (mY3jR == null) {
            throw new NullPointerException("Null appData");
        }
        this.eszJ2B0a = mY3jR;
        if (rfq3aa8 == null) {
            throw new NullPointerException("Null osData");
        }
        this.aXYSYCVY = rfq3aa8;
        if (aAnYcst == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.eLbhX59K = aAnYcst;
    }

    @Override // p756z.EY5bX
    public EY5bX.AAnYcst eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EY5bX) {
            EY5bX eY5bX = (EY5bX) obj;
            if (this.eszJ2B0a.equals(eY5bX.eszJ2B0a()) && this.aXYSYCVY.equals(eY5bX.zDWsfFRp()) && this.eLbhX59K.equals(eY5bX.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    @Override // p756z.EY5bX
    public EY5bX.MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.eszJ2B0a + ", osData=" + this.aXYSYCVY + ", deviceData=" + this.eLbhX59K + "}";
    }

    @Override // p756z.EY5bX
    public EY5bX.RFQ3AA8 zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
