package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XR9Xco extends ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst eszJ2B0a;
    public final long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR {
        public String aXYSYCVY;
        public String eLbhX59K;
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst eszJ2B0a;
        public byte ivfTYNl;
        public long zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR eLbhX59K(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.eLbhX59K = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd eszJ2B0a() {
            ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst aAnYcst;
            String str;
            String str2;
            if (this.ivfTYNl == 1 && (aAnYcst = this.eszJ2B0a) != null && (str = this.aXYSYCVY) != null && (str2 = this.eLbhX59K) != null) {
                return new XR9Xco(aAnYcst, str, str2, this.zDWsfFRp);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" rolloutVariant");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" parameterKey");
            }
            if (this.eLbhX59K == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.ivfTYNl) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR ivfTYNl(long j10) {
            this.zDWsfFRp = j10;
            this.ivfTYNl = (byte) (this.ivfTYNl | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR zDWsfFRp(ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst aAnYcst) {
            if (aAnYcst == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.eszJ2B0a = aAnYcst;
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd
    public String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd
    public String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd) {
            ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd abstractC2387N1vNRFSd = (ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd) obj;
            if (this.eszJ2B0a.equals(abstractC2387N1vNRFSd.zDWsfFRp()) && this.aXYSYCVY.equals(abstractC2387N1vNRFSd.aXYSYCVY()) && this.eLbhX59K.equals(abstractC2387N1vNRFSd.eLbhX59K()) && this.zDWsfFRp == abstractC2387N1vNRFSd.ivfTYNl()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003;
        long j10 = this.zDWsfFRp;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd
    public long ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.eszJ2B0a + ", parameterKey=" + this.aXYSYCVY + ", parameterValue=" + this.eLbhX59K + ", templateVersion=" + this.zDWsfFRp + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd
    public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public XR9Xco(ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst aAnYcst, String str, String str2, long j10) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = j10;
    }
}
