package Wm;

import androidx.lifecycle.AfGFIA;
import java.util.HashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.searchv2.model.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: Wm.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0223MY3jR {
        public static /* synthetic */ Object eszJ2B0a(MY3jR mY3jR, String str, String str2, String str3, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAutoSuggestData");
            }
            if ((i10 & 1) != 0) {
                str = "";
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            if ((i10 & 4) != 0) {
                str3 = "-1";
            }
            return mY3jR.ivfTYNl(str, str2, str3, continuation);
        }
    }

    AfGFIA aXYSYCVY();

    AfGFIA dUI84();

    Object eszJ2B0a(String str, HashMap map, RFQ3AA8 rfq3aa8, String str2, Continuation continuation);

    Object ivfTYNl(String str, String str2, String str3, Continuation continuation);

    Object osx7Pl0E(String str, Continuation continuation);

    Object zDWsfFRp(String str, String str2, String str3, Function1 function1, Continuation continuation);

    void zPJpxWz();
}
