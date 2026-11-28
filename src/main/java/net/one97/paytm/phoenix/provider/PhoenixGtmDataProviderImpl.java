package net.one97.paytm.phoenix.provider;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.gtm.GTMLoader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\u0004\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixGtmDataProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixGtmDataProvider;", "<init>", "()V", "getGtmData", "Lorg/json/JSONObject;", "dataKeys", "Lorg/json/JSONArray;", "", "key", "default", "isAidWhitelisted", "", "gtmKey", "appUniqueId", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixGtmDataProviderImpl implements PhoenixGtmDataProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixGtmDataProvider
    public JSONObject getGtmData(JSONArray dataKeys) throws JSONException {
        Intrinsics.checkNotNullParameter(dataKeys, "dataKeys");
        JSONObject jSONObject = new JSONObject();
        int length = dataKeys.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = dataKeys.getString(i10);
            jSONObject.put(string, GTMLoader.pGHyP().mO2eijT(string));
        }
        return jSONObject;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixGtmDataProvider
    public boolean isAidWhitelisted(String gtmKey, String appUniqueId) {
        Intrinsics.checkNotNullParameter(gtmKey, "gtmKey");
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        try {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(gtmKey, "[86b957da98ca491aa8ca8a49fcfdfdcf]");
            if (strKHUok5hr != null && !StringsKt.isBlank(strKHUok5hr)) {
                JSONArray jSONArray = new JSONArray(strKHUok5hr);
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (Intrinsics.areEqual(jSONArray.optString(i10), appUniqueId)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixGtmDataProvider
    public String getGtmData(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(key, str);
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        return strKHUok5hr;
    }
}
