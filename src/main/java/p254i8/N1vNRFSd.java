package p254i8;

import android.content.Context;
import android.util.Base64;
import com.google.gson.Gson;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.models.events.request.PBHawkEyeEventRequest;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd extends UvR31Td {
    public N1vNRFSd(Context context) {
        super(context);
    }

    public final AXWzg4r eszJ2B0a(PBHawkEyeEventRequest pBHawkEyeEventRequest, String url, String token, Map map) {
        this.aXYSYCVY = new Gson().toJson(pBHawkEyeEventRequest);
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        try {
            token = Base64.encodeToString((((String) map.get("error_sdk_app_id")) + SFMiYa.COLON + ((String) map.get("error_sdk_mapper"))).getBytes("UTF-8"), 10);
        } catch (UnsupportedEncodingException e10) {
            PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
        }
        Context context = this.eszJ2B0a;
        String requestBody = this.aXYSYCVY;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(token, "token");
        QChIE25g qChIE25g = new QChIE25g(url, requestBody, token);
        qChIE25g.gmzPK = true;
        qChIE25g.fdmP9GD = context;
        qChIE25g.eszJ2B0a();
        UjGBKKw ujGBKKw = qChIE25g.vo5p9AUA;
        AXWzg4r aXWzg4r = new AXWzg4r();
        int i10 = ujGBKKw.eszJ2B0a;
        if (i10 == 1) {
            aXWzg4r.aXYSYCVY = "Network Error";
            aXWzg4r.eszJ2B0a = false;
        } else if (i10 == 200 || i10 == 202) {
            aXWzg4r.aXYSYCVY = null;
            aXWzg4r.eszJ2B0a = true;
        } else if (i10 == 403) {
            aXWzg4r.aXYSYCVY = "Forbidden";
            aXWzg4r.eLbhX59K = true;
            aXWzg4r.eszJ2B0a = false;
        } else if (i10 == 500) {
            aXWzg4r.aXYSYCVY = "Server Error";
            aXWzg4r.eszJ2B0a = false;
        } else if (i10 == 400) {
            aXWzg4r.aXYSYCVY = "Invalid Request";
            aXWzg4r.eLbhX59K = true;
            aXWzg4r.eszJ2B0a = false;
            aXWzg4r.zDWsfFRp = true;
        } else if (i10 != 401) {
            aXWzg4r.aXYSYCVY = "UnKnown Error";
            aXWzg4r.eszJ2B0a = false;
        } else {
            aXWzg4r.aXYSYCVY = "Unauthorized";
            aXWzg4r.eLbhX59K = true;
            aXWzg4r.eszJ2B0a = false;
        }
        return aXWzg4r;
    }
}
