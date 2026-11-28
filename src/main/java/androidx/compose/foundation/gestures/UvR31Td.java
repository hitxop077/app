package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ZQB7k;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface UvR31Td {
    static /* synthetic */ Object zDWsfFRp(UvR31Td uvR31Td, ZQB7k zQB7k, Function2 function2, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scroll");
        }
        if ((i10 & 1) != 0) {
            zQB7k = ZQB7k.Default;
        }
        return uvR31Td.osx7Pl0E(zQB7k, function2, continuation);
    }

    default boolean aXYSYCVY() {
        return true;
    }

    float eLbhX59K(float f10);

    boolean eszJ2B0a();

    default boolean ivfTYNl() {
        return true;
    }

    Object osx7Pl0E(ZQB7k zQB7k, Function2 function2, Continuation continuation);
}
