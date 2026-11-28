package com.paytmbank.networkmodule;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.RetryPolicy;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.paytmbank.networkmodule.activity.PBCommonNetworkDialogActivity;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkCustomVolleyError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkAppUtility;
import com.paytmbank.networkmodule.utils.PBNetworkConstants;
import com.paytmbank.networkmodule.utils.PBNetworkGzipUtils;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBCommonNetworkRequest extends Request<PBNetworkDataModel> implements Handler.Callback, Serializable {
    private static final int DEFAULT_MAX_RETRIES = 0;
    public static final int DEFAULT_RETRY_COUNT = 1;
    public static final String EXCEPTION_NAME = "exception_name";
    public static final int MAX_RETRY_COUNT = 3;
    public static final int MIN_SOCKET_TIMEOUT_MS = 2500;
    public static final int MY_SOCKET_TIMEOUT_MS = 60000;
    public static final String OUT_OF_MEMORY_EXCEPTION = "out_of_memory_exception";
    private static final String PROTOCOL_CHARSET = "utf-8";
    private static final String PROTOCOL_CONTENT_TYPE = "application/json; charset=utf-8";
    private static CopyOnWriteArrayList<Double> mApiTimingStack = new CopyOnWriteArrayList<>();
    private final int SHOW_DIALOG;
    private String TAG;
    protected boolean cacheHit;
    private int decompressedSize;
    private long decompressionTime;
    protected boolean forceReceiveUiThread;
    private Map<String, String> formDataMap;
    public boolean isCustomDNSEnabled;
    private boolean isDDEFound;
    private boolean isGzipRequestBody;
    protected long mApiTime;
    protected final Context mContext;
    protected PBNetworkDataModel mDataModel;
    private JSONObject mDisplayJsonObject;
    private final boolean mEnableHeaderCaching;
    private String mErrorCode;
    private final Response.ErrorListener mErrorListener;
    private String mErrorReportingAddress;
    private Gson mGson;
    private Handler mHandler;
    protected Map<String, String> mHeaders;
    protected Response.Listener<PBNetworkDataModel> mListener;
    private String mMessage;
    private String mNegativeButtonText;
    private ItX6BnZf mPBNetworkMatricesEventListener;
    private String mPositiveButtonText;
    private Request.Priority mPriority;
    protected String mRequestBody;
    private String mRequestBodyContentType;
    private boolean mShouldDisplayErrorAfterParsing;
    protected String mUrl;
    private String mVolleyCacheKey;
    protected String mid;
    private boolean noNetworkCache;
    private int noOfRetry;
    private String protocol;
    private boolean retryAfterRequestSent;
    private boolean retryOnTimeoutForIdempotentRequest;
    protected String uniqueReference;
    private String verticalId;

    @Deprecated
    public PBCommonNetworkRequest(Context context, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.MethodType methodType, String str, Map<String, String> map, Response.Listener<PBNetworkDataModel> listener, Response.ErrorListener errorListener, PBNetworkDataModel pBNetworkDataModel, String str2) {
        this(context, verticalId.toString(), methodType, str, map, listener, errorListener, pBNetworkDataModel, str2, true, true, false, false, null);
    }

    private void displayDialog(String str, String str2) {
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putString("alert_title", str);
        bundle.putString("alert_message", str2);
        messageObtain.setData(bundle);
        messageObtain.what = 1;
        this.mHandler.sendMessage(messageObtain);
    }

    private double getStackAverage() {
        Iterator<Double> it2 = mApiTimingStack.iterator();
        long jDoubleValue = 0;
        while (it2.hasNext()) {
            jDoubleValue = (long) (it2.next().doubleValue() + jDoubleValue);
        }
        return jDoubleValue / 3;
    }

    private int getStackSize() {
        return mApiTimingStack.size();
    }

    private Pair<PBNetworkCustomVolleyError, H8UuVVi> getVolleyError(String str, int i10) {
        Exception e10;
        H8UuVVi h8UuVVi;
        PBNetworkCustomVolleyError pBNetworkCustomVolleyError = new PBNetworkCustomVolleyError(String.valueOf(i10));
        pBNetworkCustomVolleyError.setUrl(this.mUrl);
        pBNetworkCustomVolleyError.setUniqueReference(this.uniqueReference);
        H8UuVVi h8UuVVi2 = new H8UuVVi();
        try {
            h8UuVVi = (H8UuVVi) this.mGson.fromJson(str, H8UuVVi.class);
            try {
                if (h8UuVVi.a() != null) {
                    pBNetworkCustomVolleyError.setUniqueReference(h8UuVVi.a() == null ? null : h8UuVVi.a().a());
                }
                if (h8UuVVi.b() != null && h8UuVVi.b().a() != null) {
                    pBNetworkCustomVolleyError.setAlertMessage(h8UuVVi.b().a().getMessage());
                    pBNetworkCustomVolleyError.setmAlertTitle(h8UuVVi.b().a().getTitle());
                }
            } catch (Exception e11) {
                e10 = e11;
                e10.getMessage();
            }
        } catch (Exception e12) {
            e10 = e12;
            h8UuVVi = h8UuVVi2;
        }
        return new Pair<>(pBNetworkCustomVolleyError, h8UuVVi);
    }

    private static String getkey(String str) {
        try {
            return Uri.parse(str).buildUpon().clearQuery().build().toString();
        } catch (Exception unused) {
            return str;
        }
    }

    private boolean handleOtherStatusCodes(int i10, String str, String str2) {
        displayDialog(str, str2);
        return false;
    }

    private void updateToStack(double d10) {
        if (d10 > 0.0d) {
            if (getStackSize() >= 3) {
                mApiTimingStack.remove(0);
            }
            mApiTimingStack.add(Double.valueOf(d10));
        }
    }

    @Override // com.android.volley.Request
    public void addMarker(String str) {
        super.addMarker(str);
        if (this.mPBNetworkMatricesEventListener != null) {
            if ("cache-hit".equals(str)) {
                this.cacheHit = true;
                ItX6BnZf itX6BnZf = this.mPBNetworkMatricesEventListener;
                itX6BnZf.oyaOvpOs = "cache-hit";
                itX6BnZf.bsO5Vo = System.currentTimeMillis();
            }
            if ("cache-queue-take".equals(str)) {
                this.mPBNetworkMatricesEventListener.n84TFkA9 = System.currentTimeMillis();
                Uri.parse(this.mUrl).getHost();
                Uri.parse(this.mUrl).getPath();
                long j10 = this.mPBNetworkMatricesEventListener.n84TFkA9;
            }
            if ("cache-queue-take".equals(str) || "network-queue-take".equals(str)) {
                this.mPBNetworkMatricesEventListener.mTWLV = System.currentTimeMillis();
            }
        }
        if (str.contains("-retry [timeout=")) {
            this.noOfRetry++;
        }
    }

    @Override // com.android.volley.Request
    public void deliverError(VolleyError volleyError) {
        super.deliverError(volleyError);
    }

    @Override // com.android.volley.Request
    public byte[] getBody() throws AuthFailureError {
        try {
            String str = this.mRequestBody;
            if (str == null) {
                return null;
            }
            byte[] bytes = str.getBytes("utf-8");
            if (!this.isGzipRequestBody) {
                return bytes;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // com.android.volley.Request
    public String getBodyContentType() {
        return !TextUtils.isEmpty(this.mRequestBodyContentType) ? this.mRequestBodyContentType : PROTOCOL_CONTENT_TYPE;
    }

    @Override // com.android.volley.Request
    public String getCacheKey() {
        return !TextUtils.isEmpty(this.mVolleyCacheKey) ? this.mVolleyCacheKey : getkey(this.mUrl);
    }

    public long getDecompressedSize() {
        return this.decompressedSize;
    }

    public long getDecompressionTime() {
        return this.decompressionTime;
    }

    @Override // com.android.volley.Request
    public Map<String, String> getHeaders() {
        try {
            if (this.mHeaders == null) {
                this.mHeaders = new HashMap();
            }
            Map<String, String> map = this.mHeaders;
            map.putAll(NUIvmoc.eszJ2B0a(map, this.mUrl, this.mContext));
            Map<String, String> map2 = this.mHeaders;
            return map2 != null ? map2 : super.getHeaders();
        } catch (AuthFailureError e10) {
            e10.getMessage();
            return null;
        }
    }

    public String getMethodName(int i10) {
        for (PBCommonNetworkCall.MethodType methodType : PBCommonNetworkCall.MethodType.values()) {
            if (methodType.value == i10) {
                return methodType.name();
            }
        }
        return "";
    }

    public int getNoOfRetry() {
        return this.noOfRetry;
    }

    @Override // com.android.volley.Request
    public Map<String, String> getParams() throws AuthFailureError {
        Map<String, String> map = this.formDataMap;
        return map != null ? map : super.getParams();
    }

    @Override // com.android.volley.Request
    public Request.Priority getPriority() {
        Request.Priority priority = this.mPriority;
        return priority == null ? Request.Priority.NORMAL : priority;
    }

    public String getProtocol() {
        return this.protocol;
    }

    @Override // com.android.volley.Request
    public int getTrafficStatsTag() {
        return super.getTrafficStatsTag();
    }

    public String getUniqueReference() {
        return this.uniqueReference;
    }

    public ItX6BnZf getmMatricesEventListener() {
        return this.mPBNetworkMatricesEventListener;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        String string = message.getData().getString("alert_title");
        String string2 = message.getData().getString("alert_message");
        JSONObject jSONObject = this.mDisplayJsonObject;
        String string3 = jSONObject != null ? jSONObject.toString() : "";
        Context context = this.mContext;
        String str = this.mPositiveButtonText;
        String str2 = this.mNegativeButtonText;
        String str3 = this.mErrorCode;
        String str4 = this.mErrorReportingAddress;
        String str5 = this.mUrl;
        boolean z10 = this.isDDEFound;
        if (context == null || TextUtils.isEmpty(string2)) {
            return false;
        }
        Intent intent = new Intent(context, (Class<?>) PBCommonNetworkDialogActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("alert_title", string);
        intent.putExtra("alert_message", string2);
        intent.putExtra("vertical_error_code", str3);
        intent.putExtra("vertical_email_id", str4);
        intent.putExtra("vertical_url", str5);
        intent.putExtra("dde_found", z10);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        intent.putExtra("positive-button-text", str);
        intent.putExtra("negative-button-text", TextUtils.isEmpty(str2) ? "" : str2);
        intent.putExtra("should-display-title", true);
        intent.putExtra("display_error_content", string3);
        context.startActivity(intent);
        return false;
    }

    public boolean isNetworkAvailable() {
        return PBNetworkAppUtility.isNetworkAvailable(this.mContext);
    }

    public boolean isNoNetworkCache() {
        return this.noNetworkCache;
    }

    public boolean isRetryAfterRequestSent() {
        return this.retryAfterRequestSent;
    }

    public boolean isRetryOnTimeoutForIdempotentRequest() {
        return this.retryOnTimeoutForIdempotentRequest;
    }

    @Override // com.android.volley.Request
    public Response<PBNetworkDataModel> parseNetworkResponse(NetworkResponse networkResponse) {
        String str;
        String str2;
        String str3;
        PBCommonNetworkRequest pBCommonNetworkRequest = this;
        if (!pBCommonNetworkRequest.cacheHit && pBCommonNetworkRequest.mApiTime != 0) {
            pBCommonNetworkRequest.updateNetworkSpeed(System.currentTimeMillis() - pBCommonNetworkRequest.mApiTime, networkResponse);
        }
        pBCommonNetworkRequest.getMethodName(pBCommonNetworkRequest.getMethod());
        Objects.toString(pBCommonNetworkRequest.mHeaders);
        PBNetworkModule.getNetworkSpeed();
        int i10 = networkResponse.statusCode;
        PBNetworkCustomVolleyError pBNetworkCustomVolleyError = new PBNetworkCustomVolleyError("parsing_error", networkResponse);
        String string = pBCommonNetworkRequest.mContext.getResources().getString(IMpOqqn.message_error_data_display);
        try {
            if (!TextUtils.isEmpty(pBCommonNetworkRequest.mUrl)) {
                string = string + "(" + Uri.parse(pBCommonNetworkRequest.mUrl).buildUpon().clearQuery().toString() + ")";
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        String string2 = pBCommonNetworkRequest.mContext.getResources().getString(IMpOqqn.parse_error_title);
        String string3 = pBCommonNetworkRequest.mContext.getResources().getString(IMpOqqn.parse_error_body);
        pBNetworkCustomVolleyError.setmAlertTitle(pBCommonNetworkRequest.mContext.getResources().getString(IMpOqqn.error_data_display));
        pBNetworkCustomVolleyError.setAlertMessage(string);
        pBNetworkCustomVolleyError.setUrl(pBCommonNetworkRequest.mUrl);
        pBNetworkCustomVolleyError.setUniqueReference(pBCommonNetworkRequest.uniqueReference);
        try {
            String str4 = networkResponse.headers.get("Content-Encoding");
            try {
                if (networkResponse.data == null) {
                    throw new IllegalArgumentException("");
                }
                try {
                    if (TextUtils.isEmpty(str4)) {
                        str3 = new String(networkResponse.data);
                    } else if (str4.equals("gzip")) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        str3 = PBNetworkGzipUtils.convertString(PBNetworkGzipUtils.convertReader(networkResponse.data));
                        pBCommonNetworkRequest.decompressionTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    } else if (str4.equals("br")) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        InputStreamReader inputStreamReaderEszJ2B0a = BcXKTU.eszJ2B0a(networkResponse.data);
                        Objects.requireNonNull(inputStreamReaderEszJ2B0a);
                        str3 = BcXKTU.aXYSYCVY(inputStreamReaderEszJ2B0a);
                        pBCommonNetworkRequest.decompressionTime = System.currentTimeMillis() - jCurrentTimeMillis2;
                    } else {
                        str3 = new String(networkResponse.data);
                    }
                    pBCommonNetworkRequest.decompressedSize = str3.length();
                    if ((i10 < 200 || i10 >= 300) && i10 != 304) {
                        return Response.error(pBNetworkCustomVolleyError);
                    }
                    PBNetworkResponse response = PBNetworkModule.getResponse(networkResponse);
                    pBCommonNetworkRequest.mDataModel.setNetworkResponse(response);
                    PBNetworkDataModel response2 = pBCommonNetworkRequest.mDataModel.parseResponse(str3, pBCommonNetworkRequest.mGson);
                    pBCommonNetworkRequest.mDataModel = response2;
                    response2.setNetworkResponse(response);
                    if (!pBCommonNetworkRequest.forceReceiveUiThread) {
                        pBCommonNetworkRequest.mListener.onResponse(pBCommonNetworkRequest.mDataModel);
                    }
                    return pBCommonNetworkRequest.mEnableHeaderCaching ? Response.success(pBCommonNetworkRequest.mDataModel, HttpHeaderParser.parseCacheHeaders(networkResponse)) : Response.success(pBCommonNetworkRequest.mDataModel, null);
                } catch (OutOfMemoryError e11) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("network_library_name", "OkHttp");
                    map.put("decompressionTime", String.valueOf(pBCommonNetworkRequest.decompressionTime));
                    map.put("decompressedSize", String.valueOf(pBCommonNetworkRequest.decompressedSize));
                    map.put("exception_name", "out_of_memory_exception");
                    map.put("retryCount", String.valueOf(pBCommonNetworkRequest.noOfRetry));
                    map.put("protocol", pBCommonNetworkRequest.getProtocol());
                    String str5 = pBCommonNetworkRequest.mid;
                    if (str5 != null && !str5.isEmpty()) {
                        map.put(PBNetworkConstants.MID, pBCommonNetworkRequest.mid);
                    }
                    if (PBNetworkModule.getErrorListner() != null) {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    PBNetworkModule.getErrorListner().onApiError(pBCommonNetworkRequest.mContext, i10, pBCommonNetworkRequest.mUrl, pBCommonNetworkRequest.mRequestBody, pBNetworkCustomVolleyError.getMessage(), pBNetworkCustomVolleyError.getNetworkTimeMs(), PBCommonNetworkCall.UserFacing.SILENT, map, pBCommonNetworkRequest.verticalId, null, pBCommonNetworkRequest.getHeaders());
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    str = string2;
                                                    str2 = string3;
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                str = string2;
                                                str2 = string3;
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                            str2 = string3;
                                            str = string2;
                                        }
                                    } catch (Exception e15) {
                                        e = e15;
                                        str = string2;
                                        str2 = string3;
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    str2 = string3;
                                    str = string2;
                                }
                            } catch (Exception e17) {
                                e = e17;
                                str = string2;
                                str2 = string3;
                            }
                        } catch (Exception e18) {
                            e = e18;
                            str2 = string3;
                            str = string2;
                        }
                    }
                    throw e11;
                }
            } catch (Exception e19) {
                e = e19;
                str = pBCommonNetworkRequest;
            }
        } catch (Exception e20) {
            e = e20;
            str = string2;
            str2 = string3;
        }
        e.getMessage();
        if ((e instanceof JsonParseException) || (e instanceof JSONException)) {
            pBNetworkCustomVolleyError.setmAlertTitle(str);
            String str6 = str2;
            pBNetworkCustomVolleyError.setAlertMessage(str6);
            pBNetworkCustomVolleyError.setErrorType(PBNetworkCustomError.ErrorType.ParsingError);
            this.isDDEFound = true;
            if (this.verticalId.equals(PBCommonNetworkCall.VerticalId.BUS.toString())) {
                this.mErrorCode = pBNetworkCustomVolleyError.getMessage();
                this.mErrorReportingAddress = PBNetworkConstants.BUS_ERROR_MAIL;
                if (shouldDisplayErrorAfterParsing()) {
                    displayDialog(str, str6);
                }
            }
        }
        return Response.error(pBNetworkCustomVolleyError);
    }

    public void setDisplayErrorDialogContent(JSONObject jSONObject) {
        this.mDisplayJsonObject = jSONObject;
    }

    public void setMid(String str) {
        this.mid = str;
    }

    public void setNoNetworkCache(boolean z10) {
        this.noNetworkCache = z10;
    }

    public void setPriority(Request.Priority priority) {
        this.mPriority = priority;
    }

    public void setProtocol(String str) {
        this.protocol = str;
    }

    public void setRequestBodyContentType(String str) {
        this.mRequestBodyContentType = str;
    }

    public void setRetryAfterRequestSent(boolean z10) {
        this.retryAfterRequestSent = z10;
    }

    public void setRetryOnTimeoutForIdempotentRequest(boolean z10) {
        this.retryOnTimeoutForIdempotentRequest = z10;
    }

    @Override // com.android.volley.Request
    public Request<?> setRetryPolicy(RetryPolicy retryPolicy) {
        return super.setRetryPolicy(retryPolicy);
    }

    public void setShouldDisplayErrorAfterParsing(boolean z10) {
        this.mShouldDisplayErrorAfterParsing = z10;
    }

    public void setUniqueReference(String str) {
        this.uniqueReference = str;
    }

    public void setVolleyCacheKey(String str) {
        this.mVolleyCacheKey = str;
    }

    public boolean shouldDisplayErrorAfterParsing() {
        return this.mShouldDisplayErrorAfterParsing;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000b  */
    public synchronized void updateNetworkSpeed(long j10, NetworkResponse networkResponse) {
        int length;
        if (networkResponse != null) {
            try {
                byte[] bArr = networkResponse.data;
                if (bArr != null) {
                    length = bArr.length;
                } else {
                    length = 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            length = 0;
        }
        if (length != 0 && j10 != 0) {
            double d10 = (((double) length) / j10) * 8.0d;
            if (d10 != 0.0d) {
                updateToStack(d10);
                if (getStackSize() >= 3) {
                    PBNetworkModule.setNetworkSpeed(getStackAverage());
                }
            }
        }
    }

    @Deprecated
    public PBCommonNetworkRequest(Context context, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.MethodType methodType, String str, Map<String, String> map, Response.Listener<PBNetworkDataModel> listener, Response.ErrorListener errorListener, PBNetworkDataModel pBNetworkDataModel, String str2, boolean z10, boolean z11, boolean z12) {
        this(context, verticalId.toString(), methodType, str, map, listener, errorListener, pBNetworkDataModel, str2, z10, z11, z12, false, null);
    }

    @Override // com.android.volley.Request
    public void deliverResponse(PBNetworkDataModel pBNetworkDataModel) {
        if (this.forceReceiveUiThread) {
            PBNetworkDataModel pBNetworkDataModel2 = this.mDataModel;
            if (pBNetworkDataModel == null || pBNetworkDataModel2 == null || pBNetworkDataModel.getClass() == pBNetworkDataModel2.getClass()) {
                this.mListener.onResponse(pBNetworkDataModel);
                return;
            }
            PBNetworkDataModel pBNetworkDataModelEszJ2B0a = Kuh1mAB7.eszJ2B0a(this.mContext, this.mUrl, pBNetworkDataModel, this.mDataModel);
            if (pBNetworkDataModelEszJ2B0a != null) {
                this.mListener.onResponse(pBNetworkDataModelEszJ2B0a);
            } else if (getErrorListener() != null) {
                getErrorListener().onErrorResponse(new PBNetworkCustomVolleyError("INCORRECT_MODEL_RESPONSE_DELIVERY"));
            }
        }
    }

    public PBCommonNetworkRequest(Context context, String str, PBCommonNetworkCall.MethodType methodType, String str2, Map<String, String> map, Response.Listener<PBNetworkDataModel> listener, Response.ErrorListener errorListener, PBNetworkDataModel pBNetworkDataModel, String str3) {
        this(context, str, methodType, str2, map, listener, errorListener, pBNetworkDataModel, str3, true, true, false, false, null);
    }

    public PBCommonNetworkRequest(Context context, String str, PBCommonNetworkCall.MethodType methodType, String str2, Map<String, String> map, Response.Listener<PBNetworkDataModel> listener, Response.ErrorListener errorListener, PBNetworkDataModel pBNetworkDataModel, String str3, boolean z10, boolean z11, boolean z12, boolean z13, Map<String, String> map2) {
        super(methodType.value, str2, errorListener);
        this.SHOW_DIALOG = 1;
        this.TAG = PBCommonNetworkRequest.class.getName();
        this.isDDEFound = false;
        this.uniqueReference = "";
        this.cacheHit = false;
        this.mid = "";
        this.noOfRetry = 0;
        this.retryAfterRequestSent = true;
        this.retryOnTimeoutForIdempotentRequest = false;
        this.decompressionTime = -1L;
        this.decompressedSize = -1;
        this.protocol = "";
        this.isCustomDNSEnabled = false;
        this.mHandler = new Handler(Looper.getMainLooper(), this);
        this.verticalId = str;
        this.mErrorListener = errorListener;
        this.mListener = listener;
        this.mHeaders = map;
        this.mDataModel = pBNetworkDataModel;
        this.mRequestBody = str3;
        this.mUrl = str2;
        this.mGson = new Gson();
        this.mContext = context;
        this.mApiTime = 0L;
        if (PBNetworkModule.isHttp2Enabled(context)) {
            this.mPBNetworkMatricesEventListener = new ItX6BnZf(str2);
        }
        this.cacheHit = false;
        this.mApiTime = System.currentTimeMillis();
        this.forceReceiveUiThread = z10;
        this.mEnableHeaderCaching = z11;
        this.isGzipRequestBody = z12;
        this.formDataMap = map2;
        this.noNetworkCache = z13;
    }
}
