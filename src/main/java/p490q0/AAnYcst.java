package p490q0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends LNd998w {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String ivfTYNl;
    public final long osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: renamed from: q0.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2198AAnYcst extends LNd998w.MY3jR {
        public String aXYSYCVY;
        public String eLbhX59K;
        public String eszJ2B0a;
        public long ivfTYNl;
        public byte osx7Pl0E;
        public String zDWsfFRp;

        @Override // q0.LNd998w.MY3jR
        public LNd998w.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.eLbhX59K = str;
            return this;
        }

        @Override // q0.LNd998w.MY3jR
        public LNd998w.MY3jR eLbhX59K(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.zDWsfFRp = str;
            return this;
        }

        @Override // q0.LNd998w.MY3jR
        public LNd998w eszJ2B0a() {
            if (this.osx7Pl0E == 1 && this.eszJ2B0a != null && this.aXYSYCVY != null && this.eLbhX59K != null && this.zDWsfFRp != null) {
                return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" rolloutId");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" variantId");
            }
            if (this.eLbhX59K == null) {
                sb2.append(" parameterKey");
            }
            if (this.zDWsfFRp == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.osx7Pl0E) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // q0.LNd998w.MY3jR
        public LNd998w.MY3jR ivfTYNl(long j10) {
            this.ivfTYNl = j10;
            this.osx7Pl0E = (byte) (this.osx7Pl0E | 1);
            return this;
        }

        @Override // q0.LNd998w.MY3jR
        public LNd998w.MY3jR osx7Pl0E(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // q0.LNd998w.MY3jR
        public LNd998w.MY3jR zDWsfFRp(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.eszJ2B0a = str;
            return this;
        }
    }

    @Override // p490q0.LNd998w
    public String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // p490q0.LNd998w
    public String eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            if (this.aXYSYCVY.equals(lNd998w.zDWsfFRp()) && this.eLbhX59K.equals(lNd998w.osx7Pl0E()) && this.zDWsfFRp.equals(lNd998w.aXYSYCVY()) && this.ivfTYNl.equals(lNd998w.eLbhX59K()) && this.osx7Pl0E == lNd998w.ivfTYNl()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.aXYSYCVY.hashCode() ^ 1000003) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003;
        long j10 = this.osx7Pl0E;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    @Override // p490q0.LNd998w
    public long ivfTYNl() {
        return this.osx7Pl0E;
    }

    @Override // p490q0.LNd998w
    public String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.aXYSYCVY + ", variantId=" + this.eLbhX59K + ", parameterKey=" + this.zDWsfFRp + ", parameterValue=" + this.ivfTYNl + ", templateVersion=" + this.osx7Pl0E + "}";
    }

    @Override // p490q0.LNd998w
    public String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public AAnYcst(String str, String str2, String str3, String str4, long j10) {
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = j10;
    }
}
