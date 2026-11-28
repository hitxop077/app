package p476ph;

import com.google.gson.JsonObject;
import com.paytm.network.ApiRequestPriority;
import kotlin.coroutines.Continuation;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: ph.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2188MY3jR {
        public static /* synthetic */ Object eszJ2B0a(MY3jR mY3jR, JsonObject jsonObject, String str, String str2, String str3, ApiRequestPriority apiRequestPriority, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideUnHideTxn");
            }
            if ((i10 & 8) != 0) {
                str3 = GTMLoader.eszJ2B0a.pXVfQS();
            }
            String str4 = str3;
            if ((i10 & 16) != 0) {
                apiRequestPriority = ApiRequestPriority.NORMAL;
            }
            return mY3jR.eszJ2B0a(jsonObject, str, str2, str4, apiRequestPriority, continuation);
        }
    }

    Object eszJ2B0a(JsonObject jsonObject, String str, String str2, String str3, ApiRequestPriority apiRequestPriority, Continuation continuation);
}
