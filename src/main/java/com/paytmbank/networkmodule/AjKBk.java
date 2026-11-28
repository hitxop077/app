package com.paytmbank.networkmodule;

import android.content.Context;
import android.net.Uri;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AjKBk {
    public static String eszJ2B0a(String mUrl, String str, Context mContext, Map map, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        try {
            HashMap map2 = new HashMap();
            if (z10) {
                Map<String, String> defaultParamsV2AsMap = PBNetworkModule.getProvider().getDefaultParamsV2AsMap(mContext, false);
                Objects.toString(defaultParamsV2AsMap);
                map2.putAll(defaultParamsV2AsMap);
            }
            if (z11) {
                map2.put("simSubscriptionId", PBNetworkModule.getProvider().getSimRegistryInfo(mContext));
            }
            if (map != null) {
                map2.putAll(map);
            }
            Uri uri = Uri.parse(mUrl);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            HashMap map3 = new HashMap();
            for (String str2 : queryParameterNames) {
                map3.put(str2, uri.getQueryParameter(str2));
            }
            HashMap map4 = new HashMap();
            for (String str3 : map3.keySet()) {
                map4.put(str3, (String) map3.get(str3));
            }
            Intrinsics.checkNotNullExpressionValue(map4, "decodeQueryParamMap(...)");
            map2.putAll(map4);
            Uri.Builder builderBuildUpon = Uri.parse(mUrl).buildUpon();
            if (builderBuildUpon != null) {
                builderBuildUpon.clearQuery();
                for (String str4 : map2.keySet()) {
                    builderBuildUpon.appendQueryParameter(str4, (String) map2.get(str4));
                }
            }
            if (str != null) {
                builderBuildUpon.appendEncodedPath(str);
            }
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }
}
