package net.one97.paytm.sprintSdk;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.sprint.sdk.network.HttpMethod;
import com.paytm.sprint.sdk.network.NetworkRequest;
import com.paytm.sprint.sdk.network.SprintDomainRequestInterceptor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p497q7.IJQvNt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 implements SprintDomainRequestInterceptor {
    public final Regex aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;

    public Jg4Z0Io9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = new Regex(".*storefront\\.paytm\\.com.*");
        this.eLbhX59K = "StorefrontDomainInterceptor";
    }

    public final Map aXYSYCVY(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap mapZgyCN88q = p497q7.LNd998w.zgyCN88q();
        Intrinsics.checkNotNullExpressionValue(mapZgyCN88q, "postRequestHeaderForV2(...)");
        linkedHashMap.putAll(mapZgyCN88q);
        String strD3penA = p497q7.LNd998w.d3penA(this.eszJ2B0a);
        if (!IJQvNt.aXYSYCVY(strD3penA)) {
            if (strD3penA == null) {
                strD3penA = "";
            }
            linkedHashMap.put("sso_token", strD3penA);
        }
        linkedHashMap.put("Content-Type", "application/json");
        linkedHashMap.put("source", "Sprint-SDK");
        if (!map.isEmpty()) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.remove("user_id");
        linkedHashMap.remove(CJRConstants.USER_ID);
        return linkedHashMap;
    }

    public final String eszJ2B0a() {
        String property;
        String strN84TFkA9;
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        try {
            String strMK94T = p497q7.LNd998w.mK94T(this.eszJ2B0a);
            String strGA0EO = p497q7.LNd998w.gA0EO(this.eszJ2B0a);
            String str3 = Build.MANUFACTURER;
            String str4 = Build.MODEL;
            String str5 = Build.VERSION.RELEASE;
            String strZ3luKc = p497q7.LNd998w.z3luKc(this.eszJ2B0a);
            try {
                property = System.getProperty("http.agent");
            } catch (Exception unused) {
                property = null;
            }
            try {
                strN84TFkA9 = p497q7.LNd998w.n84TFkA9(this.eszJ2B0a);
            } catch (Exception unused2) {
                strN84TFkA9 = null;
            }
            String strOZ7qYn = p497q7.LNd998w.oZ7qYn(this.eszJ2B0a);
            String strC1pvtY = p497q7.LNd998w.c1pvtY(this.eszJ2B0a);
            try {
                str = strN84TFkA9;
                try {
                    str2 = this.eszJ2B0a.getPackageManager().getPackageInfo(this.eszJ2B0a.getPackageName(), 0).versionName;
                } catch (Exception unused3) {
                    str2 = null;
                }
            } catch (Exception unused4) {
                str = strN84TFkA9;
            }
            if (strOZ7qYn != null) {
                jSONObject.put("ga_id", strOZ7qYn);
            }
            jSONObject.put("experiment_id", "");
            if (strMK94T != null) {
                jSONObject3.put(SDKConstants.LATITUDE, strMK94T);
            }
            if (strGA0EO != null) {
                jSONObject3.put("long", strGA0EO);
            }
            if (property != null) {
                jSONObject4.put("ua", property);
            }
            if (strC1pvtY != null) {
                jSONObject4.put(ContactsConstant.IP, strC1pvtY);
            }
            jSONObject4.put("ip_v6", "");
            jSONObject4.put(p497q7.SFMiYa.INSURANCE_MAKE, str3);
            jSONObject4.put("model", str4);
            jSONObject4.put("osv", str5);
            if (strZ3luKc != null) {
                jSONObject4.put("connection_type", strZ3luKc);
            }
            if (str != null) {
                jSONObject4.put("carrier", str);
            }
            if (strOZ7qYn != null) {
                jSONObject4.put("aaid", strOZ7qYn);
            }
            jSONObject4.put("device_type", "PHONE");
            jSONObject4.put("os", SDKConstants.OS_TYPE);
            jSONObject2.put(PaytmDbTables$ContactLogColumns.USER, jSONObject);
            if (str2 != null) {
                jSONObject2.put("version", str2);
            }
            jSONObject2.put(TransactionDetailsV2Fragment.GOOGLE_GEO, jSONObject3);
            jSONObject2.put(p497q7.SFMiYa.COUNTLY_KEY_DEVICE, jSONObject4);
            jSONObject2.put("channel", SDKConstants.APP);
            jSONObject6.put("current_page", "paytm-home");
            jSONObject6.put("referer_ui_element", "");
            jSONObject5.put("context", jSONObject2);
            jSONObject5.put("tracking", jSONObject6);
            String string = jSONObject5.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception unused5) {
            return "{\"context\":{},\"tracking\":{}}";
        }
    }

    @Override // com.paytm.sprint.sdk.network.SprintRequestInterceptor
    public NetworkRequest intercept(NetworkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.getUrl();
        Objects.toString(request.getMethod());
        String url = request.getUrl();
        if (CJRJarvisApplication.INSTANCE.ivfTYNl()) {
            url = Uri.parse(url).buildUpon().appendQueryParameter("theme", SFConstants.UI_TYPE_DARK).build().toString();
        }
        Map<String, String> mapAXYSYCVY = aXYSYCVY(request.getHeaders());
        mapAXYSYCVY.size();
        mapAXYSYCVY.containsKey("sso_token");
        String strEszJ2B0a = eszJ2B0a();
        strEszJ2B0a.length();
        NetworkRequest networkRequestBuild = request.toBuilder().url(url).method(HttpMethod.POST).headers(mapAXYSYCVY).body(strEszJ2B0a).build();
        HttpMethod method = request.getMethod();
        HttpMethod method2 = networkRequestBuild.getMethod();
        networkRequestBuild.getUrl();
        networkRequestBuild.getBody();
        Objects.toString(method);
        Objects.toString(method2);
        return networkRequestBuild;
    }

    @Override // com.paytm.sprint.sdk.network.SprintDomainRequestInterceptor
    public boolean matches(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.aXYSYCVY.matches(url);
    }
}
