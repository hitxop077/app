package p756z;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 {
    public final String aXYSYCVY;
    public final List eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR {
        public String aXYSYCVY;
        public List eLbhX59K;
        public String eszJ2B0a;
        public int ivfTYNl;
        public byte osx7Pl0E;
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR aXYSYCVY(ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 rfq3aa8) {
            this.zDWsfFRp = rfq3aa8;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR eLbhX59K(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.eLbhX59K = list;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 eszJ2B0a() {
            String str;
            List list;
            if (this.osx7Pl0E == 1 && (str = this.eszJ2B0a) != null && (list = this.eLbhX59K) != null) {
                return new VI3TfJlk(str, this.aXYSYCVY, list, this.zDWsfFRp, this.ivfTYNl);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" type");
            }
            if (this.eLbhX59K == null) {
                sb2.append(" frames");
            }
            if ((1 & this.osx7Pl0E) == 0) {
                sb2.append(" overflowCount");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR ivfTYNl(String str) {
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR osx7Pl0E(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR zDWsfFRp(int i10) {
            this.ivfTYNl = i10;
            this.osx7Pl0E = (byte) (this.osx7Pl0E | 1);
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8
    public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8
    public List eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        String str;
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 rfq3aa8;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8) {
            ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 rfq3aa9 = (ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8) obj;
            if (this.eszJ2B0a.equals(rfq3aa9.osx7Pl0E()) && ((str = this.aXYSYCVY) != null ? str.equals(rfq3aa9.ivfTYNl()) : rfq3aa9.ivfTYNl() == null) && this.eLbhX59K.equals(rfq3aa9.eLbhX59K()) && ((rfq3aa8 = this.zDWsfFRp) != null ? rfq3aa8.equals(rfq3aa9.aXYSYCVY()) : rfq3aa9.aXYSYCVY() == null) && this.ivfTYNl == rfq3aa9.zDWsfFRp()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        String str = this.aXYSYCVY;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003;
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
        return ((iHashCode2 ^ (rfq3aa8 != null ? rfq3aa8.hashCode() : 0)) * 1000003) ^ this.ivfTYNl;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8
    public String ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8
    public String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "Exception{type=" + this.eszJ2B0a + ", reason=" + this.aXYSYCVY + ", frames=" + this.eLbhX59K + ", causedBy=" + this.zDWsfFRp + ", overflowCount=" + this.ivfTYNl + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8
    public int zDWsfFRp() {
        return this.ivfTYNl;
    }

    public VI3TfJlk(String str, String str2, List list, ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 rfq3aa8, int i10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = list;
        this.zDWsfFRp = rfq3aa8;
        this.ivfTYNl = i10;
    }
}
