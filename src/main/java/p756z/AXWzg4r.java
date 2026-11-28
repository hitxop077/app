package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR {
        public int aXYSYCVY;
        public int eLbhX59K;
        public String eszJ2B0a;
        public byte ivfTYNl;
        public boolean zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR aXYSYCVY(boolean z10) {
            this.zDWsfFRp = z10;
            this.ivfTYNl = (byte) (this.ivfTYNl | 4);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR eLbhX59K(int i10) {
            this.eLbhX59K = i10;
            this.ivfTYNl = (byte) (this.ivfTYNl | 2);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 eszJ2B0a() {
            String str;
            if (this.ivfTYNl == 7 && (str = this.eszJ2B0a) != null) {
                return new AXWzg4r(str, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" processName");
            }
            if ((this.ivfTYNl & 1) == 0) {
                sb2.append(" pid");
            }
            if ((this.ivfTYNl & 2) == 0) {
                sb2.append(" importance");
            }
            if ((this.ivfTYNl & 4) == 0) {
                sb2.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR ivfTYNl(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR zDWsfFRp(int i10) {
            this.aXYSYCVY = i10;
            this.ivfTYNl = (byte) (this.ivfTYNl | 1);
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8
    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8
    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8) {
            ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 rfq3aa8 = (ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8) obj;
            if (this.eszJ2B0a.equals(rfq3aa8.zDWsfFRp()) && this.aXYSYCVY == rfq3aa8.eLbhX59K() && this.eLbhX59K == rfq3aa8.aXYSYCVY() && this.zDWsfFRp == rfq3aa8.ivfTYNl()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K) * 1000003) ^ (this.zDWsfFRp ? 1231 : 1237);
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8
    public boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.eszJ2B0a + ", pid=" + this.aXYSYCVY + ", importance=" + this.eLbhX59K + ", defaultProcess=" + this.zDWsfFRp + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8
    public String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public AXWzg4r(String str, int i10, int i11, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = z10;
    }
}
