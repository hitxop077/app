package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends ZKBAd.N1vNRFSd.LNd998w {
    public final String aXYSYCVY;
    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR eLbhX59K;
    public final long eszJ2B0a;
    public final ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w ivfTYNl;
    public final ZKBAd.N1vNRFSd.LNd998w.XbU7b osx7Pl0E;
    public final ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.AAnYcst {
        public String aXYSYCVY;
        public byte dUI84;
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR eLbhX59K;
        public long eszJ2B0a;
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w ivfTYNl;
        public ZKBAd.N1vNRFSd.LNd998w.XbU7b osx7Pl0E;
        public ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.AAnYcst aXYSYCVY(ZKBAd.N1vNRFSd.LNd998w.MY3jR mY3jR) {
            if (mY3jR == null) {
                throw new NullPointerException("Null app");
            }
            this.eLbhX59K = mY3jR;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.AAnYcst dUI84(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.AAnYcst eLbhX59K(ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 rfq3aa8) {
            if (rfq3aa8 == null) {
                throw new NullPointerException("Null device");
            }
            this.zDWsfFRp = rfq3aa8;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w eszJ2B0a() {
            String str;
            ZKBAd.N1vNRFSd.LNd998w.MY3jR mY3jR;
            ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 rfq3aa8;
            if (this.dUI84 == 1 && (str = this.aXYSYCVY) != null && (mY3jR = this.eLbhX59K) != null && (rfq3aa8 = this.zDWsfFRp) != null) {
                return new Bv3FS(this.eszJ2B0a, str, mY3jR, rfq3aa8, this.ivfTYNl, this.osx7Pl0E);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((1 & this.dUI84) == 0) {
                sb2.append(" timestamp");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" type");
            }
            if (this.eLbhX59K == null) {
                sb2.append(" app");
            }
            if (this.zDWsfFRp == null) {
                sb2.append(" device");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.AAnYcst ivfTYNl(ZKBAd.N1vNRFSd.LNd998w.XbU7b xbU7b) {
            this.osx7Pl0E = xbU7b;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.AAnYcst osx7Pl0E(long j10) {
            this.eszJ2B0a = j10;
            this.dUI84 = (byte) (this.dUI84 | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.AAnYcst zDWsfFRp(ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w abstractC2374LNd998w) {
            this.ivfTYNl = abstractC2374LNd998w;
            return this;
        }

        public AAnYcst() {
        }

        public AAnYcst(ZKBAd.N1vNRFSd.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w.osx7Pl0E();
            this.aXYSYCVY = lNd998w.dUI84();
            this.eLbhX59K = lNd998w.aXYSYCVY();
            this.zDWsfFRp = lNd998w.eLbhX59K();
            this.ivfTYNl = lNd998w.zDWsfFRp();
            this.osx7Pl0E = lNd998w.ivfTYNl();
            this.dUI84 = (byte) 1;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w
    public ZKBAd.N1vNRFSd.LNd998w.MY3jR aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w
    public String dUI84() {
        return this.aXYSYCVY;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w
    public ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w abstractC2374LNd998w;
        ZKBAd.N1vNRFSd.LNd998w.XbU7b xbU7b;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w) {
            ZKBAd.N1vNRFSd.LNd998w lNd998w = (ZKBAd.N1vNRFSd.LNd998w) obj;
            if (this.eszJ2B0a == lNd998w.osx7Pl0E() && this.aXYSYCVY.equals(lNd998w.dUI84()) && this.eLbhX59K.equals(lNd998w.aXYSYCVY()) && this.zDWsfFRp.equals(lNd998w.eLbhX59K()) && ((abstractC2374LNd998w = this.ivfTYNl) != null ? abstractC2374LNd998w.equals(lNd998w.zDWsfFRp()) : lNd998w.zDWsfFRp() == null) && ((xbU7b = this.osx7Pl0E) != null ? xbU7b.equals(lNd998w.ivfTYNl()) : lNd998w.ivfTYNl() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.eszJ2B0a;
        int iHashCode = (((((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003;
        ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w abstractC2374LNd998w = this.ivfTYNl;
        int iHashCode2 = (iHashCode ^ (abstractC2374LNd998w == null ? 0 : abstractC2374LNd998w.hashCode())) * 1000003;
        ZKBAd.N1vNRFSd.LNd998w.XbU7b xbU7b = this.osx7Pl0E;
        return iHashCode2 ^ (xbU7b != null ? xbU7b.hashCode() : 0);
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w
    public ZKBAd.N1vNRFSd.LNd998w.XbU7b ivfTYNl() {
        return this.osx7Pl0E;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w
    public ZKBAd.N1vNRFSd.LNd998w.AAnYcst oZ7qYn() {
        return new AAnYcst(this);
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w
    public long osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "Event{timestamp=" + this.eszJ2B0a + ", type=" + this.aXYSYCVY + ", app=" + this.eLbhX59K + ", device=" + this.zDWsfFRp + ", log=" + this.ivfTYNl + ", rollouts=" + this.osx7Pl0E + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w
    public ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w zDWsfFRp() {
        return this.ivfTYNl;
    }

    public Bv3FS(long j10, String str, ZKBAd.N1vNRFSd.LNd998w.MY3jR mY3jR, ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 rfq3aa8, ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w abstractC2374LNd998w, ZKBAd.N1vNRFSd.LNd998w.XbU7b xbU7b) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = str;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = rfq3aa8;
        this.ivfTYNl = abstractC2374LNd998w;
        this.osx7Pl0E = xbU7b;
    }
}
