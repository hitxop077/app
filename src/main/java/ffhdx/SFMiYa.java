package ffhdx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa {
    public int aXYSYCVY;
    public RFQ3AA8 eszJ2B0a;
    public static final SFMiYa eLbhX59K = new AAnYcst().osx7Pl0E().eLbhX59K();
    public static final SFMiYa zDWsfFRp = new AAnYcst().ivfTYNl().eLbhX59K();
    public static final SFMiYa ivfTYNl = new AAnYcst().zDWsfFRp().eLbhX59K();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public int aXYSYCVY;
        public RFQ3AA8 eszJ2B0a;

        public SFMiYa eLbhX59K() {
            return new SFMiYa(this);
        }

        public AAnYcst ivfTYNl() {
            this.eszJ2B0a = RFQ3AA8.CACHE_AUTO;
            return this;
        }

        public AAnYcst osx7Pl0E() {
            this.eszJ2B0a = RFQ3AA8.CACHE_NONE;
            return this;
        }

        public AAnYcst zDWsfFRp() {
            this.eszJ2B0a = RFQ3AA8.CACHE_ALL;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        CACHE_NONE,
        CACHE_LIMITED,
        CACHE_AUTO,
        CACHE_ALL
    }

    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean eLbhX59K() {
        return this.eszJ2B0a == RFQ3AA8.CACHE_NONE;
    }

    public boolean eszJ2B0a() {
        return this.eszJ2B0a == RFQ3AA8.CACHE_ALL;
    }

    public SFMiYa(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst.eszJ2B0a;
        this.aXYSYCVY = aAnYcst.aXYSYCVY;
    }
}
