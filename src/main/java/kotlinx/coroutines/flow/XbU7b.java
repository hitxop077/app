package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class XbU7b extends kotlinx.coroutines.flow.internal.N1vNRFSd {
    public final Function2 zYD7SXW6;

    public /* synthetic */ XbU7b(Function2 function2, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i11 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? kotlinx.coroutines.channels.MY3jR.SUSPEND : mY3jR);
    }

    public static /* synthetic */ Object uYRSwDm(XbU7b xbU7b, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation continuation) {
        Object objInvoke = xbU7b.zYD7SXW6.invoke(jmXmcSi, continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public Object oZ7qYn(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation continuation) {
        return uYRSwDm(this, jmXmcSi, continuation);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public kotlinx.coroutines.flow.internal.N1vNRFSd rjljd6i(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return new XbU7b(this.zYD7SXW6, coroutineContext, i10, mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public String toString() {
        return "block[" + this.zYD7SXW6 + "] -> " + super.toString();
    }

    public XbU7b(Function2 function2, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        super(coroutineContext, i10, mY3jR);
        this.zYD7SXW6 = function2;
    }
}
