package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class B7egvu extends p318kb.GU39Hcg {
    public int gmzPK;

    public B7egvu(int i10) {
        this.gmzPK = i10;
    }

    public abstract Continuation aXYSYCVY();

    public final void dUI84(Throwable th2) {
        UvR31Td.eszJ2B0a(aXYSYCVY().get$context(), new BgOcqi("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    public Throwable eLbhX59K(Object obj) {
        AliKj1I aliKj1I = obj instanceof AliKj1I ? (AliKj1I) obj : null;
        if (aliKj1I != null) {
            return aliKj1I.eszJ2B0a;
        }
        return null;
    }

    public abstract Object oZ7qYn();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation continuationAXYSYCVY = aXYSYCVY();
            Intrinsics.checkNotNull(continuationAXYSYCVY, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            p257ib.HicDZW hicDZW = (p257ib.HicDZW) continuationAXYSYCVY;
            Continuation continuation = hicDZW.xINpNt2d;
            Object obj = hicDZW.vskcqLTQ;
            CoroutineContext context = continuation.get$context();
            Object objRjljd6i = p257ib.UvR31Td.rjljd6i(context, obj);
            IDClkQ0 iDClkQ0 = null;
            S9Hj6Bxi s9Hj6BxiUTIfLNK0 = objRjljd6i != p257ib.UvR31Td.eszJ2B0a ? RNKsLmd.uTIfLNK0(continuation, context, objRjljd6i) : null;
            try {
                CoroutineContext context2 = continuation.get$context();
                Object objOZ7qYn = oZ7qYn();
                Throwable thELbhX59K = eLbhX59K(objOZ7qYn);
                if (thELbhX59K == null && Db8eU7XV.aXYSYCVY(this.gmzPK)) {
                    iDClkQ0 = (IDClkQ0) context2.get(IDClkQ0.eTQUrp);
                }
                if (iDClkQ0 != null && !iDClkQ0.isActive()) {
                    CancellationException cancellationExceptionETQUrp = iDClkQ0.eTQUrp();
                    eszJ2B0a(objOZ7qYn, cancellationExceptionETQUrp);
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(cancellationExceptionETQUrp)));
                } else if (thELbhX59K != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thELbhX59K)));
                } else {
                    Result.Companion companion3 = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(zDWsfFRp(objOZ7qYn)));
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                if (s9Hj6BxiUTIfLNK0 == null || s9Hj6BxiUTIfLNK0.bYzRfh()) {
                    p257ib.UvR31Td.osx7Pl0E(context, objRjljd6i);
                }
            }
        } catch (ZnYtB8l e10) {
            UvR31Td.eszJ2B0a(aXYSYCVY().get$context(), e10.getCause());
        } catch (Throwable th2) {
            dUI84(th2);
        }
    }

    public Object zDWsfFRp(Object obj) {
        return obj;
    }

    public void eszJ2B0a(Object obj, Throwable th2) {
    }
}
