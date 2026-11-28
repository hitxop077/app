package Q6;

import java.util.Objects;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final QChIE25g eszJ2B0a = new C0167MY3jR(QChIE25g.mK94T);

    /* JADX INFO: renamed from: Q6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0167MY3jR extends AbstractCoroutineContextElement implements QChIE25g {
        public C0167MY3jR(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Objects.toString(coroutineContext);
            I6.RFQ3AA8.eszJ2B0a().aXYSYCVY(th2);
        }
    }

    public static final QChIE25g eszJ2B0a() {
        return eszJ2B0a;
    }
}
