package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final long eszJ2B0a;
    public final int ivfTYNl;
    public final long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR {
        public String aXYSYCVY;
        public String eLbhX59K;
        public long eszJ2B0a;
        public int ivfTYNl;
        public byte osx7Pl0E;
        public long zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR aXYSYCVY(String str) {
            this.eLbhX59K = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR eLbhX59K(int i10) {
            this.ivfTYNl = i10;
            this.osx7Pl0E = (byte) (this.osx7Pl0E | 4);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst eszJ2B0a() {
            String str;
            if (this.osx7Pl0E == 7 && (str = this.aXYSYCVY) != null) {
                return new O5Z56VT6(this.eszJ2B0a, str, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.osx7Pl0E & 1) == 0) {
                sb2.append(" pc");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" symbol");
            }
            if ((this.osx7Pl0E & 2) == 0) {
                sb2.append(" offset");
            }
            if ((this.osx7Pl0E & 4) == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR ivfTYNl(long j10) {
            this.eszJ2B0a = j10;
            this.osx7Pl0E = (byte) (this.osx7Pl0E | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR osx7Pl0E(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR zDWsfFRp(long j10) {
            this.zDWsfFRp = j10;
            this.osx7Pl0E = (byte) (this.osx7Pl0E | 2);
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst
    public String aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst
    public int eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst) {
            ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst abstractC2381AAnYcst = (ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst) obj;
            if (this.eszJ2B0a == abstractC2381AAnYcst.ivfTYNl() && this.aXYSYCVY.equals(abstractC2381AAnYcst.osx7Pl0E()) && ((str = this.eLbhX59K) != null ? str.equals(abstractC2381AAnYcst.aXYSYCVY()) : abstractC2381AAnYcst.aXYSYCVY() == null) && this.zDWsfFRp == abstractC2381AAnYcst.zDWsfFRp() && this.ivfTYNl == abstractC2381AAnYcst.eLbhX59K()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.eszJ2B0a;
        int iHashCode = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.zDWsfFRp;
        return ((iHashCode2 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.ivfTYNl;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst
    public long ivfTYNl() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst
    public String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "Frame{pc=" + this.eszJ2B0a + ", symbol=" + this.aXYSYCVY + ", file=" + this.eLbhX59K + ", offset=" + this.zDWsfFRp + ", importance=" + this.ivfTYNl + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst
    public long zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public O5Z56VT6(long j10, String str, String str2, long j11, int i10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = j11;
        this.ivfTYNl = i10;
    }
}
