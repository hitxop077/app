package androidx.compose.runtime;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface D4KLUvX extends CoroutineContext.Element {
    public static final AAnYcst eLbhX59K = AAnYcst.njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements CoroutineContext.Key {
        public static final /* synthetic */ AAnYcst njNibPNp = new AAnYcst();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static CoroutineContext.Element aXYSYCVY(D4KLUvX d4KLUvX, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.get(d4KLUvX, key);
        }

        public static CoroutineContext eLbhX59K(D4KLUvX d4KLUvX, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.minusKey(d4KLUvX, key);
        }

        public static Object eszJ2B0a(D4KLUvX d4KLUvX, Object obj, Function2 function2) {
            return CoroutineContext.Element.DefaultImpls.fold(d4KLUvX, obj, function2);
        }

        public static CoroutineContext zDWsfFRp(D4KLUvX d4KLUvX, CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.plus(d4KLUvX, coroutineContext);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    default CoroutineContext.Key getKey() {
        return eLbhX59K;
    }

    Object qLLw0g(Function1 function1, Continuation continuation);
}
