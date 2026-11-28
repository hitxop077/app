package T;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends XbU7b {
    public final long aXYSYCVY;
    public final XbU7b.AAnYcst eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: renamed from: T.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0185AAnYcst extends XbU7b.MY3jR {
        public Long aXYSYCVY;
        public XbU7b.AAnYcst eLbhX59K;
        public String eszJ2B0a;

        @Override // T.XbU7b.MY3jR
        public XbU7b.MY3jR aXYSYCVY(XbU7b.AAnYcst aAnYcst) {
            this.eLbhX59K = aAnYcst;
            return this;
        }

        @Override // T.XbU7b.MY3jR
        public XbU7b.MY3jR eLbhX59K(String str) {
            this.eszJ2B0a = str;
            return this;
        }

        @Override // T.XbU7b.MY3jR
        public XbU7b eszJ2B0a() {
            String str = "";
            if (this.aXYSYCVY == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY.longValue(), this.eLbhX59K);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // T.XbU7b.MY3jR
        public XbU7b.MY3jR zDWsfFRp(long j10) {
            this.aXYSYCVY = Long.valueOf(j10);
            return this;
        }
    }

    @Override // T.XbU7b
    public XbU7b.AAnYcst aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // T.XbU7b
    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        XbU7b.AAnYcst aAnYcst;
        if (obj == this) {
            return true;
        }
        if (obj instanceof XbU7b) {
            XbU7b xbU7b = (XbU7b) obj;
            String str = this.eszJ2B0a;
            if (str != null ? str.equals(xbU7b.eLbhX59K()) : xbU7b.eLbhX59K() == null) {
                if (this.aXYSYCVY == xbU7b.zDWsfFRp() && ((aAnYcst = this.eLbhX59K) != null ? aAnYcst.equals(xbU7b.aXYSYCVY()) : xbU7b.aXYSYCVY() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.aXYSYCVY;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        XbU7b.AAnYcst aAnYcst = this.eLbhX59K;
        return i10 ^ (aAnYcst != null ? aAnYcst.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.eszJ2B0a + ", tokenExpirationTimestamp=" + this.aXYSYCVY + ", responseCode=" + this.eLbhX59K + "}";
    }

    @Override // T.XbU7b
    public long zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public AAnYcst(String str, long j10, XbU7b.AAnYcst aAnYcst) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = j10;
        this.eLbhX59K = aAnYcst;
    }
}
