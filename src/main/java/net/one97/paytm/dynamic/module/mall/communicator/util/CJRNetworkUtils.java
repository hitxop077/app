package net.one97.paytm.dynamic.module.mall.communicator.util;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRNetworkUtils {
    private static final String TAG = "CJRNetworkUtils";
    public static JSONArray urlRuleSet;

    private CJRNetworkUtils() {
    }

    public static String applyRulesToUrl(String str) {
        JSONArray jSONArray = urlRuleSet;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return str;
        }
        int length = urlRuleSet.length();
        for (int i10 = 0; i10 < length; i10++) {
            try {
                JSONObject jSONObject = urlRuleSet.getJSONObject(i10);
                boolean zEquals = jSONObject.getString("rule_type").equals("GTM Override");
                String string = jSONObject.getString(CJRConstants.SEARCH_PATTERN_TAG);
                String string2 = jSONObject.getString(CJRConstants.REPLACEMENT_PATTERN_TAG);
                if (!jSONObject.getBoolean("is_muted") && !zEquals && str.contains(string)) {
                    if (jSONObject.getBoolean(CJRConstants.IS_FULL_REPLACEMENT_TAG)) {
                        return string2;
                    }
                    return !str.contains(string2) ? str.replaceFirst(string, string2) : str;
                }
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        return str;
    }
}
