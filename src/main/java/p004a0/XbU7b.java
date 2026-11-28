package p004a0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends Jg4Z0Io9 {
    public static final Map aXYSYCVY = Collections.unmodifiableMap(new MY3jR());
    public static XbU7b eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends HashMap {
        public MY3jR() {
            put(461L, "FIREPERF_AUTOPUSH");
            put(462L, "FIREPERF");
            put(675L, "FIREPERF_INTERNAL_LOW");
            put(676L, "FIREPERF_INTERNAL_HIGH");
        }
    }

    public static boolean dUI84(long j10) {
        return aXYSYCVY.containsKey(Long.valueOf(j10));
    }

    public static synchronized XbU7b ivfTYNl() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new XbU7b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    public static String osx7Pl0E(long j10) {
        return (String) aXYSYCVY.get(Long.valueOf(j10));
    }

    @Override // p004a0.Jg4Z0Io9
    public String eLbhX59K() {
        return "fpr_log_source";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "com.google.firebase.perf.LogSourceName";
    }

    public String zDWsfFRp() {
        return Y.MY3jR.eLbhX59K;
    }
}
