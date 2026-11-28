package net.one97.paytm.phoenix.bridgeHandlers;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;
import p423nn.FraudSms;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BridgeHandlerUtils {
    public static final BridgeHandlerUtils eszJ2B0a = new BridgeHandlerUtils();

    public final String aXYSYCVY(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject params = event.getParams();
        if (params != null) {
            return params.optString("data");
        }
        return null;
    }

    public final boolean dUI84(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }

    public final JSONObject eLbhX59K() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", "HS256");
        jSONObject.put("typ", "JWT");
        return jSONObject;
    }

    public final JSONObject eszJ2B0a(String key, String json) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(key, json);
        return jSONObject;
    }

    public final HashMap ivfTYNl(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Gson gson = new Gson();
        Type type = new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.phoenix.bridgeHandlers.BridgeHandlerUtils$getMapFromJSON$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Object objFromJson = gson.fromJson(jsonString, type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (HashMap) objFromJson;
    }

    public final boolean oZ7qYn(String str) {
        return str == null || str.length() == 0;
    }

    public final String osx7Pl0E(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject params = event.getParams();
        if (params != null) {
            return params.optString("type");
        }
        return null;
    }

    public final boolean rjljd6i(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }

    public final String zDWsfFRp(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject params = event.getParams();
        if (params != null) {
            return params.optString("funcName");
        }
        return null;
    }

    public final boolean zPJpxWz(FraudSms data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return TextUtils.isEmpty(data.getSenderId()) || TextUtils.isEmpty(data.getIdDeviceSmsDb()) || TextUtils.isEmpty(data.getSmsBody()) || data.getSmsTimestamp() == 0;
    }
}
