package p756z;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy extends ZKBAd.N1vNRFSd.LNd998w.MY3jR {
    public final List aXYSYCVY;
    public final int dUI84;
    public final List eLbhX59K;
    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst eszJ2B0a;
    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 ivfTYNl;
    public final List osx7Pl0E;
    public final Boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR {
        public List aXYSYCVY;
        public int dUI84;
        public List eLbhX59K;
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst eszJ2B0a;
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 ivfTYNl;
        public byte oZ7qYn;
        public List osx7Pl0E;
        public Boolean zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR aXYSYCVY(List list) {
            this.osx7Pl0E = list;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR dUI84(List list) {
            this.eLbhX59K = list;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR eLbhX59K(Boolean bool) {
            this.zDWsfFRp = bool;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR eszJ2B0a() {
            ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst aAnYcst;
            if (this.oZ7qYn == 1 && (aAnYcst = this.eszJ2B0a) != null) {
                return new VVpVRy(aAnYcst, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" execution");
            }
            if ((1 & this.oZ7qYn) == 0) {
                sb2.append(" uiOrientation");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR ivfTYNl(List list) {
            this.aXYSYCVY = list;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR oZ7qYn(int i10) {
            this.dUI84 = i10;
            this.oZ7qYn = (byte) (this.oZ7qYn | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR osx7Pl0E(ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst aAnYcst) {
            if (aAnYcst == null) {
                throw new NullPointerException("Null execution");
            }
            this.eszJ2B0a = aAnYcst;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR zDWsfFRp(ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 rfq3aa8) {
            this.ivfTYNl = rfq3aa8;
            return this;
        }

        public AAnYcst() {
        }

        public AAnYcst(ZKBAd.N1vNRFSd.LNd998w.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR.osx7Pl0E();
            this.aXYSYCVY = mY3jR.ivfTYNl();
            this.eLbhX59K = mY3jR.dUI84();
            this.zDWsfFRp = mY3jR.eLbhX59K();
            this.ivfTYNl = mY3jR.zDWsfFRp();
            this.osx7Pl0E = mY3jR.aXYSYCVY();
            this.dUI84 = mY3jR.oZ7qYn();
            this.oZ7qYn = (byte) 1;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR
    public List aXYSYCVY() {
        return this.osx7Pl0E;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR
    public List dUI84() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR
    public Boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        Boolean bool;
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 rfq3aa8;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.MY3jR) {
            ZKBAd.N1vNRFSd.LNd998w.MY3jR mY3jR = (ZKBAd.N1vNRFSd.LNd998w.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.osx7Pl0E()) && ((list = this.aXYSYCVY) != null ? list.equals(mY3jR.ivfTYNl()) : mY3jR.ivfTYNl() == null) && ((list2 = this.eLbhX59K) != null ? list2.equals(mY3jR.dUI84()) : mY3jR.dUI84() == null) && ((bool = this.zDWsfFRp) != null ? bool.equals(mY3jR.eLbhX59K()) : mY3jR.eLbhX59K() == null) && ((rfq3aa8 = this.ivfTYNl) != null ? rfq3aa8.equals(mY3jR.zDWsfFRp()) : mY3jR.zDWsfFRp() == null) && ((list3 = this.osx7Pl0E) != null ? list3.equals(mY3jR.aXYSYCVY()) : mY3jR.aXYSYCVY() == null) && this.dUI84 == mY3jR.oZ7qYn()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        List list = this.aXYSYCVY;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 ^ (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 1000003;
        List list3 = this.osx7Pl0E;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.dUI84;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR
    public List ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR
    public int oZ7qYn() {
        return this.dUI84;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR
    public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst osx7Pl0E() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR
    public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR rjljd6i() {
        return new AAnYcst(this);
    }

    public String toString() {
        return "Application{execution=" + this.eszJ2B0a + ", customAttributes=" + this.aXYSYCVY + ", internalKeys=" + this.eLbhX59K + ", background=" + this.zDWsfFRp + ", currentProcessDetails=" + this.ivfTYNl + ", appProcessDetails=" + this.osx7Pl0E + ", uiOrientation=" + this.dUI84 + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR
    public ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 zDWsfFRp() {
        return this.ivfTYNl;
    }

    public VVpVRy(ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst aAnYcst, List list, List list2, Boolean bool, ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 rfq3aa8, List list3, int i10) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = list;
        this.eLbhX59K = list2;
        this.zDWsfFRp = bool;
        this.ivfTYNl = rfq3aa8;
        this.osx7Pl0E = list3;
        this.dUI84 = i10;
    }
}
