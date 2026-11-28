package net.one97.paytm.phoenix;

import android.content.Context;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Si.LNd998w {
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;

        public MY3jR(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // Si.LNd998w
        public void aXYSYCVY(Wi.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a.aXYSYCVY(rfq3aa8);
        }

        @Override // Si.LNd998w
        public void eszJ2B0a(Wi.RFQ3AA8 rfq3aa8) {
            JSONObject jSONObject = new JSONObject(rfq3aa8 != null ? rfq3aa8.eszJ2B0a() : null);
            if (jSONObject.has(ScanNPayPaymentsConstants.BODY)) {
                YcaGN ycaGN = YcaGN.eszJ2B0a;
                String strOptString = jSONObject.optJSONObject(ScanNPayPaymentsConstants.BODY).optString("callbackUrl");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                ycaGN.eszJ2B0a("PhoenixRequestHelper", strOptString);
                RFQ3AA8 rfq3aa9 = this.eszJ2B0a;
                String strOptString2 = jSONObject.optJSONObject(ScanNPayPaymentsConstants.BODY).optString("callbackUrl");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                rfq3aa9.eszJ2B0a(new AAnYcst(strOptString2));
            }
        }
    }

    public final JSONObject aXYSYCVY(String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestTimestamp", System.currentTimeMillis());
        jSONObject.put("txnToken", str);
        jSONObject.put("version", "v2");
        jSONObject.put("channelId", "WAP");
        jSONObject.put(SDKConstants.KEY_SSO_TOKEN, str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ScanNPayPaymentsConstants.HEAD, jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("orderId", str4);
        jSONObject3.put("mid", str3);
        jSONObject2.put(ScanNPayPaymentsConstants.BODY, jSONObject3);
        return jSONObject2;
    }

    public final void eszJ2B0a(String str, String str2, String str3, String str4, String url, Context context, RFQ3AA8 listener) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        JSONObject jSONObjectAXYSYCVY = aXYSYCVY(str, str2, str3, str4);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Content-Type", "application/json");
        linkedHashMap.put("Accept-Charset", "UTF-8");
        net.one97.paytm.phoenix.util.JmXmcSi.eszJ2B0a.aXYSYCVY(url, jSONObjectAXYSYCVY, "post", linkedHashMap, context, new MY3jR(listener), new HashMap(), Boolean.FALSE);
    }
}
