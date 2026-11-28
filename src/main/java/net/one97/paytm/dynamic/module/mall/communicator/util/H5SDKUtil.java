package net.one97.paytm.dynamic.module.mall.communicator.util;

import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.storefront.utils.LogUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class H5SDKUtil {
    public static HashMap<String, Object> getH5Data(H5Event h5Event) {
        JSONObject jSONObjectOptJSONObject = h5Event.getParams().optJSONObject("data");
        HashMap<String, Object> map = new HashMap<>();
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.optString(next));
            }
        }
        return map;
    }

    public static Map<String, Object> getH5Object(JSONObject jSONObject, String str) {
        try {
            return (HashMap) new Gson().fromJson(jSONObject.get(str).toString(), HashMap.class);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    public static JSONObject getJsonObject(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str) || jSONObject.optJSONObject(str) == null) {
            return null;
        }
        return jSONObject.optJSONObject(str);
    }

    public static String getString(JSONObject jSONObject, String str) {
        return (jSONObject == null || !jSONObject.has(str)) ? "" : String.valueOf(jSONObject.opt(str));
    }
}
