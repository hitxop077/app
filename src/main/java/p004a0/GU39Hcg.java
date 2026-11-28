package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends Jg4Z0Io9 {
    public static GU39Hcg eszJ2B0a;

    public static synchronized GU39Hcg ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new GU39Hcg();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_rl_network_event_count_fg";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.NetworkEventCountForeground";
    }

    public Long zDWsfFRp() {
        return 700L;
    }
}
