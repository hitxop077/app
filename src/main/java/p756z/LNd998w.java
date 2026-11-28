package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends ZKBAd.MY3jR.AbstractC2372MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends ZKBAd.MY3jR.AbstractC2372MY3jR.AbstractC2373MY3jR {
        public String aXYSYCVY;
        public String eLbhX59K;
        public String eszJ2B0a;

        @Override // z.ZKBAd.MY3jR.AbstractC2372MY3jR.AbstractC2373MY3jR
        public ZKBAd.MY3jR.AbstractC2372MY3jR.AbstractC2373MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AbstractC2372MY3jR.AbstractC2373MY3jR
        public ZKBAd.MY3jR.AbstractC2372MY3jR.AbstractC2373MY3jR eLbhX59K(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.eLbhX59K = str;
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AbstractC2372MY3jR.AbstractC2373MY3jR
        public ZKBAd.MY3jR.AbstractC2372MY3jR eszJ2B0a() {
            String str;
            String str2;
            String str3 = this.eszJ2B0a;
            if (str3 != null && (str = this.aXYSYCVY) != null && (str2 = this.eLbhX59K) != null) {
                return new LNd998w(str3, str, str2);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" arch");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" libraryName");
            }
            if (this.eLbhX59K == null) {
                sb2.append(" buildId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.MY3jR.AbstractC2372MY3jR.AbstractC2373MY3jR
        public ZKBAd.MY3jR.AbstractC2372MY3jR.AbstractC2373MY3jR zDWsfFRp(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.aXYSYCVY = str;
            return this;
        }
    }

    @Override // z.ZKBAd.MY3jR.AbstractC2372MY3jR
    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.MY3jR.AbstractC2372MY3jR
    public String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.MY3jR.AbstractC2372MY3jR) {
            ZKBAd.MY3jR.AbstractC2372MY3jR abstractC2372MY3jR = (ZKBAd.MY3jR.AbstractC2372MY3jR) obj;
            if (this.eszJ2B0a.equals(abstractC2372MY3jR.aXYSYCVY()) && this.aXYSYCVY.equals(abstractC2372MY3jR.zDWsfFRp()) && this.eLbhX59K.equals(abstractC2372MY3jR.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.eszJ2B0a + ", libraryName=" + this.aXYSYCVY + ", buildId=" + this.eLbhX59K + "}";
    }

    @Override // z.ZKBAd.MY3jR.AbstractC2372MY3jR
    public String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public LNd998w(String str, String str2, String str3) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
    }
}
