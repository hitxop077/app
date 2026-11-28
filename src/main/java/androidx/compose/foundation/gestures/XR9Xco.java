package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ZQB7k;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface XR9Xco {
    static /* synthetic */ Object eszJ2B0a(XR9Xco xR9Xco, ZQB7k zQB7k, Function2 function2, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drag");
        }
        if ((i10 & 1) != 0) {
            zQB7k = ZQB7k.Default;
        }
        return xR9Xco.aXYSYCVY(zQB7k, function2, continuation);
    }

    Object aXYSYCVY(ZQB7k zQB7k, Function2 function2, Continuation continuation);
}
