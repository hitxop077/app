package kotlinx.coroutines;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class HUx1xD {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public MY3jR(Object obj) {
            super(1, obj, HTDmd.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            ((HTDmd) this.receiver).bsO5Vo(th2);
        }
    }

    public static /* synthetic */ IMpOqqn aXYSYCVY(IDClkQ0 iDClkQ0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iDClkQ0 = null;
        }
        return FtzTzIH2.eszJ2B0a(iDClkQ0);
    }

    public static final Object dUI84(IDClkQ0 iDClkQ0, Continuation continuation) {
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        Object objRrOpSI = iDClkQ0.rrOpSI(continuation);
        return objRrOpSI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRrOpSI : Unit.INSTANCE;
    }

    public static final void eLbhX59K(CoroutineContext coroutineContext, CancellationException cancellationException) {
        IDClkQ0 iDClkQ0 = (IDClkQ0) coroutineContext.get(IDClkQ0.eTQUrp);
        if (iDClkQ0 != null) {
            iDClkQ0.dUI84(cancellationException);
        }
    }

    public static final IMpOqqn eszJ2B0a(IDClkQ0 iDClkQ0) {
        return new IGmZk(iDClkQ0);
    }

    public static /* synthetic */ void ivfTYNl(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        FtzTzIH2.eLbhX59K(coroutineContext, cancellationException);
    }

    public static final boolean jAM6dcNA(CoroutineContext coroutineContext) {
        IDClkQ0 iDClkQ0 = (IDClkQ0) coroutineContext.get(IDClkQ0.eTQUrp);
        if (iDClkQ0 != null) {
            return iDClkQ0.isActive();
        }
        return true;
    }

    public static final IJQvNt mTWLV(IDClkQ0 iDClkQ0, boolean z10, HTDmd hTDmd) {
        return iDClkQ0 instanceof GJpNs6 ? ((GJpNs6) iDClkQ0).asrpyB(z10, hTDmd) : iDClkQ0.mK94T(hTDmd.n84TFkA9(), z10, new MY3jR(hTDmd));
    }

    public static final void oZ7qYn(CoroutineContext coroutineContext, CancellationException cancellationException) {
        Sequence children;
        IDClkQ0 iDClkQ0 = (IDClkQ0) coroutineContext.get(IDClkQ0.eTQUrp);
        if (iDClkQ0 == null || (children = iDClkQ0.getChildren()) == null) {
            return;
        }
        Iterator it2 = children.iterator();
        while (it2.hasNext()) {
            ((IDClkQ0) it2.next()).dUI84(cancellationException);
        }
    }

    public static /* synthetic */ void osx7Pl0E(IDClkQ0 iDClkQ0, String str, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        FtzTzIH2.zDWsfFRp(iDClkQ0, str, th2);
    }

    public static final IJQvNt q1ORKN(IDClkQ0 iDClkQ0, IJQvNt iJQvNt) {
        return rJCQt16(iDClkQ0, false, new KpPYc30(iJQvNt), 1, null);
    }

    public static /* synthetic */ void qLLw0g(IDClkQ0 iDClkQ0, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        FtzTzIH2.rjljd6i(iDClkQ0, cancellationException);
    }

    public static /* synthetic */ IJQvNt rJCQt16(IDClkQ0 iDClkQ0, boolean z10, HTDmd hTDmd, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return FtzTzIH2.mTWLV(iDClkQ0, z10, hTDmd);
    }

    public static final void rjljd6i(IDClkQ0 iDClkQ0, CancellationException cancellationException) {
        Iterator it2 = iDClkQ0.getChildren().iterator();
        while (it2.hasNext()) {
            ((IDClkQ0) it2.next()).dUI84(cancellationException);
        }
    }

    public static final void uTIfLNK0(CoroutineContext coroutineContext) {
        IDClkQ0 iDClkQ0 = (IDClkQ0) coroutineContext.get(IDClkQ0.eTQUrp);
        if (iDClkQ0 != null) {
            FtzTzIH2.uYRSwDm(iDClkQ0);
        }
    }

    public static final void uYRSwDm(IDClkQ0 iDClkQ0) {
        if (!iDClkQ0.isActive()) {
            throw iDClkQ0.eTQUrp();
        }
    }

    public static final IDClkQ0 yxejkub(CoroutineContext coroutineContext) {
        IDClkQ0 iDClkQ0 = (IDClkQ0) coroutineContext.get(IDClkQ0.eTQUrp);
        if (iDClkQ0 != null) {
            return iDClkQ0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }

    public static final void zDWsfFRp(IDClkQ0 iDClkQ0, String str, Throwable th2) {
        iDClkQ0.dUI84(AjKBk.eszJ2B0a(str, th2));
    }

    public static /* synthetic */ void zPJpxWz(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        FtzTzIH2.oZ7qYn(coroutineContext, cancellationException);
    }
}
