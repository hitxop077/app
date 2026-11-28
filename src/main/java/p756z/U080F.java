package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR {
    public final long aXYSYCVY;
    public final String eLbhX59K;
    public final long eszJ2B0a;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR {
        public long aXYSYCVY;
        public String eLbhX59K;
        public long eszJ2B0a;
        public byte ivfTYNl;
        public String zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR aXYSYCVY(long j10) {
            this.eszJ2B0a = j10;
            this.ivfTYNl = (byte) (this.ivfTYNl | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR eLbhX59K(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.eLbhX59K = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR eszJ2B0a() {
            String str;
            if (this.ivfTYNl == 3 && (str = this.eLbhX59K) != null) {
                return new U080F(this.eszJ2B0a, this.aXYSYCVY, str, this.zDWsfFRp);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.ivfTYNl & 1) == 0) {
                sb2.append(" baseAddress");
            }
            if ((this.ivfTYNl & 2) == 0) {
                sb2.append(" size");
            }
            if (this.eLbhX59K == null) {
                sb2.append(" name");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR ivfTYNl(String str) {
            this.zDWsfFRp = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR zDWsfFRp(long j10) {
            this.aXYSYCVY = j10;
            this.ivfTYNl = (byte) (this.ivfTYNl | 2);
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR
    public long aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR
    public String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR) {
            ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR abstractC2378MY3jR = (ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR) obj;
            if (this.eszJ2B0a == abstractC2378MY3jR.aXYSYCVY() && this.aXYSYCVY == abstractC2378MY3jR.zDWsfFRp() && this.eLbhX59K.equals(abstractC2378MY3jR.eLbhX59K()) && ((str = this.zDWsfFRp) != null ? str.equals(abstractC2378MY3jR.ivfTYNl()) : abstractC2378MY3jR.ivfTYNl() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.eszJ2B0a;
        long j11 = this.aXYSYCVY;
        int iHashCode = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003;
        String str = this.zDWsfFRp;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR
    public String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.eszJ2B0a + ", size=" + this.aXYSYCVY + ", name=" + this.eLbhX59K + ", uuid=" + this.zDWsfFRp + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR
    public long zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public U080F(long j10, long j11, String str, String str2) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
    }
}
