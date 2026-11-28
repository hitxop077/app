package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ extends ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR {
        public String aXYSYCVY;
        public String eLbhX59K;
        public int eszJ2B0a;
        public byte ivfTYNl;
        public boolean zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.eLbhX59K = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR eLbhX59K(boolean z10) {
            this.zDWsfFRp = z10;
            this.ivfTYNl = (byte) (this.ivfTYNl | 2);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd eszJ2B0a() {
            String str;
            String str2;
            if (this.ivfTYNl == 3 && (str = this.aXYSYCVY) != null && (str2 = this.eLbhX59K) != null) {
                return new RkdvoZ(this.eszJ2B0a, str, str2, this.zDWsfFRp);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.ivfTYNl & 1) == 0) {
                sb2.append(" platform");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" version");
            }
            if (this.eLbhX59K == null) {
                sb2.append(" buildVersion");
            }
            if ((this.ivfTYNl & 2) == 0) {
                sb2.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR ivfTYNl(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR zDWsfFRp(int i10) {
            this.eszJ2B0a = i10;
            this.ivfTYNl = (byte) (this.ivfTYNl | 1);
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd
    public String aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd
    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd) {
            ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd abstractC2389N1vNRFSd = (ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd) obj;
            if (this.eszJ2B0a == abstractC2389N1vNRFSd.eLbhX59K() && this.aXYSYCVY.equals(abstractC2389N1vNRFSd.zDWsfFRp()) && this.eLbhX59K.equals(abstractC2389N1vNRFSd.aXYSYCVY()) && this.zDWsfFRp == abstractC2389N1vNRFSd.ivfTYNl()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ (this.zDWsfFRp ? 1231 : 1237);
    }

    @Override // z.ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd
    public boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.eszJ2B0a + ", version=" + this.aXYSYCVY + ", buildVersion=" + this.eLbhX59K + ", jailbroken=" + this.zDWsfFRp + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd
    public String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public RkdvoZ(int i10, String str, String str2, boolean z10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = z10;
    }
}
