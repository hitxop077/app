package S;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends LNd998w {
    public final String aXYSYCVY;
    public final long dUI84;
    public final RFQ3AA8.MY3jR eLbhX59K;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final long osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LNd998w.MY3jR {
        public RFQ3AA8.MY3jR aXYSYCVY;
        public String dUI84;
        public String eLbhX59K;
        public String eszJ2B0a;
        public Long ivfTYNl;
        public Long osx7Pl0E;
        public String zDWsfFRp;

        @Override // S.LNd998w.MY3jR
        public LNd998w.MY3jR aXYSYCVY(String str) {
            this.eLbhX59K = str;
            return this;
        }

        @Override // S.LNd998w.MY3jR
        public LNd998w.MY3jR dUI84(RFQ3AA8.MY3jR mY3jR) {
            if (mY3jR == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.aXYSYCVY = mY3jR;
            return this;
        }

        @Override // S.LNd998w.MY3jR
        public LNd998w.MY3jR eLbhX59K(long j10) {
            this.ivfTYNl = Long.valueOf(j10);
            return this;
        }

        @Override // S.LNd998w.MY3jR
        public LNd998w eszJ2B0a() {
            String str = "";
            if (this.aXYSYCVY == null) {
                str = " registrationStatus";
            }
            if (this.ivfTYNl == null) {
                str = str + " expiresInSecs";
            }
            if (this.osx7Pl0E == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl.longValue(), this.osx7Pl0E.longValue(), this.dUI84);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // S.LNd998w.MY3jR
        public LNd998w.MY3jR ivfTYNl(String str) {
            this.dUI84 = str;
            return this;
        }

        @Override // S.LNd998w.MY3jR
        public LNd998w.MY3jR oZ7qYn(long j10) {
            this.osx7Pl0E = Long.valueOf(j10);
            return this;
        }

        @Override // S.LNd998w.MY3jR
        public LNd998w.MY3jR osx7Pl0E(String str) {
            this.zDWsfFRp = str;
            return this;
        }

        @Override // S.LNd998w.MY3jR
        public LNd998w.MY3jR zDWsfFRp(String str) {
            this.eszJ2B0a = str;
            return this;
        }

        public AAnYcst() {
        }

        public AAnYcst(LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w.zDWsfFRp();
            this.aXYSYCVY = lNd998w.dUI84();
            this.eLbhX59K = lNd998w.aXYSYCVY();
            this.zDWsfFRp = lNd998w.osx7Pl0E();
            this.ivfTYNl = Long.valueOf(lNd998w.eLbhX59K());
            this.osx7Pl0E = Long.valueOf(lNd998w.oZ7qYn());
            this.dUI84 = lNd998w.ivfTYNl();
        }
    }

    @Override // S.LNd998w
    public String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // S.LNd998w
    public RFQ3AA8.MY3jR dUI84() {
        return this.eLbhX59K;
    }

    @Override // S.LNd998w
    public long eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            String str4 = this.aXYSYCVY;
            if (str4 != null ? str4.equals(lNd998w.zDWsfFRp()) : lNd998w.zDWsfFRp() == null) {
                if (this.eLbhX59K.equals(lNd998w.dUI84()) && ((str = this.zDWsfFRp) != null ? str.equals(lNd998w.aXYSYCVY()) : lNd998w.aXYSYCVY() == null) && ((str2 = this.ivfTYNl) != null ? str2.equals(lNd998w.osx7Pl0E()) : lNd998w.osx7Pl0E() == null) && this.osx7Pl0E == lNd998w.eLbhX59K() && this.dUI84 == lNd998w.oZ7qYn() && ((str3 = this.oZ7qYn) != null ? str3.equals(lNd998w.ivfTYNl()) : lNd998w.ivfTYNl() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.aXYSYCVY;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003;
        String str2 = this.zDWsfFRp;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.osx7Pl0E;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.dUI84;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.oZ7qYn;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // S.LNd998w
    public String ivfTYNl() {
        return this.oZ7qYn;
    }

    @Override // S.LNd998w
    public long oZ7qYn() {
        return this.dUI84;
    }

    @Override // S.LNd998w
    public String osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.aXYSYCVY + ", registrationStatus=" + this.eLbhX59K + ", authToken=" + this.zDWsfFRp + ", refreshToken=" + this.ivfTYNl + ", expiresInSecs=" + this.osx7Pl0E + ", tokenCreationEpochInSecs=" + this.dUI84 + ", fisError=" + this.oZ7qYn + "}";
    }

    @Override // S.LNd998w
    public LNd998w.MY3jR uYRSwDm() {
        return new AAnYcst(this);
    }

    @Override // S.LNd998w
    public String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public MY3jR(String str, RFQ3AA8.MY3jR mY3jR, String str2, String str3, long j10, long j11, String str4) {
        this.aXYSYCVY = str;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = str2;
        this.ivfTYNl = str3;
        this.osx7Pl0E = j10;
        this.dUI84 = j11;
        this.oZ7qYn = str4;
    }
}
