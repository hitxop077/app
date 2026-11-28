package net.one97.paytm.nativesdk.NetworkHandler;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u001f*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u001fBe\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nH\u0014J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nH\u0016J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0004H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/NetworkHandler/EventLoggingRequest;", "T", "Lcom/android/volley/Request;", "requestUrl", "", "classType", "Ljava/lang/Class;", "requestHeaders", "", "requestParams", "", "responseListener", "Lcom/android/volley/Response$Listener;", "errorListener", "Lcom/android/volley/Response$ErrorListener;", "<init>", "(Ljava/lang/String;Ljava/lang/Class;Ljava/util/Map;Ljava/util/Map;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;)V", "gson", "Lcom/google/gson/Gson;", "getParams", "getHeaders", "deliverResponse", "", "response", "(Ljava/lang/Object;)V", "getPriority", "Lcom/android/volley/Request$Priority;", "parseNetworkResponse", "Lcom/android/volley/Response;", "Lcom/android/volley/NetworkResponse;", "getBodyContentType", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class EventLoggingRequest<T> extends Request<T> {
    private static final String PROTOCOL_CONTENT_TYPE;
    private static final String TAG = "EventLoggingRequest";
    private final Class<T> classType;
    private final Gson gson;
    private Map<String, String> requestHeaders;
    private Map<String, String> requestParams;
    private final String requestUrl;
    private final Response.Listener<T> responseListener;
    public static final int $stable = 8;

    static {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("application/json; charset=%s", Arrays.copyOf(new Object[]{Constants.PROTOCOL_CHARSET}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        PROTOCOL_CONTENT_TYPE = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventLoggingRequest(String str, Class<T> classType, Map<String, String> map, Map<String, String> map2, Response.Listener<T> listener, Response.ErrorListener errorListener) {
        super(1, str, errorListener);
        Intrinsics.checkNotNullParameter(classType, "classType");
        this.requestUrl = str;
        this.classType = classType;
        this.requestHeaders = map;
        this.requestParams = map2;
        this.responseListener = listener;
        this.gson = new Gson();
        setRetryPolicy(new DefaultRetryPolicy(2500, 2, 1.0f));
    }

    @Override // com.android.volley.Request
    public void deliverResponse(T response) {
        Response.Listener<T> listener = this.responseListener;
        if (listener != null) {
            listener.onResponse(response);
        }
    }

    @Override // com.android.volley.Request
    public String getBodyContentType() {
        try {
            return this.requestParams != null ? "application/x-www-form-urlencoded" : PROTOCOL_CONTENT_TYPE;
        } catch (AuthFailureError e10) {
            LogUtility.printStackTrace(TAG, e10);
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
        return Request.Priority.LOW;
    }

    @Override // com.android.volley.Request
    public Response<T> parseNetworkResponse(NetworkResponse response) {
        byte[] bArr;
        if (response != null) {
            try {
                bArr = response.data;
                if (bArr == null) {
                    bArr = new byte[0];
                }
            } catch (JsonSyntaxException e10) {
                Response<T> responseError = Response.error(new ParseError(e10));
                Intrinsics.checkNotNull(responseError);
                return responseError;
            } catch (UnsupportedEncodingException e11) {
                Response<T> responseError2 = Response.error(new ParseError(e11));
                Intrinsics.checkNotNull(responseError2);
                return responseError2;
            }
        } else {
            bArr = new byte[0];
        }
        Charset charsetForName = Charset.forName(HttpHeaderParser.parseCharset(response != null ? response.headers : null));
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        Response<T> responseSuccess = Response.success(this.gson.fromJson(new String(bArr, charsetForName), (Class) this.classType), HttpHeaderParser.parseCacheHeaders(response));
        Intrinsics.checkNotNull(responseSuccess);
        return responseSuccess;
    }
}
