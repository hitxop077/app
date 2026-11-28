package p071c7;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public Object eszJ2B0a;

    public final Object aXYSYCVY(Function0 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        Object obj = this.eszJ2B0a;
        if (obj != null) {
            return obj;
        }
        Object objInvoke = compute.invoke();
        this.eszJ2B0a = objInvoke;
        return objInvoke;
    }

    public final Object eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
