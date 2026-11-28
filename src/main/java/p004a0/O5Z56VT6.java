package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 extends Jg4Z0Io9 {
    public static O5Z56VT6 eszJ2B0a;

    public static synchronized O5Z56VT6 ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new O5Z56VT6();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_rl_trace_event_count_bg";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.TraceEventCountBackground";
    }

    public Long zDWsfFRp() {
        return 30L;
    }
}
