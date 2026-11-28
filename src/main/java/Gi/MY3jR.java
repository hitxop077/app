package Gi;

import Ac.HicDZW;
import Fi.AAnYcst;
import Fi.RFQ3AA8;
import android.app.Activity;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.bridgeHandlers.BridgeHandlerUtils;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, H5Event h5Event, RFQ3AA8 rfq3aa8, String str, AAnYcst aAnYcst, int i10, Object obj) throws JSONException {
        if ((i10 & 8) != 0) {
            aAnYcst = AAnYcst.INVALID_PARAM;
        }
        mY3jR.aXYSYCVY(h5Event, rfq3aa8, str, aAnYcst);
    }

    public final void aXYSYCVY(H5Event h5Event, RFQ3AA8 rfq3aa8, String str, AAnYcst aAnYcst) throws JSONException {
        PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(h5Event, aAnYcst, str, rfq3aa8);
    }

    public final void eszJ2B0a(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        try {
            Activity activity = event.getActivity();
            if (activity != null) {
                JSONObject params = event.getParams();
                JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
                BridgeHandlerUtils bridgeHandlerUtils = BridgeHandlerUtils.eszJ2B0a;
                if (bridgeHandlerUtils.dUI84(jSONObjectOptJSONObject)) {
                    eLbhX59K(this, event, bridgeContext, "data must not be empty", null, 8, null);
                    return;
                }
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("fb_event_name") : null;
                if (bridgeHandlerUtils.oZ7qYn(strOptString)) {
                    eLbhX59K(this, event, bridgeContext, "Event Name can not be empty", null, 8, null);
                    return;
                }
                if (!SFMiYa.ORDER_SUMMARY_STATUS_NULL.equals(strOptString) && !"NULL".equals(strOptString) && !SDKConstants.KEY_NULL.equals(strOptString)) {
                    String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("verticle_id") : null;
                    if (bridgeHandlerUtils.oZ7qYn(strOptString2)) {
                        eLbhX59K(this, event, bridgeContext, "Verticle Id can not be empty", null, 8, null);
                        return;
                    }
                    if (!SFMiYa.ORDER_SUMMARY_STATUS_NULL.equals(strOptString2) && !"NULL".equals(strOptString2) && !SDKConstants.KEY_NULL.equals(strOptString2)) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("fb_event_data") : null;
                        HashMap map = new HashMap();
                        if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                map.put(next, jSONObjectOptJSONObject2.optString(next));
                            }
                        }
                        net.one97.paytm.utils.facebook.RFQ3AA8.eszJ2B0a.dUI84(activity, strOptString, map, strOptString2);
                        PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(event, BridgeHandlerUtils.eszJ2B0a.eszJ2B0a("status", "true"), bridgeContext);
                        return;
                    }
                    eLbhX59K(this, event, bridgeContext, "Verticle Id Null can not be allowed", null, 8, null);
                    return;
                }
                eLbhX59K(this, event, bridgeContext, "Event Name Null can not be allowed", null, 8, null);
            }
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            e10.getMessage();
            aXYSYCVY(event, bridgeContext, "FB Handler creation Error", AAnYcst.UNKNOWN_ERROR);
        }
    }
}
