package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public final Executor aXYSYCVY;
    public final JQAVH.XbU7b eLbhX59K;
    public final Executor eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static Executor ivfTYNl;
        public static final Object zDWsfFRp = new Object();
        public Executor aXYSYCVY;
        public final JQAVH.XbU7b eLbhX59K;
        public Executor eszJ2B0a;

        public MY3jR(JQAVH.XbU7b xbU7b) {
            this.eLbhX59K = xbU7b;
        }

        public MY3jR aXYSYCVY(Executor executor) {
            this.aXYSYCVY = executor;
            return this;
        }

        public MY3jR eLbhX59K(Executor executor) {
            this.eszJ2B0a = executor;
            return this;
        }

        public RFQ3AA8 eszJ2B0a() {
            if (this.aXYSYCVY == null) {
                synchronized (zDWsfFRp) {
                    try {
                        if (ivfTYNl == null) {
                            ivfTYNl = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.aXYSYCVY = ivfTYNl;
            }
            return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }
    }

    public RFQ3AA8(Executor executor, Executor executor2, JQAVH.XbU7b xbU7b) {
        this.eszJ2B0a = executor;
        this.aXYSYCVY = executor2;
        this.eLbhX59K = xbU7b;
    }

    public JQAVH.XbU7b aXYSYCVY() {
        return this.eLbhX59K;
    }

    public Executor eLbhX59K() {
        return this.eszJ2B0a;
    }

    public Executor eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
