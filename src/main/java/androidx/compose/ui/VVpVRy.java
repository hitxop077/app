package androidx.compose.ui;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface VVpVRy extends CoroutineContext.Element {
    public static final AAnYcst zDWsfFRp = AAnYcst.njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements CoroutineContext.Key {
        public static final /* synthetic */ AAnYcst njNibPNp = new AAnYcst();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static CoroutineContext.Element aXYSYCVY(VVpVRy vVpVRy, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.get(vVpVRy, key);
        }

        public static CoroutineContext eLbhX59K(VVpVRy vVpVRy, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.minusKey(vVpVRy, key);
        }

        public static Object eszJ2B0a(VVpVRy vVpVRy, Object obj, Function2 function2) {
            return CoroutineContext.Element.DefaultImpls.fold(vVpVRy, obj, function2);
        }

        public static CoroutineContext zDWsfFRp(VVpVRy vVpVRy, CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.plus(vVpVRy, coroutineContext);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    default CoroutineContext.Key getKey() {
        return zDWsfFRp;
    }

    float jdF33N();
}
