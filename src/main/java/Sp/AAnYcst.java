package Sp;

import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public interface AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(AAnYcst aAnYcst, String str, String str2, Map map, String str3, Function1 function1, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeNetworkCall");
            }
            if ((i10 & 16) != 0) {
                function1 = null;
            }
            return aAnYcst.eszJ2B0a(str, str2, map, str3, function1, continuation);
        }
    }

    Object eszJ2B0a(String str, String str2, Map map, String str3, Function1 function1, Continuation continuation);
}
