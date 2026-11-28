package p756z;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends ZKBAd.N1vNRFSd {
    public final String aXYSYCVY;
    public final ZKBAd.N1vNRFSd.MY3jR dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final Long ivfTYNl;
    public final ZKBAd.N1vNRFSd.XbU7b oZ7qYn;
    public final boolean osx7Pl0E;
    public final int q1ORKN;
    public final List qLLw0g;
    public final ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd rjljd6i;
    public final long zDWsfFRp;
    public final ZKBAd.N1vNRFSd.RFQ3AA8 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.AAnYcst {
        public String aXYSYCVY;
        public ZKBAd.N1vNRFSd.MY3jR dUI84;
        public String eLbhX59K;
        public String eszJ2B0a;
        public Long ivfTYNl;
        public ZKBAd.N1vNRFSd.XbU7b oZ7qYn;
        public boolean osx7Pl0E;
        public int q1ORKN;
        public List qLLw0g;
        public ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd rjljd6i;
        public byte uTIfLNK0;
        public long zDWsfFRp;
        public ZKBAd.N1vNRFSd.RFQ3AA8 zPJpxWz;

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst aXYSYCVY(ZKBAd.N1vNRFSd.MY3jR mY3jR) {
            if (mY3jR == null) {
                throw new NullPointerException("Null app");
            }
            this.dUI84 = mY3jR;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst dUI84(List list) {
            this.qLLw0g = list;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst eLbhX59K(String str) {
            this.eLbhX59K = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd eszJ2B0a() {
            String str;
            String str2;
            ZKBAd.N1vNRFSd.MY3jR mY3jR;
            if (this.uTIfLNK0 == 7 && (str = this.eszJ2B0a) != null && (str2 = this.aXYSYCVY) != null && (mY3jR = this.dUI84) != null) {
                return new GU39Hcg(str, str2, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, mY3jR, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" generator");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" identifier");
            }
            if ((this.uTIfLNK0 & 1) == 0) {
                sb2.append(" startedAt");
            }
            if ((this.uTIfLNK0 & 2) == 0) {
                sb2.append(" crashed");
            }
            if (this.dUI84 == null) {
                sb2.append(" app");
            }
            if ((this.uTIfLNK0 & 4) == 0) {
                sb2.append(" generatorType");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst ivfTYNl(ZKBAd.N1vNRFSd.RFQ3AA8 rfq3aa8) {
            this.zPJpxWz = rfq3aa8;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst oZ7qYn(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst osx7Pl0E(Long l10) {
            this.ivfTYNl = l10;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst q1ORKN(ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd abstractC2389N1vNRFSd) {
            this.rjljd6i = abstractC2389N1vNRFSd;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst rjljd6i(int i10) {
            this.q1ORKN = i10;
            this.uTIfLNK0 = (byte) (this.uTIfLNK0 | 4);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst uTIfLNK0(long j10) {
            this.zDWsfFRp = j10;
            this.uTIfLNK0 = (byte) (this.uTIfLNK0 | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst uYRSwDm(ZKBAd.N1vNRFSd.XbU7b xbU7b) {
            this.oZ7qYn = xbU7b;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst zDWsfFRp(boolean z10) {
            this.osx7Pl0E = z10;
            this.uTIfLNK0 = (byte) (this.uTIfLNK0 | 2);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.AAnYcst
        public ZKBAd.N1vNRFSd.AAnYcst zPJpxWz(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.aXYSYCVY = str;
            return this;
        }

        public AAnYcst() {
        }

        public AAnYcst(ZKBAd.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd.dUI84();
            this.aXYSYCVY = n1vNRFSd.rjljd6i();
            this.eLbhX59K = n1vNRFSd.eLbhX59K();
            this.zDWsfFRp = n1vNRFSd.q1ORKN();
            this.ivfTYNl = n1vNRFSd.ivfTYNl();
            this.osx7Pl0E = n1vNRFSd.uYRSwDm();
            this.dUI84 = n1vNRFSd.aXYSYCVY();
            this.oZ7qYn = n1vNRFSd.uTIfLNK0();
            this.rjljd6i = n1vNRFSd.qLLw0g();
            this.zPJpxWz = n1vNRFSd.zDWsfFRp();
            this.qLLw0g = n1vNRFSd.osx7Pl0E();
            this.q1ORKN = n1vNRFSd.oZ7qYn();
            this.uTIfLNK0 = (byte) 7;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd
    public ZKBAd.N1vNRFSd.MY3jR aXYSYCVY() {
        return this.dUI84;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public String dUI84() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        String str;
        Long l10;
        ZKBAd.N1vNRFSd.XbU7b xbU7b;
        ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd abstractC2389N1vNRFSd;
        ZKBAd.N1vNRFSd.RFQ3AA8 rfq3aa8;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd) {
            ZKBAd.N1vNRFSd n1vNRFSd = (ZKBAd.N1vNRFSd) obj;
            if (this.eszJ2B0a.equals(n1vNRFSd.dUI84()) && this.aXYSYCVY.equals(n1vNRFSd.rjljd6i()) && ((str = this.eLbhX59K) != null ? str.equals(n1vNRFSd.eLbhX59K()) : n1vNRFSd.eLbhX59K() == null) && this.zDWsfFRp == n1vNRFSd.q1ORKN() && ((l10 = this.ivfTYNl) != null ? l10.equals(n1vNRFSd.ivfTYNl()) : n1vNRFSd.ivfTYNl() == null) && this.osx7Pl0E == n1vNRFSd.uYRSwDm() && this.dUI84.equals(n1vNRFSd.aXYSYCVY()) && ((xbU7b = this.oZ7qYn) != null ? xbU7b.equals(n1vNRFSd.uTIfLNK0()) : n1vNRFSd.uTIfLNK0() == null) && ((abstractC2389N1vNRFSd = this.rjljd6i) != null ? abstractC2389N1vNRFSd.equals(n1vNRFSd.qLLw0g()) : n1vNRFSd.qLLw0g() == null) && ((rfq3aa8 = this.zPJpxWz) != null ? rfq3aa8.equals(n1vNRFSd.zDWsfFRp()) : n1vNRFSd.zDWsfFRp() == null) && ((list = this.qLLw0g) != null ? list.equals(n1vNRFSd.osx7Pl0E()) : n1vNRFSd.osx7Pl0E() == null) && this.q1ORKN == n1vNRFSd.oZ7qYn()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003;
        String str = this.eLbhX59K;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j10 = this.zDWsfFRp;
        int i10 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        Long l10 = this.ivfTYNl;
        int iHashCode3 = (((((i10 ^ (l10 == null ? 0 : l10.hashCode())) * 1000003) ^ (this.osx7Pl0E ? 1231 : 1237)) * 1000003) ^ this.dUI84.hashCode()) * 1000003;
        ZKBAd.N1vNRFSd.XbU7b xbU7b = this.oZ7qYn;
        int iHashCode4 = (iHashCode3 ^ (xbU7b == null ? 0 : xbU7b.hashCode())) * 1000003;
        ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd abstractC2389N1vNRFSd = this.rjljd6i;
        int iHashCode5 = (iHashCode4 ^ (abstractC2389N1vNRFSd == null ? 0 : abstractC2389N1vNRFSd.hashCode())) * 1000003;
        ZKBAd.N1vNRFSd.RFQ3AA8 rfq3aa8 = this.zPJpxWz;
        int iHashCode6 = (iHashCode5 ^ (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 1000003;
        List list = this.qLLw0g;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.q1ORKN;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public Long ivfTYNl() {
        return this.ivfTYNl;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public int oZ7qYn() {
        return this.q1ORKN;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public List osx7Pl0E() {
        return this.qLLw0g;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public long q1ORKN() {
        return this.zDWsfFRp;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd qLLw0g() {
        return this.rjljd6i;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public String rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "Session{generator=" + this.eszJ2B0a + ", identifier=" + this.aXYSYCVY + ", appQualitySessionId=" + this.eLbhX59K + ", startedAt=" + this.zDWsfFRp + ", endedAt=" + this.ivfTYNl + ", crashed=" + this.osx7Pl0E + ", app=" + this.dUI84 + ", user=" + this.oZ7qYn + ", os=" + this.rjljd6i + ", device=" + this.zPJpxWz + ", events=" + this.qLLw0g + ", generatorType=" + this.q1ORKN + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd
    public ZKBAd.N1vNRFSd.XbU7b uTIfLNK0() {
        return this.oZ7qYn;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public boolean uYRSwDm() {
        return this.osx7Pl0E;
    }

    @Override // z.ZKBAd.N1vNRFSd
    public ZKBAd.N1vNRFSd.AAnYcst yxejkub() {
        return new AAnYcst(this);
    }

    @Override // z.ZKBAd.N1vNRFSd
    public ZKBAd.N1vNRFSd.RFQ3AA8 zDWsfFRp() {
        return this.zPJpxWz;
    }

    public GU39Hcg(String str, String str2, String str3, long j10, Long l10, boolean z10, ZKBAd.N1vNRFSd.MY3jR mY3jR, ZKBAd.N1vNRFSd.XbU7b xbU7b, ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd abstractC2389N1vNRFSd, ZKBAd.N1vNRFSd.RFQ3AA8 rfq3aa8, List list, int i10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = j10;
        this.ivfTYNl = l10;
        this.osx7Pl0E = z10;
        this.dUI84 = mY3jR;
        this.oZ7qYn = xbU7b;
        this.rjljd6i = abstractC2389N1vNRFSd;
        this.zPJpxWz = rfq3aa8;
        this.qLLw0g = list;
        this.q1ORKN = i10;
    }
}
