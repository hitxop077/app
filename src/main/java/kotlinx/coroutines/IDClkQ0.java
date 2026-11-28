package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface IDClkQ0 extends CoroutineContext.Element {
    public static final AAnYcst eTQUrp = AAnYcst.njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements CoroutineContext.Key {
        public static final /* synthetic */ AAnYcst njNibPNp = new AAnYcst();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static Object aXYSYCVY(IDClkQ0 iDClkQ0, Object obj, Function2 function2) {
            return CoroutineContext.Element.DefaultImpls.fold(iDClkQ0, obj, function2);
        }

        public static CoroutineContext.Element eLbhX59K(IDClkQ0 iDClkQ0, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.get(iDClkQ0, key);
        }

        public static /* synthetic */ void eszJ2B0a(IDClkQ0 iDClkQ0, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            iDClkQ0.dUI84(cancellationException);
        }

        public static CoroutineContext ivfTYNl(IDClkQ0 iDClkQ0, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.minusKey(iDClkQ0, key);
        }

        public static CoroutineContext osx7Pl0E(IDClkQ0 iDClkQ0, CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.plus(iDClkQ0, coroutineContext);
        }

        public static /* synthetic */ IJQvNt zDWsfFRp(IDClkQ0 iDClkQ0, boolean z10, boolean z11, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = true;
            }
            return iDClkQ0.mK94T(z10, z11, function1);
        }
    }

    JmXmcSi bsO5Vo(XR9Xco xR9Xco);

    void dUI84(CancellationException cancellationException);

    CancellationException eTQUrp();

    Sequence getChildren();

    boolean isActive();

    boolean isCancelled();

    IJQvNt mK94T(boolean z10, boolean z11, Function1 function1);

    IJQvNt q1ORKN(Function1 function1);

    Object rrOpSI(Continuation continuation);

    kotlinx.coroutines.selects.N1vNRFSd rtsRj();

    boolean start();

    boolean yxejkub();
}
