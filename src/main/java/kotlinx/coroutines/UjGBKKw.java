package kotlinx.coroutines;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.AbstractCoroutineContextKey;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class UjGBKKw extends AbstractCoroutineContextElement implements ContinuationInterceptor {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractCoroutineContextKey {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final UjGBKKw aXYSYCVY(CoroutineContext.Element element) {
            if (element instanceof UjGBKKw) {
                return (UjGBKKw) element;
            }
            return null;
        }

        public MY3jR() {
            super(ContinuationInterceptor.INSTANCE, new Function1() { // from class: kotlinx.coroutines.I1KGSb0S
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UjGBKKw.MY3jR.aXYSYCVY((CoroutineContext.Element) obj);
                }
            });
        }
    }

    public UjGBKKw() {
        super(ContinuationInterceptor.INSTANCE);
    }

    public static /* synthetic */ UjGBKKw gbFHS2(UjGBKKw ujGBKKw, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return ujGBKKw.zlPyDfl(i10, str);
    }

    public /* synthetic */ UjGBKKw gA0EO(int i10) {
        return zlPyDfl(i10, null);
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return ContinuationInterceptor.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.ContinuationInterceptor
    public final Continuation interceptContinuation(Continuation continuation) {
        return new p257ib.HicDZW(this, continuation);
    }

    public abstract void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable);

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return ContinuationInterceptor.DefaultImpls.minusKey(this, key);
    }

    public boolean n84TFkA9(CoroutineContext coroutineContext) {
        return true;
    }

    public void oyaOvpOs(CoroutineContext coroutineContext, Runnable runnable) {
        p257ib.JQAVH.eLbhX59K(this, coroutineContext, runnable);
    }

    @Override // kotlin.coroutines.ContinuationInterceptor
    public final void releaseInterceptedContinuation(Continuation continuation) {
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((p257ib.HicDZW) continuation).rJCQt16();
    }

    public String toString() {
        return FsJiNjAN.eszJ2B0a(this) + '@' + FsJiNjAN.aXYSYCVY(this);
    }

    public UjGBKKw zlPyDfl(int i10, String str) {
        p257ib.SFMiYa.eszJ2B0a(i10);
        return new p257ib.VVpVRy(this, i10, str);
    }
}
