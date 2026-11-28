package p756z;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst {
    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 aXYSYCVY;
    public final ZKBAd.MY3jR eLbhX59K;
    public final List eszJ2B0a;
    public final List ivfTYNl;
    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst {
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 aXYSYCVY;
        public ZKBAd.MY3jR eLbhX59K;
        public List eszJ2B0a;
        public List ivfTYNl;
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst aXYSYCVY(ZKBAd.MY3jR mY3jR) {
            this.eLbhX59K = mY3jR;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst eLbhX59K(List list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.ivfTYNl = list;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst eszJ2B0a() {
            List list;
            ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w abstractC2376LNd998w = this.zDWsfFRp;
            if (abstractC2376LNd998w != null && (list = this.ivfTYNl) != null) {
                return new SFMiYa(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, abstractC2376LNd998w, list);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.zDWsfFRp == null) {
                sb2.append(" signal");
            }
            if (this.ivfTYNl == null) {
                sb2.append(" binaries");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst ivfTYNl(ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w abstractC2376LNd998w) {
            if (abstractC2376LNd998w == null) {
                throw new NullPointerException("Null signal");
            }
            this.zDWsfFRp = abstractC2376LNd998w;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst osx7Pl0E(List list) {
            this.eszJ2B0a = list;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst zDWsfFRp(ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY = rfq3aa8;
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst
    public ZKBAd.MY3jR aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst
    public List eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst) {
            ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst aAnYcst = (ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst) obj;
            List list = this.eszJ2B0a;
            if (list != null ? list.equals(aAnYcst.osx7Pl0E()) : aAnYcst.osx7Pl0E() == null) {
                ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
                if (rfq3aa8 != null ? rfq3aa8.equals(aAnYcst.zDWsfFRp()) : aAnYcst.zDWsfFRp() == null) {
                    ZKBAd.MY3jR mY3jR = this.eLbhX59K;
                    if (mY3jR != null ? mY3jR.equals(aAnYcst.aXYSYCVY()) : aAnYcst.aXYSYCVY() == null) {
                        if (this.zDWsfFRp.equals(aAnYcst.ivfTYNl()) && this.ivfTYNl.equals(aAnYcst.eLbhX59K())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        List list = this.eszJ2B0a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode ^ (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 1000003;
        ZKBAd.MY3jR mY3jR = this.eLbhX59K;
        return ((((iHashCode2 ^ (mY3jR != null ? mY3jR.hashCode() : 0)) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl.hashCode();
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst
    public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst
    public List osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "Execution{threads=" + this.eszJ2B0a + ", exception=" + this.aXYSYCVY + ", appExitInfo=" + this.eLbhX59K + ", signal=" + this.zDWsfFRp + ", binaries=" + this.ivfTYNl + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst
    public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public SFMiYa(List list, ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 rfq3aa8, ZKBAd.MY3jR mY3jR, ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w abstractC2376LNd998w, List list2) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = abstractC2376LNd998w;
        this.ivfTYNl = list2;
    }
}
