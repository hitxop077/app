package com.paytm.paymentsettings.common.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.ApiPriorityUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class MY3jR {
    public static volatile MY3jR zDWsfFRp;
    public String aXYSYCVY = ApiPriorityUtils.HAWK_EYE_URL;
    public HashMap eLbhX59K;
    public Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends IJRPaytmDataModel {
        String value;

        public AAnYcst() {
        }

        public String getValue() {
            return this.value;
        }

        public IJRPaytmDataModel parseResponse(String str, com.google.gsonhtcfix.LNd998w lNd998w) throws Exception {
            AAnYcst aAnYcst = MY3jR.this.new AAnYcst();
            aAnYcst.setValue(str);
            return aAnYcst;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    /* JADX INFO: renamed from: com.paytm.paymentsettings.common.utils.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1189MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ String njNibPNp;

        public C1189MY3jR(String str) {
            this.njNibPNp = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            networkCustomError.getAlertTitle();
            networkCustomError.getMessage();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            ((AAnYcst) iJRPaytmDataModel).getValue();
        }
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
        HashMap map = new HashMap();
        this.eLbhX59K = map;
        map.put("authorization", "Basic YW5kcm9pZC1wcm9kOjRZWUVDdkNSSnhmTHcwVjJDM1ZNZWVpRUZoazdhSGV3");
        this.eLbhX59K.put("Content-Type", "application/json");
    }

    public static MY3jR eszJ2B0a(Context context) {
        if (zDWsfFRp == null) {
            synchronized (MY3jR.class) {
                try {
                    if (zDWsfFRp == null) {
                        zDWsfFRp = new MY3jR(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return zDWsfFRp;
    }

    public void aXYSYCVY(boolean z10, String str, long j10, String str2, int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", "");
            jSONObject.put("deviceManufacturer", Build.MANUFACTURER);
            jSONObject.put("osType", "android");
            jSONObject.put("osVersion", Build.VERSION.SDK_INT);
            jSONObject.put("origin", "");
            jSONObject.put(PayUtility.DEVICE_NAME, Build.MODEL);
            LNd998w.MY3jR mY3jR = LNd998w.eszJ2B0a;
            jSONObject.put("deviceId", mY3jR.eLbhX59K(this.eszJ2B0a));
            jSONObject.put("clientId", "android-debug");
            JSONObject jSONObject2 = new JSONObject();
            if (z10) {
                jSONObject2.put("eventType", SDKConstants.EventType.ApiError);
            } else {
                jSONObject2.put("eventType", SDKConstants.EventType.ApiLog);
            }
            jSONObject2.put(SFMiYa.KEY_RESPONSE_TYPE, "json");
            jSONObject2.put("userFacing", false);
            String strZDWsfFRp = mY3jR.zDWsfFRp(this.eszJ2B0a);
            if (!TextUtils.isEmpty(strZDWsfFRp)) {
                jSONObject2.put("networkType", strZDWsfFRp);
            }
            jSONObject2.put("responseTime", str2);
            jSONObject2.put("verticalName", "Payment Gateway");
            jSONObject2.put("responseCode", i10);
            jSONObject2.put("timestamp", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).format(new Date(j10)));
            jSONObject2.put("uri", str);
            try {
                PackageInfo packageInfo = this.eszJ2B0a.getPackageManager().getPackageInfo(this.eszJ2B0a.getPackageName(), 0);
                jSONObject2.put("appVersionCode", packageInfo.versionCode);
                jSONObject2.put("appVersion", packageInfo.versionName);
            } catch (Exception e10) {
                com.paytm.paymentsettings.common.utils.AAnYcst.eszJ2B0a(e10);
            }
            jSONObject2.put("flowName", "online_payments");
            jSONObject2.put("mid", "");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("events", jSONArray);
            new CJRCommonNetworkCallBuilder().setContext(this.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.AUTH).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("HawkEye").setType(CJRCommonNetworkCall.MethodType.POST).setUrl(this.aXYSYCVY).setRequestHeaders(this.eLbhX59K).setRequestBody(jSONObject.toString()).setModel(new AAnYcst()).setPaytmCommonApiListener(new C1189MY3jR(str)).build().performNetworkRequest();
        } catch (JSONException e11) {
            com.paytm.paymentsettings.common.utils.AAnYcst.eszJ2B0a(e11);
        } catch (Exception e12) {
            com.paytm.paymentsettings.common.utils.AAnYcst.eszJ2B0a(e12);
        }
    }
}
