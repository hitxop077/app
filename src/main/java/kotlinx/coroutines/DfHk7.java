package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class DfHk7 {
    public static final Object eszJ2B0a(Continuation continuation) {
        Object coroutine_suspended;
        CoroutineContext context = continuation.get$context();
        FtzTzIH2.uTIfLNK0(context);
        Continuation continuationIntercepted = IntrinsicsKt.intercepted(continuation);
        p257ib.HicDZW hicDZW = continuationIntercepted instanceof p257ib.HicDZW ? (p257ib.HicDZW) continuationIntercepted : null;
        if (hicDZW == null) {
            coroutine_suspended = Unit.INSTANCE;
        } else {
            if (p257ib.JQAVH.zDWsfFRp(hicDZW.zYD7SXW6, context)) {
                hicDZW.qLLw0g(context, Unit.INSTANCE);
            } else {
                JnxaAci jnxaAci = new JnxaAci();
                CoroutineContext coroutineContextPlus = context.plus(jnxaAci);
                Unit unit = Unit.INSTANCE;
                hicDZW.qLLw0g(coroutineContextPlus, unit);
                coroutine_suspended = (!jnxaAci.njNibPNp || p257ib.JQAVH.ivfTYNl(hicDZW)) ? IntrinsicsKt.getCOROUTINE_SUSPENDED() : unit;
            }
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }
}
