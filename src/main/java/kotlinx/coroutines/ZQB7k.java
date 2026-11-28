package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ZQB7k extends MY3jR implements ZTkvew3 {
    public ZQB7k(CoroutineContext coroutineContext, boolean z10) {
        super(coroutineContext, true, z10);
    }

    public static /* synthetic */ Object g6RGH0(ZQB7k zQB7k, Continuation continuation) throws Throwable {
        Object objSVizei = zQB7k.sVizei(continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objSVizei;
    }

    @Override // kotlinx.coroutines.ZTkvew3
    public kotlinx.coroutines.selects.W7Cnq5 f4bPf() {
        kotlinx.coroutines.selects.W7Cnq5 w7Cnq5SupclA = supclA();
        Intrinsics.checkNotNull(w7Cnq5SupclA, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.DeferredCoroutine>");
        return w7Cnq5SupclA;
    }

    @Override // kotlinx.coroutines.ZTkvew3
    public Object oZ7qYn() {
        return baBvqf();
    }

    @Override // kotlinx.coroutines.ZTkvew3
    public Object rjljd6i(Continuation continuation) {
        return g6RGH0(this, continuation);
    }
}
