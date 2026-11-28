package p499qa;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VI3TfJlk {
    public static /* synthetic */ CoroutineContext aXYSYCVY(IDClkQ0 iDClkQ0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iDClkQ0 = null;
        }
        return eszJ2B0a(iDClkQ0);
    }

    public static final CoroutineContext eszJ2B0a(IDClkQ0 iDClkQ0) {
        return S104V.eszJ2B0a(iDClkQ0).plus(new MY3jR(QChIE25g.mK94T));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractCoroutineContextElement implements QChIE25g {
        public MY3jR(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        }
    }
}
