package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi extends ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 {
    public final int aXYSYCVY;
    public final boolean eLbhX59K;
    public final Double eszJ2B0a;
    public final long ivfTYNl;
    public final long osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR {
        public int aXYSYCVY;
        public byte dUI84;
        public boolean eLbhX59K;
        public Double eszJ2B0a;
        public long ivfTYNl;
        public long osx7Pl0E;
        public int zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR aXYSYCVY(Double d10) {
            this.eszJ2B0a = d10;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR dUI84(long j10) {
            this.ivfTYNl = j10;
            this.dUI84 = (byte) (this.dUI84 | 8);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR eLbhX59K(int i10) {
            this.aXYSYCVY = i10;
            this.dUI84 = (byte) (this.dUI84 | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 eszJ2B0a() {
            if (this.dUI84 == 31) {
                return new JmXmcSi(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.dUI84 & 1) == 0) {
                sb2.append(" batteryVelocity");
            }
            if ((this.dUI84 & 2) == 0) {
                sb2.append(" proximityOn");
            }
            if ((this.dUI84 & 4) == 0) {
                sb2.append(" orientation");
            }
            if ((this.dUI84 & 8) == 0) {
                sb2.append(" ramUsed");
            }
            if ((this.dUI84 & 16) == 0) {
                sb2.append(" diskUsed");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR ivfTYNl(int i10) {
            this.zDWsfFRp = i10;
            this.dUI84 = (byte) (this.dUI84 | 4);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR osx7Pl0E(boolean z10) {
            this.eLbhX59K = z10;
            this.dUI84 = (byte) (this.dUI84 | 2);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR zDWsfFRp(long j10) {
            this.osx7Pl0E = j10;
            this.dUI84 = (byte) (this.dUI84 | 16);
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8
    public Double aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8
    public boolean dUI84() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8
    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8) {
            ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 rfq3aa8 = (ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8) obj;
            Double d10 = this.eszJ2B0a;
            if (d10 != null ? d10.equals(rfq3aa8.aXYSYCVY()) : rfq3aa8.aXYSYCVY() == null) {
                if (this.aXYSYCVY == rfq3aa8.eLbhX59K() && this.eLbhX59K == rfq3aa8.dUI84() && this.zDWsfFRp == rfq3aa8.ivfTYNl() && this.ivfTYNl == rfq3aa8.osx7Pl0E() && this.osx7Pl0E == rfq3aa8.zDWsfFRp()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Double d10 = this.eszJ2B0a;
        int iHashCode = ((((((((d10 == null ? 0 : d10.hashCode()) ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ (this.eLbhX59K ? 1231 : 1237)) * 1000003) ^ this.zDWsfFRp) * 1000003;
        long j10 = this.ivfTYNl;
        long j11 = this.osx7Pl0E;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8
    public int ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8
    public long osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "Device{batteryLevel=" + this.eszJ2B0a + ", batteryVelocity=" + this.aXYSYCVY + ", proximityOn=" + this.eLbhX59K + ", orientation=" + this.zDWsfFRp + ", ramUsed=" + this.ivfTYNl + ", diskUsed=" + this.osx7Pl0E + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8
    public long zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public JmXmcSi(Double d10, int i10, boolean z10, int i11, long j10, long j11) {
        this.eszJ2B0a = d10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = z10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = j10;
        this.osx7Pl0E = j11;
    }
}
