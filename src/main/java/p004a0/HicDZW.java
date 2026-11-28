package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends Jg4Z0Io9 {
    public static HicDZW eszJ2B0a;

    public static synchronized HicDZW osx7Pl0E() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new HicDZW();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_vc_network_request_sampling_rate";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.NetworkRequestSamplingRate";
    }

    public Double ivfTYNl() {
        return Double.valueOf(zDWsfFRp().doubleValue() / 1000.0d);
    }

    public Double zDWsfFRp() {
        return Double.valueOf(1.0d);
    }
}
