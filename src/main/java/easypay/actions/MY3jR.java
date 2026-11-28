package easypay.actions;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.Gson;
import com.paytm.sprint.sdk.SprintConfig;
import easypay.listeners.NetworkRequestListener;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.Constants;
import easypay.utils.AssistLogs;
import easypay.utils.d;
import java.io.IOException;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static OkHttpClient eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            MY3jR.eszJ2B0a = null;
        }
    }

    /* JADX INFO: renamed from: easypay.actions.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1343MY3jR implements Callback {
        public final /* synthetic */ NetworkRequestListener njNibPNp;

        public C1343MY3jR(NetworkRequestListener networkRequestListener) {
            this.njNibPNp = networkRequestListener;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            this.njNibPNp.onFailure(iOException.getMessage());
            if (AssistMerchantDetails.getInstance().getListener() != null) {
                AssistMerchantDetails.getInstance().getListener().onApiError(iOException.getMessage());
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            if (response.body() != null) {
                try {
                    ResponseBody responseBodyBody = response.body();
                    Objects.requireNonNull(responseBodyBody);
                    this.njNibPNp.onSuccess(responseBodyBody.string());
                } catch (Exception e10) {
                    AssistLogs.printError("EXCEPTION", MY3jR.class, e10);
                }
            }
        }
    }

    public static void aXYSYCVY() {
        OkHttpClient okHttpClient = eszJ2B0a;
        if (okHttpClient != null && okHttpClient.dispatcher().queuedCalls().size() == 0) {
            eszJ2B0a = null;
        } else if (eszJ2B0a != null) {
            new Handler().postDelayed(new AAnYcst(), SprintConfig.DEFAULT_CACHE_TIMEOUT);
        }
    }

    public static void dUI84(Request request, NetworkRequestListener networkRequestListener) {
        if (eszJ2B0a == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            eszJ2B0a = builder.connectTimeout(10L, timeUnit).readTimeout(15L, timeUnit).build();
        }
        try {
            FirebasePerfOkHttpClient.enqueue(eszJ2B0a.newCall(request), new C1343MY3jR(networkRequestListener));
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", MY3jR.class, e10);
        }
    }

    public static void eLbhX59K(String str, NetworkRequestListener networkRequestListener, String str2) {
        try {
            AssistLogs.printLog("Get Unique Assist API:" + str, MY3jR.class.getSimpleName());
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Constants.EVENTS_BANK_NAME, jSONObject.getString(Constants.EXTRA_BANK_CODE));
            jSONObject2.put("payMode", jSONObject.getString(Constants.EXTRA_BANK_PAYTYPE));
            if (jSONObject.getString(Constants.EXTRA_BANK_PAYTYPE).equals("NB")) {
                jSONObject2.put(Constants.EXTRA_BANK_SCHEME, (Object) null);
            } else {
                jSONObject2.put(Constants.EXTRA_BANK_SCHEME, jSONObject.getString(Constants.EXTRA_BANK_SCHEME));
            }
            jSONObject2.put("orderId", AssistMerchantDetails.getInstance().getOrderId());
            jSONObject2.put("mid", AssistMerchantDetails.getInstance().getMid());
            jSONObject2.put("deviceType", "ANDROID");
            AssistLogs.printLog("requestBody:" + jSONObject2.toString(), MY3jR.class.getSimpleName());
            ivfTYNl(str, RequestBody.create(Constants.JSON, jSONObject2.toString()), oZ7qYn(), networkRequestListener);
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", MY3jR.class, e10);
        }
    }

    public static void ivfTYNl(String str, RequestBody requestBody, Headers headers, NetworkRequestListener networkRequestListener) {
        AssistLogs.printLog(" URL: " + str, MY3jR.class.getSimpleName());
        dUI84(new Request.Builder().url(str).headers(headers).post(requestBody).build(), networkRequestListener);
    }

    public static Headers oZ7qYn() {
        return new Headers.Builder().add("midParam", AssistMerchantDetails.getInstance().getMid() != null ? AssistMerchantDetails.getInstance().getMid() : "").add("pkgName", AssistMerchantDetails.getInstance().getActivity() != null ? AssistMerchantDetails.getInstance().getActivity().getPackageName() : "").build();
    }

    public static void osx7Pl0E(ConcurrentHashMap concurrentHashMap, NetworkRequestListener networkRequestListener) {
        String json = new Gson().toJson(concurrentHashMap);
        AssistLogs.printLog("analytics log map-json:" + json, MY3jR.class.getSimpleName());
        AssistLogs.printLog("Events Log API:" + Constants.EventUrl, MY3jR.class.getSimpleName());
        ivfTYNl(Constants.EventUrl, RequestBody.create(Constants.JSON, json), oZ7qYn(), networkRequestListener);
    }

    public static void zDWsfFRp(String str, String str2, String str3, String str4, String str5, Context context, JSONObject jSONObject, NetworkRequestListener networkRequestListener) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            String strYxejkub = p497q7.LNd998w.yxejkub(context);
            jSONObject.put(Constants.RISK_EVENT_LINK_ID, str);
            jSONObject.put("orderId", str5);
            jSONObject.put("transactionId", str3);
            jSONObject3.put("deviceId", strYxejkub);
            jSONObject4.put("appVersion", str2);
            jSONObject4.put(Constants.RISK_WEBSITE_LANGUAGE, Locale.getDefault().getLanguage());
            jSONObject4.put(Constants.RISK_CLIENT_IP, d.aXYSYCVY(true));
            jSONObject4.put("extendInfo", jSONObject3.toString());
            jSONObject4.put("osType", "ANDROID");
            jSONObject4.put(Constants.RISK_TERMINAL_TYPE, SDKConstants.APP);
            jSONObject4.put(Constants.RISK_MERCHANT_APP_VERSION, str2);
            jSONObject2.put(Constants.RISK_ENV_INFO, jSONObject4);
            jSONObject2.put(Constants.RISK_OCCURRENCE_TIME, d.rjljd6i());
            jSONObject2.put("paytmUserId", str4);
            jSONObject2.put(Constants.RISK_BIZ_SCENE, "ASSIST_DATA_ANALYZE");
            jSONObject2.put("extendInfo", jSONObject.toString());
            AssistLogs.printLog("Risk API Url:https://riskengine.paytm.com/risk/policy/nonstandard/asyncConsult", MY3jR.class.getSimpleName());
            AssistLogs.printLog("Risk API Request:" + jSONObject2.toString(), MY3jR.class.getSimpleName());
            RequestBody requestBodyCreate = RequestBody.create(Constants.JSON, jSONObject2.toString());
            if (!TextUtils.isEmpty(AssistMerchantDetails.getInstance().getClientID()) && !TextUtils.isEmpty(AssistMerchantDetails.getInstance().getSecretKey())) {
                Headers headersBuild = new Headers.Builder().add(Constants.KEY_JWT_TOKEN, easypay.utils.AAnYcst.eszJ2B0a(AssistMerchantDetails.getInstance().getClientID(), AssistMerchantDetails.getInstance().getSecretKey())).build();
                AssistLogs.printLog(YiyAhAFssd.EbrR + str, MY3jR.class);
                ivfTYNl(Constants.RISK_ASYNC_API_URL, requestBodyCreate, headersBuild, networkRequestListener);
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", MY3jR.class, e10);
        }
    }
}
