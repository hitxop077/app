package com.paytm.network;

import Z1.RXa.UMYqOM;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.android.volley.AuthFailureError;
import com.android.volley.Cache;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.Response;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.paytm.network.api.dispatcher.NetworkDispatcher;
import com.paytm.network.cronet.CronetMatrices;
import com.paytm.network.cronet.CronetRequest;
import com.paytm.network.cronet.CronetSetupFailureListener;
import com.paytm.network.cronet.MultipartBodyBuilder;
import com.paytm.network.cronet.PaytmCronet;
import com.paytm.network.errorlogging.ErrorTracer;
import com.paytm.network.listener.MatricesEventListener;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.CacheMatrices;
import com.paytm.network.model.ConnectionMatrices;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkCustomVolleyError;
import com.paytm.network.model.PaytmCommonApiSuccessModel;
import com.paytm.network.model.ValidRequestModel;
import com.paytm.network.networkstate.NetworkStateConstants;
import com.paytm.network.speed.InternetSpeed11;
import com.paytm.network.utils.ApiPriorityUtils;
import com.paytm.network.utils.CJRAppUtility;
import com.paytm.network.utils.CJRCommonNetworkUtils;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.CommonRequestUtils;
import com.paytm.network.utils.CommonUtils;
import com.paytm.network.utils.CorrelationIdUtils;
import com.paytm.network.utils.ErrorUtility;
import com.paytm.network.utils.ErrorUtils;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.NetworkStateUtils;
import com.paytm.network.utils.PaytmNetworkConstants;
import com.paytm.network.utils.RedirectTelemetry;
import com.paytm.network.utils.UrlUtil;
import com.paytm.network.utils.UrlUtils;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import java.io.File;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p012a8.QSF.unxpZGuGQEiNMG;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class CJRCommonNetworkCall {
    public static final String DECOMPRESSED_SIZE = "decompressedSize";
    public static final String DECOMPRESSION_TIME = "decompressionTime";
    private static final SecureRandom E2E_NONCE_RNG = new SecureRandom();
    public static final String HOME_SETTLED = "homeSettled";
    public static final String RETRY_COUNT = "retryCount";
    public static final String SCREEN_NAME = "screen_name";
    public static final String SSL_PINS = "sslPins";
    public static final String SUB_VERTICAL_NAME = "subVerticalName";
    private static final String TAG = "CJRCommonNetworkCall";
    private static boolean isDialogShowing = false;
    private static boolean shouldVolleyCache = true;
    private String GTMUrl;
    private boolean allowNoNetwork;
    private boolean appendSimSubscriptionId;
    private boolean e2eApplied;
    private long e2eDecryptTimeMs;
    private long e2eEncryptCompletedMs;
    private long e2eEncryptTimeMs;
    private boolean e2eEncryption;
    private E2EEnvelopeEncryptor e2eEncryptor;
    private long e2eFlowStartMs;
    private long e2eSessionId;
    private boolean enableIpv6;
    private boolean enableNetworkSwitch;
    private boolean enableOkhttp;
    private Boolean enableRetryCount;
    private boolean enableSigner;
    private boolean extraLoggingEnabled;
    private Map<String, File> fileMap;
    private String flowName;
    private Map<String, String> formDataMap;
    private boolean homeSettled;
    private boolean invalidateCache;
    private boolean isBackgroundlaunch;
    private boolean isDefaultParamsNeeded;
    private boolean isErrorResponseNeeded;
    private boolean isGzipRequestBody;
    private boolean isNetworkCacheHit;
    private ArrayList<Object> lastHitUrls;
    private PaytmCommonApiListener mApiListener;
    private VolleyCallback mCallback;
    private boolean mCartUrlSigningNeeded;
    private final Context mContext;
    private CronetRequest mCronetRequest;
    private JSONObject mDisplayJsonObject;
    private boolean mEnableHeaderCaching;
    private boolean mForceReceiveUiThread;
    private ValidRequestModel mIsValid;
    private String mPath;
    private ApiRequestPriority mPriority;
    private CJRCommonNetworkRequest mRequest;
    private String mRequestBody;
    private String mRequestBodyContentType;
    private Map<String, String> mRequestHeaders;
    private Map<String, String> mRequestQueryParamsMap;
    private IJRPaytmDataModel mResponseModel;
    private NetworkRetryPolicy mRetryPolicy;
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
    private String nonce;
    private Map<String, String> preparedSignerHeaders;
    private int previousErrorCode;
    private String requestNonce;
    private String requestServicePath;
    private String requestTrueTimeSource;
    private long requestTrueTimestamp;
    private boolean retryAfterRequestSent;
    private boolean retryOnTimeoutForIdempotentRequest;
    private boolean returnInputStream;
    private boolean sendApt;
    private boolean sendDeviceFingerprint;
    private boolean sendIntegrityToken;
    private boolean sendZrt;
    private boolean shouldAddSiteIdInUrl;
    private boolean shouldSkipCache;
    private String[] signerHeaders;
    String sourceVerticalName;
    private List<String> verticalList;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public enum MethodType {
        GET(0),
        POST(1),
        PUT(2),
        DELETE(3),
        HEAD(4),
        OPTIONS(5),
        TRACE(6),
        PATCH(7);

        public int value;

        MethodType(int i10) {
            this.value = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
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

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'HOTELS' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class VerticalId {
        private static final /* synthetic */ VerticalId[] $VALUES;
        public static final VerticalId ACCEPTPAYMENT;
        public static final VerticalId ADDMONEY;
        public static final VerticalId ADS;
        public static final VerticalId AM_PARK;
        public static final VerticalId APP_MANAGER;
        public static final VerticalId AUTH;
        public static final VerticalId BUS_H5;
        public static final VerticalId CASHBACK;
        public static final VerticalId CENTRAL_H5;
        public static final VerticalId CHANNEL;
        public static final VerticalId CHAT;
        public static final VerticalId CITY_BUS;
        public static final VerticalId COMS;
        public static final VerticalId CREDIT_CARD;
        public static final VerticalId CST;
        public static final VerticalId DEALS;
        public static final VerticalId EDUCATION;
        public static final VerticalId ERROR_SDK;
        public static final VerticalId EVENT;
        public static final VerticalId FAST_TAG;
        public static final VerticalId FEED;
        public static final VerticalId FINANCE;
        public static final VerticalId FLIGHT_H5;
        public static final VerticalId GAMEPIND;
        public static final VerticalId GIFT_VOUCHERS;
        public static final VerticalId GOLD;

        /* JADX INFO: renamed from: H5, reason: collision with root package name */
        public static final VerticalId f809H5;
        public static final VerticalId HOME;
        public static final VerticalId HOTELS;
        public static final VerticalId HOTELS_H5;
        public static final VerticalId INBOX;
        public static final VerticalId INSURANCE;
        public static final VerticalId JARVIS;
        public static final VerticalId KYC;
        public static final VerticalId LENDING_PLCC;
        public static final VerticalId MALL;
        public static final VerticalId MOVIES;
        public static final VerticalId NAMMAYATRI;
        public static final VerticalId NATIVE_SDK;
        public static final VerticalId NCMC;
        public static final VerticalId NETWORK_INTERNAL;
        public static final VerticalId NOTIFICATION_SDK;
        public static final VerticalId OAUTH;
        public static final VerticalId OFFLINE_PAYMENTS;
        public static final VerticalId P2B;
        public static final VerticalId P2P;
        public static final VerticalId PAY;
        public static final VerticalId PAYMENTS;
        public static final VerticalId PAYMENTSBANK;
        public static final VerticalId PAYTM_AGENT_APP;
        public static final VerticalId PAYTM_CUE;
        public static final VerticalId PAYTM_DISCOVERY;
        public static final VerticalId PAYTM_FIELD_APP;
        public static final VerticalId PAYTM_FIRST;
        public static final VerticalId PAYTM_FORCE_APP;
        public static final VerticalId PAYTM_MONEY;
        public static final VerticalId PAYTM_UPDATES;
        public static final VerticalId POST_PAYMENT;
        public static final VerticalId RECHARGES;
        public static final VerticalId SCAN_AND_PAY;
        public static final VerticalId SIGNAL_SDK;
        public static final VerticalId SMART_RETAIL;
        public static final VerticalId SMS;
        public static final VerticalId TASK_PILOT;
        public static final VerticalId TOKENIZATION;
        public static final VerticalId TPAP_MONEYTRANSFER;
        public static final VerticalId TPAP_PASSBOOK;
        public static final VerticalId TPAP_UPI;
        public static final VerticalId TRAINS_H5;
        public static final VerticalId TRANSPORTAION;
        public static final VerticalId TRANSPORT_BRTS;
        public static final VerticalId TRANSPORT_IOCL;
        public static final VerticalId TRAVEL_HOME;
        public static final VerticalId TRAVEL_PASS;
        public static final VerticalId UTILITY;
        public static final VerticalId WALLET;
        public static final VerticalId WIFI;
        public String value;
        public static final VerticalId BUS = new VerticalId("BUS", 0, "BUS");
        public static final VerticalId TRAIN = new VerticalId("TRAIN", 1, "TRAIN");
        public static final VerticalId FLIGHT = new VerticalId("FLIGHT", 2, "FLIGHT");

        private static /* synthetic */ VerticalId[] $values() {
            return new VerticalId[]{BUS, TRAIN, FLIGHT, HOTELS, INBOX, GOLD, RECHARGES, TRANSPORTAION, AM_PARK, EVENT, GAMEPIND, DEALS, SMS, CHAT, CST, INSURANCE, KYC, ACCEPTPAYMENT, ADDMONEY, PAY, PAYMENTSBANK, MOVIES, CASHBACK, WIFI, TRANSPORT_IOCL, TRANSPORT_BRTS, AUTH, OAUTH, P2P, WALLET, PAYMENTS, SMART_RETAIL, TRAVEL_PASS, EDUCATION, HOME, PAYTM_FIRST, PAYTM_MONEY, MALL, P2B, APP_MANAGER, CHANNEL, TRAVEL_HOME, f809H5, UTILITY, COMS, TOKENIZATION, ERROR_SDK, FAST_TAG, FEED, CITY_BUS, FINANCE, CREDIT_CARD, NATIVE_SDK, PAYTM_UPDATES, JARVIS, NETWORK_INTERNAL, SIGNAL_SDK, NOTIFICATION_SDK, BUS_H5, TRAINS_H5, HOTELS_H5, FLIGHT_H5, OFFLINE_PAYMENTS, GIFT_VOUCHERS, PAYTM_DISCOVERY, CENTRAL_H5, POST_PAYMENT, SCAN_AND_PAY, NCMC, NAMMAYATRI, TASK_PILOT, PAYTM_CUE, ADS, TPAP_PASSBOOK, TPAP_MONEYTRANSFER, TPAP_UPI, LENDING_PLCC, PAYTM_AGENT_APP, PAYTM_FIELD_APP, PAYTM_FORCE_APP};
        }

        private VerticalId(String str, int i10, String str2) {
            super(str, i10);
            this.value = str2;
        }

        public static VerticalId fromValue(String str) {
            for (int i10 = 0; i10 < values().length; i10++) {
                if (Objects.equals(values()[i10].value, str)) {
                    return values()[i10];
                }
            }
            return null;
        }

        public static VerticalId valueOf(String str) {
            return (VerticalId) Enum.valueOf(VerticalId.class, str);
        }

        public static VerticalId[] values() {
            return (VerticalId[]) $VALUES.clone();
        }

        static {
            String str = UMYqOM.oeLkRUuOAOiV;
            HOTELS = new VerticalId(str, 3, str);
            INBOX = new VerticalId("INBOX", 4, "INBOX");
            GOLD = new VerticalId("GOLD", 5, "GOLD");
            RECHARGES = new VerticalId("RECHARGES", 6, "RECHARGES");
            TRANSPORTAION = new VerticalId("TRANSPORTAION", 7, "TRANSPORTATION");
            AM_PARK = new VerticalId("AM_PARK", 8, "AM_PARK");
            EVENT = new VerticalId("EVENT", 9, "EVENT");
            GAMEPIND = new VerticalId("GAMEPIND", 10, "GAMES");
            DEALS = new VerticalId("DEALS", 11, "DEALS");
            SMS = new VerticalId("SMS", 12, "SMS");
            CHAT = new VerticalId("CHAT", 13, "CHAT");
            CST = new VerticalId("CST", 14, "CST");
            INSURANCE = new VerticalId("INSURANCE", 15, "INSURANCE");
            KYC = new VerticalId(PassbookAppUtils.TYPE_KYC, 16, PassbookAppUtils.TYPE_KYC);
            ACCEPTPAYMENT = new VerticalId("ACCEPTPAYMENT", 17, "ACCEPTPAYMENT");
            ADDMONEY = new VerticalId("ADDMONEY", 18, "ADDMONEY");
            PAY = new VerticalId("PAY", 19, "PAY");
            PAYMENTSBANK = new VerticalId("PAYMENTSBANK", 20, "PAYMENTSBANK");
            MOVIES = new VerticalId("MOVIES", 21, "MOVIES");
            CASHBACK = new VerticalId("CASHBACK", 22, "CASHBACK");
            WIFI = new VerticalId("WIFI", 23, "WIFI");
            TRANSPORT_IOCL = new VerticalId("TRANSPORT_IOCL", 24, "TRANSPORT_IOCL");
            TRANSPORT_BRTS = new VerticalId("TRANSPORT_BRTS", 25, "TRANSPORT_BRTS");
            AUTH = new VerticalId(ErrorUtility.AUTH, 26, ErrorUtility.AUTH);
            OAUTH = new VerticalId("OAUTH", 27, "OAUTH");
            P2P = new VerticalId("P2P", 28, "P2P");
            WALLET = new VerticalId("WALLET", 29, "WALLET");
            PAYMENTS = new VerticalId("PAYMENTS", 30, "PAYMENTS");
            SMART_RETAIL = new VerticalId("SMART_RETAIL", 31, "SMART_RETAIL");
            TRAVEL_PASS = new VerticalId("TRAVEL_PASS", 32, "TRAVEL_PASS");
            EDUCATION = new VerticalId("EDUCATION", 33, "EDUCATION");
            HOME = new VerticalId("HOME", 34, "HOME");
            PAYTM_FIRST = new VerticalId("PAYTM_FIRST", 35, "PAYTM_FIRST");
            PAYTM_MONEY = new VerticalId("PAYTM_MONEY", 36, "PAYTM_MONEY");
            MALL = new VerticalId("MALL", 37, "MALL");
            P2B = new VerticalId("P2B", 38, "P2B");
            APP_MANAGER = new VerticalId("APP_MANAGER", 39, "APP_MANAGER");
            CHANNEL = new VerticalId("CHANNEL", 40, "CHANNEL");
            TRAVEL_HOME = new VerticalId("TRAVEL_HOME", 41, "TRAVEL_HOME");
            f809H5 = new VerticalId("H5", 42, "H5");
            UTILITY = new VerticalId("UTILITY", 43, "UTILITY");
            COMS = new VerticalId("COMS", 44, "COMS");
            TOKENIZATION = new VerticalId("TOKENIZATION", 45, "TOKENIZATION");
            ERROR_SDK = new VerticalId("ERROR_SDK", 46, "ERROR_SDK");
            FAST_TAG = new VerticalId("FAST_TAG", 47, "FAST_TAG");
            FEED = new VerticalId("FEED", 48, "FEED");
            CITY_BUS = new VerticalId("CITY_BUS", 49, "CITY_BUS");
            FINANCE = new VerticalId("FINANCE", 50, "FINANCE");
            CREDIT_CARD = new VerticalId("CREDIT_CARD", 51, "CREDIT_CARD");
            NATIVE_SDK = new VerticalId("NATIVE_SDK", 52, "NATIVE_SDK");
            PAYTM_UPDATES = new VerticalId("PAYTM_UPDATES", 53, "PAYTM_UPDATES");
            JARVIS = new VerticalId("JARVIS", 54, "JARVIS");
            NETWORK_INTERNAL = new VerticalId("NETWORK_INTERNAL", 55, "NETWORK_INTERNAL");
            SIGNAL_SDK = new VerticalId("SIGNAL_SDK", 56, "SIGNAL_SDK");
            NOTIFICATION_SDK = new VerticalId("NOTIFICATION_SDK", 57, "NOTIFICATION_SDK");
            BUS_H5 = new VerticalId("BUS_H5", 58, "BUS_H5");
            TRAINS_H5 = new VerticalId("TRAINS_H5", 59, "TRAINS_H5");
            HOTELS_H5 = new VerticalId("HOTELS_H5", 60, "HOTELS_H5");
            FLIGHT_H5 = new VerticalId("FLIGHT_H5", 61, "FLIGHT_H5");
            OFFLINE_PAYMENTS = new VerticalId(PostPaymentConstants.OFFLINE_PAYMENTS, 62, PostPaymentConstants.OFFLINE_PAYMENTS);
            GIFT_VOUCHERS = new VerticalId("GIFT_VOUCHERS", 63, "GIFT_VOUCHERS");
            PAYTM_DISCOVERY = new VerticalId("PAYTM_DISCOVERY", 64, "PAYTM_DISCOVERY");
            CENTRAL_H5 = new VerticalId("CENTRAL_H5", 65, "CENTRAL_H5");
            POST_PAYMENT = new VerticalId("POST_PAYMENT", 66, "POST_PAYMENT");
            SCAN_AND_PAY = new VerticalId("SCAN_AND_PAY", 67, "SCAN_AND_PAY");
            NCMC = new VerticalId("NCMC", 68, "NCMC");
            NAMMAYATRI = new VerticalId("NAMMAYATRI", 69, "NAMMAYATRI");
            TASK_PILOT = new VerticalId("TASK_PILOT", 70, "TASK_PILOT");
            PAYTM_CUE = new VerticalId("PAYTM_CUE", 71, "PAYTM_CUE");
            ADS = new VerticalId("ADS", 72, "ADS");
            TPAP_PASSBOOK = new VerticalId("TPAP_PASSBOOK", 73, "TPAP_PASSBOOK");
            TPAP_MONEYTRANSFER = new VerticalId("TPAP_MONEYTRANSFER", 74, "TPAP_MONEYTRANSFER");
            TPAP_UPI = new VerticalId("TPAP_UPI", 75, "TPAP_UPI");
            LENDING_PLCC = new VerticalId("LENDING_PLCC", 76, "LENDING_PLCC");
            PAYTM_AGENT_APP = new VerticalId("PAYTM_AGENT_APP", 77, "PAYTM_AGENT_APP");
            PAYTM_FIELD_APP = new VerticalId("PAYTM_FIELD_APP", 78, "PAYTM_FIELD_APP");
            PAYTM_FORCE_APP = new VerticalId("PAYTM_FORCE_APP", 79, "PAYTM_FORCE_APP");
            $VALUES = $values();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class VolleyCallback implements Response.Listener<IJRPaytmDataModel>, Response.ErrorListener {
        public VolleyCallback() {
        }

        private void logNoNetworkForCronet(VolleyError volleyError) {
            int i10;
            Objects.toString(CJRCommonNetworkCall.this.mCronetRequest);
            Objects.toString(volleyError);
            Objects.toString(CJRCommonNetworkCall.this.mCronetRequest);
            Objects.toString(volleyError);
            NetworkCustomError networkCustomError = new NetworkCustomError(volleyError.getMessage());
            NetworkCustomError.ErrorType errorType = NetworkCustomError.ErrorType.NetworkError;
            int i11 = -1;
            try {
                String string = CJRCommonNetworkCall.this.mContext.getResources().getString(W5.N1vNRFSd.error_dialog_title);
                String string2 = CJRCommonNetworkCall.this.mContext.getResources().getString(W5.N1vNRFSd.error_dialog_body);
                networkCustomError.setUrl(CJRCommonNetworkCall.this.mUrl);
                networkCustomError.setmAlertTitle(string2);
                networkCustomError.setAlertMessage(string);
                NetworkResponse networkResponse = volleyError.networkResponse;
                if (volleyError instanceof NetworkCustomVolleyError) {
                    networkResponse = ((NetworkCustomVolleyError) volleyError).networkResponse;
                    errorType = ((NetworkCustomVolleyError) volleyError).getErrorType();
                }
                HashMap<String, String> map = new HashMap<>();
                map.put("network_library_name", "Cronet");
                CJRCommonNetworkCall.this.putE2eCryptoTimings(map);
                map.put("screen_name", CJRCommonNetworkCall.this.mScreenName);
                StringBuilder sb2 = new StringBuilder();
                InternetSpeed11 internetSpeed11 = InternetSpeed11.INSTANCE;
                sb2.append(internetSpeed11.getCurrentBandwidth());
                sb2.append("");
                map.put("currentBandwidth", sb2.toString());
                map.put("currentNetworkState", internetSpeed11.getNETWORK_STATE().getValue() + "");
                map.put("nwBnrType", NetworkStateUtils.INSTANCE.getVisibleNWBnrType() + "");
                if (!TextUtils.isEmpty(CJRCommonNetworkCall.this.mSubVertical)) {
                    map.put("subVerticalName", CJRCommonNetworkCall.this.mSubVertical);
                }
                if (networkResponse != null) {
                    i11 = networkResponse.statusCode;
                    networkCustomError.setNetworkResponse(NetworkModule.getResponse(networkResponse));
                }
                i10 = i11;
                try {
                    networkCustomError.setStatusCode(i10);
                    CJRCommonNetworkCall cJRCommonNetworkCall = CJRCommonNetworkCall.this;
                    map.put(cJRCommonNetworkCall.mxappridkey, cJRCommonNetworkCall.mxappridValue);
                    map.put("source_vertical_name", CJRCommonNetworkCall.this.sourceVerticalName);
                    map.put("retryCount", String.valueOf(CJRCommonNetworkCall.this.getNoOfRetriesDone()));
                    String str = CJRCommonNetworkCall.this.mid;
                    if (str != null && !str.isEmpty()) {
                        map.put(p497q7.Lx1jI.aXYSYCVY, CJRCommonNetworkCall.this.mid);
                    }
                    if (CJRCommonNetworkCall.this.extraLoggingEnabled) {
                        map.put(PaytmNetworkConstants.EXTRA_LOGGING_ENABLED, "true");
                    }
                    networkCustomError.setErrorType(errorType);
                    ConnectionMatrices matricesObject = null;
                    String strName = errorType != null ? errorType.name() : null;
                    if (!TextUtils.isEmpty(volleyError.getMessage())) {
                        strName = volleyError.getMessage();
                    }
                    String str2 = strName;
                    byte loggingType = ErrorTracer.getLoggingType(CJRCommonNetworkCall.this.mUrl, volleyError, str2);
                    if (loggingType == 1) {
                        if (NetworkModule.getErrorListner() != null) {
                            CJRCommonNetworkCall cJRCommonNetworkCall2 = CJRCommonNetworkCall.this;
                            if (!(cJRCommonNetworkCall2.mRequest instanceof CJRCommonImageRequest) && !cJRCommonNetworkCall2.mVerticalId.equals(VerticalId.ERROR_SDK.toString())) {
                                if (CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener() != null) {
                                    matricesObject = CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject();
                                }
                                RedirectTelemetry.maybeAdd(map, matricesObject, i10, str2);
                                NetworkModuleErrorInterface errorListner = NetworkModule.getErrorListner();
                                CJRCommonNetworkCall cJRCommonNetworkCall3 = CJRCommonNetworkCall.this;
                                Context context = cJRCommonNetworkCall3.mContext;
                                String str3 = cJRCommonNetworkCall3.mUrl;
                                String str4 = cJRCommonNetworkCall3.mRequestBody;
                                long networkTimeMs = volleyError.getNetworkTimeMs();
                                CJRCommonNetworkCall cJRCommonNetworkCall4 = CJRCommonNetworkCall.this;
                                errorListner.onApiError(context, i10, str3, str4, str2, networkTimeMs, cJRCommonNetworkCall4.mUserFacing, map, cJRCommonNetworkCall4.mVerticalId, null, cJRCommonNetworkCall4.mRequestHeaders);
                            }
                            return;
                        }
                    } else if (loggingType != 2) {
                        ErrorTracer.errorMsgExtra = str2;
                    }
                } catch (Exception e10) {
                    e = e10;
                    i11 = i10;
                    e.getMessage();
                    i10 = i11;
                }
            } catch (Exception e11) {
                e = e11;
            }
            CJRError displayError = ErrorUtils.getDisplayError(CJRCommonNetworkCall.this.mContext, networkCustomError);
            networkCustomError.setmAlertTitle(displayError.getTitle());
            networkCustomError.setAlertMessage(displayError.getMessage());
            if (networkCustomError.getErrorType() != null) {
                networkCustomError.getErrorType().name();
            }
            Objects.toString(CJRCommonNetworkCall.this.mCronetRequest);
            Objects.toString(CJRCommonNetworkCall.this.mCronetRequest);
            CJRCommonNetworkCall cJRCommonNetworkCall5 = CJRCommonNetworkCall.this;
            cJRCommonNetworkCall5.mApiListener.handleErrorCode(i10, cJRCommonNetworkCall5.mResponseModel, networkCustomError);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0262 A[Catch: Exception -> 0x025e, TryCatch #0 {Exception -> 0x025e, blocks: (B:40:0x0233, B:42:0x0239, B:46:0x0266, B:48:0x0296, B:50:0x029c, B:51:0x02a7, B:53:0x02af, B:54:0x02b6, B:56:0x02bf, B:66:0x02d6, B:68:0x02dc, B:70:0x02e2, B:72:0x02ec, B:73:0x02f0, B:75:0x02fd, B:76:0x0343, B:78:0x0352, B:80:0x0358, B:82:0x0362, B:85:0x0371, B:89:0x038d, B:93:0x03cc, B:92:0x03bd, B:88:0x037f, B:98:0x03dd, B:57:0x02c2, B:59:0x02c6, B:60:0x02c9, B:62:0x02cd, B:63:0x02d0, B:65:0x02d4, B:45:0x0262), top: B:106:0x0233 }] */
        @Override // com.android.volley.Response.ErrorListener
        public void onErrorResponse(VolleyError volleyError) {
            int i10;
            Objects.toString(CJRCommonNetworkCall.this.mRequest);
            Objects.toString(volleyError);
            Objects.toString(CJRCommonNetworkCall.this.mRequest);
            Objects.toString(volleyError);
            CJRCommonNetworkRequest cJRCommonNetworkRequest = CJRCommonNetworkCall.this.mRequest;
            if (cJRCommonNetworkRequest == null || !cJRCommonNetworkRequest.isCanceled()) {
                if (CJRCommonNetworkCall.this.mRequest == null && volleyError != null && volleyError.getMessage() != null && volleyError.getMessage().contains(NetworkStateConstants.ERROR_MSG_NO_NETWORK)) {
                    logNoNetworkForCronet(volleyError);
                    return;
                }
                NetworkCustomError networkCustomError = new NetworkCustomError(volleyError.getMessage());
                NetworkCustomError.ErrorType errorType = NetworkCustomError.ErrorType.NetworkError;
                int i11 = -1;
                try {
                    String string = CJRCommonNetworkCall.this.mContext.getResources().getString(W5.N1vNRFSd.error_dialog_title);
                    String string2 = CJRCommonNetworkCall.this.mContext.getResources().getString(W5.N1vNRFSd.error_dialog_body);
                    networkCustomError.setUrl(CJRCommonNetworkCall.this.mUrl);
                    networkCustomError.setmAlertTitle(string2);
                    networkCustomError.setAlertMessage(string);
                    NetworkResponse networkResponse = volleyError.networkResponse;
                    if (volleyError instanceof NetworkCustomVolleyError) {
                        networkResponse = ((NetworkCustomVolleyError) volleyError).networkResponse;
                        errorType = ((NetworkCustomVolleyError) volleyError).getErrorType();
                    }
                    HashMap<String, String> map = new HashMap<>();
                    map.put("network_library_name", "OkHttp");
                    CJRCommonNetworkCall.this.putE2eCryptoTimings(map);
                    map.put("nwBnrType", NetworkStateUtils.INSTANCE.getVisibleNWBnrType() + "");
                    map.put("decompressionTime", String.valueOf(CJRCommonNetworkCall.this.mRequest.getDecompressionTime()));
                    map.put("decompressedSize", String.valueOf(CJRCommonNetworkCall.this.mRequest.getDecompressedSize()));
                    map.put("screen_name", CJRCommonNetworkCall.this.mScreenName);
                    map.put("protocol", CJRCommonNetworkCall.this.mRequest.getProtocol());
                    StringBuilder sb2 = new StringBuilder();
                    InternetSpeed11 internetSpeed11 = InternetSpeed11.INSTANCE;
                    sb2.append(internetSpeed11.getCurrentBandwidth());
                    sb2.append("");
                    map.put("currentBandwidth", sb2.toString());
                    map.put("currentNetworkState", internetSpeed11.getNETWORK_STATE().getValue() + "");
                    if (!TextUtils.isEmpty(CJRCommonNetworkCall.this.mSubVertical)) {
                        map.put("subVerticalName", CJRCommonNetworkCall.this.mSubVertical);
                    }
                    if (networkResponse != null) {
                        i11 = networkResponse.statusCode;
                        networkCustomError.setNetworkResponse(NetworkModule.getResponse(networkResponse));
                        if (CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener() != null && CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject() != null) {
                            String str = networkCustomError.getNetworkResponse().headers.get(CJRNetworkConstants.HEADER_AKAMAI_DATA);
                            if (str != null) {
                                CommonUtils commonUtils = CommonUtils.INSTANCE;
                                Map<String, String> akamaiData = commonUtils.parseAkamaiData(str);
                                CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject().setGrn(akamaiData.get(CJRNetworkConstants.HEADER_AKAMAI_DATA_GRN));
                                commonUtils.addServerAndEdgeLatenciesData(CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject(), akamaiData);
                                CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject().setXAkaDataReceived(true);
                            } else {
                                CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject().setServerResponseTime(CJRCommonNetworkCall.this.getServerResponseTime(networkCustomError.networkResponse));
                                String str2 = networkCustomError.getNetworkResponse().headers.get("paytm-grn");
                                if (TextUtils.isEmpty(str2)) {
                                    CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject().setGrn(networkCustomError.getNetworkResponse().headers.get("akamai-grn"));
                                } else {
                                    CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject().setGrn(str2);
                                }
                            }
                        }
                    }
                    i10 = i11;
                    if (i10 == 403) {
                        try {
                            if (p497q7.VVpVRy.ivfTYNl(networkCustomError)) {
                                map.put("akamai-corelationId", p497q7.VVpVRy.aXYSYCVY(networkCustomError));
                                map.put("akamai-custom_error_code", String.valueOf(699));
                                networkCustomError.setAkamaiError(true);
                                String unused = CJRCommonNetworkCall.this.mUrl;
                                p497q7.VVpVRy.aXYSYCVY(networkCustomError);
                                String unused2 = CJRCommonNetworkCall.this.mUrl;
                            } else {
                                networkCustomError.setAkamaiError(false);
                            }
                        } catch (Exception e10) {
                            e = e10;
                            i11 = i10;
                            e.getMessage();
                            i10 = i11;
                        }
                    } else {
                        networkCustomError.setAkamaiError(false);
                    }
                    networkCustomError.setStatusCode(i10);
                    CJRCommonNetworkCall cJRCommonNetworkCall = CJRCommonNetworkCall.this;
                    map.put(cJRCommonNetworkCall.mxappridkey, cJRCommonNetworkCall.mxappridValue);
                    map.put("source_vertical_name", CJRCommonNetworkCall.this.sourceVerticalName);
                    map.put("retryCount", String.valueOf(CJRCommonNetworkCall.this.getNoOfRetriesDone()));
                    String str3 = CJRCommonNetworkCall.this.mid;
                    if (str3 != null && !str3.isEmpty()) {
                        map.put(p497q7.Lx1jI.aXYSYCVY, CJRCommonNetworkCall.this.mid);
                    }
                    if (CJRCommonNetworkCall.this.extraLoggingEnabled) {
                        map.put(PaytmNetworkConstants.EXTRA_LOGGING_ENABLED, "true");
                    }
                    CJRCommonNetworkCall.this.handleSSLPinningErrors(volleyError, map);
                    if (volleyError instanceof AuthFailureError) {
                        errorType = NetworkCustomError.ErrorType.AuthFailureError;
                    } else if (volleyError instanceof ServerError) {
                        errorType = NetworkCustomError.ErrorType.ServerError;
                    } else if (volleyError instanceof TimeoutError) {
                        errorType = NetworkCustomError.ErrorType.TimeOutError;
                    } else if (volleyError instanceof NoConnectionError) {
                        errorType = NetworkCustomError.ErrorType.NoConnectionError;
                    }
                    networkCustomError.setErrorType(errorType);
                    String strName = errorType != null ? errorType.name() : null;
                    if (!TextUtils.isEmpty(volleyError.getMessage())) {
                        strName = volleyError.getMessage();
                    }
                    String str4 = strName;
                    if (CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener() != null) {
                        CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().setRoundTripTime(volleyError.getNetworkTimeMs());
                        networkCustomError.setRequestSent(CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().isRequestSent());
                        CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().isRequestSent();
                        String unused3 = CJRCommonNetworkCall.this.mUrl;
                        CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().isRequestSent();
                        String unused4 = CJRCommonNetworkCall.this.mUrl;
                    }
                    byte loggingType = ErrorTracer.getLoggingType(CJRCommonNetworkCall.this.mUrl, volleyError, str4);
                    volleyError.getNetworkTimeMs();
                    if (loggingType == 1) {
                        if (NetworkModule.getErrorListner() != null) {
                            CJRCommonNetworkCall cJRCommonNetworkCall2 = CJRCommonNetworkCall.this;
                            if (!(cJRCommonNetworkCall2.mRequest instanceof CJRCommonImageRequest) && !cJRCommonNetworkCall2.mVerticalId.equals(VerticalId.ERROR_SDK.toString())) {
                                RedirectTelemetry.maybeAdd(map, CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener() == null ? null : CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject(), i10, str4);
                                NetworkModuleErrorInterface errorListner = NetworkModule.getErrorListner();
                                CJRCommonNetworkCall cJRCommonNetworkCall3 = CJRCommonNetworkCall.this;
                                Context context = cJRCommonNetworkCall3.mContext;
                                String str5 = cJRCommonNetworkCall3.mUrl;
                                String str6 = cJRCommonNetworkCall3.mRequestBody;
                                long networkTimeMs = volleyError.getNetworkTimeMs();
                                CJRCommonNetworkCall cJRCommonNetworkCall4 = CJRCommonNetworkCall.this;
                                errorListner.onApiError(context, i10, str5, str6, str4, networkTimeMs, cJRCommonNetworkCall4.mUserFacing, map, cJRCommonNetworkCall4.mVerticalId, cJRCommonNetworkCall4.mRequest.getmMatricesEventListener() != null ? CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject() : null, CJRCommonNetworkCall.this.mRequestHeaders);
                            }
                            return;
                        }
                    } else if (loggingType != 2) {
                        ErrorTracer.errorMsgExtra = str4;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                CJRError displayError = ErrorUtils.getDisplayError(CJRCommonNetworkCall.this.mContext, networkCustomError);
                networkCustomError.setmAlertTitle(displayError.getTitle());
                networkCustomError.setAlertMessage(displayError.getMessage());
                CJRCommonNetworkCall cJRCommonNetworkCall5 = CJRCommonNetworkCall.this;
                cJRCommonNetworkCall5.mResponseModel.setUniqueRequestId(cJRCommonNetworkCall5.mxappridValue);
                if (networkCustomError.getErrorType() != null) {
                    networkCustomError.getErrorType().name();
                }
                Objects.toString(CJRCommonNetworkCall.this.mRequest);
                Objects.toString(CJRCommonNetworkCall.this.mRequest);
                CJRCommonNetworkCall cJRCommonNetworkCall6 = CJRCommonNetworkCall.this;
                cJRCommonNetworkCall6.mApiListener.handleErrorCode(i10, cJRCommonNetworkCall6.mResponseModel, networkCustomError);
            }
        }

        @Override // com.android.volley.Response.Listener
        public void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
            MatricesEventListener matricesEventListener;
            Objects.toString(CJRCommonNetworkCall.this.mRequest);
            Objects.toString(iJRPaytmDataModel);
            Objects.toString(CJRCommonNetworkCall.this.mRequest);
            Objects.toString(iJRPaytmDataModel);
            String unused = CJRCommonNetworkCall.this.mUrl;
            CJRVolley.getTimeDiffFromStart();
            String unused2 = CJRCommonNetworkCall.this.mUrl;
            CJRVolley.getTimeDiffFromStart();
            CJRCommonNetworkRequest cJRCommonNetworkRequest = CJRCommonNetworkCall.this.mRequest;
            if (cJRCommonNetworkRequest == null || !cJRCommonNetworkRequest.isCanceled()) {
                CJRCommonNetworkCall.this.dispatchSuccessResponse(iJRPaytmDataModel);
                CJRCommonNetworkCall cJRCommonNetworkCall = CJRCommonNetworkCall.this;
                if (cJRCommonNetworkCall.mType == MethodType.GET && !cJRCommonNetworkCall.shouldSkipCache) {
                    cJRCommonNetworkCall.updateCache(cJRCommonNetworkCall.mUrl, iJRPaytmDataModel);
                }
                InternetSpeed11 internetSpeed11 = InternetSpeed11.INSTANCE;
                internetSpeed11.addSample(iJRPaytmDataModel.getNetworkResponse().headers, iJRPaytmDataModel.getNetworkResponse().networkTimeMs);
                iJRPaytmDataModel.setUniqueRequestId(CJRCommonNetworkCall.this.mxappridValue);
                if (iJRPaytmDataModel.getNetworkResponse() != null) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("network_library_name", "OkHttp");
                    CJRCommonNetworkCall.this.putE2eCryptoTimings(map);
                    map.put("decompressionTime", String.valueOf(CJRCommonNetworkCall.this.mRequest.getDecompressionTime()));
                    map.put("decompressedSize", String.valueOf(CJRCommonNetworkCall.this.mRequest.getDecompressedSize()));
                    map.put("currentBandwidth", internetSpeed11.getCurrentBandwidth() + "");
                    map.put("currentNetworkState", internetSpeed11.getNETWORK_STATE().getValue() + "");
                    map.put("screen_name", CJRCommonNetworkCall.this.mScreenName);
                    map.put("protocol", CJRCommonNetworkCall.this.mRequest.getProtocol());
                    if (!TextUtils.isEmpty(CJRCommonNetworkCall.this.mRequest.getFlowName())) {
                        map.put("flowName", CJRCommonNetworkCall.this.mRequest.getFlowName());
                    }
                    String str = CJRCommonNetworkCall.this.mid;
                    if (str != null && !str.isEmpty()) {
                        map.put(p497q7.Lx1jI.aXYSYCVY, CJRCommonNetworkCall.this.mid);
                    }
                    if (!TextUtils.isEmpty(CJRCommonNetworkCall.this.mSubVertical)) {
                        map.put("subVerticalName", CJRCommonNetworkCall.this.mSubVertical);
                    }
                    CJRCommonNetworkCall cJRCommonNetworkCall2 = CJRCommonNetworkCall.this;
                    boolean z10 = false;
                    if (!cJRCommonNetworkCall2.isBackgroundlaunch && !cJRCommonNetworkCall2.homeSettled) {
                        map.put("homeSettled", String.valueOf(false));
                    }
                    com.paytm.network.model.NetworkResponse networkResponse = iJRPaytmDataModel.getNetworkResponse();
                    networkResponse.setCacheHit(Boolean.valueOf(CJRCommonNetworkCall.this.mRequest.cacheHit));
                    int i10 = iJRPaytmDataModel.getNetworkResponse().statusCode;
                    CJRCommonNetworkCall cJRCommonNetworkCall3 = CJRCommonNetworkCall.this;
                    map.put(cJRCommonNetworkCall3.mxappridkey, cJRCommonNetworkCall3.mxappridValue);
                    map.put("source_vertical_name", CJRCommonNetworkCall.this.sourceVerticalName);
                    map.put("retryCount", String.valueOf(CJRCommonNetworkCall.this.getNoOfRetriesDone()));
                    if (CJRCommonNetworkCall.this.extraLoggingEnabled) {
                        map.put(PaytmNetworkConstants.EXTRA_LOGGING_ENABLED, "true");
                    }
                    byte loggingType = ErrorTracer.getLoggingType(CJRCommonNetworkCall.this.mUrl, null, "");
                    if (NetworkModule.getErrorListner() == null || loggingType == 3 || (matricesEventListener = CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener()) == null) {
                        return;
                    }
                    matricesEventListener.setRoundTripTime(iJRPaytmDataModel.getNetworkResponse().networkTimeMs);
                    ConnectionMatrices matricesObject = matricesEventListener.getMatricesObject();
                    String str2 = iJRPaytmDataModel.getNetworkResponse().headers.get(CJRNetworkConstants.HEADER_AKAMAI_DATA);
                    if (str2 != null) {
                        CommonUtils commonUtils = CommonUtils.INSTANCE;
                        Map<String, String> akamaiData = commonUtils.parseAkamaiData(str2);
                        CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject().setGrn(akamaiData.get(CJRNetworkConstants.HEADER_AKAMAI_DATA_GRN));
                        commonUtils.addServerAndEdgeLatenciesData(CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject(), akamaiData);
                        CJRCommonNetworkCall.this.mRequest.getmMatricesEventListener().getMatricesObject().setXAkaDataReceived(true);
                    } else {
                        matricesObject.setServerResponseTime(CJRCommonNetworkCall.this.getServerResponseTime(networkResponse));
                        String str3 = iJRPaytmDataModel.getNetworkResponse().headers.get("paytm-grn");
                        if (TextUtils.isEmpty(str3)) {
                            matricesObject.setGrn(iJRPaytmDataModel.getNetworkResponse().headers.get("akamai-grn"));
                        } else {
                            matricesObject.setGrn(str3);
                        }
                    }
                    if (!NetworkModule.isBackgroundLaunch()) {
                        matricesObject.setElapsedTimeFromAppStart(CJRVolley.getTimeDiffFromStart());
                    }
                    CacheMatrices cacheMatrices = matricesObject.getCacheMatrices();
                    CJRCommonNetworkCall cJRCommonNetworkCall4 = CJRCommonNetworkCall.this;
                    if ((cJRCommonNetworkCall4.mRequest instanceof CJRCommonImageRequest) || cJRCommonNetworkCall4.mVerticalId.equals(VerticalId.ERROR_SDK.toString())) {
                        return;
                    }
                    if (CJRCommonNetworkCall.this.isNetworkCacheHit && cacheMatrices.isCacheServed()) {
                        z10 = true;
                    }
                    matricesObject.setNoNetworkCacheServed(z10);
                    RedirectTelemetry.maybeAdd(map, matricesObject, i10, null);
                    NetworkModuleErrorInterface errorListner = NetworkModule.getErrorListner();
                    CJRCommonNetworkCall cJRCommonNetworkCall5 = CJRCommonNetworkCall.this;
                    Context context = cJRCommonNetworkCall5.mContext;
                    String str4 = cJRCommonNetworkCall5.mUrl;
                    String str5 = cJRCommonNetworkCall5.mRequestBody;
                    long cacheServingTime = cacheMatrices.isCacheServed() ? cacheMatrices.getCacheServingTime() : iJRPaytmDataModel.getNetworkResponse().networkTimeMs;
                    CJRCommonNetworkCall cJRCommonNetworkCall6 = CJRCommonNetworkCall.this;
                    errorListner.onApiSuccess(context, i10, str4, str5, cacheServingTime, networkResponse, cJRCommonNetworkCall6.mUserFacing, map, cJRCommonNetworkCall6.mVerticalId, matricesObject, NetworkModule.getNetworkSpeed(), CJRCommonNetworkCall.this.mRequestHeaders);
                }
            }
        }
    }

    public CJRCommonNetworkCall(Context context, String str, MethodType methodType, String str2, String str3, Map map, Map map2, String str4, IJRPaytmDataModel iJRPaytmDataModel, PaytmCommonApiListener paytmCommonApiListener) {
        this.shouldAddSiteIdInUrl = true;
        this.isNetworkCacheHit = false;
        this.previousErrorCode = -10000;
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
        this.allowNoNetwork = false;
        this.homeSettled = false;
        this.isBackgroundlaunch = false;
        this.enableRetryCount = Boolean.FALSE;
        this.sendIntegrityToken = false;
        this.sendApt = false;
        this.sendZrt = false;
        this.nonce = null;
        this.requestNonce = null;
        this.requestServicePath = null;
        this.requestTrueTimestamp = 0L;
        this.requestTrueTimeSource = null;
        this.e2eEncryption = false;
        this.enableSigner = false;
        this.signerHeaders = null;
        this.preparedSignerHeaders = null;
        this.e2eEncryptor = null;
        this.e2eSessionId = 0L;
        this.e2eApplied = false;
        this.e2eFlowStartMs = 0L;
        this.e2eEncryptCompletedMs = 0L;
        this.e2eEncryptTimeMs = -1L;
        this.e2eDecryptTimeMs = -1L;
        this.sendDeviceFingerprint = false;
        this.extraLoggingEnabled = false;
        this.enableIpv6 = false;
        this.enableOkhttp = false;
        this.enableNetworkSwitch = false;
        this.mContext = context;
        this.mVerticalId = str;
        this.mType = methodType;
        this.mUrl = str2;
        this.mPath = str3;
        this.mRequestHeaders = map;
        this.mRequestQueryParamsMap = map2;
        this.mRequestBody = str4;
        this.mApiListener = paytmCommonApiListener;
        this.mResponseModel = iJRPaytmDataModel;
        this.isDefaultParamsNeeded = true;
        this.mCallback = new VolleyCallback();
        this.mIsValid = CommonRequestUtils.INSTANCE.validate(this.mApiListener, context, this.mUrl, this.mUserFacing, this.mScreenName, this.mResponseModel, this.mVerticalId);
    }

    private void addCorrelationId(Map<String, String> map) {
        if (this.mContext == null) {
            return;
        }
        String str = this.mxappridValue;
        if (str == null || str.isEmpty()) {
            this.mxappridValue = CorrelationIdUtils.getXAppRid(this.mContext);
        }
        if (map != null) {
            map.put(this.mxappridkey, this.mxappridValue);
        }
    }

    private void addIntegrityHeaders(Map<String, String> map, String str) {
        if (this.mContext != null) {
            List<String> integrityExcludingDomains = NetworkModule.getIntegrityExcludingDomains();
            if (integrityExcludingDomains != null && !integrityExcludingDomains.isEmpty() && !UrlUtil.INSTANCE.domainExistingList(str, integrityExcludingDomains)) {
                for (Pair<String, String> pair : NetworkModule.getProvider().getAuthIntegrityData(this.mContext)) {
                    map.put(pair.getFirst(), pair.getSecond());
                }
            }
            map.put(this.mxappridkey, this.mxappridValue);
        }
    }

    private boolean applyE2EEncryption(String str) {
        String[] strArr;
        if (this.e2eApplied) {
            return true;
        }
        this.e2eFlowStartMs = System.currentTimeMillis();
        try {
            TextUtils.isEmpty(str);
            String str2 = this.mRequestBody;
            if (str2 == null) {
                str2 = "";
            }
            E2EEnvelopeEncryptor.logFullPayload("  ├─ callerBody (FULL plaintext from vertical)=", str2);
            System.currentTimeMillis();
            VerticalId verticalIdFromValue = VerticalId.fromValue(this.mVerticalId);
            if (verticalIdFromValue != null && verticalIdFromValue != VerticalId.NETWORK_INTERNAL) {
                System.currentTimeMillis();
                String strResolveRequestNonce = resolveRequestNonce();
                JSONObject jSONObject = new JSONObject();
                String str3 = this.mRequestBody;
                if (str3 == null || str3.isEmpty()) {
                    jSONObject.put(ScanNPayPaymentsConstants.BODY, new JSONObject());
                } else {
                    try {
                        jSONObject.put(ScanNPayPaymentsConstants.BODY, new JSONObject(this.mRequestBody));
                    } catch (JSONException unused) {
                        jSONObject.put(ScanNPayPaymentsConstants.BODY, this.mRequestBody);
                    }
                }
                jSONObject.put(E2EEnvelopeEncryptor.INNER_NONCE_KEY, strResolveRequestNonce);
                long jResolveTrueTimestamp = resolveTrueTimestamp();
                jSONObject.put("timestamp", jResolveTrueTimestamp);
                MethodType methodType = this.mType;
                jSONObject.put(E2EEnvelopeEncryptor.INNER_REQUEST_METHOD_KEY, methodType != null ? methodType.name() : "GET");
                jSONObject.put(E2EEnvelopeEncryptor.INNER_REQUEST_PATH_KEY, resolveServicePath());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(E2EEnvelopeEncryptor.INNER_NONCE_KEY, strResolveRequestNonce);
                jSONObject2.put("timestamp", jResolveTrueTimestamp);
                jSONObject2.put(E2EEnvelopeEncryptor.INNER_TIME_SRC_KEY, resolveTrueTimeSource());
                if (!TextUtils.isEmpty(str)) {
                    jSONObject2.put(E2EEnvelopeEncryptor.INNER_ATS_TOKEN_KEY, str);
                }
                if (this.sendDeviceFingerprint) {
                    String deviceFingerPrint = NetworkModule.getProvider().getDeviceFingerPrint(this.mContext);
                    if (!TextUtils.isEmpty(deviceFingerPrint)) {
                        jSONObject2.put(E2EEnvelopeEncryptor.INNER_DFP_KEY, deviceFingerPrint);
                    }
                    String str4 = this.mRequestBody;
                    String sealedDeviceFingerprint = NetworkModule.getProvider().getSealedDeviceFingerprint(this.mContext, str4 != null ? str4.getBytes(StandardCharsets.UTF_8) : new byte[0]);
                    if (!TextUtils.isEmpty(sealedDeviceFingerprint)) {
                        jSONObject2.put(E2EEnvelopeEncryptor.INNER_DFP_ENC_KEY, sealedDeviceFingerprint);
                    }
                }
                if (this.enableSigner && (strArr = this.signerHeaders) != null && strArr.length > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (String str5 : this.signerHeaders) {
                        if (!TextUtils.isEmpty(str5)) {
                            jSONArray.put(str5);
                        }
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject2.put(E2EEnvelopeEncryptor.INNER_SIGNED_HEADERS_KEY, jSONArray);
                    }
                }
                jSONObject.put(E2EEnvelopeEncryptor.INNER_INTEGRITY_DATA_KEY, jSONObject2);
                jSONObject2.has(E2EEnvelopeEncryptor.INNER_ATS_TOKEN_KEY);
                jSONObject2.has(E2EEnvelopeEncryptor.INNER_DFP_KEY);
                jSONObject2.has(E2EEnvelopeEncryptor.INNER_DFP_ENC_KEY);
                Objects.toString(jSONObject2.optJSONArray(E2EEnvelopeEncryptor.INNER_SIGNED_HEADERS_KEY));
                byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
                int length = bytes.length;
                System.currentTimeMillis();
                E2EEnvelopeEncryptor.logFullPayload("  └─ inner payload (FULL pre-encryption: body + nonce + timestamp + integrityData)=", jSONObject.toString());
                long jCurrentTimeMillis = System.currentTimeMillis();
                E2EWire e2EWireEncryptE2EBody = NetworkModule.getProvider().encryptE2EBody(this.mContext, verticalIdFromValue, bytes, strResolveRequestNonce);
                if (e2EWireEncryptE2EBody == null) {
                    return failE2E("E2E: native encryption unavailable/blocked for vertical " + verticalIdFromValue.value);
                }
                this.e2eEncryptTimeMs = System.currentTimeMillis() - jCurrentTimeMillis;
                e2EWireEncryptE2EBody.getKid();
                e2EWireEncryptE2EBody.getSessionId();
                System.currentTimeMillis();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("kid", e2EWireEncryptE2EBody.getKid());
                jSONObject3.put("ek", e2EWireEncryptE2EBody.getEk());
                jSONObject3.put("iv", e2EWireEncryptE2EBody.getIv());
                jSONObject3.put("ct", e2EWireEncryptE2EBody.getCt());
                jSONObject3.put("at", e2EWireEncryptE2EBody.getAt());
                this.mRequestBody = jSONObject3.toString();
                this.mRequestBodyContentType = "application/json";
                this.e2eSessionId = e2EWireEncryptE2EBody.getSessionId();
                this.e2eApplied = true;
                this.e2eEncryptCompletedMs = System.currentTimeMillis();
                this.mRequestBody.length();
                System.currentTimeMillis();
                E2EEnvelopeEncryptor.logFullPayload("wire=", this.mRequestBody);
                return true;
            }
            return failE2E("E2E: invalid vertical '" + this.mVerticalId + "'");
        } catch (Exception e10) {
            return failE2E("E2E: encryption failed - " + e10.getMessage());
        }
    }

    public static void cancelAll(Context context, Object obj) {
        CJRVolley.getRequestQueue(context).cancelAll(obj);
        CJRVolley.getPriorityRequestQueue(context).cancelAll(obj);
    }

    private void createVolleyRequest(String str) {
        if (!this.mIsValid.isValid()) {
            NetworkCustomVolleyError networkCustomVolleyError = new NetworkCustomVolleyError(this.mIsValid.getErrorMessage());
            networkCustomVolleyError.setErrorType(NetworkCustomError.ErrorType.InvalidArgumentError);
            networkCustomVolleyError.setmAlertTitle("Invalid Params");
            networkCustomVolleyError.setAlertMessage(this.mIsValid.getErrorMessage());
            this.mCallback.onErrorResponse(networkCustomVolleyError);
            return;
        }
        this.homeSettled = NetworkModule.isHomeSettled();
        this.isBackgroundlaunch = NetworkModule.isBackgroundLaunch();
        IJRPaytmDataModel responseModelFromCache = getResponseModelFromCache();
        if (responseModelFromCache != null) {
            dispatchSuccessResponse(responseModelFromCache);
            if (!this.invalidateCache) {
                return;
            }
        }
        this.mPriority = ApiPriorityUtils.getApiPriority(this.mUrl.split("\\?")[0], this.mVerticalId, this.mPriority);
        Objects.toString(this.mPriority);
        if (this.mRequestHeaders == null) {
            this.mRequestHeaders = new HashMap();
        }
        addCorrelationId(this.mRequestHeaders);
        addIntegrityHeaders(this.mRequestHeaders, this.mUrl);
        logSignerWireParity();
        if (this.returnInputStream) {
            Context context = this.mContext;
            String str2 = this.mVerticalId;
            MethodType methodType = this.mType;
            Map<String, String> map = this.mRequestHeaders;
            VolleyCallback volleyCallback = this.mCallback;
            this.mRequest = new CJRCommonImageRequest(context, str2, methodType, str, map, volleyCallback, volleyCallback, this.mResponseModel, this.mRequestBody, this.mForceReceiveUiThread, this.mEnableHeaderCaching, this.isGzipRequestBody);
        } else {
            Context context2 = this.mContext;
            String str3 = this.mVerticalId;
            MethodType methodType2 = this.mType;
            Map<String, String> map2 = this.mRequestHeaders;
            VolleyCallback volleyCallback2 = this.mCallback;
            this.mRequest = new CJRCommonNetworkRequest(context2, str3, methodType2, str, map2, volleyCallback2, volleyCallback2, this.mResponseModel, this.mRequestBody, this.mForceReceiveUiThread, this.mEnableHeaderCaching, this.isGzipRequestBody, this.noNetworkCache, this.enableRetryCount.booleanValue(), this.flowName, this.formDataMap, this.fileMap);
        }
        if (this.e2eApplied) {
            this.mRequest.setE2EResponseDecryptor(new E2EResponseDecryptor() { // from class: com.paytm.network.W7Cnq5
                @Override // com.paytm.network.E2EResponseDecryptor
                public final String decrypt(String str4) {
                    return this.eszJ2B0a.decryptE2EResponseIfNeeded(str4);
                }
            });
        }
        this.mRequest.setDisplayErrorDialogContent(this.mDisplayJsonObject);
        CJRCommonNetworkRequest cJRCommonNetworkRequest = this.mRequest;
        cJRCommonNetworkRequest.enableIpv6 = this.enableIpv6;
        cJRCommonNetworkRequest.enableNetworkSwitch = this.enableNetworkSwitch;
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
        this.mRequest.getmMatricesEventListener().setApiPriority(this.mPriority.ordinal());
        this.mRequest.getmMatricesEventListener().setThreadCount(NetworkModule.getNetworkThreadCount());
        this.mRequest.setRetryOnTimeoutForIdempotentRequest(this.retryOnTimeoutForIdempotentRequest);
        Objects.toString(this.mRequest);
        Objects.toString(this.mRequest);
        NetworkModule.isNoNetworkCacheEnabled();
        if (!isResponseAllowedFromCacheAtNoNetwork() && !this.allowNoNetwork && !CJRAppUtility.isNetworkAvailable(this.mContext)) {
            handleNoConnectionScenario(NetworkStateConstants.ERROR_MSG_NO_NETWORK);
            return;
        }
        CJRVolley.getTimeDiffFromStart();
        CJRVolley.getTimeDiffFromStart();
        queueApiCall(this.mContext, this.mRequest, this.mCallback, this.mTag, shouldVolleyCache);
    }

    private void dispatchAfterAttestation(String str, String str2) {
        finalizeWithSigner(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchSuccessResponse(IJRPaytmDataModel iJRPaytmDataModel) {
        if (this.mForceReceiveUiThread) {
            NetworkDispatcher.dispatchSuccessResponse(new PaytmCommonSuccessRunnable(new PaytmCommonApiSuccessModel(this.mApiListener, iJRPaytmDataModel)));
            return;
        }
        PaytmCommonApiListener paytmCommonApiListener = this.mApiListener;
        if (paytmCommonApiListener != null) {
            paytmCommonApiListener.onApiSuccess(iJRPaytmDataModel);
        }
    }

    private void executeNetworkRequest(String str) {
        String str2 = "DISPATCH url=" + str + " e2e=" + this.e2eEncryption + " method=" + this.mType + " headers(FULL k=v)=";
        Map<String, String> map = this.mRequestHeaders;
        E2EEnvelopeEncryptor.logFullPayload(str2, map != null ? map.toString() : "{}");
        boolean zShouldUseCronetForRequest = NetworkApiUtils.shouldUseCronetForRequest(this.enableOkhttp || this.enableNetworkSwitch, NetworkApiUtils.shouldUseCronet_2(str));
        boolean z10 = this.enableIpv6;
        if (this.enableNetworkSwitch) {
            NetworkModule.getCellularNetworkAcquireTimeoutMs();
        }
        if (zShouldUseCronetForRequest) {
            createCronetRequest(str);
        } else {
            createVolleyRequest(str);
        }
    }

    private boolean failE2E(String str) {
        if (this.e2eSessionId != 0) {
            NetworkModule.getProvider().releaseE2ESession(this.e2eSessionId);
            this.e2eSessionId = 0L;
        }
        NetworkCustomError networkCustomError = new NetworkCustomError(E2EEnvelopeEncryptor.E2E_ENCRYPTION_FAILED_MESSAGE);
        networkCustomError.setStatusCode(E2EEnvelopeEncryptor.E2E_ENCRYPTION_FAILED_CODE);
        networkCustomError.setErrorCode(E2EEnvelopeEncryptor.E2E_ENCRYPTION_FAILED_CODE);
        try {
            if (NetworkModule.getErrorListner() != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put("e2eFailClosed", "encrypt");
                NetworkModule.getErrorListner().onApiError(this.mContext, E2EEnvelopeEncryptor.E2E_ENCRYPTION_FAILED_CODE, this.mUrl, "", str, 0L, this.mUserFacing, map, this.mVerticalId, null, this.mRequestHeaders);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        this.mApiListener.handleErrorCode(E2EEnvelopeEncryptor.E2E_ENCRYPTION_FAILED_CODE, this.mResponseModel, networkCustomError);
        return false;
    }

    private void finalizeWithSigner(final String str, String str2) {
        if (!this.enableSigner) {
            executeNetworkRequest(str);
            return;
        }
        if (str2 == null) {
            NetworkHashUtils networkHashUtils = NetworkHashUtils.INSTANCE;
            String str3 = this.mRequestBody;
            if (str3 == null) {
                str3 = "";
            }
            str2 = networkHashUtils.hashRequestBody(str3);
        }
        String str4 = str2;
        Map<String, String> map = this.preparedSignerHeaders;
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, String> map2 = map;
        String strResolveRequestNonce = resolveRequestNonce();
        long jResolveTrueTimestamp = resolveTrueTimestamp();
        MethodType methodType = this.mType;
        String strName = methodType != null ? methodType.name() : "GET";
        String strResolveServicePath = resolveServicePath();
        Objects.toString(map2.keySet());
        NetworkModule.getProvider().signIt(this.mContext, strResolveRequestNonce, str4, jResolveTrueTimestamp, strName, strResolveServicePath, map2, new Function1() { // from class: com.paytm.network.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$finalizeWithSigner$4(str, (Map) obj);
            }
        });
    }

    private String generateE2ENonce() {
        byte[] bArr = new byte[24];
        E2E_NONCE_RNG.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }

    private String getFinalUrl() {
        UrlUtil urlUtil = UrlUtil.INSTANCE;
        String strConstructUrl = urlUtil.constructUrl(this.mUrl, this.mPath, this.mContext, this.mRequestQueryParamsMap, this.isDefaultParamsNeeded, this.appendSimSubscriptionId);
        if (strConstructUrl == null || !urlUtil.isValidAPIUrl(NetworkModule.isDebug(), strConstructUrl)) {
            return "invalid_url";
        }
        if (this.mCartUrlSigningNeeded) {
            strConstructUrl = CJRAppUtility.getSignedExpressCheckoutURL(strConstructUrl, "POST");
        }
        return this.shouldAddSiteIdInUrl ? UrlUtils.appendSiteIdInUrl(strConstructUrl) : strConstructUrl;
    }

    private void handleNoConnectionScenario(String str) {
        NetworkCustomVolleyError networkCustomVolleyError = new NetworkCustomVolleyError(str);
        networkCustomVolleyError.setErrorType(NetworkCustomError.ErrorType.NoConnectionError);
        VolleyCallback volleyCallback = this.mCallback;
        if (volleyCallback != null) {
            volleyCallback.onErrorResponse(networkCustomVolleyError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$finalizeWithSigner$4(String str, Map map) {
        if (map != null && !map.isEmpty()) {
            if (this.mRequestHeaders == null) {
                this.mRequestHeaders = new HashMap();
            }
            this.mRequestHeaders.putAll(map);
            map.toString();
        }
        executeNetworkRequest(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$performNetworkRequest$0(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            str3 = null;
        }
        prepareSignerHeaders();
        if (!applyE2EEncryption(str3)) {
            return Unit.INSTANCE;
        }
        proceedWithSecurityAttestation(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$proceedWithSecurityAttestation$1(AtomicInteger atomicInteger, String str, String str2, Map map) {
        Objects.toString(map != null ? map.keySet() : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        if (this.mRequestHeaders == null) {
            this.mRequestHeaders = new HashMap();
        }
        this.mRequestHeaders.putAll(map);
        if (atomicInteger.decrementAndGet() == 0) {
            dispatchAfterAttestation(str, str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$proceedWithSecurityAttestation$2(AtomicInteger atomicInteger, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str3)) {
            if (this.mRequestHeaders == null) {
                this.mRequestHeaders = new HashMap();
            }
            this.mRequestHeaders.put("x-ptm-ap", str3);
        }
        if (atomicInteger.decrementAndGet() == 0) {
            dispatchAfterAttestation(str, str2);
        }
        return Unit.INSTANCE;
    }

    private void logSignerWireParity() {
        Map<String, String> map;
        if (!this.enableSigner || (map = this.preparedSignerHeaders) == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : this.preparedSignerHeaders.entrySet()) {
            String value = entry.getValue();
            Map<String, String> map2 = this.mRequestHeaders;
            String str = map2 != null ? map2.get(entry.getKey()) : null;
            if (value == null || value.equals(str)) {
                entry.getKey();
            } else {
                entry.getKey();
            }
        }
    }

    private void prepareSignerHeaders() {
        String str;
        if (this.enableSigner && this.preparedSignerHeaders == null) {
            HashMap map = new HashMap();
            String[] strArr = this.signerHeaders;
            if (strArr != null && this.mRequestHeaders != null) {
                for (String str2 : strArr) {
                    if (!TextUtils.isEmpty(str2) && (str = this.mRequestHeaders.get(str2)) != null) {
                        map.put(str2, str);
                    }
                }
            }
            this.preparedSignerHeaders = map;
            map.toString();
        }
    }

    private void proceedWithSecurityAttestation(final String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        int i10 = (!this.sendApt || this.e2eEncryption) ? 0 : 1;
        boolean z10 = this.sendIntegrityToken || i10 != 0 || this.sendZrt;
        MethodType methodType = MethodType.POST;
        if (!z10) {
            finalizeWithSigner(str, null);
            return;
        }
        if (this.mType != methodType || (str6 = this.mRequestBody) == null || str6.isEmpty()) {
            str3 = "url";
            str4 = str;
        } else {
            str4 = this.mRequestBody;
            str3 = this.e2eEncryption ? "ENCRYPTED-body" : "plaintext-body";
        }
        final String strHashRequestBody = NetworkHashUtils.INSTANCE.hashRequestBody(str4);
        E2EEnvelopeEncryptor.logFullPayload("attestation hashedBody(" + str3 + ", len=" + str4.length() + ")=", str4);
        if (str2 != null) {
            str5 = str2;
        } else if (TextUtils.isEmpty(this.nonce)) {
            str5 = strHashRequestBody;
        } else {
            str2 = this.nonce;
            str5 = str2;
        }
        final AtomicInteger atomicInteger = new AtomicInteger((this.sendIntegrityToken ? 1 : 0) + i10 + (this.sendZrt ? 1 : 0));
        if (this.sendIntegrityToken) {
            NetworkModule.getProvider().getAppIntegrityHeaders(this.mContext, strHashRequestBody, new Function1() { // from class: com.paytm.network.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.njNibPNp.lambda$proceedWithSecurityAttestation$1(atomicInteger, str, strHashRequestBody, (Map) obj);
                }
            });
        }
        if (i10 == 1) {
            TextUtils.isEmpty(this.nonce);
            NetworkModule.getProvider().getAtsHeader(this.mContext, str5, NetworkModule.getProvider().getTrueTimeMillis(), new Function1() { // from class: com.paytm.network.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.njNibPNp.lambda$proceedWithSecurityAttestation$2(atomicInteger, str, strHashRequestBody, (String) obj);
                }
            });
        }
        if (this.sendZrt) {
            String str7 = !TextUtils.isEmpty(this.nonce) ? this.nonce : strHashRequestBody;
            TextUtils.isEmpty(this.nonce);
            NetworkModule.getProvider().getZrtHeaders(this.mContext, str7, new Function1() { // from class: com.paytm.network.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.njNibPNp.lambda$proceedWithSecurityAttestation$3(atomicInteger, str, strHashRequestBody, (Map) obj);
                }
            });
        }
    }

    public static void queueApiCall(Context context, CJRCommonNetworkRequest cJRCommonNetworkRequest, VolleyCallback volleyCallback, Object obj, boolean z10) {
        String url = cJRCommonNetworkRequest.getUrl();
        NetworkApiUtils.updateApiCount(url);
        if (NetworkApiUtils.shouldThrottleApi(url)) {
            NetworkCustomVolleyError networkCustomVolleyError = new NetworkCustomVolleyError(String.valueOf(-1));
            networkCustomVolleyError.setErrorType(NetworkCustomError.ErrorType.ApiCallLimitExceededError);
            if (volleyCallback != null) {
                volleyCallback.onErrorResponse(networkCustomVolleyError);
            }
        }
        if (cJRCommonNetworkRequest.getApiRequestPriority() == ApiRequestPriority.IMMEDIATE) {
            cJRCommonNetworkRequest.getPriority().name();
            cJRCommonNetworkRequest.getPriority().name();
            CJRVolley.addToPriorityRequestQueue(context, cJRCommonNetworkRequest, obj, z10);
        } else {
            CJRVolley.addToRequestQueue(context, cJRCommonNetworkRequest, obj, z10);
            cJRCommonNetworkRequest.getPriority().name();
            cJRCommonNetworkRequest.getPriority().name();
        }
        cJRCommonNetworkRequest.getmMatricesEventListener().setQueueRequestTime(System.currentTimeMillis());
    }

    private String resolveRequestNonce() {
        String str = this.requestNonce;
        if (str != null) {
            return str;
        }
        if (TextUtils.isEmpty(this.nonce)) {
            this.requestNonce = generateE2ENonce();
        } else {
            this.requestNonce = this.nonce;
        }
        return this.requestNonce;
    }

    private String resolveServicePath() {
        if (this.requestServicePath == null) {
            this.requestServicePath = signerServicePath(this.mUrl);
        }
        return this.requestServicePath;
    }

    private String resolveTrueTimeSource() {
        resolveTrueTimestamp();
        String str = this.requestTrueTimeSource;
        return str != null ? str : "SYSTEM";
    }

    private long resolveTrueTimestamp() {
        if (this.requestTrueTimestamp == 0) {
            ZQB7k.AAnYcst aAnYcstOsx7Pl0E = ZQB7k.eszJ2B0a.osx7Pl0E();
            this.requestTrueTimestamp = aAnYcstOsx7Pl0E.aXYSYCVY();
            this.requestTrueTimeSource = aAnYcstOsx7Pl0E.eszJ2B0a().name();
        }
        return this.requestTrueTimestamp;
    }

    private void setIsErrorResponseNeeded(boolean z10) {
        this.isErrorResponseNeeded = z10;
    }

    private static String signerServicePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String rawPath = new URI(str).getRawPath();
            if (rawPath == null) {
                return "";
            }
            while (rawPath.length() > 1 && rawPath.endsWith("/")) {
                rawPath = rawPath.substring(0, rawPath.length() - 1);
            }
            return rawPath;
        } catch (Exception unused) {
            return "";
        }
    }

    public void cancelRequest() {
        if (PaytmCronet.INSTANCE.shouldUseCronet()) {
            CronetRequest cronetRequest = this.mCronetRequest;
            if (cronetRequest != null) {
                cronetRequest.cancelRequest();
                return;
            }
            return;
        }
        CJRCommonNetworkRequest cJRCommonNetworkRequest = this.mRequest;
        if (cJRCommonNetworkRequest != null) {
            cJRCommonNetworkRequest.cancel();
        }
    }

    public void createCronetRequest(String str) {
        CJRVolley.getTimeDiffFromStart();
        CJRVolley.getTimeDiffFromStart();
        if (this.mRequestHeaders == null) {
            this.mRequestHeaders = new HashMap();
        }
        ResponseAndMatricesFactory responseAndMatricesFactory = new ResponseAndMatricesFactory("Cronet", this.mApiListener, NetworkModule.getErrorListner(), this.mResponseModel, this.mContext, this.mUrl, this.mForceReceiveUiThread, this.mScreenName, this.mSubVertical, this.sourceVerticalName, this.mid, (this.isBackgroundlaunch || this.homeSettled) ? false : true, this.mType, this.mxappridValue, this.mRequestBody, this.mVerticalId, this.mUserFacing, this.mRequestHeaders, this.flowName, this.mRetryPolicy, this.extraLoggingEnabled, this);
        if (!this.mIsValid.isValid()) {
            responseAndMatricesFactory.getResponseListener().parseInvalidArgumentError(this.mIsValid.getErrorMessage());
            return;
        }
        this.mPriority = ApiPriorityUtils.getApiPriority(this.mUrl.split("\\?")[0], this.mVerticalId, this.mPriority);
        Objects.toString(this.mPriority);
        this.homeSettled = NetworkModule.isHomeSettled();
        this.isBackgroundlaunch = NetworkModule.isBackgroundLaunch();
        String signedExpressCheckoutURL = this.mCartUrlSigningNeeded ? CJRAppUtility.getSignedExpressCheckoutURL(str, "POST") : str;
        Map<String, String> map = this.mRequestHeaders;
        CommonRequestUtils commonRequestUtils = CommonRequestUtils.INSTANCE;
        map.putAll(commonRequestUtils.getAdditionalHeaders(this.mUrl, this.mContext));
        addCorrelationId(this.mRequestHeaders);
        addIntegrityHeaders(this.mRequestHeaders, this.mUrl);
        logSignerWireParity();
        byte[] bArrCreateGzippedBody = null;
        if (CJRCommonNetworkUtils.isNonIdempotentMethodType(this.mType)) {
            String lowerCase = commonRequestUtils.getRequestBodyContentType(this.mRequestHeaders, this.mRequestBodyContentType).toLowerCase();
            this.mRequestBodyContentType = lowerCase;
            boolean z10 = lowerCase.contains("multipart") && lowerCase.contains("form-data");
            if (z10) {
                this.mRequestBody = null;
                String str2 = "--------" + System.currentTimeMillis();
                byte[] bArrCreateMultipartBody = new MultipartBodyBuilder(str2).createMultipartBody(this.formDataMap, this.fileMap);
                this.mRequestHeaders.put("Content-Type", lowerCase + "; boundary=" + str2);
                int length = bArrCreateMultipartBody.length;
                bArrCreateGzippedBody = this.isGzipRequestBody ? commonRequestUtils.createGzippedBody(bArrCreateMultipartBody) : bArrCreateMultipartBody;
                this.mRequestHeaders.put("Content-Length", String.valueOf(bArrCreateGzippedBody.length));
            } else {
                if (lowerCase.contains("application") && lowerCase.contains("x-www-form-urlencoded")) {
                    String strCreateFromDataBody = commonRequestUtils.createFromDataBody(this.formDataMap);
                    if (!MY3jR.eszJ2B0a(strCreateFromDataBody)) {
                        this.mRequestBody = strCreateFromDataBody;
                    }
                }
                this.mRequestHeaders.put("Content-Type", lowerCase);
            }
            if (this.mRequestBody != null) {
                int length2 = this.mRequestBody.getBytes().length;
                int length3 = this.mRequestBody.getBytes().length;
                this.mRequestBody.length();
                this.mRequestBody.length();
                bArrCreateGzippedBody = this.isGzipRequestBody ? commonRequestUtils.createGzippedBody(this.mRequestBody) : this.mRequestBody.getBytes();
                this.mRequestHeaders.put("Content-Length", String.valueOf(bArrCreateGzippedBody.length));
            } else if (!z10) {
                this.mRequestHeaders.put("Content-Length", "0");
            }
        }
        byte[] bArr = bArrCreateGzippedBody;
        responseAndMatricesFactory.setMRequestBody(this.mRequestBody);
        responseAndMatricesFactory.setMRequestHeaders(this.mRequestHeaders);
        responseAndMatricesFactory.setXAppRID(this.mxappridValue);
        responseAndMatricesFactory.setMUrl(signedExpressCheckoutURL);
        this.mCronetRequest = new CronetRequest(this.mContext, this.mVerticalId, this.mType, signedExpressCheckoutURL, this.mRequestHeaders, this.mResponseModel, bArr, this.formDataMap, this.mForceReceiveUiThread, this.mEnableHeaderCaching, this.isGzipRequestBody, this.mDisplayJsonObject, this.mRetryPolicy, this.mPriority, this.retryAfterRequestSent, this.mshouldDisplayErrorAfterParsing, this.mRequestBodyContentType, this.mTag, this.mid, this.mxappridValue, this.enableRetryCount.booleanValue(), this.retryOnTimeoutForIdempotentRequest, new CronetMatrices(), responseAndMatricesFactory, this.enableIpv6);
        Objects.toString(this.mCronetRequest);
        Objects.toString(this.mCronetRequest);
        NetworkModule.isNoNetworkCacheEnabled();
        if (!isResponseAllowedFromCacheAtNoNetwork() && !this.allowNoNetwork && !CJRAppUtility.isNetworkAvailable(this.mContext)) {
            handleNoConnectionScenario(NetworkStateConstants.ERROR_MSG_NO_NETWORK);
            return;
        }
        CJRVolley.getTimeDiffFromStart();
        CJRVolley.getTimeDiffFromStart();
        startNetworkCall();
    }

    public String decryptE2EResponseIfNeeded(String str) {
        if (this.e2eSessionId == 0 || TextUtils.isEmpty(str)) {
            return str;
        }
        System.currentTimeMillis();
        try {
            try {
                str.length();
                E2EEnvelopeEncryptor.logFullPayload("encrypted response=", str);
                System.currentTimeMillis();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("ct") && jSONObject.has("iv") && jSONObject.has("at")) {
                        E2EEnvelopeEncryptor.previewBase64(jSONObject.getString("ct"));
                        E2EEnvelopeEncryptor.previewBase64(jSONObject.getString("iv"));
                        E2EEnvelopeEncryptor.previewBase64(jSONObject.getString("at"));
                        System.currentTimeMillis();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strDecryptE2EResponse = NetworkModule.getProvider().decryptE2EResponse(this.mContext, this.e2eSessionId, jSONObject.getString("ct"), jSONObject.getString("iv"), jSONObject.getString("at"));
                        if (strDecryptE2EResponse == null) {
                            throw new E2EResponseDecryptionException("native returned null");
                        }
                        this.e2eDecryptTimeMs = System.currentTimeMillis() - jCurrentTimeMillis;
                        E2EEnvelopeEncryptor.logFullPayload("response plaintext body=", strDecryptE2EResponse);
                        NetworkModule.getProvider().releaseE2ESession(this.e2eSessionId);
                        this.e2eSessionId = 0L;
                        return strDecryptE2EResponse;
                    }
                    NetworkModule.getProvider().releaseE2ESession(this.e2eSessionId);
                    this.e2eSessionId = 0L;
                    return str;
                } catch (JSONException unused) {
                    NetworkModule.getProvider().releaseE2ESession(this.e2eSessionId);
                    this.e2eSessionId = 0L;
                    return str;
                }
            } catch (E2EResponseDecryptionException e10) {
                System.currentTimeMillis();
                e10.getMessage();
                throw e10;
            } catch (Exception e11) {
                System.currentTimeMillis();
                e11.getMessage();
                throw new E2EResponseDecryptionException(E2EEnvelopeEncryptor.E2E_DECRYPTION_FAILED_MESSAGE, e11);
            }
        } catch (Throwable th2) {
            NetworkModule.getProvider().releaseE2ESession(this.e2eSessionId);
            this.e2eSessionId = 0L;
            throw th2;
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
        return CJRVolley.getRequestQueue(context).getCache();
    }

    public String getE2EWireRequestBody() {
        if (this.e2eApplied) {
            return this.mRequestBody;
        }
        return null;
    }

    public long getE2eDecryptTimeMs() {
        return this.e2eDecryptTimeMs;
    }

    public long getE2eEncryptTimeMs() {
        return this.e2eEncryptTimeMs;
    }

    public int getNoOfRetriesDone() {
        if (PaytmCronet.INSTANCE.shouldUseCronet()) {
            CronetRequest cronetRequest = this.mCronetRequest;
            if (cronetRequest != null) {
                return cronetRequest.getRetriesDone();
            }
            return 0;
        }
        CJRCommonNetworkRequest cJRCommonNetworkRequest = this.mRequest;
        if (cJRCommonNetworkRequest != null) {
            return cJRCommonNetworkRequest.getNoOfRetry();
        }
        return 0;
    }

    public String getNonce() {
        return this.nonce;
    }

    public int getPreviousErrorCode() {
        return this.previousErrorCode;
    }

    public Map<String, String> getRequestHeadersForTest() {
        return this.mRequestHeaders;
    }

    public IJRPaytmDataModel getResponseModelFromCache() {
        IJRPaytmDataModel valueFromCache;
        IJRPaytmDataModel iJRPaytmDataModel;
        String strGenerateCacheKey = generateCacheKey(this.mUrl, this.mPath, this.mRequestQueryParamsMap);
        if (this.mType != MethodType.GET || !NetworkApiUtils.isPresentInCache(strGenerateCacheKey) || this.shouldSkipCache || (valueFromCache = NetworkApiUtils.getValueFromCache(strGenerateCacheKey)) == null || (iJRPaytmDataModel = this.mResponseModel) == null) {
            return null;
        }
        return CJRCommonNetworkUtils.isCachedModelMismatched(valueFromCache, iJRPaytmDataModel) ? CJRCommonNetworkUtils.mapModel(this.mContext, this.mUrl, valueFromCache, this.mResponseModel) : valueFromCache;
    }

    public int getServerResponseTime(com.paytm.network.model.NetworkResponse networkResponse) {
        Map<String, String> map = networkResponse.headers;
        if (map != null && map.containsKey("x-server-response-time")) {
            try {
                String str = networkResponse.headers.get("x-server-response-time");
                if (str == null) {
                    return -1;
                }
                return (int) Math.round(Double.parseDouble(str));
            } catch (NumberFormatException e10) {
                e10.getMessage();
                e10.getMessage();
            }
        }
        return -1;
    }

    public Object getTag() {
        CJRCommonNetworkRequest cJRCommonNetworkRequest = this.mRequest;
        if (cJRCommonNetworkRequest != null) {
            return cJRCommonNetworkRequest.getTag();
        }
        return null;
    }

    public void handleSSLPinningErrors(VolleyError volleyError, HashMap<String, String> map) {
        if (volleyError == null || volleyError.getCause() == null || !(volleyError.getCause() instanceof SSLPeerUnverifiedException)) {
            return;
        }
        map.put("sslPins", NetworkModule.getSSLPinningConfig());
        if (NetworkModule.getProvider() != null) {
            NetworkModule.getProvider().updateSSLPins();
        }
    }

    public boolean isEnableIpv6() {
        return this.enableIpv6;
    }

    public boolean isEnableNetworkSwitch() {
        return this.enableNetworkSwitch;
    }

    public boolean isEnableOkhttp() {
        return this.enableOkhttp;
    }

    public boolean isErrorResponseNeeded() {
        return this.isErrorResponseNeeded;
    }

    public boolean isInvalidateCache() {
        return this.invalidateCache;
    }

    public boolean isResponseAllowedFromCacheAtNoNetwork() {
        boolean z10 = NetworkModule.isNoNetworkCacheEnabled() && this.noNetworkCache && !CJRAppUtility.isNetworkAvailable(this.mContext);
        this.isNetworkCacheHit = z10;
        return z10;
    }

    public boolean isRetryAvailable() {
        CronetRequest cronetRequest;
        return PaytmCronet.INSTANCE.shouldUseCronet() && (cronetRequest = this.mCronetRequest) != null && cronetRequest.isRetryAvailable();
    }

    public boolean isRetryOnTimeoutForIdempotentRequest() {
        return this.retryOnTimeoutForIdempotentRequest;
    }

    public boolean isSendApt() {
        return this.sendApt;
    }

    public boolean isSendIntegrityToken() {
        return this.sendIntegrityToken;
    }

    public boolean isSendZrt() {
        return this.sendZrt;
    }

    public boolean isShouldSkipCache() {
        return this.shouldSkipCache;
    }

    public void performNetworkRequest() {
        final String finalUrl = getFinalUrl();
        Objects.toString(this.mType);
        NetworkRetryPolicy networkRetryPolicy = this.mRetryPolicy;
        if (networkRetryPolicy != null) {
            networkRetryPolicy.hasEnhancedPolicies();
        }
        if ("invalid_url".equals(finalUrl)) {
            this.mApiListener.handleErrorCode(-1, this.mResponseModel, new NetworkCustomError("Invalid Url :- " + finalUrl));
            return;
        }
        if (this.sendDeviceFingerprint) {
            if (this.mRequestHeaders == null) {
                this.mRequestHeaders = new HashMap();
            }
            this.mRequestHeaders.put(CJRNetworkConstants.DEVICE_FINGERPRINT, NetworkModule.getProvider().getDeviceFingerPrint(this.mContext));
        }
        if (this.mRequestHeaders == null) {
            this.mRequestHeaders = new HashMap();
        }
        addCorrelationId(this.mRequestHeaders);
        if (this.e2eEncryption && this.sendApt) {
            final String strResolveRequestNonce = resolveRequestNonce();
            NetworkModule.getProvider().getAtsHeader(this.mContext, strResolveRequestNonce, resolveTrueTimestamp(), new Function1() { // from class: com.paytm.network.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.njNibPNp.lambda$performNetworkRequest$0(finalUrl, strResolveRequestNonce, (String) obj);
                }
            });
            return;
        }
        prepareSignerHeaders();
        if (!this.e2eEncryption || applyE2EEncryption(null)) {
            proceedWithSecurityAttestation(finalUrl, this.e2eEncryption ? resolveRequestNonce() : null);
        }
    }

    public String performNetworkRequestWithId() {
        performNetworkRequest();
        this.mResponseModel.setUniqueRequestId(this.mxappridValue);
        return this.mxappridValue;
    }

    public void putE2eCryptoTimings(HashMap<String, String> map) {
        if (map == null) {
            return;
        }
        long j10 = this.e2eEncryptTimeMs;
        if (j10 >= 0) {
            map.put("e2eEncMs", String.valueOf(j10));
        }
        long j11 = this.e2eDecryptTimeMs;
        if (j11 >= 0) {
            map.put("e2eDecMs", String.valueOf(j11));
        }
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

    public void setPreviousErrorCode(int i10) {
        this.previousErrorCode = i10;
    }

    public void setShouldSkipCache(boolean z10) {
        this.shouldSkipCache = z10;
    }

    public void setTag(Object obj) {
        CJRCommonNetworkRequest cJRCommonNetworkRequest = this.mRequest;
        if (cJRCommonNetworkRequest != null && obj != null) {
            cJRCommonNetworkRequest.setTag(obj);
        }
        this.mTag = obj;
    }

    public void startNetworkCall() {
        final String str;
        int noOfRetriesDone = getNoOfRetriesDone();
        if (noOfRetriesDone == 0) {
            str = "FRESH_REQUEST";
        } else {
            str = "retry num " + (noOfRetriesDone + 1);
        }
        isRetryAvailable();
        try {
            this.mCronetRequest.setCronetSetupFailureListener(new CronetSetupFailureListener() { // from class: com.paytm.network.CJRCommonNetworkCall.1
                @Override // com.paytm.network.cronet.CronetSetupFailureListener
                public void onCronetSetupFailed(Throwable th2) {
                    th2.getMessage();
                    String unused = CJRCommonNetworkCall.this.mUrl;
                    th2.getMessage();
                    NetworkCustomError networkCustomError = new NetworkCustomError(th2.getMessage());
                    CJRCommonNetworkCall cJRCommonNetworkCall = CJRCommonNetworkCall.this;
                    cJRCommonNetworkCall.mApiListener.handleErrorCode(-1, cJRCommonNetworkCall.mResponseModel, networkCustomError);
                }
            });
            PaytmCronet.INSTANCE.getCronetRequestHandler().queueApiRequest(this.mCronetRequest);
        } catch (Exception e10) {
            e10.getMessage();
            e10.getMessage();
            this.mApiListener.handleErrorCode(-1, this.mResponseModel, new NetworkCustomError(e10.getMessage()));
        }
    }

    public void updateCache(String str, IJRPaytmDataModel iJRPaytmDataModel) {
        if (str == null || iJRPaytmDataModel == null) {
            return;
        }
        String strGenerateCacheKey = generateCacheKey(str, this.mPath, this.mRequestQueryParamsMap);
        if (this.mType != MethodType.GET || strGenerateCacheKey == null) {
            return;
        }
        NetworkApiUtils.updateCacheValue(strGenerateCacheKey, iJRPaytmDataModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$proceedWithSecurityAttestation$3(AtomicInteger atomicInteger, String str, String str2, Map map) {
        Objects.toString(map != null ? map.keySet() : unxpZGuGQEiNMG.JHHv);
        if (this.mRequestHeaders == null) {
            this.mRequestHeaders = new HashMap();
        }
        this.mRequestHeaders.putAll(map);
        if (atomicInteger.decrementAndGet() == 0) {
            dispatchAfterAttestation(str, str2);
        }
        return Unit.INSTANCE;
    }

    public CJRCommonNetworkCall(CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder) {
        this.shouldAddSiteIdInUrl = true;
        this.isNetworkCacheHit = false;
        this.previousErrorCode = -10000;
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
        this.allowNoNetwork = false;
        this.homeSettled = false;
        this.isBackgroundlaunch = false;
        this.enableRetryCount = Boolean.FALSE;
        this.sendIntegrityToken = false;
        this.sendApt = false;
        this.sendZrt = false;
        this.nonce = null;
        this.requestNonce = null;
        this.requestServicePath = null;
        this.requestTrueTimestamp = 0L;
        this.requestTrueTimeSource = null;
        this.e2eEncryption = false;
        this.enableSigner = false;
        this.signerHeaders = null;
        this.preparedSignerHeaders = null;
        this.e2eEncryptor = null;
        this.e2eSessionId = 0L;
        this.e2eApplied = false;
        this.e2eFlowStartMs = 0L;
        this.e2eEncryptCompletedMs = 0L;
        this.e2eEncryptTimeMs = -1L;
        this.e2eDecryptTimeMs = -1L;
        this.sendDeviceFingerprint = false;
        this.extraLoggingEnabled = false;
        this.enableIpv6 = false;
        this.enableOkhttp = false;
        this.enableNetworkSwitch = false;
        Context context = cJRCommonNetworkCallBuilder.getContext();
        this.mContext = context;
        this.mType = cJRCommonNetworkCallBuilder.getType();
        this.mVerticalId = cJRCommonNetworkCallBuilder.getVerticalIdOrName();
        this.sourceVerticalName = cJRCommonNetworkCallBuilder.getSourceVerticalName();
        this.mUrl = cJRCommonNetworkCallBuilder.getUrl();
        this.mPath = cJRCommonNetworkCallBuilder.getPath();
        this.appendSimSubscriptionId = cJRCommonNetworkCallBuilder.isAppendSimSubscriptionId();
        this.mRequestHeaders = cJRCommonNetworkCallBuilder.getRequestHeaders();
        this.mRequestQueryParamsMap = cJRCommonNetworkCallBuilder.getRequestQueryParamsMap();
        this.mRequestBody = cJRCommonNetworkCallBuilder.getRequestBody();
        this.mApiListener = cJRCommonNetworkCallBuilder.getPaytmCommonApiListener();
        this.mResponseModel = cJRCommonNetworkCallBuilder.getModel();
        this.isDefaultParamsNeeded = cJRCommonNetworkCallBuilder.isDefaultParamsNeeded();
        this.shouldSkipCache = cJRCommonNetworkCallBuilder.shouldSkipCache();
        this.mshouldDisplayErrorAfterParsing = cJRCommonNetworkCallBuilder.shouldDisplayErrorAfterParsing();
        this.mUserFacing = cJRCommonNetworkCallBuilder.getUserFacing();
        this.mScreenName = cJRCommonNetworkCallBuilder.getScreenName();
        this.mSubVertical = cJRCommonNetworkCallBuilder.getSubVertical();
        this.mCallback = new VolleyCallback();
        this.mCartUrlSigningNeeded = cJRCommonNetworkCallBuilder.isCartUrlSigningNeeded();
        this.mRetryPolicy = cJRCommonNetworkCallBuilder.getRetryPolicy();
        this.mVolleyCacheKey = cJRCommonNetworkCallBuilder.getVolleyCacheKey();
        this.shouldAddSiteIdInUrl = cJRCommonNetworkCallBuilder.shouldAddSiteIdInUrl();
        this.mRequestBodyContentType = cJRCommonNetworkCallBuilder.getRequestBodyContentType();
        this.mForceReceiveUiThread = cJRCommonNetworkCallBuilder.getForceReceiveUiThread();
        this.mEnableHeaderCaching = cJRCommonNetworkCallBuilder.ismEnableHeaderCaching();
        this.isGzipRequestBody = cJRCommonNetworkCallBuilder.isGzipRequestBody();
        this.returnInputStream = cJRCommonNetworkCallBuilder.isReturnInputStream();
        this.mid = cJRCommonNetworkCallBuilder.getMid();
        this.retryAfterRequestSent = cJRCommonNetworkCallBuilder.isRetryAfterRequestSent();
        this.retryOnTimeoutForIdempotentRequest = cJRCommonNetworkCallBuilder.isRetryNonIdempotentRequestWithoutSideEffectsOnTimeout();
        this.allowNoNetwork = cJRCommonNetworkCallBuilder.isAllowNoNetwork();
        this.formDataMap = cJRCommonNetworkCallBuilder.getFormDataMap();
        this.fileMap = cJRCommonNetworkCallBuilder.getFileMap();
        this.noNetworkCache = cJRCommonNetworkCallBuilder.isNoNetworkCache();
        this.mPriority = cJRCommonNetworkCallBuilder.getApiPriority();
        this.enableRetryCount = Boolean.valueOf(cJRCommonNetworkCallBuilder.isEnableRetryCount());
        this.flowName = cJRCommonNetworkCallBuilder.getFlowName();
        this.sendIntegrityToken = cJRCommonNetworkCallBuilder.isSendIntegrityToken();
        this.sendApt = cJRCommonNetworkCallBuilder.isSendApt();
        this.e2eEncryption = cJRCommonNetworkCallBuilder.isE2EEncryption();
        this.sendZrt = cJRCommonNetworkCallBuilder.isSendZrt();
        this.nonce = cJRCommonNetworkCallBuilder.getNonce();
        this.enableSigner = cJRCommonNetworkCallBuilder.isEnableSigner();
        this.signerHeaders = cJRCommonNetworkCallBuilder.getSignerHeaders();
        this.sendDeviceFingerprint = cJRCommonNetworkCallBuilder.isSendDeviceFingerprint();
        this.extraLoggingEnabled = cJRCommonNetworkCallBuilder.isExtraLoggingEnabled();
        this.enableIpv6 = cJRCommonNetworkCallBuilder.isEnableIpv6();
        this.enableOkhttp = cJRCommonNetworkCallBuilder.isEnableOkhttp();
        this.enableNetworkSwitch = cJRCommonNetworkCallBuilder.isEnableNetworkSwitch();
        this.mIsValid = CommonRequestUtils.INSTANCE.validate(this.mApiListener, context, this.mUrl, this.mUserFacing, this.mScreenName, this.mResponseModel, this.mVerticalId);
    }
}
