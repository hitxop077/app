package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi extends Jg4Z0Io9 {
    public static JmXmcSi eszJ2B0a;

    public static synchronized JmXmcSi osx7Pl0E() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new JmXmcSi();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_vc_trace_sampling_rate";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.TraceSamplingRate";
    }

    public Double ivfTYNl() {
        return Double.valueOf(zDWsfFRp().doubleValue() / 1000.0d);
    }

    public Double zDWsfFRp() {
        return Double.valueOf(1.0d);
    }
}
