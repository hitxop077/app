package coil3.network.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public Object aXYSYCVY = LNd998w.eszJ2B0a;
    public Function1 eszJ2B0a;

    public AAnYcst(Function1 function1) {
        this.eszJ2B0a = function1;
    }

    public final Object eszJ2B0a(Object obj) {
        Object objInvoke;
        Object obj2 = this.aXYSYCVY;
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        if (obj2 != lNd998w) {
            return obj2;
        }
        synchronized (this) {
            objInvoke = this.aXYSYCVY;
            if (objInvoke == lNd998w) {
                Function1 function1 = this.eszJ2B0a;
                Intrinsics.checkNotNull(function1);
                objInvoke = function1.invoke(obj);
                this.aXYSYCVY = objInvoke;
                this.eszJ2B0a = null;
            }
        }
        return objInvoke;
    }
}
