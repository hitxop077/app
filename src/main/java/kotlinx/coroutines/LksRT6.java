package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LksRT6 extends GJpNs6 implements H8UuVVi {
    public LksRT6(IDClkQ0 iDClkQ0) {
        super(true);
        ax4dV(iDClkQ0);
    }

    @Override // kotlinx.coroutines.GJpNs6
    public boolean cn2fu() {
        return true;
    }

    @Override // kotlinx.coroutines.H8UuVVi
    public boolean eszJ2B0a(Throwable th2) {
        return aB0u11(new AliKj1I(th2, false, 2, null));
    }

    @Override // kotlinx.coroutines.ZTkvew3
    public kotlinx.coroutines.selects.W7Cnq5 f4bPf() {
        kotlinx.coroutines.selects.W7Cnq5 w7Cnq5SupclA = supclA();
        Intrinsics.checkNotNull(w7Cnq5SupclA, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.CompletableDeferredImpl>");
        return w7Cnq5SupclA;
    }

    @Override // kotlinx.coroutines.ZTkvew3
    public Object oZ7qYn() {
        return baBvqf();
    }

    @Override // kotlinx.coroutines.ZTkvew3
    public Object rjljd6i(Continuation continuation) throws Throwable {
        Object objSVizei = sVizei(continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objSVizei;
    }

    @Override // kotlinx.coroutines.H8UuVVi
    public boolean uYRSwDm(Object obj) {
        return aB0u11(obj);
    }
}
