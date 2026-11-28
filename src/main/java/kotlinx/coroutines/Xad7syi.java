package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface Xad7syi extends CoroutineContext.Element {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR {
        public static CoroutineContext aXYSYCVY(Xad7syi xad7syi, CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.plus(xad7syi, coroutineContext);
        }

        public static Object eszJ2B0a(Xad7syi xad7syi, Object obj, Function2 function2) {
            return CoroutineContext.Element.DefaultImpls.fold(xad7syi, obj, function2);
        }
    }

    Object gOqrBax(CoroutineContext coroutineContext);

    void uTIfLNK0(CoroutineContext coroutineContext, Object obj);
}
