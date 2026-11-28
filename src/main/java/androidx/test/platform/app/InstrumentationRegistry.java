package androidx.test.platform.app;

import android.app.Instrumentation;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class InstrumentationRegistry {
    public static final AtomicReference eszJ2B0a = new AtomicReference(null);
    public static final AtomicReference aXYSYCVY = new AtomicReference(null);

    public static Instrumentation eszJ2B0a() {
        Instrumentation instrumentation = (Instrumentation) eszJ2B0a.get();
        if (instrumentation != null) {
            return instrumentation;
        }
        throw new IllegalStateException("No instrumentation registered! Must run under a registering instrumentation.");
    }
}
