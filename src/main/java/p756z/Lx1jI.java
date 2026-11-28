package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI extends ZKBAd.N1vNRFSd.RFQ3AA8 {
    public final String aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final long ivfTYNl;
    public final String oZ7qYn;
    public final boolean osx7Pl0E;
    public final String rjljd6i;
    public final long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR {
        public String aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public int eszJ2B0a;
        public long ivfTYNl;
        public String oZ7qYn;
        public boolean osx7Pl0E;
        public String rjljd6i;
        public long zDWsfFRp;
        public byte zPJpxWz;

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR aXYSYCVY(int i10) {
            this.eszJ2B0a = i10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR dUI84(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.rjljd6i = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR eLbhX59K(int i10) {
            this.eLbhX59K = i10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 2);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8 eszJ2B0a() {
            String str;
            String str2;
            String str3;
            if (this.zPJpxWz == 63 && (str = this.aXYSYCVY) != null && (str2 = this.oZ7qYn) != null && (str3 = this.rjljd6i) != null) {
                return new Lx1jI(this.eszJ2B0a, str, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.zPJpxWz & 1) == 0) {
                sb2.append(" arch");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" model");
            }
            if ((this.zPJpxWz & 2) == 0) {
                sb2.append(" cores");
            }
            if ((this.zPJpxWz & 4) == 0) {
                sb2.append(" ram");
            }
            if ((this.zPJpxWz & 8) == 0) {
                sb2.append(" diskSpace");
            }
            if ((this.zPJpxWz & 16) == 0) {
                sb2.append(" simulator");
            }
            if ((this.zPJpxWz & 32) == 0) {
                sb2.append(" state");
            }
            if (this.oZ7qYn == null) {
                sb2.append(" manufacturer");
            }
            if (this.rjljd6i == null) {
                sb2.append(" modelClass");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR ivfTYNl(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.oZ7qYn = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR oZ7qYn(long j10) {
            this.zDWsfFRp = j10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 4);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR osx7Pl0E(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR rjljd6i(boolean z10) {
            this.osx7Pl0E = z10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 16);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR zDWsfFRp(long j10) {
            this.ivfTYNl = j10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 8);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR zPJpxWz(int i10) {
            this.dUI84 = i10;
            this.zPJpxWz = (byte) (this.zPJpxWz | 32);
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8
    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8
    public String dUI84() {
        return this.rjljd6i;
    }

    @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8
    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.RFQ3AA8) {
            ZKBAd.N1vNRFSd.RFQ3AA8 rfq3aa8 = (ZKBAd.N1vNRFSd.RFQ3AA8) obj;
            if (this.eszJ2B0a == rfq3aa8.aXYSYCVY() && this.aXYSYCVY.equals(rfq3aa8.osx7Pl0E()) && this.eLbhX59K == rfq3aa8.eLbhX59K() && this.zDWsfFRp == rfq3aa8.oZ7qYn() && this.ivfTYNl == rfq3aa8.zDWsfFRp() && this.osx7Pl0E == rfq3aa8.zPJpxWz() && this.dUI84 == rfq3aa8.rjljd6i() && this.oZ7qYn.equals(rfq3aa8.ivfTYNl()) && this.rjljd6i.equals(rfq3aa8.dUI84())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K) * 1000003;
        long j10 = this.zDWsfFRp;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.ivfTYNl;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.osx7Pl0E ? 1231 : 1237)) * 1000003) ^ this.dUI84) * 1000003) ^ this.oZ7qYn.hashCode()) * 1000003) ^ this.rjljd6i.hashCode();
    }

    @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8
    public String ivfTYNl() {
        return this.oZ7qYn;
    }

    @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8
    public long oZ7qYn() {
        return this.zDWsfFRp;
    }

    @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8
    public String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8
    public int rjljd6i() {
        return this.dUI84;
    }

    public String toString() {
        return "Device{arch=" + this.eszJ2B0a + ", model=" + this.aXYSYCVY + ", cores=" + this.eLbhX59K + ", ram=" + this.zDWsfFRp + ", diskSpace=" + this.ivfTYNl + ", simulator=" + this.osx7Pl0E + ", state=" + this.dUI84 + ", manufacturer=" + this.oZ7qYn + ", modelClass=" + this.rjljd6i + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8
    public long zDWsfFRp() {
        return this.ivfTYNl;
    }

    @Override // z.ZKBAd.N1vNRFSd.RFQ3AA8
    public boolean zPJpxWz() {
        return this.osx7Pl0E;
    }

    public Lx1jI(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
        this.eLbhX59K = i11;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
        this.osx7Pl0E = z10;
        this.dUI84 = i12;
        this.oZ7qYn = str2;
        this.rjljd6i = str3;
    }
}
