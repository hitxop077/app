package p756z;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends ZKBAd.MY3jR {
    public final String aXYSYCVY;
    public final long dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final long ivfTYNl;
    public final String oZ7qYn;
    public final long osx7Pl0E;
    public final List rjljd6i;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends ZKBAd.MY3jR.AAnYcst {
        public String aXYSYCVY;
        public long dUI84;
        public int eLbhX59K;
        public int eszJ2B0a;
        public long ivfTYNl;
        public String oZ7qYn;
        public long osx7Pl0E;
        public List rjljd6i;
        public int zDWsfFRp;
        public byte zPJpxWz;

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR.AAnYcst aXYSYCVY(List list) {
            this.rjljd6i = list;
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR.AAnYcst dUI84(int i10) {
            this.eLbhX59K = i10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 2);
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR.AAnYcst eLbhX59K(int i10) {
            this.zDWsfFRp = i10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 4);
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR eszJ2B0a() {
            String str;
            if (this.zPJpxWz == 63 && (str = this.aXYSYCVY) != null) {
                return new RFQ3AA8(this.eszJ2B0a, str, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.zPJpxWz & 1) == 0) {
                sb2.append(" pid");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" processName");
            }
            if ((this.zPJpxWz & 2) == 0) {
                sb2.append(" reasonCode");
            }
            if ((this.zPJpxWz & 4) == 0) {
                sb2.append(" importance");
            }
            if ((this.zPJpxWz & 8) == 0) {
                sb2.append(" pss");
            }
            if ((this.zPJpxWz & 16) == 0) {
                sb2.append(" rss");
            }
            if ((this.zPJpxWz & 32) == 0) {
                sb2.append(" timestamp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR.AAnYcst ivfTYNl(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR.AAnYcst oZ7qYn(long j10) {
            this.osx7Pl0E = j10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 16);
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR.AAnYcst osx7Pl0E(long j10) {
            this.ivfTYNl = j10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 8);
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR.AAnYcst rjljd6i(long j10) {
            this.dUI84 = j10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 32);
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR.AAnYcst zDWsfFRp(int i10) {
            this.eszJ2B0a = i10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 1);
            return this;
        }

        @Override // z.ZKBAd.MY3jR.AAnYcst
        public ZKBAd.MY3jR.AAnYcst zPJpxWz(String str) {
            this.oZ7qYn = str;
            return this;
        }
    }

    @Override // z.ZKBAd.MY3jR
    public List aXYSYCVY() {
        return this.rjljd6i;
    }

    @Override // z.ZKBAd.MY3jR
    public int dUI84() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.MY3jR
    public int eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.MY3jR) {
            ZKBAd.MY3jR mY3jR = (ZKBAd.MY3jR) obj;
            if (this.eszJ2B0a == mY3jR.zDWsfFRp() && this.aXYSYCVY.equals(mY3jR.ivfTYNl()) && this.eLbhX59K == mY3jR.dUI84() && this.zDWsfFRp == mY3jR.eLbhX59K() && this.ivfTYNl == mY3jR.osx7Pl0E() && this.osx7Pl0E == mY3jR.oZ7qYn() && this.dUI84 == mY3jR.rjljd6i() && ((str = this.oZ7qYn) != null ? str.equals(mY3jR.zPJpxWz()) : mY3jR.zPJpxWz() == null) && ((list = this.rjljd6i) != null ? list.equals(mY3jR.aXYSYCVY()) : mY3jR.aXYSYCVY() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K) * 1000003) ^ this.zDWsfFRp) * 1000003;
        long j10 = this.ivfTYNl;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.osx7Pl0E;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.dUI84;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str = this.oZ7qYn;
        int iHashCode2 = (i12 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.rjljd6i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // z.ZKBAd.MY3jR
    public String ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // z.ZKBAd.MY3jR
    public long oZ7qYn() {
        return this.osx7Pl0E;
    }

    @Override // z.ZKBAd.MY3jR
    public long osx7Pl0E() {
        return this.ivfTYNl;
    }

    @Override // z.ZKBAd.MY3jR
    public long rjljd6i() {
        return this.dUI84;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.eszJ2B0a + ", processName=" + this.aXYSYCVY + ", reasonCode=" + this.eLbhX59K + ", importance=" + this.zDWsfFRp + ", pss=" + this.ivfTYNl + ", rss=" + this.osx7Pl0E + ", timestamp=" + this.dUI84 + ", traceFile=" + this.oZ7qYn + ", buildIdMappingForArch=" + this.rjljd6i + "}";
    }

    @Override // z.ZKBAd.MY3jR
    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.MY3jR
    public String zPJpxWz() {
        return this.oZ7qYn;
    }

    public RFQ3AA8(int i10, String str, int i11, int i12, long j10, long j11, long j12, String str2, List list) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = j10;
        this.osx7Pl0E = j11;
        this.dUI84 = j12;
        this.oZ7qYn = str2;
        this.rjljd6i = list;
    }
}
