package nuw20tz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd extends Jg4Z0Io9 {
    public final Jg4Z0Io9.MY3jR aXYSYCVY;
    public final Jg4Z0Io9.AAnYcst eszJ2B0a;

    public N1vNRFSd(Jg4Z0Io9.AAnYcst aAnYcst, Jg4Z0Io9.MY3jR mY3jR) {
        if (aAnYcst == null) {
            throw new NullPointerException("Null type");
        }
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = mY3jR;
    }

    @Override // nuw20tz.Jg4Z0Io9
    public Jg4Z0Io9.MY3jR eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        Jg4Z0Io9.MY3jR mY3jR;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Jg4Z0Io9) {
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
            if (this.eszJ2B0a.equals(jg4Z0Io9.zDWsfFRp()) && ((mY3jR = this.aXYSYCVY) != null ? mY3jR.equals(jg4Z0Io9.eLbhX59K()) : jg4Z0Io9.eLbhX59K() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        Jg4Z0Io9.MY3jR mY3jR = this.aXYSYCVY;
        return iHashCode ^ (mY3jR == null ? 0 : mY3jR.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.eszJ2B0a + ", error=" + this.aXYSYCVY + "}";
    }

    @Override // nuw20tz.Jg4Z0Io9
    public Jg4Z0Io9.AAnYcst zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
