package cjh72uj;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends N1vNRFSd {
    public final long aXYSYCVY;
    public final int eLbhX59K;
    public final long ivfTYNl;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd.MY3jR {
        public Integer aXYSYCVY;
        public Integer eLbhX59K;
        public Long eszJ2B0a;
        public Integer ivfTYNl;
        public Long zDWsfFRp;

        @Override // cjh72uj.N1vNRFSd.MY3jR
        public N1vNRFSd.MY3jR aXYSYCVY(int i10) {
            this.eLbhX59K = Integer.valueOf(i10);
            return this;
        }

        @Override // cjh72uj.N1vNRFSd.MY3jR
        public N1vNRFSd.MY3jR eLbhX59K(long j10) {
            this.zDWsfFRp = Long.valueOf(j10);
            return this;
        }

        @Override // cjh72uj.N1vNRFSd.MY3jR
        public N1vNRFSd eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.aXYSYCVY == null) {
                str = str + " loadBatchSize";
            }
            if (this.eLbhX59K == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.zDWsfFRp == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.ivfTYNl == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new MY3jR(this.eszJ2B0a.longValue(), this.aXYSYCVY.intValue(), this.eLbhX59K.intValue(), this.zDWsfFRp.longValue(), this.ivfTYNl.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // cjh72uj.N1vNRFSd.MY3jR
        public N1vNRFSd.MY3jR ivfTYNl(int i10) {
            this.ivfTYNl = Integer.valueOf(i10);
            return this;
        }

        @Override // cjh72uj.N1vNRFSd.MY3jR
        public N1vNRFSd.MY3jR osx7Pl0E(long j10) {
            this.eszJ2B0a = Long.valueOf(j10);
            return this;
        }

        @Override // cjh72uj.N1vNRFSd.MY3jR
        public N1vNRFSd.MY3jR zDWsfFRp(int i10) {
            this.aXYSYCVY = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // cjh72uj.N1vNRFSd
    public int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // cjh72uj.N1vNRFSd
    public long eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            if (this.aXYSYCVY == n1vNRFSd.osx7Pl0E() && this.eLbhX59K == n1vNRFSd.zDWsfFRp() && this.zDWsfFRp == n1vNRFSd.aXYSYCVY() && this.ivfTYNl == n1vNRFSd.eLbhX59K() && this.osx7Pl0E == n1vNRFSd.ivfTYNl()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.aXYSYCVY;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.eLbhX59K) * 1000003) ^ this.zDWsfFRp) * 1000003;
        long j11 = this.ivfTYNl;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.osx7Pl0E;
    }

    @Override // cjh72uj.N1vNRFSd
    public int ivfTYNl() {
        return this.osx7Pl0E;
    }

    @Override // cjh72uj.N1vNRFSd
    public long osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.aXYSYCVY + ", loadBatchSize=" + this.eLbhX59K + ", criticalSectionEnterTimeoutMs=" + this.zDWsfFRp + ", eventCleanUpAge=" + this.ivfTYNl + ", maxBlobByteSizePerRow=" + this.osx7Pl0E + "}";
    }

    @Override // cjh72uj.N1vNRFSd
    public int zDWsfFRp() {
        return this.eLbhX59K;
    }

    public MY3jR(long j10, int i10, int i11, long j11, int i12) {
        this.aXYSYCVY = j10;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = j11;
        this.osx7Pl0E = i12;
    }
}
