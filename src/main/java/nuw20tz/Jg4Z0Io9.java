package nuw20tz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Jg4Z0Io9 {

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class MY3jR {
        public static MY3jR aXYSYCVY(int i10, Throwable th2) {
            return new XbU7b(i10, th2);
        }

        public static MY3jR eszJ2B0a(int i10) {
            return aXYSYCVY(i10, null);
        }

        public abstract Throwable eLbhX59K();

        public abstract int zDWsfFRp();
    }

    public static Jg4Z0Io9 aXYSYCVY(AAnYcst aAnYcst, MY3jR mY3jR) {
        return new N1vNRFSd(aAnYcst, mY3jR);
    }

    public static Jg4Z0Io9 eszJ2B0a(AAnYcst aAnYcst) {
        return aXYSYCVY(aAnYcst, null);
    }

    public abstract MY3jR eLbhX59K();

    public abstract AAnYcst zDWsfFRp();
}
