package hd07qwtb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends U080F {
    public final String aXYSYCVY;
    public final qszy7qz.LNd998w eLbhX59K;
    public final VI3TfJlk eszJ2B0a;
    public final qszy7qz.RFQ3AA8 ivfTYNl;
    public final qszy7qz.GU39Hcg zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends U080F.MY3jR {
        public String aXYSYCVY;
        public qszy7qz.LNd998w eLbhX59K;
        public VI3TfJlk eszJ2B0a;
        public qszy7qz.RFQ3AA8 ivfTYNl;
        public qszy7qz.GU39Hcg zDWsfFRp;

        @Override // hd07qwtb.U080F.MY3jR
        public U080F.MY3jR aXYSYCVY(qszy7qz.RFQ3AA8 rfq3aa8) {
            if (rfq3aa8 == null) {
                throw new NullPointerException("Null encoding");
            }
            this.ivfTYNl = rfq3aa8;
            return this;
        }

        @Override // hd07qwtb.U080F.MY3jR
        public U080F.MY3jR eLbhX59K(qszy7qz.LNd998w lNd998w) {
            if (lNd998w == null) {
                throw new NullPointerException("Null event");
            }
            this.eLbhX59K = lNd998w;
            return this;
        }

        @Override // hd07qwtb.U080F.MY3jR
        public U080F eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " transportContext";
            }
            if (this.aXYSYCVY == null) {
                str = str + " transportName";
            }
            if (this.eLbhX59K == null) {
                str = str + " event";
            }
            if (this.zDWsfFRp == null) {
                str = str + " transformer";
            }
            if (this.ivfTYNl == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // hd07qwtb.U080F.MY3jR
        public U080F.MY3jR ivfTYNl(VI3TfJlk vI3TfJlk) {
            if (vI3TfJlk == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.eszJ2B0a = vI3TfJlk;
            return this;
        }

        @Override // hd07qwtb.U080F.MY3jR
        public U080F.MY3jR osx7Pl0E(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // hd07qwtb.U080F.MY3jR
        public U080F.MY3jR zDWsfFRp(qszy7qz.GU39Hcg gU39Hcg) {
            if (gU39Hcg == null) {
                throw new NullPointerException("Null transformer");
            }
            this.zDWsfFRp = gU39Hcg;
            return this;
        }
    }

    @Override // hd07qwtb.U080F
    public qszy7qz.RFQ3AA8 aXYSYCVY() {
        return this.ivfTYNl;
    }

    @Override // hd07qwtb.U080F
    public String dUI84() {
        return this.aXYSYCVY;
    }

    @Override // hd07qwtb.U080F
    public qszy7qz.LNd998w eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof U080F) {
            U080F u080f = (U080F) obj;
            if (this.eszJ2B0a.equals(u080f.osx7Pl0E()) && this.aXYSYCVY.equals(u080f.dUI84()) && this.eLbhX59K.equals(u080f.eLbhX59K()) && this.zDWsfFRp.equals(u080f.ivfTYNl()) && this.ivfTYNl.equals(u080f.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl.hashCode();
    }

    @Override // hd07qwtb.U080F
    public qszy7qz.GU39Hcg ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // hd07qwtb.U080F
    public VI3TfJlk osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.eszJ2B0a + ", transportName=" + this.aXYSYCVY + ", event=" + this.eLbhX59K + ", transformer=" + this.zDWsfFRp + ", encoding=" + this.ivfTYNl + "}";
    }

    public RFQ3AA8(VI3TfJlk vI3TfJlk, String str, qszy7qz.LNd998w lNd998w, qszy7qz.GU39Hcg gU39Hcg, qszy7qz.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = vI3TfJlk;
        this.aXYSYCVY = str;
        this.eLbhX59K = lNd998w;
        this.zDWsfFRp = gU39Hcg;
        this.ivfTYNl = rfq3aa8;
    }
}
