package com.paytm.network.utils;

import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class UrlUtils {
    public static final String HEADER_ADDED_RULE = "header_added_rule";
    private static final String IS_FULL_REPLACEMENT_TAG = "is_full_replacement";
    public static final String IS_HEADER_MUTED = "is_header_muted";
    public static final String IS_MUTED = "is_muted";
    public static final String KEY_HEADER_TAG = "key_added";
    public static final String MAP_HEADER_TAG = "map_added";
    private static final String REPLACEMENT_PATTERN_TAG = "replacement_pattern";
    public static final String RULE_TYPE_GTM_OVERRIDE = "GTM Override";
    public static final String RULE_TYPE_STRING_REPLACEMENT = "String Replacement";
    public static final String RULE_TYPE_TAG = "rule_type";
    private static final String SEARCH_PATTERN_TAG = "search_pattern";
    public static final String URL_HEADER_TAG = "url_added";
    public static final String VALUE_HEADER_TAG = "value_added";
    public static JSONArray urlHeaderSet;
    public static JSONArray urlRuleSet;
    public static String[] siteIdClientsList = new String[0];
    public static String[] siteIdExclusionList = {"trust.paytm.in", "https://catalog.paytm.com/v1/mobile/product/"};
    private static String TAG = "UrlUtils";

    public static Map<String, String> addHeaderRules(HashMap<String, String> map, String str) {
        HashMap<String, String> hashMapFromJSON;
        JSONArray jSONArray = urlHeaderSet;
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i10 = 0; i10 < urlHeaderSet.length(); i10++) {
                try {
                    JSONObject jSONObject = urlHeaderSet.getJSONObject(i10);
                    if (!jSONObject.getBoolean(IS_HEADER_MUTED) && str.toLowerCase().contains(jSONObject.getString(URL_HEADER_TAG))) {
                        HashMap<String, String> map2 = new HashMap<>();
                        if (jSONObject.get(MAP_HEADER_TAG) instanceof HashMap) {
                            hashMapFromJSON = (HashMap) jSONObject.get(MAP_HEADER_TAG);
                        } else {
                            if (jSONObject.get(MAP_HEADER_TAG) instanceof JSONObject) {
                                hashMapFromJSON = getHashMapFromJSON((JSONObject) jSONObject.get(MAP_HEADER_TAG));
                            }
                            map.putAll(map2);
                            map.toString();
                        }
                        map2 = hashMapFromJSON;
                        map.putAll(map2);
                        map.toString();
                    }
                } catch (JSONException unused) {
                }
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    /* JADX WARN: Code duplicated, block: B:21:0x002f A[LOOP:1: B:16:0x0020->B:21:0x002f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    /* JADX WARN: Code duplicated, block: B:28:0x002a A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x001f, please report this as an issue */
    private static String appendSiteId(String str) {
        String[] strArr;
        if (str == null) {
            return null;
        }
        String[] strArr2 = siteIdExclusionList;
        if (strArr2.length > 0) {
            for (String str2 : strArr2) {
                if (!str.contains(str2)) {
                }
            }
            strArr = siteIdClientsList;
            if (strArr.length > 0) {
                return appendSiteIdToUrl(str);
            }
            for (String str3 : strArr) {
                if (str.contains(str3)) {
                    return appendSiteIdToUrl(str);
                }
            }
        } else {
            strArr = siteIdClientsList;
            if (strArr.length > 0) {
                return appendSiteIdToUrl(str);
            }
            while (i < r1) {
                if (str.contains(str3)) {
                    return appendSiteIdToUrl(str);
                }
            }
        }
        return str;
    }

    public static String appendSiteIdInUrl(String str) {
        return appendSiteId(addLocale(str));
    }

    private static String appendSiteIdToUrl(String str) {
        if (str == null || str.contains("&site_id=")) {
            return str;
        }
        try {
            String str2 = NetworkModule.CHILD_SITE_ID;
            String str3 = NetworkModule.SITE_ID;
            if (str2 != null) {
                if (str.contains("?")) {
                    str = str + "&child_site_id=" + URLEncoder.encode(str2, "UTF-8");
                } else {
                    str = str + "&child_site_id=".replace("&", "?") + URLEncoder.encode(str2, "UTF-8");
                }
            }
            if (str3 == null) {
                return str;
            }
            return str + "&site_id=" + URLEncoder.encode(str3, "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }

    public static String applyRulesToUrl(String str) {
        JSONArray jSONArray = urlRuleSet;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return str;
        }
        for (int i10 = 0; i10 < urlRuleSet.length(); i10++) {
            try {
                JSONObject jSONObject = urlRuleSet.getJSONObject(i10);
                boolean zEquals = jSONObject.getString("rule_type").equals("GTM Override");
                String string = jSONObject.getString("search_pattern");
                String string2 = jSONObject.getString("replacement_pattern");
                if (!jSONObject.getBoolean("is_muted") && !zEquals && str.contains(string)) {
                    if (jSONObject.getBoolean("is_full_replacement")) {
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

    private static HashMap<String, String> getHashMapFromJSON(JSONObject jSONObject) {
        String strValueOf;
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                strValueOf = String.valueOf(jSONObject.get(next));
            } catch (JSONException unused) {
                strValueOf = "";
            }
            map.put(next, strValueOf);
        }
        return map;
    }

    public static boolean isPaymentUrl(String str) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(NetworkModule.getPaymentUrlDomain()) || !str.startsWith(NetworkModule.getPaymentUrlDomain())) ? false : true;
    }

    public static void modifySiteIDExclusionList(String[] strArr) {
        siteIdExclusionList = strArr;
    }

    private static String removeParamsFromQueryString(String str, String... strArr) {
        for (String str2 : strArr) {
            String str3 = str2 + "=[^&]*?";
            str = str.replaceAll("(&" + str3 + "(?=(&|$))|^" + str3 + "(&|$))", "");
        }
        return str;
    }

    public static String removeParamsFromUrl(String str, String... strArr) {
        String strSubstring;
        int iIndexOf = str.indexOf("?");
        boolean z10 = iIndexOf != -1;
        if (z10) {
            strSubstring = str.substring(0, iIndexOf);
            str = str.substring(iIndexOf + 1);
        } else {
            strSubstring = "";
        }
        String strRemoveParamsFromQueryString = removeParamsFromQueryString(str, strArr);
        if (!z10) {
            return strRemoveParamsFromQueryString;
        }
        if (strRemoveParamsFromQueryString == null || strRemoveParamsFromQueryString.equals("")) {
            return strSubstring;
        }
        return strSubstring + "?" + strRemoveParamsFromQueryString;
    }

    public static String removeUrlParams(String str) {
        return (TextUtils.isEmpty(str) || !str.contains("?")) ? str : str.substring(0, str.indexOf(63));
    }

    private static String addLocale(String str) {
        return str;
    }
}
