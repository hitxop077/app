package osy4tr7p;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd extends U080F {
    public final osy4tr7p.MY3jR aXYSYCVY;
    public final U080F.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends U080F.MY3jR {
        public osy4tr7p.MY3jR aXYSYCVY;
        public U080F.AAnYcst eszJ2B0a;

        @Override // osy4tr7p.U080F.MY3jR
        public U080F.MY3jR aXYSYCVY(osy4tr7p.MY3jR mY3jR) {
            this.aXYSYCVY = mY3jR;
            return this;
        }

        @Override // osy4tr7p.U080F.MY3jR
        public U080F.MY3jR eLbhX59K(U080F.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
            return this;
        }

        @Override // osy4tr7p.U080F.MY3jR
        public U080F eszJ2B0a() {
            return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    @Override // osy4tr7p.U080F
    public osy4tr7p.MY3jR aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // osy4tr7p.U080F
    public U080F.AAnYcst eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof U080F) {
            U080F u080f = (U080F) obj;
            U080F.AAnYcst aAnYcst = this.eszJ2B0a;
            if (aAnYcst != null ? aAnYcst.equals(u080f.eLbhX59K()) : u080f.eLbhX59K() == null) {
                osy4tr7p.MY3jR mY3jR = this.aXYSYCVY;
                if (mY3jR != null ? mY3jR.equals(u080f.aXYSYCVY()) : u080f.aXYSYCVY() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        U080F.AAnYcst aAnYcst = this.eszJ2B0a;
        int iHashCode = ((aAnYcst == null ? 0 : aAnYcst.hashCode()) ^ 1000003) * 1000003;
        osy4tr7p.MY3jR mY3jR = this.aXYSYCVY;
        return iHashCode ^ (mY3jR != null ? mY3jR.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.eszJ2B0a + ", androidClientInfo=" + this.aXYSYCVY + "}";
    }

    public N1vNRFSd(U080F.AAnYcst aAnYcst, osy4tr7p.MY3jR mY3jR) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = mY3jR;
    }
}
