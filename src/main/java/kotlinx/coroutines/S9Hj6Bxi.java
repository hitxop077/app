package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class S9Hj6Bxi extends p257ib.AliKj1I {
    private volatile boolean threadLocalIsSet;
    public final ThreadLocal xINpNt2d;

    /* JADX WARN: Illegal instructions before constructor call */
    public S9Hj6Bxi(CoroutineContext coroutineContext, Continuation continuation) {
        KeEzd6Yp keEzd6Yp = KeEzd6Yp.njNibPNp;
        super(coroutineContext.get(keEzd6Yp) == null ? coroutineContext.plus(keEzd6Yp) : coroutineContext, continuation);
        this.xINpNt2d = new ThreadLocal();
        if (continuation.get$context().get(ContinuationInterceptor.INSTANCE) instanceof UjGBKKw) {
            return;
        }
        Object objRjljd6i = p257ib.UvR31Td.rjljd6i(coroutineContext, null);
        p257ib.UvR31Td.osx7Pl0E(coroutineContext, objRjljd6i);
        e0iijGfH(coroutineContext, objRjljd6i);
    }

    public final boolean bYzRfh() {
        boolean z10 = this.threadLocalIsSet && this.xINpNt2d.get() == null;
        this.xINpNt2d.remove();
        return !z10;
    }

    public final void e0iijGfH(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.xINpNt2d.set(TuplesKt.to(coroutineContext, obj));
    }

    public final void fDw2PHn() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.xINpNt2d.get();
            if (pair != null) {
                p257ib.UvR31Td.osx7Pl0E((CoroutineContext) pair.component1(), pair.component2());
            }
            this.xINpNt2d.remove();
        }
    }

    @Override // p257ib.AliKj1I
    public void g6RGH0() {
        fDw2PHn();
    }

    @Override // p257ib.AliKj1I, kotlinx.coroutines.MY3jR
    public void ixFdeR(Object obj) {
        fDw2PHn();
        Object objEszJ2B0a = GMtmhHQ.eszJ2B0a(obj, this.zYD7SXW6);
        Continuation continuation = this.zYD7SXW6;
        CoroutineContext context = continuation.get$context();
        Object objRjljd6i = p257ib.UvR31Td.rjljd6i(context, null);
        S9Hj6Bxi s9Hj6BxiUTIfLNK0 = objRjljd6i != p257ib.UvR31Td.eszJ2B0a ? RNKsLmd.uTIfLNK0(continuation, context, objRjljd6i) : null;
        try {
            this.zYD7SXW6.resumeWith(objEszJ2B0a);
            Unit unit = Unit.INSTANCE;
        } finally {
            if (s9Hj6BxiUTIfLNK0 == null || s9Hj6BxiUTIfLNK0.bYzRfh()) {
                p257ib.UvR31Td.osx7Pl0E(context, objRjljd6i);
            }
        }
    }
}
