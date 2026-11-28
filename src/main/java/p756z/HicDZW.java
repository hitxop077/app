package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends ZKBAd.N1vNRFSd.MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR {
        public String aXYSYCVY;
        public String eLbhX59K;
        public String eszJ2B0a;
        public String ivfTYNl;
        public String osx7Pl0E;
        public String zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR
        public ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR aXYSYCVY(String str) {
            this.ivfTYNl = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR
        public ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR dUI84(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR
        public ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR eLbhX59K(String str) {
            this.osx7Pl0E = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR
        public ZKBAd.N1vNRFSd.MY3jR eszJ2B0a() {
            String str;
            String str2 = this.eszJ2B0a;
            if (str2 != null && (str = this.aXYSYCVY) != null) {
                return new HicDZW(str2, str, this.eLbhX59K, null, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" identifier");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" version");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR
        public ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR ivfTYNl(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR
        public ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR osx7Pl0E(String str) {
            this.zDWsfFRp = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR
        public ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR zDWsfFRp(String str) {
            this.eLbhX59K = str;
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.MY3jR
    public String aXYSYCVY() {
        return this.ivfTYNl;
    }

    @Override // z.ZKBAd.N1vNRFSd.MY3jR
    public ZKBAd.N1vNRFSd.MY3jR.AAnYcst dUI84() {
        return null;
    }

    @Override // z.ZKBAd.N1vNRFSd.MY3jR
    public String eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.MY3jR) {
            ZKBAd.N1vNRFSd.MY3jR mY3jR = (ZKBAd.N1vNRFSd.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.ivfTYNl()) && this.aXYSYCVY.equals(mY3jR.oZ7qYn()) && ((str = this.eLbhX59K) != null ? str.equals(mY3jR.zDWsfFRp()) : mY3jR.zDWsfFRp() == null)) {
                mY3jR.dUI84();
                String str2 = this.zDWsfFRp;
                if (str2 != null ? str2.equals(mY3jR.osx7Pl0E()) : mY3jR.osx7Pl0E() == null) {
                    String str3 = this.ivfTYNl;
                    if (str3 != null ? str3.equals(mY3jR.aXYSYCVY()) : mY3jR.aXYSYCVY() == null) {
                        String str4 = this.osx7Pl0E;
                        if (str4 != null ? str4.equals(mY3jR.eLbhX59K()) : mY3jR.eLbhX59K() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.osx7Pl0E;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // z.ZKBAd.N1vNRFSd.MY3jR
    public String ivfTYNl() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.N1vNRFSd.MY3jR
    public String oZ7qYn() {
        return this.aXYSYCVY;
    }

    @Override // z.ZKBAd.N1vNRFSd.MY3jR
    public String osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "Application{identifier=" + this.eszJ2B0a + ", version=" + this.aXYSYCVY + ", displayVersion=" + this.eLbhX59K + ", organization=" + ((Object) null) + ", installationUuid=" + this.zDWsfFRp + ", developmentPlatform=" + this.ivfTYNl + ", developmentPlatformVersion=" + this.osx7Pl0E + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.MY3jR
    public String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public HicDZW(String str, String str2, String str3, ZKBAd.N1vNRFSd.MY3jR.AAnYcst aAnYcst, String str4, String str5, String str6) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = str5;
        this.osx7Pl0E = str6;
    }
}
