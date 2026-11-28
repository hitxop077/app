package com.paytmbank.networkmodule;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.android.volley.Cache;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.paytm.network.networkstate.NetworkStateConstants;
import com.paytmbank.networkmodule.api.dispatcher.PBNetworkDispatcher;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkCustomVolleyError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkAppUtility;
import com.paytmbank.networkmodule.utils.PBNetworkCommonRequestUtils;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.chromium.net.UrlRequest;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBCommonNetworkCall {
    public static final String DECOMPRESSED_SIZE = "decompressedSize";
    public static final String DECOMPRESSION_TIME = "decompressionTime";
    public static final String HOME_SETTLED = "homeSettled";
    private static final String KEY_CHANNEL = "channel";
    private static final String KEY_CHANNEL_FIRST_CAP = "Channel";
    public static final String RETRY_COUNT = "retryCount";
    public static final String SCREEN_NAME = "screen_name";
    public static final String SSL_PINS = "sslPins";
    public static final String SUB_VERTICAL_NAME = "subVerticalName";
    private static final String TAG = "PBCommonNetworkCall";
    private static boolean isDialogShowing = false;
    private static boolean shouldVolleyCache = true;
    private String GTMUrl;
    private boolean appendSimSubscriptionId;
    private Map<String, String> formDataMap;
    private boolean homeSettled;
    private boolean invalidateCache;
    private boolean isBackgroundlaunch;
    private boolean isDefaultParamsNeeded;
    private boolean isErrorResponseNeeded;
    private boolean isGzipRequestBody;
    private boolean isNetworkCacheHit;
    private ArrayList<Object> lastHitUrls;
    private PBNetworkCommonApiListener mApiListener;
    private BgOcqi mCallback;
    private boolean mCartUrlSigningNeeded;
    private final Context mContext;
    private AAnYcst mCronetRequest;
    private JSONObject mDisplayJsonObject;
    private boolean mEnableHeaderCaching;
    private boolean mForceReceiveUiThread;
    private Ctz0A mIsValid;
    private String mPath;
    private Request.Priority mPriority;
    private PBCommonNetworkRequest mRequest;
    private String mRequestBody;
    private String mRequestBodyContentType;
    private Map<String, String> mRequestHeaders;
    private Map<String, String> mRequestQueryParamsMap;
    private PBNetworkDataModel mResponseModel;
    private int mRetryCount;
    private PBNetworkRetryPolicy mRetryPolicy;
    private String mScreenName;
    private String mSubVertical;
    private Object mTag;
    MethodType mType;
    private String mUrl;
    private UserFacing mUserFacing;
    String mVerticalId;
    private String mVolleyCacheKey;
    private String mid;
    private boolean mshouldDisplayErrorAfterParsing;
    private String mxappridValue;
    private String mxappridkey;
    private boolean noNetworkCache;
    private boolean retryAfterRequestSent;
    private boolean retryOnTimeoutForIdempotentRequest;
    private boolean returnInputStream;
    private boolean shouldAddSiteIdInUrl;
    private boolean shouldSkipCache;
    String sourceVerticalName;
    private List<String> verticalList;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MethodType {
        GET(0),
        POST(1),
        PUT(2),
        DELETE(3),
        HEAD(4),
        OPTIONS(5),
        TRACE(6),
        PATCH(7);

        int value;

        MethodType(int i10) {
            this.value = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum UserFacing {
        USER_FACING("true"),
        SILENT(SDKConstants.FALSE);

        private final String stringValue;

        UserFacing(String str) {
            this.stringValue = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum VerticalId {
        PB_ERROR_SDK("PB_ERROR_SDK"),
        PB_BANK_APP_MANAGER("PB_BANK_APP_MANAGER"),
        PB_COMMON_TOOLS_MANAGER("PB_COMMON_TOOLS_MANAGER"),
        PB_CASA("PB_CASA"),
        PB_KYC("PB_KYC"),
        PB_WALLET("PB_WALLET"),
        PB_OAUTH("PB_OAUTH"),
        PB_PUSH_NOTIFICATION("PB_PUSH_NOTIFICATION"),
        PB_APP("PB_APP"),
        PB_H5("PB_H5"),
        PB_STOREFRONT("PB_STOREFRONT"),
        PB_UTILITY("PB_UTILITY"),
        PB_NETWORK_INTERNAL("PB_NETWORK_INTERNAL"),
        PB_MONEY_TRANSFER("PB_MONEY_TRANSFER"),
        PB_CONTACT_DISCOVERY("PB_CONTACT_DISCOVERY"),
        PB_POST_PAYMENT("PB_POST_PAYMENT"),
        PB_WALLET_P2B("PB_WALLET_P2B"),
        PB_WALLET_PASSBOOK("PB_WALLET_PASSBOOK"),
        BUS("BUS"),
        JARVIS("JARVIS");

        public String value;

        VerticalId(String str) {
            this.value = str;
        }

        public static VerticalId fromValue(String str) {
            for (int i10 = 0; i10 < values().length; i10++) {
                if (Objects.equals(values()[i10].value, str)) {
                    return values()[i10];
                }
            }
            return null;
        }
    }

    public PBCommonNetworkCall(Context context, String str, MethodType methodType, String str2, String str3, Map map, Map map2, String str4, PBNetworkDataModel pBNetworkDataModel, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        this.shouldAddSiteIdInUrl = true;
        this.isNetworkCacheHit = false;
        this.sourceVerticalName = "";
        this.mshouldDisplayErrorAfterParsing = true;
        this.noNetworkCache = false;
        this.mxappridkey = "x-app-rid";
        this.mxappridValue = "";
        this.returnInputStream = false;
        this.mid = "";
        this.appendSimSubscriptionId = false;
        this.retryAfterRequestSent = true;
        this.retryOnTimeoutForIdempotentRequest = false;
        this.homeSettled = false;
        this.isBackgroundlaunch = false;
        this.mContext = context;
        this.mVerticalId = str;
        this.mType = methodType;
        this.mUrl = str2;
        this.mPath = str3;
        this.mRequestHeaders = map;
        this.mRequestQueryParamsMap = map2;
        this.mRequestBody = str4;
        this.mApiListener = pBNetworkCommonApiListener;
        this.mResponseModel = pBNetworkDataModel;
        this.isDefaultParamsNeeded = true;
        this.mCallback = new BgOcqi(this);
        this.mIsValid = PBNetworkCommonRequestUtils.INSTANCE.validate(pBNetworkCommonApiListener, context, str2, this.mUserFacing, this.mScreenName, pBNetworkDataModel, str);
    }

    private void addChannel(Map<String, String> map) {
        if (map == null || map.containsKey("channel") || map.containsKey(KEY_CHANNEL_FIRST_CAP)) {
            return;
        }
        map.put("channel", "paytmbank");
    }

    private void addCorrelationId(Map<String, String> map) {
        String string;
        Context context = this.mContext;
        if (context != null) {
            synchronized (LzHtV.class) {
                StringBuilder sb2 = new StringBuilder("");
                String uniqueDeviceId = PBNetworkModule.getProvider().getUniqueDeviceId(context);
                if (uniqueDeviceId == null) {
                    uniqueDeviceId = "";
                }
                sb2.append(uniqueDeviceId);
                Calendar.getInstance();
                sb2.append(p497q7.SFMiYa.COLON + PBNetworkModule.getProvider().currentTrueTimeMillis());
                sb2.append(p497q7.SFMiYa.COLON + LzHtV.eszJ2B0a());
                sb2.append(p497q7.SFMiYa.COLON + LzHtV.aXYSYCVY());
                string = sb2.toString();
            }
            this.mxappridValue = string;
            map.put(this.mxappridkey, string);
        }
    }

    public static void cancelAll(Context context, Object obj) {
        PBNetworkVolley.getRequestQueue(context).cancelAll(obj);
        PBNetworkVolley.getPriorityRequestQueue(context).cancelAll(obj);
    }

    private void createCronetRequest() {
        boolean z10;
        boolean z11;
        byte[] bArrCreateGzippedBody;
        if (this.mRequestHeaders == null) {
            this.mRequestHeaders = new HashMap();
        }
        PBNetworkCommonApiListener pBNetworkCommonApiListener = this.mApiListener;
        PBNetworkModuleErrorInterface errorListner = PBNetworkModule.getErrorListner();
        PBNetworkDataModel pBNetworkDataModel = this.mResponseModel;
        Context context = this.mContext;
        String str = this.mUrl;
        boolean z12 = this.mForceReceiveUiThread;
        String str2 = this.mScreenName;
        String str3 = this.mSubVertical;
        String str4 = this.sourceVerticalName;
        String str5 = this.mid;
        if (this.isBackgroundlaunch || this.homeSettled) {
            z10 = false;
            z11 = false;
        } else {
            z11 = false;
            z10 = true;
        }
        FsJiNjAN fsJiNjAN = new FsJiNjAN(pBNetworkCommonApiListener, errorListner, pBNetworkDataModel, context, str, z12, str2, str3, str4, str5, z10, this.mType, this.mxappridValue, this.mRequestBody, this.mVerticalId, this.mUserFacing, this.mRequestHeaders, this.mRetryPolicy, this);
        Ctz0A ctz0A = this.mIsValid;
        if (!ctz0A.eszJ2B0a) {
            CWlPQz9u cWlPQz9u = fsJiNjAN.mK94T;
            String str6 = ctz0A.aXYSYCVY;
            FsJiNjAN fsJiNjAN2 = cWlPQz9u.eszJ2B0a;
            fsJiNjAN2.sMxPLer = true;
            fsJiNjAN2.bsO5Vo = true;
            PBNetworkCustomError pBNetworkCustomErrorEszJ2B0a = fsJiNjAN2.eszJ2B0a(str6, PBNetworkCustomError.ErrorType.InvalidArgumentError, -1, null, false);
            FsJiNjAN fsJiNjAN3 = cWlPQz9u.eszJ2B0a;
            fsJiNjAN3.getClass();
            try {
                fsJiNjAN3.zDWsfFRp(pBNetworkCustomErrorEszJ2B0a);
            } catch (PBNetworkCustomError unused) {
                fsJiNjAN3.c1pvtY = false;
                fsJiNjAN3.eszJ2B0a.handleErrorCode(-1, fsJiNjAN3.eLbhX59K, pBNetworkCustomErrorEszJ2B0a);
            }
            FsJiNjAN.eLbhX59K(cWlPQz9u.eszJ2B0a);
            return;
        }
        Request.Priority priorityEszJ2B0a = VaiTyLF.eszJ2B0a(this.mUrl.split("\\?")[0], this.mVerticalId, this.mPriority);
        this.mPriority = priorityEszJ2B0a;
        Objects.toString(priorityEszJ2B0a);
        String strEszJ2B0a = AjKBk.eszJ2B0a(this.mUrl, this.mPath, this.mContext, this.mRequestQueryParamsMap, this.isDefaultParamsNeeded, this.appendSimSubscriptionId);
        this.homeSettled = PBNetworkModule.isHomeSettled();
        this.isBackgroundlaunch = PBNetworkModule.isBackgroundLaunch();
        if (strEszJ2B0a == null || !URLUtil.isValidUrl(strEszJ2B0a)) {
            this.mApiListener.handleErrorCode(-1, this.mResponseModel, new PBNetworkCustomError("Invalid Url :- " + strEszJ2B0a));
            return;
        }
        if (this.mCartUrlSigningNeeded) {
            strEszJ2B0a = PBNetworkAppUtility.getSignedExpressCheckoutURL(strEszJ2B0a, "POST");
        }
        String str7 = strEszJ2B0a;
        Map<String, String> map = this.mRequestHeaders;
        PBNetworkCommonRequestUtils pBNetworkCommonRequestUtils = PBNetworkCommonRequestUtils.INSTANCE;
        map.putAll(pBNetworkCommonRequestUtils.getAdditionalHeaders(this.mUrl, this.mContext));
        addCorrelationId(this.mRequestHeaders);
        addChannel(this.mRequestHeaders);
        if (Kuh1mAB7.eLbhX59K(this.mType)) {
            String lowerCase = pBNetworkCommonRequestUtils.getRequestBodyContentType(this.mRequestHeaders, this.mRequestBodyContentType).toLowerCase();
            this.mRequestBodyContentType = lowerCase;
            if (!lowerCase.contains("multipart")) {
                if (lowerCase.contains("application") && lowerCase.contains("x-www-form-urlencoded")) {
                    String strCreateFromDataBody = pBNetworkCommonRequestUtils.createFromDataBody(this.formDataMap);
                    if (!com.paytm.network.MY3jR.eszJ2B0a(strCreateFromDataBody)) {
                        this.mRequestBody = strCreateFromDataBody;
                    }
                }
                this.mRequestHeaders.put("Content-Type", lowerCase);
            } else if (lowerCase.contains("form-data")) {
                String str8 = "--------" + System.currentTimeMillis();
                String strCreateMultipartFormBody = pBNetworkCommonRequestUtils.createMultipartFormBody(this.formDataMap, str8);
                if (!com.paytm.network.MY3jR.eszJ2B0a(strCreateMultipartFormBody)) {
                    this.mRequestBody = strCreateMultipartFormBody;
                }
                this.mRequestHeaders.put("Content-Type", lowerCase + "; boundary=" + str8);
            } else {
                this.mRequestHeaders.put("Content-Type", lowerCase);
            }
            String str9 = this.mRequestBody;
            if (str9 != null) {
                int length = str9.getBytes().length;
                this.mRequestBody.getClass();
                bArrCreateGzippedBody = this.isGzipRequestBody ? pBNetworkCommonRequestUtils.createGzippedBody(this.mRequestBody) : this.mRequestBody.getBytes();
                this.mRequestHeaders.put("Content-Length", String.valueOf(bArrCreateGzippedBody.length));
            } else {
                this.mRequestHeaders.put("Content-Length", "0");
                bArrCreateGzippedBody = null;
            }
        } else {
            bArrCreateGzippedBody = null;
        }
        byte[] bArr = bArrCreateGzippedBody;
        fsJiNjAN.uYRSwDm = this.mRequestBody;
        Map<String, String> map2 = this.mRequestHeaders;
        Intrinsics.checkNotNullParameter(map2, "<set-?>");
        fsJiNjAN.rJCQt16 = map2;
        String str10 = this.mxappridValue;
        Intrinsics.checkNotNullParameter(str10, "<set-?>");
        fsJiNjAN.uTIfLNK0 = str10;
        fsJiNjAN.ivfTYNl = str7;
        AAnYcst aAnYcst = new AAnYcst(this.mContext, this.mVerticalId, this.mType, str7, this.mRequestHeaders, this.mResponseModel, bArr, this.mEnableHeaderCaching, this.mRetryCount, this.mRetryPolicy, this.mPriority, this.mTag, this.mxappridValue, fsJiNjAN);
        this.mCronetRequest = aAnYcst;
        try {
            aAnYcst.eszJ2B0a();
        } catch (Exception e10) {
            e10.getMessage();
            this.mApiListener.handleErrorCode(-1, this.mResponseModel, new PBNetworkCustomError(e10.getMessage()));
        }
        Objects.toString(this.mCronetRequest);
        PBNetworkModule.isNoNetworkCacheEnabled();
        if (!isResponseAllowedFromCacheAtNoNetwork() && !PBNetworkAppUtility.isNetworkAvailable(this.mContext)) {
            handleNoConnectionScenario(NetworkStateConstants.ERROR_MSG_NO_NETWORK);
        } else {
            PBNetworkVolley.getTimeDiffFromStart();
            startNetworkCall();
        }
    }

    private void createVolleyRequest() {
        if (!this.mIsValid.eszJ2B0a) {
            PBNetworkCustomVolleyError pBNetworkCustomVolleyError = new PBNetworkCustomVolleyError(this.mIsValid.aXYSYCVY);
            pBNetworkCustomVolleyError.setErrorType(PBNetworkCustomError.ErrorType.InvalidArgumentError);
            pBNetworkCustomVolleyError.setmAlertTitle("Invalid Params");
            pBNetworkCustomVolleyError.setAlertMessage(this.mIsValid.aXYSYCVY);
            this.mCallback.onErrorResponse(pBNetworkCustomVolleyError);
            return;
        }
        this.homeSettled = PBNetworkModule.isHomeSettled();
        this.isBackgroundlaunch = PBNetworkModule.isBackgroundLaunch();
        PBNetworkDataModel responseModelFromCache = getResponseModelFromCache();
        if (responseModelFromCache != null) {
            dispatchSuccessResponse(responseModelFromCache);
            if (!this.invalidateCache) {
                return;
            }
        }
        int i10 = 0;
        Request.Priority priorityEszJ2B0a = VaiTyLF.eszJ2B0a(this.mUrl.split("\\?")[0], this.mVerticalId, this.mPriority);
        this.mPriority = priorityEszJ2B0a;
        Objects.toString(priorityEszJ2B0a);
        String strEszJ2B0a = AjKBk.eszJ2B0a(this.mUrl, this.mPath, this.mContext, this.mRequestQueryParamsMap, this.isDefaultParamsNeeded, this.appendSimSubscriptionId);
        if (strEszJ2B0a == null || !URLUtil.isValidUrl(strEszJ2B0a)) {
            this.mApiListener.handleErrorCode(-1, this.mResponseModel, new PBNetworkCustomError("Invalid Url :- " + strEszJ2B0a));
            return;
        }
        if (this.mCartUrlSigningNeeded) {
            strEszJ2B0a = PBNetworkAppUtility.getSignedExpressCheckoutURL(strEszJ2B0a, "POST");
        }
        if (this.mRequestHeaders == null) {
            this.mRequestHeaders = new HashMap();
        }
        if (this.shouldAddSiteIdInUrl) {
            if (strEszJ2B0a != null) {
                String[] strArr = com.paytmbank.networkmodule.utils.MY3jR.eszJ2B0a;
                while (true) {
                    if (i10 >= 2) {
                        strEszJ2B0a = com.paytmbank.networkmodule.utils.MY3jR.eszJ2B0a(strEszJ2B0a);
                        break;
                    } else if (strEszJ2B0a.contains(strArr[i10])) {
                        break;
                    } else {
                        i10++;
                    }
                }
            } else {
                strEszJ2B0a = null;
            }
        }
        String str = strEszJ2B0a;
        addCorrelationId(this.mRequestHeaders);
        addChannel(this.mRequestHeaders);
        if (this.returnInputStream) {
            Context context = this.mContext;
            String str2 = this.mVerticalId;
            MethodType methodType = this.mType;
            Map<String, String> map = this.mRequestHeaders;
            BgOcqi bgOcqi = this.mCallback;
            this.mRequest = new YcaGN(context, str2, methodType, str, map, bgOcqi, bgOcqi, this.mResponseModel, this.mRequestBody, this.mForceReceiveUiThread, this.mEnableHeaderCaching, this.isGzipRequestBody);
        } else {
            Context context2 = this.mContext;
            String str3 = this.mVerticalId;
            MethodType methodType2 = this.mType;
            Map<String, String> map2 = this.mRequestHeaders;
            BgOcqi bgOcqi2 = this.mCallback;
            this.mRequest = new PBCommonNetworkRequest(context2, str3, methodType2, str, map2, bgOcqi2, bgOcqi2, this.mResponseModel, this.mRequestBody, this.mForceReceiveUiThread, this.mEnableHeaderCaching, this.isGzipRequestBody, this.noNetworkCache, this.formDataMap);
        }
        this.mRequest.setDisplayErrorDialogContent(this.mDisplayJsonObject);
        this.mRequest.setRetryPolicy(this.mRetryPolicy);
        this.mRequest.setPriority(this.mPriority);
        this.mRequest.setRetryAfterRequestSent(this.retryAfterRequestSent);
        this.mRequest.setShouldDisplayErrorAfterParsing(this.mshouldDisplayErrorAfterParsing);
        if (!TextUtils.isEmpty(this.mRequestBodyContentType)) {
            this.mRequest.setRequestBodyContentType(this.mRequestBodyContentType);
        }
        if (!TextUtils.isEmpty(this.mVolleyCacheKey)) {
            this.mRequest.setVolleyCacheKey(this.mVolleyCacheKey);
        }
        Object obj = this.mTag;
        if (obj != null) {
            this.mRequest.setTag(obj);
        }
        String str4 = this.mid;
        if (str4 != null && !str4.isEmpty()) {
            this.mRequest.setMid(this.mid);
        }
        this.mRequest.getmMatricesEventListener().rtsRj = this.mPriority.ordinal();
        this.mRequest.getmMatricesEventListener().jAM6dcNA = PBNetworkModule.getNetworkThreadCount();
        this.mRequest.setRetryOnTimeoutForIdempotentRequest(this.retryOnTimeoutForIdempotentRequest);
        Objects.toString(this.mRequest);
        PBNetworkModule.isNoNetworkCacheEnabled();
        boolean zIsNetworkAvailable = PBNetworkAppUtility.isNetworkAvailable(this.mContext);
        if (!isResponseAllowedFromCacheAtNoNetwork() && !zIsNetworkAvailable) {
            handleNoConnectionScenario(NetworkStateConstants.ERROR_MSG_NO_NETWORK);
        } else {
            PBNetworkVolley.getTimeDiffFromStart();
            queueApiCall(this.mContext, this.mRequest, this.mCallback, this.mTag, shouldVolleyCache);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchSuccessResponse(PBNetworkDataModel pBNetworkDataModel) {
        if (this.mForceReceiveUiThread) {
            PBNetworkDispatcher.dispatchSuccessResponse(new MCUSO(new Wg91SLQ(this.mApiListener, pBNetworkDataModel)));
            return;
        }
        PBNetworkCommonApiListener pBNetworkCommonApiListener = this.mApiListener;
        if (pBNetworkCommonApiListener != null) {
            pBNetworkCommonApiListener.onApiSuccess(pBNetworkDataModel);
        }
    }

    private void handleNoConnectionScenario(String str) {
        PBNetworkCustomVolleyError pBNetworkCustomVolleyError = new PBNetworkCustomVolleyError(str);
        pBNetworkCustomVolleyError.setErrorType(PBNetworkCustomError.ErrorType.NoConnectionError);
        BgOcqi bgOcqi = this.mCallback;
        if (bgOcqi != null) {
            bgOcqi.onErrorResponse(pBNetworkCustomVolleyError);
        }
    }

    private void populateRequestQueryParams(Uri.Builder builder, Map<String, String> map) {
        if (builder == null) {
            return;
        }
        builder.clearQuery();
        if (map != null) {
            for (String str : map.keySet()) {
                builder.appendQueryParameter(str, map.get(str));
            }
        }
    }

    public static void queueApiCall(Context context, PBCommonNetworkRequest pBCommonNetworkRequest, BgOcqi bgOcqi, Object obj, boolean z10) {
        String url = pBCommonNetworkRequest.getUrl();
        PBNetworkApiUtils.updateApiCount(url);
        if (PBNetworkApiUtils.shouldThrottleApi(url)) {
            PBNetworkCustomVolleyError pBNetworkCustomVolleyError = new PBNetworkCustomVolleyError(String.valueOf(-1));
            pBNetworkCustomVolleyError.setErrorType(PBNetworkCustomError.ErrorType.ApiCallLimitExceededError);
            if (bgOcqi != null) {
                bgOcqi.onErrorResponse(pBNetworkCustomVolleyError);
            }
        }
        if (pBCommonNetworkRequest.getPriority() == Request.Priority.IMMEDIATE) {
            pBCommonNetworkRequest.getPriority().name();
            PBNetworkVolley.addToPriorityRequestQueue(context, pBCommonNetworkRequest, obj, z10);
        } else {
            PBNetworkVolley.addToRequestQueue(context, pBCommonNetworkRequest, obj, z10);
            pBCommonNetworkRequest.getPriority().name();
        }
        pBCommonNetworkRequest.getmMatricesEventListener().yxejkub = System.currentTimeMillis();
    }

    private void setIsErrorResponseNeeded(boolean z10) {
        this.isErrorResponseNeeded = z10;
    }

    public void cancelRequest() {
        UrlRequest urlRequest;
        if (!IvVqPzQ.eszJ2B0a.zDWsfFRp(PBNetworkModule.getContext())) {
            PBCommonNetworkRequest pBCommonNetworkRequest = this.mRequest;
            if (pBCommonNetworkRequest != null) {
                pBCommonNetworkRequest.cancel();
                return;
            }
            return;
        }
        AAnYcst aAnYcst = this.mCronetRequest;
        if (aAnYcst == null || (urlRequest = aAnYcst.uTIfLNK0) == null) {
            return;
        }
        urlRequest.cancel();
    }

    public String constructUrl() {
        try {
            HashMap map = new HashMap();
            if (this.isDefaultParamsNeeded) {
                Map<String, String> defaultParamsV2AsMap = PBNetworkModule.getProvider().getDefaultParamsV2AsMap(this.mContext, false);
                Objects.toString(defaultParamsV2AsMap);
                map.putAll(defaultParamsV2AsMap);
            }
            if (this.appendSimSubscriptionId) {
                map.put("simSubscriptionId", PBNetworkModule.getProvider().getSimRegistryInfo(this.mContext));
            }
            Map<String, String> map2 = this.mRequestQueryParamsMap;
            if (map2 != null) {
                map.putAll(map2);
            }
            Uri uri = Uri.parse(this.mUrl);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            HashMap map3 = new HashMap();
            for (String str : queryParameterNames) {
                map3.put(str, uri.getQueryParameter(str));
            }
            HashMap map4 = new HashMap();
            for (String str2 : map3.keySet()) {
                map4.put(str2, (String) map3.get(str2));
            }
            map.putAll(map4);
            Uri.Builder builderBuildUpon = Uri.parse(this.mUrl).buildUpon();
            populateRequestQueryParams(builderBuildUpon, map);
            String str3 = this.mPath;
            if (str3 != null) {
                builderBuildUpon.appendEncodedPath(str3);
            }
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public String generateCacheKey(String str, String str2, Map<String, String> map) {
        if (str == null) {
            return null;
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            if (str2 != null) {
                builderBuildUpon.appendEncodedPath(str2);
            }
            if (map != null && map.size() > 0) {
                for (String str3 : map.keySet()) {
                    builderBuildUpon.appendQueryParameter(str3, map.get(str3));
                }
            }
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public Cache getCache(Context context) {
        return PBNetworkVolley.getRequestQueue(context).getCache();
    }

    public int getNoOfRetriesDone() {
        if (!IvVqPzQ.eszJ2B0a.zDWsfFRp(PBNetworkModule.getContext())) {
            return this.mRequest.getNoOfRetry();
        }
        AAnYcst aAnYcst = this.mCronetRequest;
        if (aAnYcst != null) {
            return aAnYcst.q1ORKN;
        }
        return 0;
    }

    public PBNetworkDataModel getResponseModelFromCache() {
        PBNetworkDataModel valueFromCache;
        PBNetworkDataModel pBNetworkDataModel;
        String strGenerateCacheKey = generateCacheKey(this.mUrl, this.mPath, this.mRequestQueryParamsMap);
        if (this.mType != MethodType.GET || !PBNetworkApiUtils.isPresentInCache(strGenerateCacheKey) || this.shouldSkipCache || (valueFromCache = PBNetworkApiUtils.getValueFromCache(strGenerateCacheKey)) == null || (pBNetworkDataModel = this.mResponseModel) == null) {
            return null;
        }
        return valueFromCache.getClass() != pBNetworkDataModel.getClass() ? Kuh1mAB7.eszJ2B0a(this.mContext, this.mUrl, valueFromCache, this.mResponseModel) : valueFromCache;
    }

    public int getServerResponseTime(PBNetworkResponse pBNetworkResponse) {
        Map<String, String> map = pBNetworkResponse.headers;
        if (map != null && map.containsKey("x-server-response-time")) {
            try {
                String str = pBNetworkResponse.headers.get("x-server-response-time");
                if (str == null) {
                    return -1;
                }
                return (int) Math.round(Double.parseDouble(str));
            } catch (NumberFormatException e10) {
                e10.getMessage();
            }
        }
        return -1;
    }

    public Object getTag() {
        PBCommonNetworkRequest pBCommonNetworkRequest = this.mRequest;
        if (pBCommonNetworkRequest != null) {
            return pBCommonNetworkRequest.getTag();
        }
        return null;
    }

    public void handleSSLPinningErrors(VolleyError volleyError, HashMap<String, String> map) {
        if (volleyError == null || volleyError.getCause() == null || !(volleyError.getCause() instanceof SSLPeerUnverifiedException)) {
            return;
        }
        map.put("sslPins", PBNetworkModule.getSSLPinningConfig());
        PBNetworkModule.updateSSLPinning();
    }

    public boolean isErrorResponseNeeded() {
        return this.isErrorResponseNeeded;
    }

    public boolean isInvalidateCache() {
        return this.invalidateCache;
    }

    public boolean isResponseAllowedFromCacheAtNoNetwork() {
        boolean z10 = PBNetworkModule.isNoNetworkCacheEnabled() && this.noNetworkCache && !PBNetworkAppUtility.isNetworkAvailable(this.mContext);
        this.isNetworkCacheHit = z10;
        return z10;
    }

    public boolean isRetryAvailable() {
        if (IvVqPzQ.eszJ2B0a.zDWsfFRp(PBNetworkModule.getContext())) {
            return this.mCronetRequest.eLbhX59K();
        }
        return false;
    }

    public boolean isShouldSkipCache() {
        return this.shouldSkipCache;
    }

    public void performNetworkRequest() {
        if (IvVqPzQ.eszJ2B0a.zDWsfFRp(PBNetworkModule.getContext())) {
            createCronetRequest();
        } else {
            createVolleyRequest();
        }
    }

    public String performNetworkRequestWithId() {
        if (IvVqPzQ.eszJ2B0a.zDWsfFRp(PBNetworkModule.getContext())) {
            createCronetRequest();
        } else {
            createVolleyRequest();
        }
        this.mResponseModel.setUniqueRequestId(this.mxappridValue);
        return this.mxappridValue;
    }

    public void setDefaultParamsNeeded(boolean z10) {
        this.isDefaultParamsNeeded = z10;
    }

    public void setDisplayErrorDialogContent(JSONObject jSONObject) {
        this.mDisplayJsonObject = jSONObject;
    }

    public void setInvalidateCache(boolean z10) {
        this.invalidateCache = z10;
    }

    public void setShouldSkipCache(boolean z10) {
        this.shouldSkipCache = z10;
    }

    public void setTag(Object obj) {
        PBCommonNetworkRequest pBCommonNetworkRequest = this.mRequest;
        if (pBCommonNetworkRequest != null && obj != null) {
            pBCommonNetworkRequest.setTag(obj);
        }
        this.mTag = obj;
    }

    public void startNetworkCall() {
        try {
            AAnYcst aAnYcst = this.mCronetRequest;
            UrlRequest.Builder builder = aAnYcst.uYRSwDm;
            UrlRequest urlRequestBuild = builder != null ? builder.build() : null;
            aAnYcst.uTIfLNK0 = urlRequestBuild;
            if (urlRequestBuild == null) {
                throw new IllegalArgumentException("Request is Null");
            }
            aAnYcst.q1ORKN++;
            LNd998w lNd998w = aAnYcst.yxejkub;
            if (lNd998w != null) {
                lNd998w.aXYSYCVY();
            }
            aAnYcst.qLLw0g = "";
            urlRequestBuild.start();
        } catch (Exception e10) {
            e10.getMessage();
            this.mApiListener.handleErrorCode(-1, this.mResponseModel, new PBNetworkCustomError(e10.getMessage()));
        }
    }

    public void updateCache(String str, PBNetworkDataModel pBNetworkDataModel) {
        if (str == null || pBNetworkDataModel == null) {
            return;
        }
        String strGenerateCacheKey = generateCacheKey(str, this.mPath, this.mRequestQueryParamsMap);
        if (this.mType != MethodType.GET || strGenerateCacheKey == null) {
            return;
        }
        PBNetworkApiUtils.updateCacheValue(strGenerateCacheKey, pBNetworkDataModel);
    }

    public PBCommonNetworkCall(PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder) {
        this.shouldAddSiteIdInUrl = true;
        this.isNetworkCacheHit = false;
        this.sourceVerticalName = "";
        this.mshouldDisplayErrorAfterParsing = true;
        this.noNetworkCache = false;
        this.mxappridkey = "x-app-rid";
        this.mxappridValue = "";
        this.returnInputStream = false;
        this.mid = "";
        this.appendSimSubscriptionId = false;
        this.retryAfterRequestSent = true;
        this.retryOnTimeoutForIdempotentRequest = false;
        this.homeSettled = false;
        this.isBackgroundlaunch = false;
        Context context = pBCommonNetworkCallBuilder.getContext();
        this.mContext = context;
        this.mType = pBCommonNetworkCallBuilder.getType();
        this.mVerticalId = pBCommonNetworkCallBuilder.getVerticalIdOrName();
        this.sourceVerticalName = pBCommonNetworkCallBuilder.getSourceVerticalName();
        this.mUrl = pBCommonNetworkCallBuilder.getUrl();
        this.mPath = pBCommonNetworkCallBuilder.getPath();
        this.appendSimSubscriptionId = pBCommonNetworkCallBuilder.isAppendSimSubscriptionId();
        this.mRequestHeaders = pBCommonNetworkCallBuilder.getRequestHeaders();
        this.mRequestQueryParamsMap = pBCommonNetworkCallBuilder.getRequestQueryParamsMap();
        this.mRequestBody = pBCommonNetworkCallBuilder.getRequestBody();
        this.mApiListener = pBCommonNetworkCallBuilder.getPaytmBankCommonApiListener();
        this.mResponseModel = pBCommonNetworkCallBuilder.getModel();
        this.isDefaultParamsNeeded = pBCommonNetworkCallBuilder.isDefaultParamsNeeded();
        this.shouldSkipCache = pBCommonNetworkCallBuilder.shouldSkipCache();
        this.mshouldDisplayErrorAfterParsing = pBCommonNetworkCallBuilder.shouldDisplayErrorAfterParsing();
        this.mUserFacing = pBCommonNetworkCallBuilder.getUserFacing();
        this.mScreenName = pBCommonNetworkCallBuilder.getScreenName();
        this.mSubVertical = pBCommonNetworkCallBuilder.getSubVertical();
        this.mCallback = new BgOcqi(this);
        this.mCartUrlSigningNeeded = pBCommonNetworkCallBuilder.isCartUrlSigningNeeded();
        this.mRetryPolicy = pBCommonNetworkCallBuilder.getRetryPolicy();
        this.mVolleyCacheKey = pBCommonNetworkCallBuilder.getVolleyCacheKey();
        this.shouldAddSiteIdInUrl = pBCommonNetworkCallBuilder.shouldAddSiteIdInUrl();
        this.mRequestBodyContentType = pBCommonNetworkCallBuilder.getRequestBodyContentType();
        this.mRetryCount = pBCommonNetworkCallBuilder.getFinalRetryCount();
        this.mForceReceiveUiThread = pBCommonNetworkCallBuilder.getForceReceiveUiThread();
        this.mEnableHeaderCaching = pBCommonNetworkCallBuilder.ismEnableHeaderCaching();
        this.isGzipRequestBody = pBCommonNetworkCallBuilder.isGzipRequestBody();
        this.returnInputStream = pBCommonNetworkCallBuilder.isReturnInputStream();
        this.mid = pBCommonNetworkCallBuilder.getMid();
        this.retryAfterRequestSent = pBCommonNetworkCallBuilder.isRetryAfterRequestSent();
        this.retryOnTimeoutForIdempotentRequest = pBCommonNetworkCallBuilder.isRetryNonIdempotentRequestWithoutSideEffectsOnTimeout();
        this.formDataMap = pBCommonNetworkCallBuilder.getFormDataMap();
        this.noNetworkCache = pBCommonNetworkCallBuilder.isNoNetworkCache();
        this.mPriority = pBCommonNetworkCallBuilder.getPriority();
        this.mIsValid = PBNetworkCommonRequestUtils.INSTANCE.validate(this.mApiListener, context, this.mUrl, this.mUserFacing, this.mScreenName, this.mResponseModel, this.mVerticalId);
    }
}
