package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r extends Jg4Z0Io9 {
    public static AXWzg4r eszJ2B0a;

    public static synchronized AXWzg4r ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new AXWzg4r();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_rl_trace_event_count_fg";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.TraceEventCountForeground";
    }

    public Long zDWsfFRp() {
        return 300L;
    }
}
