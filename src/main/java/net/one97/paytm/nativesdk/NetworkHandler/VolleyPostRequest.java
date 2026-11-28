package net.one97.paytm.nativesdk.NetworkHandler;

import android.app.Activity;
import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.gson.Gson;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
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
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class VolleyPostRequest extends Request {
    private static final String PROTOCOL_CHARSET = "utf-8";
    private static final String PROTOCOL_CONTENT_TYPE = String.format("application/json; charset=%s", "utf-8");
    private static final String TAG = "VolleyPostRequest";
    private Class classType;
    private Response.ErrorListener mErrorListener;
    private Map<String, String> mHeaders;
    private boolean mIsFromHawkEye;
    private Response.Listener mListener;
    private Map<String, String> mParams;
    private final String mRequestBody;
    private String mUrl;
    private Request.Priority requestPriority;
    private String resultCode;
    private long startTime;

    public VolleyPostRequest(int i10, String str, Map<String, String> map, Map<String, String> map2, String str2, Response.Listener listener, Response.ErrorListener errorListener) {
        super(i10, str, errorListener);
        this.mIsFromHawkEye = false;
        this.mHeaders = map;
        this.mRequestBody = str2;
        this.mParams = map2;
        this.mUrl = str;
        this.mListener = listener;
        this.mErrorListener = errorListener;
        this.startTime = System.currentTimeMillis();
    }

    private void getStatusCode(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has(ScanNPayPaymentsConstants.BODY)) {
                this.resultCode = "0000";
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ScanNPayPaymentsConstants.BODY);
            if (jSONObjectOptJSONObject == null) {
                this.resultCode = "0000";
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(SDKConstants.GA_KEY_RESULT_INFO);
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has(SDKConstants.GA_KEY_RESULT_CODE)) {
                this.resultCode = jSONObjectOptJSONObject2.getString(SDKConstants.GA_KEY_RESULT_CODE);
            } else if (jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.has("code")) {
                this.resultCode = "0000";
            } else {
                this.resultCode = jSONObjectOptJSONObject2.getString("code");
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @Override // com.android.volley.Request, java.lang.Comparable
    public int compareTo(Object obj) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[Catch: Exception -> 0x00d1, TryCatch #6 {Exception -> 0x00d1, blocks: (B:36:0x009f, B:38:0x00aa, B:40:0x00b2, B:41:0x00bd, B:43:0x00c7), top: B:81:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2 A[Catch: Exception -> 0x00d1, TryCatch #6 {Exception -> 0x00d1, blocks: (B:36:0x009f, B:38:0x00aa, B:40:0x00b2, B:41:0x00bd, B:43:0x00c7), top: B:81:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd A[Catch: Exception -> 0x00d1, TryCatch #6 {Exception -> 0x00d1, blocks: (B:36:0x009f, B:38:0x00aa, B:40:0x00b2, B:41:0x00bd, B:43:0x00c7), top: B:81:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[Catch: Exception -> 0x00d1, TRY_LEAVE, TryCatch #6 {Exception -> 0x00d1, blocks: (B:36:0x009f, B:38:0x00aa, B:40:0x00b2, B:41:0x00bd, B:43:0x00c7), top: B:81:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e2 A[Catch: Exception -> 0x00e6, TryCatch #2 {Exception -> 0x00e6, blocks: (B:49:0x00de, B:51:0x00e2, B:54:0x00e9, B:56:0x00ed, B:58:0x00f1, B:60:0x00f5), top: B:72:0x00de }] */
    @Override // com.android.volley.Request
    public void deliverError(VolleyError volleyError) {
        Response.ErrorListener errorListener;
        NetworkResponse networkResponse;
        byte[] bArr;
        String str;
        int i10;
        CustomVolleyError customVolleyError;
        Activity topActivity;
        NetworkResponse networkResponse2 = volleyError.networkResponse;
        boolean z10 = volleyError instanceof TimeoutError;
        if (z10) {
            HashMap map = new HashMap();
            map.put("screenName", "payment-gateway");
            map.put("event_category", "payment_gateway");
            map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
            map.put("event_action", SDKConstants.API_TIME_OUT);
            map.put("event_label", this.mUrl);
            AnalyticsEventUtils.sendGaEvents(map);
        }
        String str2 = "";
        CustomVolleyError customVolleyError2 = null;
        if (z10 && DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
            try {
                CustomVolleyError customVolleyError3 = new CustomVolleyError(volleyError.networkResponse, this.mUrl, "");
                try {
                    customVolleyError3.setErrorMsg(SdkException.NETWORK_ERROR);
                    Response.ErrorListener errorListener2 = this.mErrorListener;
                    if (errorListener2 != null) {
                        errorListener2.onErrorResponse(new CustomVolleyError());
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    e = e10;
                    customVolleyError2 = customVolleyError3;
                    LogUtility.printStackTrace(TAG, e);
                    if (networkResponse2 != null) {
                        try {
                            str = new String(bArr);
                            try {
                                if (this.mIsFromHawkEye) {
                                    customVolleyError = new CustomVolleyError(String.valueOf(networkResponse2.statusCode));
                                    try {
                                        customVolleyError.setErrorMsg(str);
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        customVolleyError.setUrl(this.mUrl);
                                        if (PaytmSDK.getCallbackListener() != null) {
                                            topActivity = SDKUtility.getTopActivity();
                                            if (topActivity instanceof InstrumentActivity) {
                                                topActivity.finish();
                                                PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError);
                                            } else if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                                                PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError);
                                            }
                                            return;
                                        }
                                    } catch (Exception unused2) {
                                    }
                                    customVolleyError2 = customVolleyError;
                                } else {
                                    customVolleyError = new CustomVolleyError(String.valueOf(networkResponse2.statusCode));
                                    customVolleyError.setErrorMsg(str);
                                    customVolleyError.setUrl(this.mUrl);
                                    if (PaytmSDK.getCallbackListener() != null) {
                                        topActivity = SDKUtility.getTopActivity();
                                        if (topActivity instanceof InstrumentActivity) {
                                            topActivity.finish();
                                            PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError);
                                        } else if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                                            PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError);
                                        }
                                        return;
                                    }
                                    customVolleyError2 = customVolleyError;
                                }
                            } catch (Exception unused3) {
                            }
                            str2 = str;
                        } catch (Exception unused4) {
                        }
                    }
                    if (customVolleyError2 == null) {
                        customVolleyError2 = new CustomVolleyError(volleyError.networkResponse, this.mUrl, str2);
                    }
                    errorListener = this.mErrorListener;
                    if (errorListener != null) {
                        errorListener.onErrorResponse(customVolleyError2);
                    }
                    if (this.mIsFromHawkEye) {
                        return;
                    } else {
                        return;
                    }
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
        if (networkResponse2 != null && (bArr = networkResponse2.data) != null) {
            str = new String(bArr);
            if ((this.mIsFromHawkEye && networkResponse2.statusCode == 401) || (i10 = networkResponse2.statusCode) == 410 || i10 == 480 || i10 == 753 || i10 == 403) {
                customVolleyError = new CustomVolleyError(String.valueOf(networkResponse2.statusCode));
                customVolleyError.setErrorMsg(str);
                customVolleyError.setUrl(this.mUrl);
                if (PaytmSDK.getCallbackListener() != null) {
                    topActivity = SDKUtility.getTopActivity();
                    if (topActivity instanceof InstrumentActivity) {
                        topActivity.finish();
                        PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError);
                    } else if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                        PaytmSDK.getCallbackListener().onSessionExpire(customVolleyError);
                    }
                    return;
                }
                customVolleyError2 = customVolleyError;
            }
            str2 = str;
        }
        if (customVolleyError2 == null) {
            customVolleyError2 = new CustomVolleyError(volleyError.networkResponse, this.mUrl, str2);
        }
        try {
            errorListener = this.mErrorListener;
            if (errorListener != null) {
                errorListener.onErrorResponse(customVolleyError2);
            }
            if (this.mIsFromHawkEye || (networkResponse = volleyError.networkResponse) == null || networkResponse.data == null) {
                return;
            }
            HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(this.mUrl, String.valueOf(System.currentTimeMillis() - this.startTime), volleyError.networkResponse.statusCode, null, SDKConstants.EventType.ApiError);
        } catch (Exception e12) {
            LogUtility.printStackTrace(TAG, e12);
        }
    }

    @Override // com.android.volley.Request
    public void deliverResponse(Object obj) {
        try {
            Response.Listener listener = this.mListener;
            if (listener != null) {
                listener.onResponse(obj);
                if (this.mIsFromHawkEye) {
                    return;
                }
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(this.mUrl, String.valueOf(System.currentTimeMillis() - this.startTime), Integer.parseInt(this.resultCode), null, SDKConstants.EventType.ApiLog);
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @Override // com.android.volley.Request
    public byte[] getBody() throws AuthFailureError {
        try {
            String str = this.mRequestBody;
            return str == null ? super.getBody() : str.getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
            return super.getBody();
        }
    }

    @Override // com.android.volley.Request
    public String getBodyContentType() {
        try {
            return getParams() != null ? "application/x-www-form-urlencoded" : PROTOCOL_CONTENT_TYPE;
        } catch (AuthFailureError e10) {
            LogUtility.printStackTrace(TAG, e10);
            return PROTOCOL_CONTENT_TYPE;
        }
    }

    @Override // com.android.volley.Request
    public Map<String, String> getHeaders() throws AuthFailureError {
        if (this.mHeaders == null) {
            this.mHeaders = new HashMap();
        }
        this.mHeaders.put("Accept-Encoding", "gzip");
        Map<String, String> map = this.mHeaders;
        return map != null ? map : super.getHeaders();
    }

    @Override // com.android.volley.Request
    public Map<String, String> getParams() throws AuthFailureError {
        Map<String, String> map = this.mParams;
        return map != null ? map : super.getParams();
    }

    @Override // com.android.volley.Request
    public Request.Priority getPriority() {
        Request.Priority priority = this.requestPriority;
        return priority != null ? priority : Request.Priority.NORMAL;
    }

    @Override // com.android.volley.Request
    public Response parseNetworkResponse(NetworkResponse networkResponse) {
        String str;
        try {
            String str2 = networkResponse.headers.get("Content-Encoding");
            if (networkResponse.data != null) {
                str = (str2 == null || !str2.equals("gzip")) ? new String(networkResponse.data) : GzipUtils.convertString(GzipUtils.convertReader(networkResponse.data));
            } else {
                str = "";
            }
            if (!this.mIsFromHawkEye) {
                getStatusCode(str);
            }
            LogUtility.d(TAG, "=====response======" + str);
            return this.classType == String.class ? Response.success(str, HttpHeaderParser.parseCacheHeaders(networkResponse)) : Response.success(new Gson().fromJson(str, this.classType), HttpHeaderParser.parseCacheHeaders(networkResponse));
        } catch (Exception e10) {
            LogUtility.d(TAG, e10.toString());
            return Response.error(new CustomVolleyError(networkResponse, this.mUrl, e10.getLocalizedMessage()));
        }
    }

    public void setFromHawkEye() {
        this.mIsFromHawkEye = true;
    }

    public void setRequestPriority(Request.Priority priority) {
        this.requestPriority = priority;
    }

    public VolleyPostRequest(int i10, String str, Map<String, String> map, Map<String, String> map2, String str2, Response.Listener listener, Response.ErrorListener errorListener, Class cls) {
        super(i10, str, errorListener);
        this.mIsFromHawkEye = false;
        this.mHeaders = map;
        this.mRequestBody = str2;
        this.mParams = map2;
        this.mUrl = str;
        this.mListener = listener;
        this.classType = cls;
        this.mErrorListener = errorListener;
        this.startTime = System.currentTimeMillis();
        LogUtility.d(TAG, "====request====" + str2);
        LogUtility.d(TAG, "=======url====" + str);
        setRetryPolicy(new DefaultRetryPolicy(0, 1, 1.0f));
    }

    @Override // com.android.volley.Request
    public VolleyError parseNetworkError(VolleyError volleyError) {
        return volleyError;
    }
}
