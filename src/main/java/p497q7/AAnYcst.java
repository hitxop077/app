package p497q7;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final ConcurrentHashMap aXYSYCVY = new ConcurrentHashMap();
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(String appLockRequestId, Function1 callback) {
        Intrinsics.checkNotNullParameter(appLockRequestId, "appLockRequestId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        aXYSYCVY.put(appLockRequestId, callback);
    }

    public final void eszJ2B0a(String appLockRequestId, boolean z10) {
        Intrinsics.checkNotNullParameter(appLockRequestId, "appLockRequestId");
        Function1 function1 = (Function1) aXYSYCVY.remove(appLockRequestId);
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
    }
}
