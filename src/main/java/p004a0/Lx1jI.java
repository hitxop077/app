package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI extends Jg4Z0Io9 {
    public static Lx1jI eszJ2B0a;

    public static synchronized Lx1jI ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new Lx1jI();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_disabled_android_versions";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.SdkDisabledVersions";
    }

    public String zDWsfFRp() {
        return "";
    }
}
