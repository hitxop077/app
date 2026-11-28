package p325ki;

import Jg.UthSearchFilterMetaDataModel;
import com.google.gson.JsonObject;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: ki.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1496MY3jR {
        public static /* synthetic */ Object aXYSYCVY(MY3jR mY3jR, JsonObject jsonObject, String str, String str2, String str3, String str4, ApiRequestPriority apiRequestPriority, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTransactionHistory");
            }
            if ((i10 & 16) != 0) {
                str4 = null;
            }
            String str5 = str4;
            if ((i10 & 32) != 0) {
                apiRequestPriority = ApiRequestPriority.NORMAL;
            }
            return mY3jR.eLbhX59K(jsonObject, str, str2, str3, str5, apiRequestPriority, continuation);
        }

        public static /* synthetic */ Object eszJ2B0a(MY3jR mY3jR, JsonObject jsonObject, String str, HashMap map, String str2, String str3, String str4, String str5, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchSearchScreenTransactionHistory");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            if ((i10 & 64) != 0) {
                str5 = null;
            }
            return mY3jR.zDWsfFRp(jsonObject, str, map, str2, str3, str4, str5, continuation);
        }
    }

    Object aXYSYCVY(JSONObject jSONObject, String str, String str2, Continuation continuation);

    Object dUI84(JsonObject jsonObject, boolean z10, int i10, int i11, String str, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, Continuation continuation);

    Object eLbhX59K(JsonObject jsonObject, String str, String str2, String str3, String str4, ApiRequestPriority apiRequestPriority, Continuation continuation);

    Object eszJ2B0a(Continuation continuation);

    Object ivfTYNl(Pair pair, boolean z10, boolean z11, Continuation continuation);

    Object oZ7qYn(JsonObject jsonObject, boolean z10, String str, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, CJRCommonNetworkCall.VerticalId verticalId, Continuation continuation);

    Object osx7Pl0E(JsonObject jsonObject, boolean z10, Continuation continuation);

    Object rjljd6i(Continuation continuation);

    Object zDWsfFRp(JsonObject jsonObject, String str, HashMap map, String str2, String str3, String str4, String str5, Continuation continuation);

    Object zPJpxWz(Pair pair, boolean z10, boolean z11, String str, boolean z12, Continuation continuation);
}
