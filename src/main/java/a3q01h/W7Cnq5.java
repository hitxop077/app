package a3q01h;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public static W7Cnq5 eszJ2B0a() {
        return new AAnYcst(MY3jR.FATAL_ERROR, -1L);
    }

    public static W7Cnq5 ivfTYNl(long j10) {
        return new AAnYcst(MY3jR.OK, j10);
    }

    public static W7Cnq5 osx7Pl0E() {
        return new AAnYcst(MY3jR.TRANSIENT_ERROR, -1L);
    }

    public static W7Cnq5 zDWsfFRp() {
        return new AAnYcst(MY3jR.INVALID_PAYLOAD, -1L);
    }

    public abstract long aXYSYCVY();

    public abstract MY3jR eLbhX59K();
}
