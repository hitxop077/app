package net.one97.paytm.phoenix.plugin;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class S104V extends net.one97.paytm.phoenix.core.AAnYcst {
    public S104V() {
        super("paytmAppsFlyerSendEvent");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return false;
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAnalyticsEventProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAnalyticsEventProvider != null) {
            return yxejkub(event, phoenixAnalyticsEventProvider);
        }
        sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'PhoenixGenerateShortLinkProvider'");
        return false;
    }

    public final boolean yxejkub(H5Event h5Event, PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider) throws JSONException {
        JSONObject params = h5Event.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("params") : null;
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("mEventName") : null;
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(Item.CTA_URL_TYPE_MAP) : null;
        HashMap<String, String> map = new HashMap<>();
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0 || TextUtils.isEmpty(strOptString)) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
            return false;
        }
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject2.getString(next));
            }
        }
        if (strOptString != null) {
            phoenixAnalyticsEventProvider.sendAppsFlyerEvent(strOptString, map);
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }
}
