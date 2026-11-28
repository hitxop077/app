package net.one97.paytm.phoenix.plugin;

import android.os.Bundle;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EmRtIy extends net.one97.paytm.phoenix.core.AAnYcst {
    public EmRtIy() {
        super("getStartupParams");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            if (getContainerActivity() != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject params = event.getParams();
                    JSONArray jSONArrayOptJSONArray = params != null ? params.optJSONArray("key") : null;
                    JSONObject jSONObjectYxejkub = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? yxejkub() : mTWLV(jSONArrayOptJSONArray, jSONObject);
                    sendSuccessResult(event, jSONObjectYxejkub, true);
                    return true;
                } catch (JSONException e10) {
                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixGetStartupParamsPlugin", String.valueOf(e10.getMessage()));
                    net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
                    return false;
                }
            }
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.UNKNOWN_ERROR, null, 4, null);
        }
        return false;
    }

    public final JSONObject mTWLV(JSONArray keys, JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(params, "params");
        int length = keys.length();
        for (int i10 = 0; i10 < length; i10++) {
            Object objOpt = keys.opt(i10);
            if (objOpt instanceof String) {
                String str = (String) objOpt;
                params.put(str, rJCQt16(str));
            }
        }
        return params;
    }

    public final Object rJCQt16(String key) {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Bundle bundleYxejkub;
        Object obj;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Bundle bundleQLLw0g;
        Object obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jRDUI85 = archServiceProviderImpl.dUI84()) != null && (bundleQLLw0g = mY3jRDUI85.qLLw0g()) != null && (obj2 = bundleQLLw0g.get(key)) != null) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixGetStartupParamsPlugin", "getValueForKeyPassedInBridge parameters: " + obj2);
            return obj2;
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 == null || (mY3jRDUI84 = archServiceProviderImpl2.dUI84()) == null || (bundleYxejkub = mY3jRDUI84.yxejkub()) == null || (obj = bundleYxejkub.get(key)) == null) {
            return null;
        }
        return obj;
    }

    public final JSONObject yxejkub() throws JSONException {
        Map mapYxejkub;
        Set<String> setKeySet;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR containerData = getContainerData();
        if (containerData == null || (mapYxejkub = containerData.f4bPf()) == null) {
            mapYxejkub = PhoenixCommonUtils.eszJ2B0a.yxejkub();
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        Bundle bundleQLLw0g = null;
        HashMap mapDUI84 = Si.MY3jR.dUI84((archServiceProviderImpl == null || (mY3jRDUI85 = archServiceProviderImpl.dUI84()) == null) ? null : mY3jRDUI85.yxejkub());
        HashMap map = new HashMap();
        Set setKeySet2 = mapYxejkub.keySet();
        JSONObject jSONObject = new JSONObject();
        if (mapDUI84.isEmpty()) {
            map.putAll(mapYxejkub);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapDUI84.entrySet()) {
                String str = (String) entry.getKey();
                entry.getValue();
                if (!setKeySet2.contains(str)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map mapMinus = MapsKt.minus((Map) mapDUI84, (Iterable) linkedHashMap.keySet());
            Map mapPlus = MapsKt.plus(MapsKt.plus(linkedHashMap, mapMinus), MapsKt.minus(mapYxejkub, (Iterable) mapMinus.keySet()));
            Intrinsics.checkNotNull(mapPlus, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>");
            map = (HashMap) mapPlus;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixGetStartupParamsPlugin", "getMapFromBundle mapToSend: " + map);
        for (Map.Entry entry2 : map.entrySet()) {
            jSONObject.put((String) entry2.getKey(), entry2.getValue());
        }
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.aXYSYCVY("PhoenixGetStartupParamsPlugin", "getMapFromBundle params: " + jSONObject);
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null && (mY3jRDUI84 = archServiceProviderImpl2.dUI84()) != null) {
            bundleQLLw0g = mY3jRDUI84.qLLw0g();
        }
        if (bundleQLLw0g != null) {
            bundleQLLw0g.remove("ContainerTempPluginProviderKey");
        }
        if (bundleQLLw0g != null) {
            bundleQLLw0g.remove("Phoenix SDK Params");
        }
        if (bundleQLLw0g != null) {
            bundleQLLw0g.remove("sParams");
        }
        if (bundleQLLw0g != null) {
            bundleQLLw0g.remove("url_asset_path");
        }
        if (bundleQLLw0g != null) {
            bundleQLLw0g.remove(SprintAnalyticsParams.ERROR_TYPE);
        }
        if (bundleQLLw0g != null) {
            bundleQLLw0g.remove("phoenixLaunchAnalytics");
        }
        ycaGN.aXYSYCVY("PhoenixGetStartupParamsPlugin", "getMapFromBundle activityBundle: " + bundleQLLw0g);
        if (bundleQLLw0g != null && (setKeySet = bundleQLLw0g.keySet()) != null && (r0 = setKeySet.iterator()) != null) {
            for (String str2 : setKeySet) {
                Object obj = bundleQLLw0g.get(str2);
                if (obj instanceof Map) {
                    jSONObject.put(str2, new JSONObject((Map) obj));
                } else {
                    jSONObject.put(str2, obj);
                }
            }
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixGetStartupParamsPlugin", "getMapFromBundle finalParams: " + jSONObject);
        return jSONObject;
    }
}
