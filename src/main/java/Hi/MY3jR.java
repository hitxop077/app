package Hi;

import C7.N1vNRFSd;
import Fi.AAnYcst;
import Fi.RFQ3AA8;
import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public final void eszJ2B0a(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Activity activity = event.getActivity();
        if (activity == null) {
            activity = null;
        }
        if (activity == null) {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, event, Integer.valueOf(AAnYcst.UNKNOWN_ERROR.ordinal()), "Unable to process your request", bridgeContext, null, null, 48, null);
            return;
        }
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        if (n1vNRFSd.dUI84() == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("message", "in_app_update_not_active");
            bridgeContext.zDWsfFRp(event, jSONObject);
            return;
        }
        n1vNRFSd.osx7Pl0E(activity);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("success", true);
        PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(event, jSONObject2, bridgeContext);
    }
}
