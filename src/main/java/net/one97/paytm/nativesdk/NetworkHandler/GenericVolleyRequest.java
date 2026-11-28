package net.one97.paytm.nativesdk.NetworkHandler;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.GzipUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.SdkException;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 /*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001/Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010 \u001a\u00020!H\u0014J\u0015\u0010\"\u001a\u00020#2\u0006\u0010 \u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\nH\u0014J\u0014\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\nH\u0016J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0006H\u0016J\u0010\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0006H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\n \u0014*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lnet/one97/paytm/nativesdk/NetworkHandler/GenericVolleyRequest;", "T", "Lcom/android/volley/Request;", "method", "", "requestUrl", "", "requestHeaders", "", "requestParams", "", "responseListener", "Lcom/android/volley/Response$Listener;", "errorListener", "Lcom/android/volley/Response$ErrorListener;", "classType", "Ljava/lang/Class;", "<init>", "(ILjava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;Ljava/lang/Class;)V", RkpDetection.RKP_TAG, "kotlin.jvm.PlatformType", "TAG$1", "Ljava/lang/String;", SDKConstants.GA_KEY_RESULT_CODE, "startTime", "", "getStartTime", "()J", "setStartTime", "(J)V", "parseNetworkResponse", "Lcom/android/volley/Response;", "response", "Lcom/android/volley/NetworkResponse;", "deliverResponse", "", "(Ljava/lang/Object;)V", "getParams", "getHeaders", "getPriority", "Lcom/android/volley/Request$Priority;", "getBodyContentType", "deliverError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/android/volley/VolleyError;", "getStatusCode", "jsonString", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class GenericVolleyRequest<T> extends Request<T> {
    private static final String PROTOCOL_CONTENT_TYPE;
    private static final String TAG = "GenericVolleyRequest";

    /* JADX INFO: renamed from: TAG$1, reason: from kotlin metadata */
    private final String TAG;
    private final Class<T> classType;
    private Map<String, String> requestHeaders;
    private Map<String, String> requestParams;
    private final String requestUrl;
    private final Response.Listener<T> responseListener;
    private String resultCode;
    private long startTime;
    public static final int $stable = 8;

    static {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("application/json; charset=%s", Arrays.copyOf(new Object[]{Constants.PROTOCOL_CHARSET}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        PROTOCOL_CONTENT_TYPE = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericVolleyRequest(int i10, String str, Map<String, String> map, Map<String, String> map2, Response.Listener<T> listener, Response.ErrorListener errorListener, Class<T> classType) {
        super(i10, str, errorListener);
        Intrinsics.checkNotNullParameter(classType, "classType");
        this.requestUrl = str;
        this.requestHeaders = map;
        this.requestParams = map2;
        this.responseListener = listener;
        this.classType = classType;
        String name = GenericVolleyRequest.class.getName();
        this.TAG = name;
        this.startTime = System.currentTimeMillis();
        LogUtility.d(name, "=======url====" + str);
        setRetryPolicy(new DefaultRetryPolicy(0, 1, 1.0f));
    }

    private final String getStatusCode(String jsonString) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            if (!jSONObject.has(ScanNPayPaymentsConstants.BODY) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(ScanNPayPaymentsConstants.BODY)) == null) {
                return "0000";
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(SDKConstants.GA_KEY_RESULT_INFO);
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has(SDKConstants.GA_KEY_RESULT_CODE)) {
                String string = jSONObjectOptJSONObject2.getString(SDKConstants.GA_KEY_RESULT_CODE);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.has("code")) {
                return "0000";
            }
            String string2 = jSONObjectOptJSONObject2.getString("code");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        } catch (Exception e10) {
            LogUtility.printStackTrace(this.TAG, e10);
            return "0000";
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3 A[Catch: Exception -> 0x00a1, TRY_LEAVE, TryCatch #6 {Exception -> 0x00a1, blocks: (B:27:0x008a, B:39:0x00a3), top: B:89:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc A[Catch: Exception -> 0x0100, TryCatch #0 {Exception -> 0x0100, blocks: (B:41:0x00b1, B:43:0x00bc, B:45:0x00c4, B:47:0x00d1, B:49:0x00db, B:51:0x00e1, B:52:0x00ee, B:54:0x00f8), top: B:77:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4 A[Catch: Exception -> 0x0100, TryCatch #0 {Exception -> 0x0100, blocks: (B:41:0x00b1, B:43:0x00bc, B:45:0x00c4, B:47:0x00d1, B:49:0x00db, B:51:0x00e1, B:52:0x00ee, B:54:0x00f8), top: B:77:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1 A[Catch: Exception -> 0x0100, TryCatch #0 {Exception -> 0x0100, blocks: (B:41:0x00b1, B:43:0x00bc, B:45:0x00c4, B:47:0x00d1, B:49:0x00db, B:51:0x00e1, B:52:0x00ee, B:54:0x00f8), top: B:77:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee A[Catch: Exception -> 0x0100, TryCatch #0 {Exception -> 0x0100, blocks: (B:41:0x00b1, B:43:0x00bc, B:45:0x00c4, B:47:0x00d1, B:49:0x00db, B:51:0x00e1, B:52:0x00ee, B:54:0x00f8), top: B:77:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8 A[Catch: Exception -> 0x0100, TRY_LEAVE, TryCatch #0 {Exception -> 0x0100, blocks: (B:41:0x00b1, B:43:0x00bc, B:45:0x00c4, B:47:0x00d1, B:49:0x00db, B:51:0x00e1, B:52:0x00ee, B:54:0x00f8), top: B:77:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0113 A[Catch: Exception -> 0x0117, TryCatch #3 {Exception -> 0x0117, blocks: (B:59:0x010d, B:61:0x0113, B:64:0x011a, B:66:0x011e, B:68:0x0122), top: B:83:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:85:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.android.volley.Request
    public void deliverError(VolleyError error) {
        CustomVolleyError customVolleyError;
        String str;
        int i10;
        CustomVolleyError customVolleyError2;
        Response.ErrorListener errorListener;
        Response.ErrorListener errorListener2;
        NetworkResponse networkResponse;
        Intrinsics.checkNotNullParameter(error, "error");
        NetworkResponse networkResponse2 = error.networkResponse;
        boolean z10 = error instanceof TimeoutError;
        String str2 = "";
        if (z10) {
            HashMap map = new HashMap();
            map.put("screenName", "payment-gateway");
            map.put("event_category", "payment_gateway");
            map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
            map.put("event_action", SDKConstants.API_TIME_OUT);
            String str3 = this.requestUrl;
            if (str3 == null) {
                str3 = "";
            }
            map.put("event_label", str3);
            AnalyticsEventUtils.sendGaEvents(map);
        }
        if (z10 && DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
            try {
                customVolleyError = new CustomVolleyError(error.networkResponse, this.requestUrl, "");
                try {
                    customVolleyError.setErrorMsg(SdkException.NETWORK_ERROR);
                    Response.ErrorListener errorListener3 = getErrorListener();
                    if (errorListener3 != null) {
                        errorListener3.onErrorResponse(new CustomVolleyError());
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    e = e10;
                    LogUtility.printStackTrace(this.TAG, e);
                    if ((networkResponse2 != null ? networkResponse2.data : null) != null) {
                        try {
                            byte[] data = networkResponse2.data;
                            Intrinsics.checkNotNullExpressionValue(data, "data");
                            str = new String(data, Charsets.UTF_8);
                            try {
                                i10 = networkResponse2.statusCode;
                                if (i10 != 401) {
                                    customVolleyError2 = new CustomVolleyError(String.valueOf(networkResponse2.statusCode));
                                    try {
                                        customVolleyError2.setErrorMsg(str);
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        customVolleyError2.setUrl(this.requestUrl);
                                        if (PaytmSDK.getCallbackListener() != null) {
                                            if (SDKUtility.getTopActivity() instanceof InstrumentActivity) {
                                                PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError2);
                                                if (!SDKUtility.isAppInvokeFlow()) {
                                                    errorListener.onErrorResponse(new CustomVolleyError(error.networkResponse, this.requestUrl, str));
                                                }
                                            } else if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                                                PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError2);
                                            }
                                            return;
                                        }
                                    } catch (Exception unused2) {
                                    }
                                    customVolleyError = customVolleyError2;
                                } else {
                                    customVolleyError2 = new CustomVolleyError(String.valueOf(networkResponse2.statusCode));
                                    customVolleyError2.setErrorMsg(str);
                                    customVolleyError2.setUrl(this.requestUrl);
                                    if (PaytmSDK.getCallbackListener() != null) {
                                        if (SDKUtility.getTopActivity() instanceof InstrumentActivity) {
                                            PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError2);
                                            if (!SDKUtility.isAppInvokeFlow()) {
                                                errorListener.onErrorResponse(new CustomVolleyError(error.networkResponse, this.requestUrl, str));
                                            }
                                        } else if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                                            PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError2);
                                        }
                                        return;
                                    }
                                    customVolleyError = customVolleyError2;
                                }
                            } catch (Exception unused3) {
                            }
                            str2 = str;
                        } catch (Exception unused4) {
                        }
                    }
                    if (customVolleyError == null) {
                        customVolleyError = new CustomVolleyError(error.networkResponse, this.requestUrl, str2);
                    }
                    errorListener2 = getErrorListener();
                    if (errorListener2 != null) {
                        errorListener2.onErrorResponse(customVolleyError);
                    }
                    networkResponse = error.networkResponse;
                    if (networkResponse != null) {
                        return;
                    } else {
                        return;
                    }
                }
            } catch (Exception e11) {
                e = e11;
                customVolleyError = null;
            }
        } else {
            customVolleyError = null;
        }
        if ((networkResponse2 != null ? networkResponse2.data : null) != null) {
            byte[] data2 = networkResponse2.data;
            Intrinsics.checkNotNullExpressionValue(data2, "data");
            str = new String(data2, Charsets.UTF_8);
            i10 = networkResponse2.statusCode;
            if (i10 != 401 || i10 == 410 || i10 == 480 || i10 == 753 || i10 == 403) {
                customVolleyError2 = new CustomVolleyError(String.valueOf(networkResponse2.statusCode));
                customVolleyError2.setErrorMsg(str);
                customVolleyError2.setUrl(this.requestUrl);
                if (PaytmSDK.getCallbackListener() != null) {
                    if (SDKUtility.getTopActivity() instanceof InstrumentActivity) {
                        PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError2);
                        if (!SDKUtility.isAppInvokeFlow() && !DirectPaymentBL.getInstance().isLinkPaymentFlow() && (errorListener = getErrorListener()) != null) {
                            errorListener.onErrorResponse(new CustomVolleyError(error.networkResponse, this.requestUrl, str));
                        }
                    } else if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                        PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError2);
                    }
                    return;
                }
                customVolleyError = customVolleyError2;
            }
            str2 = str;
        }
        if (customVolleyError == null) {
            customVolleyError = new CustomVolleyError(error.networkResponse, this.requestUrl, str2);
        }
        try {
            errorListener2 = getErrorListener();
            if (errorListener2 != null) {
                errorListener2.onErrorResponse(customVolleyError);
            }
            networkResponse = error.networkResponse;
            if (networkResponse != null || networkResponse.data == null) {
                return;
            }
            HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(this.requestUrl, String.valueOf(System.currentTimeMillis() - this.startTime), error.networkResponse.statusCode, null, SDKConstants.EventType.ApiError);
        } catch (Exception e12) {
            LogUtility.printStackTrace(this.TAG, e12);
        }
    }

    @Override // com.android.volley.Request
    public void deliverResponse(T response) {
        try {
            Response.Listener<T> listener = this.responseListener;
            if (listener != null) {
                listener.onResponse(response);
                HawkEyeEvent hawkEyeEvent = HawkEyeEvent.getInstance(PaytmSDK.getAppContext());
                String str = this.requestUrl;
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.startTime);
                String str2 = this.resultCode;
                Intrinsics.checkNotNull(str2);
                hawkEyeEvent.logApiEvent(str, strValueOf, Integer.parseInt(str2), null, SDKConstants.EventType.ApiLog);
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(this.TAG, e10);
        }
    }

    @Override // com.android.volley.Request
    public String getBodyContentType() {
        try {
            return this.requestParams != null ? "application/x-www-form-urlencoded" : PROTOCOL_CONTENT_TYPE;
        } catch (AuthFailureError e10) {
            LogUtility.printStackTrace(this.TAG, e10);
            return PROTOCOL_CONTENT_TYPE;
        }
    }

    @Override // com.android.volley.Request
    public Map<String, String> getHeaders() throws AuthFailureError {
        if (this.requestHeaders == null) {
            this.requestHeaders = new HashMap();
        }
        Map<String, String> map = this.requestHeaders;
        Intrinsics.checkNotNull(map);
        map.put("Accept-Encoding", "gzip");
        Map<String, String> map2 = this.requestHeaders;
        Intrinsics.checkNotNull(map2);
        return map2;
    }

    @Override // com.android.volley.Request
    public Map<String, String> getParams() throws AuthFailureError {
        if (this.requestParams == null) {
            this.requestParams = new HashMap();
        }
        Map<String, String> map = this.requestParams;
        Intrinsics.checkNotNull(map);
        return map;
    }

    @Override // com.android.volley.Request
    public Request.Priority getPriority() {
        return Request.Priority.NORMAL;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @Override // com.android.volley.Request
    public Response<T> parseNetworkResponse(NetworkResponse response) {
        String str;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            Map<String, String> map = response.headers;
            String str2 = map != null ? map.get("Content-Encoding") : null;
            if (response.data == null) {
                str = "";
            } else if (str2 == null || !Intrinsics.areEqual(str2, "gzip")) {
                byte[] data = response.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                str = new String(data, Charsets.UTF_8);
            } else {
                str = GzipUtils.convertString(GzipUtils.convertReader(response.data));
            }
            this.resultCode = getStatusCode(str);
            LogUtility.d(this.TAG, "=====response======" + str);
            if (Intrinsics.areEqual(this.classType, String.class)) {
                Response<T> responseSuccess = Response.success(str, HttpHeaderParser.parseCacheHeaders(response));
                Intrinsics.checkNotNull(responseSuccess, "null cannot be cast to non-null type com.android.volley.Response<T of net.one97.paytm.nativesdk.NetworkHandler.GenericVolleyRequest>");
                return responseSuccess;
            }
            Response<T> responseSuccess2 = Response.success(new Gson().fromJson(str, (Class) this.classType), HttpHeaderParser.parseCacheHeaders(response));
            Intrinsics.checkNotNull(responseSuccess2);
            return responseSuccess2;
        } catch (Exception e10) {
            LogUtility.d("VolleyPostRequest", e10.toString());
            Response<T> responseError = Response.error(new CustomVolleyError(response, this.requestUrl, e10.getLocalizedMessage()));
            Intrinsics.checkNotNull(responseError);
            return responseError;
        }
    }

    public final void setStartTime(long j10) {
        this.startTime = j10;
    }
}
