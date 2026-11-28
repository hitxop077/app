package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.coroutines.AbstractCoroutineContextKey;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ZIAa4n extends UjGBKKw implements Closeable, AutoCloseable {
    public static final MY3jR vo5p9AUA = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractCoroutineContextKey {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final ZIAa4n aXYSYCVY(CoroutineContext.Element element) {
            if (element instanceof ZIAa4n) {
                return (ZIAa4n) element;
            }
            return null;
        }

        public MY3jR() {
            super(UjGBKKw.njNibPNp, new Function1() { // from class: kotlinx.coroutines.Wg91SLQ
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZIAa4n.MY3jR.aXYSYCVY((CoroutineContext.Element) obj);
                }
            });
        }
    }

    public abstract void close();

    public abstract Executor cn2fu();
}
