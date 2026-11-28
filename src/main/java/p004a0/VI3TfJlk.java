package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends Jg4Z0Io9 {
    public static VI3TfJlk eszJ2B0a;

    public static synchronized VI3TfJlk ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new VI3TfJlk();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String aXYSYCVY() {
        return "sessions_memory_capture_frequency_bg_ms";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_session_gauge_memory_capture_frequency_bg_ms";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs";
    }

    public Long zDWsfFRp() {
        return 0L;
    }
}
