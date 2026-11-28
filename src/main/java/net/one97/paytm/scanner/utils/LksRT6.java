package net.one97.paytm.scanner.utils;

import com.google.firebase.perf.metrics.Trace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LksRT6 {
    public static final LksRT6 eszJ2B0a = new LksRT6();
    public static final String aXYSYCVY = LksRT6.class.getName();
    public static volatile ConcurrentHashMap eLbhX59K = new ConcurrentHashMap();

    public final synchronized void aXYSYCVY(String key) {
        try {
            Intrinsics.checkNotNullParameter(key, "key");
            if (eLbhX59K.containsKey(key)) {
                Trace trace = (Trace) eLbhX59K.get(key);
                if (trace != null) {
                    trace.stop();
                }
                eLbhX59K.remove(key);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!eLbhX59K.containsKey(key)) {
            Trace traceIvfTYNl = Y.N1vNRFSd.eLbhX59K().ivfTYNl(key);
            Intrinsics.checkNotNullExpressionValue(traceIvfTYNl, "newTrace(...)");
            traceIvfTYNl.start();
            eLbhX59K.put(key, traceIvfTYNl);
        }
    }
}
