package p257ib;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlinx.coroutines.GMtmhHQ;
import kotlinx.coroutines.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AliKj1I extends MY3jR implements CoroutineStackFrame {
    public final Continuation zYD7SXW6;

    public AliKj1I(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, true, true);
        this.zYD7SXW6 = continuation;
    }

    @Override // kotlinx.coroutines.GJpNs6
    public void fIz14cTt(Object obj) {
        JQAVH.aXYSYCVY(IntrinsicsKt.intercepted(this.zYD7SXW6), GMtmhHQ.eszJ2B0a(obj, this.zYD7SXW6));
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.zYD7SXW6;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.MY3jR
    public void ixFdeR(Object obj) {
        Continuation continuation = this.zYD7SXW6;
        continuation.resumeWith(GMtmhHQ.eszJ2B0a(obj, continuation));
    }

    @Override // kotlinx.coroutines.GJpNs6
    public final boolean k1RnCK1W() {
        return true;
    }

    public void g6RGH0() {
    }
}
