package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import p257ib.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {
    public static final Object aXYSYCVY(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation) {
        Object objRjljd6i = UvR31Td.rjljd6i(coroutineContext, obj2);
        try {
            PGzD6265 pGzD6265 = new PGzD6265(continuation, coroutineContext);
            Object objWrapWithContinuationImpl = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function2, obj, pGzD6265) : ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(obj, pGzD6265);
            UvR31Td.osx7Pl0E(coroutineContext, objRjljd6i);
            if (objWrapWithContinuationImpl == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objWrapWithContinuationImpl;
        } catch (Throwable th2) {
            UvR31Td.osx7Pl0E(coroutineContext, objRjljd6i);
            throw th2;
        }
    }

    public static /* synthetic */ Object eLbhX59K(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = UvR31Td.dUI84(coroutineContext);
        }
        return aXYSYCVY(coroutineContext, obj, obj2, function2, continuation);
    }

    public static final kotlinx.coroutines.flow.JQAVH zDWsfFRp(kotlinx.coroutines.flow.JQAVH jqavh, CoroutineContext coroutineContext) {
        return ((jqavh instanceof IMpOqqn) || (jqavh instanceof AXWzg4r)) ? jqavh : new ItX6BnZf(jqavh, coroutineContext);
    }
}
