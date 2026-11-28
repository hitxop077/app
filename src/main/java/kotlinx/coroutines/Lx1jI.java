package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class Lx1jI {
    public static /* synthetic */ ZTkvew3 aXYSYCVY(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, CWlPQz9u cWlPQz9u, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            cWlPQz9u = CWlPQz9u.DEFAULT;
        }
        return HicDZW.eszJ2B0a(qLaNltKD, coroutineContext, cWlPQz9u, function2);
    }

    public static final IDClkQ0 eLbhX59K(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, CWlPQz9u cWlPQz9u, Function2 function2) {
        CoroutineContext coroutineContextQLLw0g = RNKsLmd.qLLw0g(qLaNltKD, coroutineContext);
        UhFXwfhx c7hy1o = cWlPQz9u.isLazy() ? new C7hy1o(coroutineContextQLLw0g, function2) : new UhFXwfhx(coroutineContextQLLw0g, true);
        c7hy1o.wzitIAJ8(cWlPQz9u, c7hy1o, function2);
        return c7hy1o;
    }

    public static final ZTkvew3 eszJ2B0a(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, CWlPQz9u cWlPQz9u, Function2 function2) {
        CoroutineContext coroutineContextQLLw0g = RNKsLmd.qLLw0g(qLaNltKD, coroutineContext);
        ZQB7k fOuNY = cWlPQz9u.isLazy() ? new FOuNY(coroutineContextQLLw0g, function2) : new ZQB7k(coroutineContextQLLw0g, true);
        fOuNY.wzitIAJ8(cWlPQz9u, fOuNY, function2);
        return fOuNY;
    }

    public static final Object ivfTYNl(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
        Object objBYzRfh;
        CoroutineContext context = continuation.get$context();
        CoroutineContext coroutineContextZPJpxWz = RNKsLmd.zPJpxWz(context, coroutineContext);
        FtzTzIH2.uTIfLNK0(coroutineContextZPJpxWz);
        if (coroutineContextZPJpxWz == context) {
            p257ib.AliKj1I aliKj1I = new p257ib.AliKj1I(coroutineContextZPJpxWz, continuation);
            objBYzRfh = p287jb.AAnYcst.zDWsfFRp(aliKj1I, aliKj1I, function2);
        } else {
            ContinuationInterceptor.Companion key = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.areEqual(coroutineContextZPJpxWz.get(key), context.get(key))) {
                S9Hj6Bxi s9Hj6Bxi = new S9Hj6Bxi(coroutineContextZPJpxWz, continuation);
                CoroutineContext context2 = s9Hj6Bxi.get$context();
                Object objRjljd6i = p257ib.UvR31Td.rjljd6i(context2, null);
                try {
                    Object objZDWsfFRp = p287jb.AAnYcst.zDWsfFRp(s9Hj6Bxi, s9Hj6Bxi, function2);
                    p257ib.UvR31Td.osx7Pl0E(context2, objRjljd6i);
                    objBYzRfh = objZDWsfFRp;
                } catch (Throwable th2) {
                    p257ib.UvR31Td.osx7Pl0E(context2, objRjljd6i);
                    throw th2;
                }
            } else {
                DrXCNOo9 drXCNOo9 = new DrXCNOo9(coroutineContextZPJpxWz, continuation);
                p287jb.MY3jR.zDWsfFRp(function2, drXCNOo9, drXCNOo9);
                objBYzRfh = drXCNOo9.bYzRfh();
            }
        }
        if (objBYzRfh == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objBYzRfh;
    }

    public static /* synthetic */ IDClkQ0 zDWsfFRp(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, CWlPQz9u cWlPQz9u, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            cWlPQz9u = CWlPQz9u.DEFAULT;
        }
        return HicDZW.eLbhX59K(qLaNltKD, coroutineContext, cWlPQz9u, function2);
    }
}
