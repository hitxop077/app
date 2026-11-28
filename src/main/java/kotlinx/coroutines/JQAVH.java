package kotlinx.coroutines;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class JQAVH {
    public static /* synthetic */ Object aXYSYCVY(CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return HicDZW.ivfTYNl(coroutineContext, function2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final Object eszJ2B0a(CoroutineContext coroutineContext, Function2 function2) {
        PNhZ1c pNhZ1cEszJ2B0a;
        CoroutineContext coroutineContextQLLw0g;
        Thread threadCurrentThread = Thread.currentThread();
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext.get(ContinuationInterceptor.INSTANCE);
        if (continuationInterceptor == null) {
            pNhZ1cEszJ2B0a = DuA2vx.eszJ2B0a.aXYSYCVY();
            coroutineContextQLLw0g = RNKsLmd.qLLw0g(OhhnIqrf.njNibPNp, coroutineContext.plus(pNhZ1cEszJ2B0a));
        } else {
            PNhZ1c pNhZ1c = continuationInterceptor instanceof PNhZ1c ? (PNhZ1c) continuationInterceptor : null;
            if (pNhZ1c == null) {
                pNhZ1cEszJ2B0a = DuA2vx.eszJ2B0a.eszJ2B0a();
            } else {
                PNhZ1c pNhZ1c2 = pNhZ1c.tV9jQB5() ? pNhZ1c : null;
                if (pNhZ1c2 == null) {
                    pNhZ1cEszJ2B0a = DuA2vx.eszJ2B0a.eszJ2B0a();
                } else {
                    pNhZ1cEszJ2B0a = pNhZ1c2;
                }
            }
            coroutineContextQLLw0g = RNKsLmd.qLLw0g(OhhnIqrf.njNibPNp, coroutineContext);
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5(coroutineContextQLLw0g, threadCurrentThread, pNhZ1cEszJ2B0a);
        w7Cnq5.wzitIAJ8(CWlPQz9u.DEFAULT, w7Cnq5, function2);
        return w7Cnq5.g6RGH0();
    }
}
