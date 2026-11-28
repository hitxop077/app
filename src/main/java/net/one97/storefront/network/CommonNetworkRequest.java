package net.one97.storefront.network;

import android.os.SystemClock;
import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpClientStack;
import com.android.volley.toolbox.StringRequest;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.analytics.KibanaHelper;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CommonNetworkRequest extends StringRequest {
    private static final String TAG = "Volley";
    private final String mBody;
    private Response.ErrorListener mErrorListener;
    private final HashMap<String, String> mHeaders;
    private Response.Listener<String> mResponseListener;
    private NetworkResponse networkResponse;
    private long startTime;

    public CommonNetworkRequest(int i10, String str, HashMap<String, String> map, String str2, Response.Listener<String> listener, Response.ErrorListener errorListener) {
        super(i10, str, listener, errorListener);
        this.mHeaders = map;
        this.mBody = str2;
        this.mResponseListener = listener;
        this.mErrorListener = errorListener;
        this.startTime = SystemClock.elapsedRealtime();
    }

    private String getMethodString(int i10) {
        switch (i10) {
            case 0:
                return "GET";
            case 1:
                return "POST";
            case 2:
                return "PUT";
            case 3:
                return "DELETE";
            case 4:
                return "HEAD";
            case 5:
                return "OPTIONS";
            case 6:
                return "TRACE";
            case 7:
                return HttpClientStack.HttpPatch.METHOD_NAME;
            default:
                return "UNKNOWN";
        }
    }

    private synchronized void printError(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("URL: " + getUrl() + "\n");
        sb2.append("METHOD: " + getMethodString(getMethod()) + "\n");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Request Header: ");
        Object obj = this.mHeaders;
        if (obj == null) {
            obj = "";
        }
        sb3.append(obj);
        sb3.append("\n");
        sb2.append(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Request Body: ");
        String str2 = this.mBody;
        if (str2 == null) {
            str2 = "";
        }
        sb4.append(str2);
        sb4.append("\n");
        sb2.append(sb4.toString());
        sb2.append("Error: " + str);
        LogUtils.d(TAG, sb2.toString());
    }

    private synchronized void printResponse(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("URL: " + getUrl() + "\n");
        sb2.append("METHOD: " + getMethodString(getMethod()) + "\n");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Request Header: ");
        Object obj = this.mHeaders;
        if (obj == null) {
            obj = "";
        }
        sb3.append(obj);
        sb3.append("\n");
        sb2.append(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Request Body: ");
        String str2 = this.mBody;
        if (str2 == null) {
            str2 = "";
        }
        sb4.append(str2);
        sb4.append("\n");
        sb2.append(sb4.toString());
        sb2.append("Response Body: " + str);
        LogUtils.d(TAG, sb2.toString());
    }

    @Override // com.android.volley.Request
    public void deliverError(VolleyError volleyError) {
        printError(volleyError != null ? volleyError.getMessage() : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN);
        KibanaHelper.logErrorResponse(volleyError, getUrl(), this.startTime);
        Response.ErrorListener errorListener = this.mErrorListener;
        if (errorListener != null) {
            errorListener.onErrorResponse(volleyError);
        }
    }

    @Override // com.android.volley.Request
    public byte[] getBody() throws AuthFailureError {
        String str = this.mBody;
        return str != null ? str.getBytes() : super.getBody();
    }

    @Override // com.android.volley.Request
    public Map<String, String> getHeaders() throws AuthFailureError {
        HashMap<String, String> map = this.mHeaders;
        return map != null ? map : super.getHeaders();
    }

    @Override // com.android.volley.toolbox.StringRequest, com.android.volley.Request
    public Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
        Map<String, String> map;
        if (networkResponse != null && (map = networkResponse.headers) != null && map.containsKey("date")) {
            TimeUtils.setServerTime(networkResponse.headers.get("date"));
        }
        this.networkResponse = networkResponse;
        return super.parseNetworkResponse(networkResponse);
    }

    @Override // com.android.volley.toolbox.StringRequest, com.android.volley.Request
    public void deliverResponse(String str) {
        printResponse(str);
        KibanaHelper.logResponse(this.networkResponse, str, getUrl(), this.startTime);
        this.mResponseListener.onResponse(str);
    }
}
