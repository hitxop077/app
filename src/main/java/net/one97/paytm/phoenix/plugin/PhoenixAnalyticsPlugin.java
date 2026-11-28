package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PhoenixAnalyticsPlugin extends net.one97.paytm.phoenix.core.AAnYcst {
    public PhoenixAnalyticsPlugin() {
        super("paytmAnalyticsTracking");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixAnalyticsEventProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixAnalyticsEventProvider == null) {
                sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'AnalyticsProvider'");
                return false;
            }
            FragmentActivity containerActivity = getContainerActivity();
            if (containerActivity != null) {
                return yxejkub(event, phoenixAnalyticsEventProvider, containerActivity);
            }
        }
        return false;
    }

    public final boolean yxejkub(H5Event h5Event, PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider, Activity activity) throws JSONException {
        String strFk0tr;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString("screenName") : null;
        String strOptString2 = params != null ? params.optString("eventName") : null;
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
            return false;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null || (strFk0tr = mY3jRQ1ORKN.fk0tr()) == null) {
            strFk0tr = "";
        }
        String str = strFk0tr;
        if ((strOptString == null || StringsKt.isBlank(strOptString)) && (strOptString2 == null || StringsKt.isBlank(strOptString2))) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "screenName and eventName is empty!");
            return false;
        }
        try {
            Object objFromJson = new Gson().fromJson(jSONObjectOptJSONObject.toString(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.phoenix.plugin.PhoenixAnalyticsPlugin$sendAnalytics$mapData$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            phoenixAnalyticsEventProvider.sendAnalyticsTracking(activity, strOptString, strOptString2, (Map) objFromJson, str, false);
            addDataInResult("success", Boolean.TRUE);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
            return true;
        } catch (Exception e10) {
            logException(e10);
            return false;
        }
    }
}
