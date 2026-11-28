package T;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends LNd998w {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final LNd998w.AAnYcst ivfTYNl;
    public final XbU7b zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LNd998w.MY3jR {
        public String aXYSYCVY;
        public String eLbhX59K;
        public String eszJ2B0a;
        public LNd998w.AAnYcst ivfTYNl;
        public XbU7b zDWsfFRp;

        @Override // T.LNd998w.MY3jR
        public LNd998w.MY3jR aXYSYCVY(XbU7b xbU7b) {
            this.zDWsfFRp = xbU7b;
            return this;
        }

        @Override // T.LNd998w.MY3jR
        public LNd998w.MY3jR eLbhX59K(String str) {
            this.aXYSYCVY = str;
            return this;
        }

        @Override // T.LNd998w.MY3jR
        public LNd998w eszJ2B0a() {
            return new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }

        @Override // T.LNd998w.MY3jR
        public LNd998w.MY3jR ivfTYNl(LNd998w.AAnYcst aAnYcst) {
            this.ivfTYNl = aAnYcst;
            return this;
        }

        @Override // T.LNd998w.MY3jR
        public LNd998w.MY3jR osx7Pl0E(String str) {
            this.eszJ2B0a = str;
            return this;
        }

        @Override // T.LNd998w.MY3jR
        public LNd998w.MY3jR zDWsfFRp(String str) {
            this.eLbhX59K = str;
            return this;
        }
    }

    @Override // T.LNd998w
    public XbU7b aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // T.LNd998w
    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            String str = this.eszJ2B0a;
            if (str != null ? str.equals(lNd998w.osx7Pl0E()) : lNd998w.osx7Pl0E() == null) {
                String str2 = this.aXYSYCVY;
                if (str2 != null ? str2.equals(lNd998w.eLbhX59K()) : lNd998w.eLbhX59K() == null) {
                    String str3 = this.eLbhX59K;
                    if (str3 != null ? str3.equals(lNd998w.zDWsfFRp()) : lNd998w.zDWsfFRp() == null) {
                        XbU7b xbU7b = this.zDWsfFRp;
                        if (xbU7b != null ? xbU7b.equals(lNd998w.aXYSYCVY()) : lNd998w.aXYSYCVY() == null) {
                            LNd998w.AAnYcst aAnYcst = this.ivfTYNl;
                            if (aAnYcst != null ? aAnYcst.equals(lNd998w.ivfTYNl()) : lNd998w.ivfTYNl() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        XbU7b xbU7b = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 ^ (xbU7b == null ? 0 : xbU7b.hashCode())) * 1000003;
        LNd998w.AAnYcst aAnYcst = this.ivfTYNl;
        return iHashCode4 ^ (aAnYcst != null ? aAnYcst.hashCode() : 0);
    }

    @Override // T.LNd998w
    public LNd998w.AAnYcst ivfTYNl() {
        return this.ivfTYNl;
    }

    @Override // T.LNd998w
    public String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.eszJ2B0a + ", fid=" + this.aXYSYCVY + ", refreshToken=" + this.eLbhX59K + ", authToken=" + this.zDWsfFRp + ", responseCode=" + this.ivfTYNl + "}";
    }

    @Override // T.LNd998w
    public String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public MY3jR(String str, String str2, String str3, XbU7b xbU7b, LNd998w.AAnYcst aAnYcst) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = xbU7b;
        this.ivfTYNl = aAnYcst;
    }
}
