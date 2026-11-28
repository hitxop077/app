package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Gyx10a extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w {
    public final String aXYSYCVY;
    public final long eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.AbstractC2377MY3jR {
        public String aXYSYCVY;
        public long eLbhX59K;
        public String eszJ2B0a;
        public byte zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.AbstractC2377MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.AbstractC2377MY3jR aXYSYCVY(long j10) {
            this.eLbhX59K = j10;
            this.zDWsfFRp = (byte) (this.zDWsfFRp | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.AbstractC2377MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.AbstractC2377MY3jR eLbhX59K(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.AbstractC2377MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w eszJ2B0a() {
            String str;
            String str2;
            if (this.zDWsfFRp == 1 && (str = this.eszJ2B0a) != null && (str2 = this.aXYSYCVY) != null) {
                return new Gyx10a(str, str2, this.eLbhX59K);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" name");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" code");
            }
            if ((1 & this.zDWsfFRp) == 0) {
                sb2.append(" address");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.AbstractC2377MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.AbstractC2377MY3jR zDWsfFRp(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.eszJ2B0a = str;
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w
    public long aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w
    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w) {
            ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w abstractC2376LNd998w = (ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w) obj;
            if (this.eszJ2B0a.equals(abstractC2376LNd998w.zDWsfFRp()) && this.aXYSYCVY.equals(abstractC2376LNd998w.eLbhX59K()) && this.eLbhX59K == abstractC2376LNd998w.aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003;
        long j10 = this.eLbhX59K;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.eszJ2B0a + ", code=" + this.aXYSYCVY + ", address=" + this.eLbhX59K + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w
    public String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public Gyx10a(String str, String str2, long j10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = j10;
    }
}
