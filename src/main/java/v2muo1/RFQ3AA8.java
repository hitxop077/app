package v2muo1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public final LNd998w aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final v2muo1.MY3jR eszJ2B0a;
    public final int zDWsfFRp;

    public RFQ3AA8(v2muo1.MY3jR mY3jR, LNd998w lNd998w, AAnYcst aAnYcst, int i10) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = i10;
    }

    public v2muo1.MY3jR aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public AAnYcst eLbhX59K() {
        return this.eLbhX59K;
    }

    public int eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public LNd998w zDWsfFRp() {
        return this.aXYSYCVY;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public LNd998w aXYSYCVY;
        public AAnYcst eLbhX59K;
        public v2muo1.MY3jR eszJ2B0a;
        public int zDWsfFRp;

        public MY3jR() {
            this.eszJ2B0a = v2muo1.MY3jR.eLbhX59K;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
            this.zDWsfFRp = 0;
        }

        public static MY3jR aXYSYCVY(RFQ3AA8 rfq3aa8) {
            return new MY3jR(rfq3aa8);
        }

        public MY3jR eLbhX59K(int i10) {
            this.zDWsfFRp = i10;
            return this;
        }

        public RFQ3AA8 eszJ2B0a() {
            return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        public MY3jR ivfTYNl(AAnYcst aAnYcst) {
            this.eLbhX59K = aAnYcst;
            return this;
        }

        public MY3jR osx7Pl0E(LNd998w lNd998w) {
            this.aXYSYCVY = lNd998w;
            return this;
        }

        public MY3jR zDWsfFRp(v2muo1.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
            return this;
        }

        public MY3jR(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = v2muo1.MY3jR.eLbhX59K;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
            this.zDWsfFRp = 0;
            this.eszJ2B0a = rfq3aa8.aXYSYCVY();
            this.aXYSYCVY = rfq3aa8.zDWsfFRp();
            this.eLbhX59K = rfq3aa8.eLbhX59K();
            this.zDWsfFRp = rfq3aa8.eszJ2B0a();
        }
    }
}
