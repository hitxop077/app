package T;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public abstract MY3jR aXYSYCVY(AAnYcst aAnYcst);

        public abstract MY3jR eLbhX59K(String str);

        public abstract XbU7b eszJ2B0a();

        public abstract MY3jR zDWsfFRp(long j10);
    }

    public static MY3jR eszJ2B0a() {
        return new T.AAnYcst.C0185AAnYcst().zDWsfFRp(0L);
    }

    public abstract AAnYcst aXYSYCVY();

    public abstract String eLbhX59K();

    public abstract long zDWsfFRp();
}
