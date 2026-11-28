package p669w;

import E.JQAVH;
import java.util.concurrent.atomic.AtomicBoolean;
import p579t.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ItX6BnZf implements Thread.UncaughtExceptionHandler {
    public final JQAVH aXYSYCVY;
    public final Thread.UncaughtExceptionHandler eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final AtomicBoolean ivfTYNl = new AtomicBoolean(false);
    public final p579t.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(JQAVH jqavh, Thread thread, Throwable th2);
    }

    public ItX6BnZf(MY3jR mY3jR, JQAVH jqavh, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, p579t.MY3jR mY3jR2) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = uncaughtExceptionHandler;
        this.zDWsfFRp = mY3jR2;
    }

    public final boolean aXYSYCVY(Thread thread, Throwable th2) {
        if (thread == null) {
            W7Cnq5.osx7Pl0E().zDWsfFRp("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th2 == null) {
            W7Cnq5.osx7Pl0E().zDWsfFRp("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.zDWsfFRp.aXYSYCVY()) {
            return true;
        }
        W7Cnq5.osx7Pl0E().aXYSYCVY("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    public boolean eszJ2B0a() {
        return this.ivfTYNl.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        this.ivfTYNl.set(true);
        try {
            if (aXYSYCVY(thread, th2)) {
                this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, thread, th2);
            } else {
                W7Cnq5.osx7Pl0E().aXYSYCVY("Uncaught exception will not be recorded by Crashlytics.");
            }
        } catch (Exception e10) {
            W7Cnq5.osx7Pl0E().ivfTYNl("An error occurred in the uncaught exception handler", e10);
        } finally {
            if (this.eLbhX59K != null) {
                W7Cnq5.osx7Pl0E().aXYSYCVY("Completed exception processing. Invoking default exception handler.");
                this.eLbhX59K.uncaughtException(thread, th2);
            } else {
                W7Cnq5.osx7Pl0E().aXYSYCVY("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.ivfTYNl.set(false);
        }
    }
}
