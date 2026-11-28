package Lp;

import android.content.Context;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;
import java.util.UUID;
import net.one97.paytm.common.entity.verifier.CJRVerifierDoVerify;
import net.one97.paytm.common.entity.verifier.CJRVerifierDoView;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.O0DWnU;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.AliKj1I;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p601tl.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AAnYcst {
    public static void aXYSYCVY(Context context, PaytmCommonApiListener paytmCommonApiListener, String str, String str2, String str3) {
        String strOsx7Pl0E;
        if (context == null) {
            return;
        }
        String strUGNMI = GTMLoader.pGHyP().uGNMI();
        if (URLUtil.isValidUrl(strUGNMI)) {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            try {
                strOsx7Pl0E = osx7Pl0E(context, str, str2, str3);
            } catch (JSONException e10) {
                e10.getMessage();
                strOsx7Pl0E = "";
            }
            LNd998w.aXYSYCVY(context, strUGNMI, paytmCommonApiListener, map, null, CJRCommonNetworkCall.MethodType.POST, strOsx7Pl0E, new CJRVerifierDoVerify(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public static String dUI84(Context context, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("verifyId", str);
        jSONObject.put("method", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ScanNPayPaymentsConstants.HEAD, zPJpxWz("alipayplus.risk.identify.doView"));
        jSONObject2.put(ScanNPayPaymentsConstants.BODY, jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("request", jSONObject2);
        jSONObject3.put("signature", MY3jR.ivfTYNl(context, jSONObject2.toString()));
        return jSONObject3.toString();
    }

    public static void eLbhX59K(Context context, PaytmCommonApiListener paytmCommonApiListener, String str, String str2) {
        String strDUI84;
        if (context == null) {
            return;
        }
        String strO8XBpFs = GTMLoader.pGHyP().o8XBpFs();
        if (URLUtil.isValidUrl(strO8XBpFs)) {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            try {
                strDUI84 = dUI84(context, str, str2);
            } catch (JSONException e10) {
                e10.getMessage();
                strDUI84 = "";
            }
            LNd998w.aXYSYCVY(context, strO8XBpFs, paytmCommonApiListener, map, null, CJRCommonNetworkCall.MethodType.POST, strDUI84, new CJRVerifierDoView(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public static void eszJ2B0a(Context context, String str, PaytmCommonApiListener paytmCommonApiListener) {
        if (context != null && URLUtil.isValidUrl(str)) {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("userToken", O0DWnU.oZ7qYn(context));
            } catch (JSONException e10) {
                e10.getMessage();
            }
            map.put("channel", "MOB");
            map.put("client", "androidapp");
            map.put("Accept", "application/json");
            map.put("Authorization", jSONObject.toString());
        }
    }

    public static String ivfTYNl() {
        return UUID.randomUUID().toString() + new SimpleDateFormat(SFMiYa.TIME_FORMAT_MSGID).format(new Date());
    }

    public static String oZ7qYn() {
        return RFQ3AA8.eLbhX59K() ? "VVR" : "2017090121251700085138";
    }

    public static String osx7Pl0E(Context context, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", str3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("verifyId", str);
        jSONObject2.put("method", str2);
        jSONObject2.put("validateData", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(ScanNPayPaymentsConstants.HEAD, zPJpxWz("alipayplus.risk.identify.doVerify"));
        jSONObject3.put(ScanNPayPaymentsConstants.BODY, jSONObject2);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("request", jSONObject3);
        jSONObject4.put("signature", MY3jR.ivfTYNl(context, jSONObject3.toString()));
        return jSONObject4.toString();
    }

    public static String rjljd6i() {
        if (RFQ3AA8.eLbhX59K()) {
            return "VVR";
        }
        return AliKj1I.eszJ2B0a() ? "9a071762-a499-4bd9-914a-4361e7c3f4bc" : Lx1jI.jNLC3lHE();
    }

    public static String zDWsfFRp() {
        TimeZone timeZone = TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'+05:30'");
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat.format(new Date());
    }

    public static JSONObject zPJpxWz(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accessToken", "234567a");
        jSONObject.put("reqTime", zDWsfFRp());
        jSONObject.put("reqMsgId", ivfTYNl());
        jSONObject.put(PaymentBankConstants.ARG_BANK_CLIENT_SECRET, rjljd6i());
        jSONObject.put("clientId", oZ7qYn());
        jSONObject.put("function", str);
        jSONObject.put("version", "fixed-a");
        return jSONObject;
    }
}
