package p499qa;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static Object eszJ2B0a(AAnYcst aAnYcst, p499qa.MY3jR key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Object objOsx7Pl0E = aAnYcst.osx7Pl0E(key);
            if (objOsx7Pl0E != null) {
                return objOsx7Pl0E;
            }
            throw new IllegalStateException("No instance for key " + key);
        }
    }

    void aXYSYCVY(p499qa.MY3jR mY3jR);

    Object dUI84(p499qa.MY3jR mY3jR, Function0 function0);

    void eLbhX59K(p499qa.MY3jR mY3jR, Object obj);

    boolean eszJ2B0a(p499qa.MY3jR mY3jR);

    Object ivfTYNl(p499qa.MY3jR mY3jR);

    Object osx7Pl0E(p499qa.MY3jR mY3jR);

    List zDWsfFRp();
}
