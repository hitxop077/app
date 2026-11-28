package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F extends Jg4Z0Io9 {
    public static U080F eszJ2B0a;

    public static synchronized U080F ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new U080F();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String aXYSYCVY() {
        return "sessions_max_length_minutes";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_session_max_duration_min";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.SessionsMaxDurationMinutes";
    }

    public Long zDWsfFRp() {
        return 240L;
    }
}
