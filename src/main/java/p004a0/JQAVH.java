package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH extends Jg4Z0Io9 {
    public static JQAVH eszJ2B0a;

    public static synchronized JQAVH ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new JQAVH();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_rl_time_limit_sec";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.TimeLimitSec";
    }

    public Long zDWsfFRp() {
        return 600L;
    }
}
