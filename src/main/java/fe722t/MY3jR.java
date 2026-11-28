package fe722t;

import java.util.HashMap;
import kotlin.coroutines.Continuation;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface MY3jR {
    public static final C1369MY3jR eszJ2B0a = C1369MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst {
        public static /* synthetic */ Object eszJ2B0a(MY3jR mY3jR, String str, String str2, String str3, HashMap map, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSignal");
            }
            if ((i10 & 8) != 0) {
                map = null;
            }
            return mY3jR.eLbhX59K(str, str2, str3, map, continuation);
        }
    }

    /* JADX INFO: renamed from: fe722t.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class C1369MY3jR {
        public static final /* synthetic */ C1369MY3jR eszJ2B0a = new C1369MY3jR();

        public final MY3jR eszJ2B0a(String str, String str2, boolean z10) {
            return UhFXwfhx.oZ7qYn.eszJ2B0a(str, str2, z10);
        }

        public static /* synthetic */ MY3jR aXYSYCVY(C1369MY3jR c1369MY3jR, String str, String str2, boolean z10, int i10, Object obj) {
            int i11 = i10 & 1;
            String str3 = zkhTrzmEWKTQ.gbDbyzRYvloYl;
            if (i11 != 0) {
                str = str3;
            }
            if ((i10 & 2) != 0) {
                str2 = str3;
            }
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return c1369MY3jR.eszJ2B0a(str, str2, z10);
        }
    }

    void aXYSYCVY(int i10);

    Object eLbhX59K(String str, String str2, String str3, HashMap map, Continuation continuation);

    void eszJ2B0a(int i10);
}
