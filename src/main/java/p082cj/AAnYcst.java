package p082cj;

import com.google.gson.Gson;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final String aXYSYCVY = "payment_intent";
    public static final String eLbhX59K = "payment_offers_applied";
    public static final String zDWsfFRp = "payment_emiOffers";
    public static final String ivfTYNl = "paymentContext";
    public static final String osx7Pl0E = "additionalInfo";
    public static final String dUI84 = "step";

    public final JSONObject aXYSYCVY(PaytmSDKRequestClient.CallbackData callbackData) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(dUI84, "payment_intent_change");
        jSONObject.put(aXYSYCVY, new JSONArray(new Gson().toJson(callbackData != null ? callbackData.getPaymentIntents() : null)));
        jSONObject.put(eLbhX59K, callbackData != null ? callbackData.getOfferBody() : null);
        jSONObject.put(osx7Pl0E, callbackData != null ? callbackData.getAdditionalInfo() : null);
        return jSONObject;
    }

    public final JSONObject eszJ2B0a(PaytmSDKRequestClient.CallbackData callbackData) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(aXYSYCVY, (callbackData == null || callbackData.getPaymentIntents() == null) ? null : new JSONArray(new Gson().toJson(callbackData.getPaymentIntents())));
        jSONObject2.put(eLbhX59K, callbackData != null ? callbackData.getOfferBody() : null);
        jSONObject2.put(zDWsfFRp, callbackData != null ? callbackData.getEmiOffers() : null);
        jSONObject2.put(osx7Pl0E, callbackData != null ? callbackData.getAdditionalInfo() : null);
        jSONObject.put(ivfTYNl, jSONObject2);
        jSONObject.put(dUI84, "payment_intent_proceed");
        return jSONObject;
    }
}
