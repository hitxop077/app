package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.GJpNs6;
import kotlinx.coroutines.PI2oT3rO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class GU39Hcg extends kotlinx.coroutines.MY3jR implements W7Cnq5 {
    public final W7Cnq5 zYD7SXW6;

    public GU39Hcg(CoroutineContext coroutineContext, W7Cnq5 w7Cnq5, boolean z10, boolean z11) {
        super(coroutineContext, z10, z11);
        this.zYD7SXW6 = w7Cnq5;
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public void aXYSYCVY(Function1 function1) {
        this.zYD7SXW6.aXYSYCVY(function1);
    }

    public final W7Cnq5 bYzRfh() {
        return this.zYD7SXW6;
    }

    @Override // kotlinx.coroutines.GJpNs6
    public void bzHsCEa(Throwable th2) {
        CancellationException cancellationExceptionSxIF4R1 = GJpNs6.sxIF4R1(this, th2, null, 1, null);
        this.zYD7SXW6.dUI84(cancellationExceptionSxIF4R1);
        hOK23P5(cancellationExceptionSxIF4R1);
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public boolean c1pvtY(Throwable th2) {
        return this.zYD7SXW6.c1pvtY(th2);
    }

    @Override // kotlinx.coroutines.GJpNs6, kotlinx.coroutines.IDClkQ0
    public final void dUI84(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new PI2oT3rO(wZvYQ(), null, this);
        }
        bzHsCEa(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public Object eLbhX59K(Object obj) {
        return this.zYD7SXW6.eLbhX59K(obj);
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public boolean isEmpty() {
        return this.zYD7SXW6.isEmpty();
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public HicDZW iterator() {
        return this.zYD7SXW6.iterator();
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public Object mTWLV() {
        return this.zYD7SXW6.mTWLV();
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public boolean n84TFkA9() {
        return this.zYD7SXW6.n84TFkA9();
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public Object nyeBEo(Object obj, Continuation continuation) {
        return this.zYD7SXW6.nyeBEo(obj, continuation);
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public Object rJCQt16(Continuation continuation) {
        Object objRJCQt16 = this.zYD7SXW6.rJCQt16(continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objRJCQt16;
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public Object sMxPLer(Continuation continuation) {
        return this.zYD7SXW6.sMxPLer(continuation);
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public kotlinx.coroutines.selects.W7Cnq5 zDWsfFRp() {
        return this.zYD7SXW6.zDWsfFRp();
    }

    public final W7Cnq5 g6RGH0() {
        return this;
    }
}
