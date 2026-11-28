package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends Jg4Z0Io9 {
    public static Bv3FS eszJ2B0a;

    public static synchronized Bv3FS ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new Bv3FS();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_enabled";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.SdkEnabled";
    }

    public Boolean zDWsfFRp() {
        return Boolean.TRUE;
    }
}
