package com.paytm.network;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.android.volley.AuthFailureError;
import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.RetryPolicy;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.paytm.network.listener.MatricesEventListener;
import com.paytm.network.model.CJRIllegalCodeError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkCustomVolleyError;
import com.paytm.network.utils.BrotliUtils;
import com.paytm.network.utils.CJRAppUtility;
import com.paytm.network.utils.CJRCommonNetworkUtils;
import com.paytm.network.utils.GzipUtils;
import com.paytm.network.utils.NetworkHeaderUtils;
import com.paytm.network.utils.NetworkModule;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CJRCommonNetworkRequest extends Request<IJRPaytmDataModel> implements Handler.Callback, Serializable {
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
    public int customDnsAttemptIndex;
    public long customDnsFallbackStartMs;
    public List<String> customDnsResolvers;
    public boolean customDnsStickyTried;
    private int decompressedSize;
    private long decompressionTime;
    private transient E2EResponseDecryptor e2eResponseDecryptor;
    public boolean enableIpv6;
    public boolean enableNetworkSwitch;
    private boolean enableRetryCount;
    private Map<String, File> fileMap;
    private String flowName;
    protected boolean forceReceiveUiThread;
    private Map<String, String> formDataMap;
    public boolean isCustomDNSEnabled;
    private boolean isDDEFound;
    private boolean isGzipRequestBody;
    protected long mApiTime;
    protected final Context mContext;
    protected IJRPaytmDataModel mDataModel;
    private JSONObject mDisplayJsonObject;
    private final boolean mEnableHeaderCaching;
    private String mErrorCode;
    private final Response.ErrorListener mErrorListener;
    private String mErrorReportingAddress;
    private Gson mGson;
    private Handler mHandler;
    protected Map<String, String> mHeaders;
    protected Response.Listener<IJRPaytmDataModel> mListener;
    private MatricesEventListener mMatricesEventListener;
    private String mMessage;
    private String mNegativeButtonText;
    private String mPositiveButtonText;
    private ApiRequestPriority mPriority;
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

    /* JADX INFO: renamed from: com.paytm.network.CJRCommonNetworkRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$paytm$network$ApiRequestPriority;

        static {
            int[] iArr = new int[ApiRequestPriority.values().length];
            $SwitchMap$com$paytm$network$ApiRequestPriority = iArr;
            try {
                iArr[ApiRequestPriority.IMMEDIATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$paytm$network$ApiRequestPriority[ApiRequestPriority.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$paytm$network$ApiRequestPriority[ApiRequestPriority.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$paytm$network$ApiRequestPriority[ApiRequestPriority.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Deprecated
    public CJRCommonNetworkRequest(Context context, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.MethodType methodType, String str, Map<String, String> map, Response.Listener<IJRPaytmDataModel> listener, Response.ErrorListener errorListener, IJRPaytmDataModel iJRPaytmDataModel, String str2) {
        this(context, verticalId.toString(), methodType, str, map, listener, errorListener, iJRPaytmDataModel, str2, true, true, false, false, false, null, null, null);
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

    private Pair<NetworkCustomVolleyError, CJRIllegalCodeError> getVolleyError(String str, int i10) {
        Exception e10;
        CJRIllegalCodeError cJRIllegalCodeError;
        NetworkCustomVolleyError networkCustomVolleyError = new NetworkCustomVolleyError(String.valueOf(i10));
        networkCustomVolleyError.setUrl(this.mUrl);
        networkCustomVolleyError.setUniqueReference(this.uniqueReference);
        CJRIllegalCodeError cJRIllegalCodeError2 = new CJRIllegalCodeError();
        try {
            cJRIllegalCodeError = (CJRIllegalCodeError) this.mGson.fromJson(str, CJRIllegalCodeError.class);
            try {
                if (cJRIllegalCodeError.getAdditionalInfo() != null) {
                    networkCustomVolleyError.setUniqueReference(cJRIllegalCodeError.getAdditionalInfo() == null ? null : cJRIllegalCodeError.getAdditionalInfo().getConfirmationFlag());
                }
                if (cJRIllegalCodeError.getStatusError() != null && cJRIllegalCodeError.getStatusError().getmMessage() != null) {
                    networkCustomVolleyError.setAlertMessage(cJRIllegalCodeError.getStatusError().getmMessage().getMessage());
                    networkCustomVolleyError.setmAlertTitle(cJRIllegalCodeError.getStatusError().getmMessage().getTitle());
                }
            } catch (Exception e11) {
                e10 = e11;
                e10.getMessage();
            }
        } catch (Exception e12) {
            e10 = e12;
            cJRIllegalCodeError = cJRIllegalCodeError2;
        }
        return new Pair<>(networkCustomVolleyError, cJRIllegalCodeError);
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

    private Request.Priority mapApiRequestPriority(ApiRequestPriority apiRequestPriority) {
        int i10 = AnonymousClass1.$SwitchMap$com$paytm$network$ApiRequestPriority[apiRequestPriority.ordinal()];
        if (i10 == 1) {
            return Request.Priority.IMMEDIATE;
        }
        if (i10 == 2) {
            return Request.Priority.HIGH;
        }
        if (i10 != 3) {
            return i10 != 4 ? Request.Priority.NORMAL : Request.Priority.NORMAL;
        }
        return Request.Priority.LOW;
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
        if (this.mMatricesEventListener != null) {
            if ("cache-hit".equals(str)) {
                this.cacheHit = true;
                this.mMatricesEventListener.setCacheHit("cache-hit");
                this.mMatricesEventListener.setCacheEndTime(System.currentTimeMillis());
            }
            if ("cache-queue-take".equals(str)) {
                this.mMatricesEventListener.setCacheStartTime(System.currentTimeMillis());
                Uri.parse(this.mUrl).getHost();
                Uri.parse(this.mUrl).getPath();
                this.mMatricesEventListener.getCacheStartTime();
            }
            if ("cache-queue-take".equals(str) || "network-queue-take".equals(str)) {
                this.mMatricesEventListener.setExecuteRequestTime(System.currentTimeMillis());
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

    public ApiRequestPriority getApiRequestPriority() {
        ApiRequestPriority apiRequestPriority = this.mPriority;
        return apiRequestPriority == null ? ApiRequestPriority.NORMAL : apiRequestPriority;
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

    public Map<String, File> getFileMap() {
        return this.fileMap;
    }

    public String getFlowName() {
        return this.flowName;
    }

    @Override // com.android.volley.Request
    public Map<String, String> getHeaders() {
        try {
            if (this.mHeaders == null) {
                this.mHeaders = new HashMap();
            }
            Map<String, String> map = this.mHeaders;
            map.putAll(NetworkHeaderUtils.INSTANCE.getDefaultHeaders(map, this.mUrl, this.mContext));
            Map<String, String> map2 = this.mHeaders;
            return map2 != null ? map2 : super.getHeaders();
        } catch (AuthFailureError e10) {
            e10.getMessage();
            return null;
        }
    }

    public String getMethodName(int i10) {
        for (CJRCommonNetworkCall.MethodType methodType : CJRCommonNetworkCall.MethodType.values()) {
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
        ApiRequestPriority apiRequestPriority = this.mPriority;
        return apiRequestPriority == null ? Request.Priority.NORMAL : mapApiRequestPriority(apiRequestPriority);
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

    public MatricesEventListener getmMatricesEventListener() {
        return this.mMatricesEventListener;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        String string = message.getData().getString("alert_title");
        String string2 = message.getData().getString("alert_message");
        JSONObject jSONObject = this.mDisplayJsonObject;
        CJRCommonNetworkUtils.displayDialog(this.mContext, string, true, string2, this.mPositiveButtonText, this.mNegativeButtonText, this.mErrorCode, this.mErrorReportingAddress, this.mUrl, this.isDDEFound, jSONObject != null ? jSONObject.toString() : "");
        return false;
    }

    public boolean isEnableRetryCount() {
        return this.enableRetryCount;
    }

    public boolean isNetworkAvailable() {
        return CJRAppUtility.isNetworkAvailable(this.mContext);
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
    public Response<IJRPaytmDataModel> parseNetworkResponse(NetworkResponse networkResponse) {
        String str;
        String str2;
        String str3;
        CJRCommonNetworkRequest cJRCommonNetworkRequest = this;
        if (!cJRCommonNetworkRequest.cacheHit && cJRCommonNetworkRequest.mApiTime != 0) {
            cJRCommonNetworkRequest.updateNetworkSpeed(System.currentTimeMillis() - cJRCommonNetworkRequest.mApiTime, networkResponse);
        }
        cJRCommonNetworkRequest.getMethodName(cJRCommonNetworkRequest.getMethod());
        Objects.toString(cJRCommonNetworkRequest.mHeaders);
        NetworkModule.getNetworkSpeed();
        int i10 = networkResponse.statusCode;
        NetworkCustomVolleyError networkCustomVolleyError = new NetworkCustomVolleyError("parsing_error", networkResponse);
        String string = cJRCommonNetworkRequest.mContext.getResources().getString(W5.N1vNRFSd.message_error_data_display);
        try {
            if (!TextUtils.isEmpty(cJRCommonNetworkRequest.mUrl)) {
                string = string + "(" + Uri.parse(cJRCommonNetworkRequest.mUrl).buildUpon().clearQuery().toString() + ")";
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        String string2 = cJRCommonNetworkRequest.mContext.getResources().getString(W5.N1vNRFSd.parse_error_title);
        String string3 = cJRCommonNetworkRequest.mContext.getResources().getString(W5.N1vNRFSd.parse_error_body);
        networkCustomVolleyError.setmAlertTitle(cJRCommonNetworkRequest.mContext.getResources().getString(W5.N1vNRFSd.error_data_display));
        networkCustomVolleyError.setAlertMessage(string);
        networkCustomVolleyError.setUrl(cJRCommonNetworkRequest.mUrl);
        networkCustomVolleyError.setUniqueReference(cJRCommonNetworkRequest.uniqueReference);
        try {
            try {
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
                                str3 = GzipUtils.convertString(GzipUtils.convertReader(networkResponse.data));
                                cJRCommonNetworkRequest.decompressionTime = System.currentTimeMillis() - jCurrentTimeMillis;
                            } else if (str4.equals("br")) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                Reader readerConvertReader = BrotliUtils.convertReader(networkResponse.data);
                                Objects.requireNonNull(readerConvertReader);
                                str3 = BrotliUtils.convertString(readerConvertReader);
                                cJRCommonNetworkRequest.decompressionTime = System.currentTimeMillis() - jCurrentTimeMillis2;
                            } else {
                                str3 = new String(networkResponse.data);
                            }
                            cJRCommonNetworkRequest.decompressedSize = str3.length();
                            if (!HttpStatusCodes.isSuccess(i10) && i10 != 304) {
                                return Response.error(networkCustomVolleyError);
                            }
                            com.paytm.network.model.NetworkResponse response = NetworkModule.getResponse(networkResponse);
                            cJRCommonNetworkRequest.mDataModel.setNetworkResponse(response);
                            if (cJRCommonNetworkRequest.e2eResponseDecryptor != null && !TextUtils.isEmpty(str3)) {
                                str3 = cJRCommonNetworkRequest.e2eResponseDecryptor.decrypt(str3);
                            }
                            IJRPaytmDataModel response2 = cJRCommonNetworkRequest.mDataModel.parseResponse(str3, cJRCommonNetworkRequest.mGson);
                            cJRCommonNetworkRequest.mDataModel = response2;
                            response2.setNetworkResponse(response);
                            if (!cJRCommonNetworkRequest.forceReceiveUiThread) {
                                cJRCommonNetworkRequest.mListener.onResponse(cJRCommonNetworkRequest.mDataModel);
                            }
                            return cJRCommonNetworkRequest.mEnableHeaderCaching ? Response.success(cJRCommonNetworkRequest.mDataModel, HttpHeaderParser.parseCacheHeaders(networkResponse)) : Response.success(cJRCommonNetworkRequest.mDataModel, null);
                        } catch (OutOfMemoryError e11) {
                            HashMap<String, String> map = new HashMap<>();
                            map.put("network_library_name", "OkHttp");
                            map.put("decompressionTime", String.valueOf(cJRCommonNetworkRequest.decompressionTime));
                            map.put("decompressedSize", String.valueOf(cJRCommonNetworkRequest.decompressedSize));
                            map.put("exception_name", "out_of_memory_exception");
                            map.put("retryCount", String.valueOf(cJRCommonNetworkRequest.noOfRetry));
                            map.put("protocol", cJRCommonNetworkRequest.getProtocol());
                            String str5 = cJRCommonNetworkRequest.mid;
                            if (str5 != null && !str5.isEmpty()) {
                                map.put(p497q7.Lx1jI.aXYSYCVY, cJRCommonNetworkRequest.mid);
                            }
                            if (NetworkModule.getErrorListner() != null) {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            NetworkModule.getErrorListner().onApiError(cJRCommonNetworkRequest.mContext, i10, cJRCommonNetworkRequest.mUrl, cJRCommonNetworkRequest.mRequestBody, networkCustomVolleyError.getMessage(), networkCustomVolleyError.getNetworkTimeMs(), CJRCommonNetworkCall.UserFacing.SILENT, map, cJRCommonNetworkRequest.verticalId, null, cJRCommonNetworkRequest.getHeaders());
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            str = string2;
                                                            str2 = string3;
                                                            e.getMessage();
                                                            if ((e instanceof JsonParseException) || (e instanceof JSONException)) {
                                                                networkCustomVolleyError.setmAlertTitle(str);
                                                                String str6 = str2;
                                                                networkCustomVolleyError.setAlertMessage(str6);
                                                                networkCustomVolleyError.setErrorType(NetworkCustomError.ErrorType.ParsingError);
                                                                this.isDDEFound = true;
                                                                if (this.verticalId.equals(CJRCommonNetworkCall.VerticalId.BUS.toString())) {
                                                                    this.mErrorCode = networkCustomVolleyError.getMessage();
                                                                    this.mErrorReportingAddress = p497q7.SFMiYa.BUS_ERROR_MAIL;
                                                                    if (shouldDisplayErrorAfterParsing()) {
                                                                        displayDialog(str, str6);
                                                                    }
                                                                }
                                                            }
                                                            return Response.error(networkCustomVolleyError);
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
                        str = cJRCommonNetworkRequest;
                    }
                } catch (E2EResponseDecryptionException e20) {
                    e = e20;
                    e.getMessage();
                    return Response.error(new NetworkCustomVolleyError(E2EEnvelopeEncryptor.E2E_DECRYPTION_FAILED_MESSAGE, new NetworkResponse(E2EEnvelopeEncryptor.E2E_DECRYPTION_FAILED_CODE, new byte[0], false, 0L, (List<Header>) Collections.EMPTY_LIST)));
                }
            } catch (E2EResponseDecryptionException e21) {
                e = e21;
            }
        } catch (Exception e22) {
            e = e22;
            str = string2;
            str2 = string3;
        }
    }

    public void setDisplayErrorDialogContent(JSONObject jSONObject) {
        this.mDisplayJsonObject = jSONObject;
    }

    public void setE2EResponseDecryptor(E2EResponseDecryptor e2EResponseDecryptor) {
        this.e2eResponseDecryptor = e2EResponseDecryptor;
    }

    public void setMid(String str) {
        this.mid = str;
    }

    public void setNoNetworkCache(boolean z10) {
        this.noNetworkCache = z10;
    }

    public void setPriority(ApiRequestPriority apiRequestPriority) {
        this.mPriority = apiRequestPriority;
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
                    NetworkModule.setNetworkSpeed(getStackAverage());
                }
            }
        }
    }

    @Deprecated
    public CJRCommonNetworkRequest(Context context, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.MethodType methodType, String str, Map<String, String> map, Response.Listener<IJRPaytmDataModel> listener, Response.ErrorListener errorListener, IJRPaytmDataModel iJRPaytmDataModel, String str2, boolean z10, boolean z11, boolean z12) {
        this(context, verticalId.toString(), methodType, str, map, listener, errorListener, iJRPaytmDataModel, str2, z10, z11, z12, false, false, null, null, null);
    }

    @Override // com.android.volley.Request
    public void deliverResponse(IJRPaytmDataModel iJRPaytmDataModel) {
        if (this.forceReceiveUiThread) {
            if (!CJRCommonNetworkUtils.isCachedModelMismatched(iJRPaytmDataModel, this.mDataModel)) {
                this.mListener.onResponse(iJRPaytmDataModel);
                return;
            }
            IJRPaytmDataModel iJRPaytmDataModelMapModel = CJRCommonNetworkUtils.mapModel(this.mContext, this.mUrl, iJRPaytmDataModel, this.mDataModel);
            if (iJRPaytmDataModelMapModel != null) {
                this.mListener.onResponse(iJRPaytmDataModelMapModel);
            } else if (getErrorListener() != null) {
                getErrorListener().onErrorResponse(new NetworkCustomVolleyError(CJRCommonNetworkUtils.FLOW_NAME_INCORRECT_DATA_MODEL));
            }
        }
    }

    public CJRCommonNetworkRequest(Context context, String str, CJRCommonNetworkCall.MethodType methodType, String str2, Map<String, String> map, Response.Listener<IJRPaytmDataModel> listener, Response.ErrorListener errorListener, IJRPaytmDataModel iJRPaytmDataModel, String str3) {
        this(context, str, methodType, str2, map, listener, errorListener, iJRPaytmDataModel, str3, true, true, false, false, false, null, null, null);
    }

    public CJRCommonNetworkRequest(Context context, String str, CJRCommonNetworkCall.MethodType methodType, String str2, Map<String, String> map, Response.Listener<IJRPaytmDataModel> listener, Response.ErrorListener errorListener, IJRPaytmDataModel iJRPaytmDataModel, String str3, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str4, Map<String, String> map2, Map<String, File> map3) {
        super(methodType.value, str2, errorListener);
        this.SHOW_DIALOG = 1;
        this.TAG = CJRCommonNetworkRequest.class.getName();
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
        this.enableRetryCount = false;
        this.isCustomDNSEnabled = false;
        this.customDnsAttemptIndex = -1;
        this.customDnsResolvers = null;
        this.customDnsStickyTried = false;
        this.customDnsFallbackStartMs = 0L;
        this.enableIpv6 = false;
        this.enableNetworkSwitch = false;
        this.mHandler = new Handler(Looper.getMainLooper(), this);
        this.verticalId = str;
        this.mErrorListener = errorListener;
        this.mListener = listener;
        this.mHeaders = map;
        this.mDataModel = iJRPaytmDataModel;
        this.mRequestBody = str3;
        this.mUrl = str2;
        this.mGson = new Gson();
        this.mContext = context;
        this.mApiTime = 0L;
        if (NetworkModule.isHttp2Enabled(context)) {
            this.mMatricesEventListener = new MatricesEventListener(str2);
        }
        this.cacheHit = false;
        this.mApiTime = System.currentTimeMillis();
        this.forceReceiveUiThread = z10;
        this.mEnableHeaderCaching = z11;
        this.isGzipRequestBody = z12;
        this.formDataMap = map2;
        this.fileMap = map3;
        this.noNetworkCache = z13;
        this.enableRetryCount = z14;
        this.flowName = str4;
    }
}
