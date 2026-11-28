package rw06e;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.MHwrO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final long aXYSYCVY() {
        return Thread.currentThread().getId();
    }

    public static final CoroutineContext.Element eszJ2B0a(ThreadLocal threadLocal, Object obj) {
        Intrinsics.checkNotNullParameter(threadLocal, "<this>");
        return MHwrO.eszJ2B0a(threadLocal, obj);
    }
}
