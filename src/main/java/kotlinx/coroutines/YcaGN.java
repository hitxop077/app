package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class YcaGN {
    public static final QLaNltKD aXYSYCVY() {
        return new p257ib.N1vNRFSd(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eLbhX59K()));
    }

    public static final Object dUI84(Function2 function2, Continuation continuation) {
        p257ib.AliKj1I aliKj1I = new p257ib.AliKj1I(continuation.getContext(), continuation);
        Object objZDWsfFRp = p287jb.AAnYcst.zDWsfFRp(aliKj1I, aliKj1I, function2);
        if (objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objZDWsfFRp;
    }

    public static final void eLbhX59K(QLaNltKD qLaNltKD, String str, Throwable th2) {
        zDWsfFRp(qLaNltKD, AjKBk.eszJ2B0a(str, th2));
    }

    public static final QLaNltKD eszJ2B0a(CoroutineContext coroutineContext) {
        if (coroutineContext.get(IDClkQ0.eTQUrp) == null) {
            coroutineContext = coroutineContext.plus(HUx1xD.aXYSYCVY(null, 1, null));
        }
        return new p257ib.N1vNRFSd(coroutineContext);
    }

    public static /* synthetic */ void ivfTYNl(QLaNltKD qLaNltKD, String str, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        eLbhX59K(qLaNltKD, str, th2);
    }

    public static final void oZ7qYn(QLaNltKD qLaNltKD) {
        FtzTzIH2.uTIfLNK0(qLaNltKD.getCoroutineContext());
    }

    public static /* synthetic */ void osx7Pl0E(QLaNltKD qLaNltKD, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        zDWsfFRp(qLaNltKD, cancellationException);
    }

    public static final boolean rjljd6i(QLaNltKD qLaNltKD) {
        IDClkQ0 iDClkQ0 = (IDClkQ0) qLaNltKD.getCoroutineContext().get(IDClkQ0.eTQUrp);
        if (iDClkQ0 != null) {
            return iDClkQ0.isActive();
        }
        return true;
    }

    public static final void zDWsfFRp(QLaNltKD qLaNltKD, CancellationException cancellationException) {
        IDClkQ0 iDClkQ0 = (IDClkQ0) qLaNltKD.getCoroutineContext().get(IDClkQ0.eTQUrp);
        if (iDClkQ0 != null) {
            iDClkQ0.dUI84(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + qLaNltKD).toString());
    }

    public static final QLaNltKD zPJpxWz(QLaNltKD qLaNltKD, CoroutineContext coroutineContext) {
        return new p257ib.N1vNRFSd(qLaNltKD.getCoroutineContext().plus(coroutineContext));
    }
}
