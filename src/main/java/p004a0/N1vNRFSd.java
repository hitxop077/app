package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd extends Jg4Z0Io9 {
    public static N1vNRFSd eszJ2B0a;

    public static synchronized N1vNRFSd ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new N1vNRFSd();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String aXYSYCVY() {
        return "fragment_sampling_percentage";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_vc_fragment_sampling_rate";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.FragmentSamplingRate";
    }

    public Double zDWsfFRp() {
        return Double.valueOf(0.0d);
    }
}
