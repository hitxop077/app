package net.one97.paytm.phoenix.util;

import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH {
    public static MY3jR aXYSYCVY;
    public static final JQAVH eszJ2B0a = new JQAVH();
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

        void bankEMI(JSONObject jSONObject, JSONObject jSONObject2);

        void eLbhX59K(JSONObject jSONObject, JSONObject jSONObject2);

        void eszJ2B0a(PaytmSDKRequestClient.CheckoutResponseData checkoutResponseData);

        void onCheckoutError(PaytmSDKRequestClient.ApiResponseError apiResponseError);

        void resetStep();

        void zDWsfFRp(JSONObject jSONObject);
    }

    public final void aXYSYCVY(MY3jR mY3jR) {
        aXYSYCVY = mY3jR;
    }

    public final MY3jR eszJ2B0a() {
        return aXYSYCVY;
    }
}
