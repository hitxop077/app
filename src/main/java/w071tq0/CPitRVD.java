package w071tq0;

import android.media.metrics.LogSessionId;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CPitRVD {
    public static final CPitRVD aXYSYCVY;
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR aXYSYCVY = new MY3jR(LogSessionId.LOG_SESSION_ID_NONE);
        public final LogSessionId eszJ2B0a;

        public MY3jR(LogSessionId logSessionId) {
            this.eszJ2B0a = logSessionId;
        }
    }

    static {
        aXYSYCVY = t3jmd7k.YcaGN.eszJ2B0a < 31 ? new CPitRVD() : new CPitRVD(MY3jR.aXYSYCVY);
    }

    public CPitRVD() {
        this((MY3jR) null);
        t3jmd7k.MY3jR.osx7Pl0E(t3jmd7k.YcaGN.eszJ2B0a < 31);
    }

    public LogSessionId eszJ2B0a() {
        return ((MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.eszJ2B0a)).eszJ2B0a;
    }

    public CPitRVD(LogSessionId logSessionId) {
        this(new MY3jR(logSessionId));
    }

    public CPitRVD(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }
}
