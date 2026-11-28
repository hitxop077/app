package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy extends Jg4Z0Io9 {
    public static VVpVRy eszJ2B0a;

    public static synchronized VVpVRy ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new VVpVRy();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String aXYSYCVY() {
        return "sessions_cpu_capture_frequency_bg_ms";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_session_gauge_cpu_capture_frequency_bg_ms";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
    }

    public Long zDWsfFRp() {
        return 0L;
    }
}
