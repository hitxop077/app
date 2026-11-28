package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final String aXYSYCVY() {
        return Thread.currentThread().getName();
    }

    public static final int eLbhX59K(Object obj) {
        return System.identityHashCode(obj);
    }

    public static final long eszJ2B0a() {
        return Thread.currentThread().getId();
    }

    public static final void zDWsfFRp(SFMiYa sFMiYa, Function2 function2) {
        Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(sFMiYa, 1);
    }
}
