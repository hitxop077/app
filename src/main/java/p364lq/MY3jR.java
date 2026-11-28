package p364lq;

import android.app.Activity;
import android.content.Context;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import java.util.HashMap;
import net.one97.paytm.common.entity.wallet.CJRBank;
import net.one97.paytm.common.entity.wallet.CJRBankDetails;
import net.one97.paytm.common.entity.wallet.CJRBranch;
import net.one97.paytm.common.entity.wallet.CJRCity;
import net.one97.paytm.common.entity.wallet.CJRState;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.O0DWnU;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p601tl.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static String aXYSYCVY = "bankName";
    public static String dUI84 = "platformName";
    public static String eLbhX59K = "request";
    public static String eszJ2B0a = "ssotoken";
    public static String ivfTYNl = "127.0.0.1";
    public static String oZ7qYn = "operationType";
    public static String osx7Pl0E = "PayTM";
    public static String rjljd6i = "P2B_TRANSFER";
    public static String zDWsfFRp = "ipAddress";

    public static void aXYSYCVY(Activity activity, PaytmCommonApiListener paytmCommonApiListener) {
        if (activity == null) {
            return;
        }
        String strUTIfLNK0 = GTMLoader.pGHyP().uTIfLNK0();
        if (URLUtil.isValidUrl(strUTIfLNK0)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(activity, strUTIfLNK0);
            HashMap map = new HashMap();
            map.put(eszJ2B0a, O0DWnU.oZ7qYn(activity));
            LNd998w.aXYSYCVY(activity, strAXYSYCVY, paytmCommonApiListener, map, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRBank(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public static void eLbhX59K(Activity activity, String str, String str2, String str3, PaytmCommonApiListener paytmCommonApiListener) {
        if (activity == null) {
            return;
        }
        String strUTIfLNK0 = GTMLoader.pGHyP().uTIfLNK0();
        if (URLUtil.isValidUrl(strUTIfLNK0)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(activity, strUTIfLNK0);
            HashMap map = new HashMap();
            map.put(eszJ2B0a, O0DWnU.oZ7qYn(activity));
            map.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(aXYSYCVY, str);
                jSONObject2.put("state", str2);
                jSONObject2.put("city", str3);
                jSONObject.put(eLbhX59K, jSONObject2);
                jSONObject.put(zDWsfFRp, ivfTYNl);
                jSONObject.put(dUI84, osx7Pl0E);
                jSONObject.put(oZ7qYn, rjljd6i);
                jSONObject.put("channel", "MP-ANDROID");
                String strANB31q = Lx1jI.aNB31q(activity);
                if (strANB31q != null) {
                    jSONObject.put("version", strANB31q);
                }
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            LNd998w.aXYSYCVY(activity, strAXYSYCVY, paytmCommonApiListener, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRBranch(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public static void eszJ2B0a(Context context, String str, PaytmCommonApiListener paytmCommonApiListener) {
        if (context == null) {
            return;
        }
        String strJAM6dcNA = GTMLoader.pGHyP().jAM6dcNA();
        if (URLUtil.isValidUrl(strJAM6dcNA)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(context, strJAM6dcNA);
            HashMap map = new HashMap();
            map.put(eszJ2B0a, O0DWnU.oZ7qYn(context));
            map.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ifscCode", str);
                jSONObject.put(eLbhX59K, jSONObject2);
                jSONObject.put(zDWsfFRp, ivfTYNl);
                jSONObject.put(dUI84, osx7Pl0E);
                jSONObject.put(oZ7qYn, rjljd6i);
                jSONObject.put("channel", "MP-ANDROID");
                String strANB31q = Lx1jI.aNB31q(context);
                if (strANB31q != null) {
                    jSONObject.put("version", strANB31q);
                }
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            LNd998w.aXYSYCVY(context, strAXYSYCVY, paytmCommonApiListener, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRBankDetails(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public static void ivfTYNl(Activity activity, String str, PaytmCommonApiListener paytmCommonApiListener) {
        if (activity == null) {
            return;
        }
        String strUTIfLNK0 = GTMLoader.pGHyP().uTIfLNK0();
        if (URLUtil.isValidUrl(strUTIfLNK0)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(activity, strUTIfLNK0);
            HashMap map = new HashMap();
            map.put(eszJ2B0a, O0DWnU.oZ7qYn(activity));
            map.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(aXYSYCVY, str);
                jSONObject.put(eLbhX59K, jSONObject2);
                jSONObject.put(zDWsfFRp, ivfTYNl);
                jSONObject.put(dUI84, osx7Pl0E);
                jSONObject.put(oZ7qYn, rjljd6i);
                jSONObject.put("channel", "MP-ANDROID");
                String strANB31q = Lx1jI.aNB31q(activity);
                if (strANB31q != null) {
                    jSONObject.put("version", strANB31q);
                }
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            LNd998w.aXYSYCVY(activity, strAXYSYCVY, paytmCommonApiListener, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRState(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public static void zDWsfFRp(Activity activity, String str, String str2, PaytmCommonApiListener paytmCommonApiListener) {
        if (activity == null) {
            return;
        }
        String strUTIfLNK0 = GTMLoader.pGHyP().uTIfLNK0();
        if (URLUtil.isValidUrl(strUTIfLNK0)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(activity, strUTIfLNK0);
            HashMap map = new HashMap();
            map.put(eszJ2B0a, O0DWnU.oZ7qYn(activity));
            map.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(aXYSYCVY, str);
                jSONObject2.put("state", str2);
                jSONObject.put(eLbhX59K, jSONObject2);
                jSONObject.put(zDWsfFRp, ivfTYNl);
                jSONObject.put(dUI84, osx7Pl0E);
                jSONObject.put(oZ7qYn, rjljd6i);
                jSONObject.put("channel", "MP-ANDROID");
                String strANB31q = Lx1jI.aNB31q(activity);
                if (strANB31q != null) {
                    jSONObject.put("version", strANB31q);
                }
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            LNd998w.aXYSYCVY(activity, strAXYSYCVY, paytmCommonApiListener, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRCity(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }
}
