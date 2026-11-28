package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends Jg4Z0Io9 {
    public static LNd998w eszJ2B0a;

    public static synchronized LNd998w ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new LNd998w();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String aXYSYCVY() {
        return "experiment_app_start_ttid";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_experiment_app_start_ttid";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.ExperimentTTID";
    }

    public Boolean zDWsfFRp() {
        return Boolean.FALSE;
    }
}
