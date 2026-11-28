package p454op;

import android.content.Intent;
import android.net.Uri;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class RFQ3AA8 {
    public static Intent aXYSYCVY(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        return intent;
    }

    public static String eszJ2B0a(int i10, int i11, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("transferMode", i10);
            jSONObject.put("mode", i11);
            jSONObject.put("vpa", str);
            jSONObject.put(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, str2);
            jSONObject.put("bankAccountNumber", str3);
            jSONObject.put("ifsc", str4);
            jSONObject.put("primaryPhoneNumber", str5);
            jSONObject.put(SDKConstants.KEY_MERCHANT_ID, str6);
            jSONObject.put("shouldOverrideCustomerIDPriority", bool);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
