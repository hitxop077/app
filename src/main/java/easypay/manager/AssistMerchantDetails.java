package easypay.manager;

import Ac.RFQ3AA8;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.UvR31Td;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.paytm.utility.permission.VVpVRy;
import easypay.actions.EasypayBrowserFragment;
import easypay.actions.N1vNRFSd;
import easypay.entity.NewConfigResponse;
import easypay.listeners.AppCallbacks;
import easypay.listeners.AssistGAEventsListener;
import easypay.listeners.NetworkRequestListener;
import easypay.listeners.WebClientListener;
import easypay.utils.AssistLogs;
import easypay.utils.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.IDClkQ0;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import okhttp3.MediaType;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AssistMerchantDetails {
    private static volatile AssistMerchantDetails _instance;
    private String appVersion;
    private NewConfigResponse.AssistFeatureEvents assistFeatureEvents;
    private AssistGAEventsListener assistGAEventsListener;
    private String bankName;
    private String baseUrl;
    private String cardDetails;
    String cardScheme;
    private String configUrlToHit;
    private Context context;
    private EasyPayHelper easyPayHelper;
    private EasypayBrowserFragment fragment;
    private Integer fragmentViewId;
    private boolean isPayTypeNB;
    private IDClkQ0 job;
    private String lastLoadedUrl;
    private AppCallbacks listener;
    private AppCompatActivity mActivity;
    private String mUserId;
    private ArrayList<WebClientListener> mWcListListener;
    private String mid;
    private boolean miniAppsOtp;
    private easypay.actions.AAnYcst nativeFragment;
    private String orderId;
    String payType;
    private String riskEventLinkId;
    private JSONObject riskExtendedInfo;
    private ArrayList<String> senderId;
    private Handler terminateAssistHandler;
    private Runnable terminateAssistRunnable;
    private String timeFinish;
    private String timeStart;
    private String transactionId;
    private boolean vscpEnabled;
    private EasypayWebViewClient webClientInstance;
    private Map<String, Object> mEventMap = new HashMap();
    private ConcurrentHashMap<String, Object> mExtraInfoEventMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Object> mAssistEventMap = new ConcurrentHashMap<>();
    private boolean isEasyPayEnabled = true;
    private boolean isNativeOtpEnabled = false;
    private String ipAddress = "";
    private WebView webView = null;
    private boolean mUseSmsConsent = true;
    private boolean isFragmentResumed = true;
    private boolean isFragmentStopped = true;
    private String server = "PRODUCTION";
    private boolean enableLogging = true;
    private String detailString = "";
    public MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    private String clientID = "";
    private String secretKey = "";
    private boolean isOTPDetected = false;
    private long time = 10000;
    private NewConfigResponse serverResponse = null;
    public boolean isLoadConfiguration = false;
    private String bankPageType = Constants.EXTRA_BANK_PAGE_ACS;

    public static AssistMerchantDetails getInstance() {
        if (_instance == null) {
            synchronized (AssistMerchantDetails.class) {
                try {
                    if (_instance == null) {
                        _instance = new AssistMerchantDetails();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return _instance;
    }

    public static AssistMerchantDetails get_instance() {
        return _instance;
    }

    private void hitEventsApi() {
        easypay.actions.MY3jR.osx7Pl0E(this.mAssistEventMap, new NetworkRequestListener() { // from class: easypay.manager.AssistMerchantDetails.2
            @Override // easypay.listeners.NetworkRequestListener
            public void onFailure(String str) {
                AssistLogs.printLog("Error in executing events API: " + str, this);
                if (str == null) {
                    AssistMerchantDetails.this.setEventInEventMap(Constants.EVENTS_API_ERROR_RECEIVED, "eventLogsApi $ API Failed while executing");
                    return;
                }
                AssistMerchantDetails.this.setEventInEventMap(Constants.EVENTS_API_ERROR_RECEIVED, "eventLogsApi $" + str);
            }

            @Override // easypay.listeners.NetworkRequestListener
            public void onSuccess(String str) {
                AssistLogs.printLog("Events log API response:" + str, this);
            }
        });
    }

    private void hitRiskEventsApi() {
        easypay.actions.MY3jR.zDWsfFRp(this.riskEventLinkId, this.appVersion, this.transactionId, this.mUserId, this.orderId, this.context, this.riskExtendedInfo, new NetworkRequestListener() { // from class: easypay.manager.AssistMerchantDetails.3
            @Override // easypay.listeners.NetworkRequestListener
            public void onFailure(String str) {
                AssistLogs.printLog("Error in executing Risk events API: " + str, this);
                if (str == null) {
                    AssistMerchantDetails.this.setEventInEventMap(Constants.EVENTS_API_ERROR_RECEIVED, "riskAsyncEventsApi $ API Failed while executing");
                    return;
                }
                AssistMerchantDetails.this.setEventInEventMap(Constants.EVENTS_API_ERROR_RECEIVED, "riskAsyncEventsApi $" + str);
            }

            @Override // easypay.listeners.NetworkRequestListener
            public void onSuccess(String str) {
                AssistLogs.printLog("Risk API response:" + str, this);
            }
        });
    }

    private void inflatePaytmAssist() {
        AssistLogs.printLog("Started inflatePaytmAssist", this);
        if (getInstance().isEasyPayEnabled()) {
            try {
                AssistLogs.printLog("Creating EasypayBrowserFragment", this);
                if (this.fragment == null && this.mActivity != null) {
                    AssistLogs.printLog("Fragment is null, initializing fragment", this);
                    this.fragment = EasypayBrowserFragment.ydWkWRd();
                    UvR31Td uvR31TdRtsRj = this.mActivity.getSupportFragmentManager().rtsRj();
                    uvR31TdRtsRj.eLbhX59K(this.fragmentViewId.intValue(), this.fragment, Constants.TAG);
                    uvR31TdRtsRj.qLLw0g();
                    this.webView.setWebChromeClient(new WebChromeClient());
                }
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
            }
            setEventInEventMap("isNativeOtpEnabled", SDKConstants.FALSE);
            return;
        }
        if (getInstance().isNativeOtpEnabled()) {
            AssistLogs.printLog("Native flow enabled, starting headless fragment", this);
            if (this.nativeFragment == null) {
                this.nativeFragment = easypay.actions.AAnYcst.ekiPo();
                this.mActivity.getSupportFragmentManager().rtsRj().ivfTYNl(this.nativeFragment, "NativeHeadLessFragment").qLLw0g();
            }
            N1vNRFSd.oZ7qYn().uTIfLNK0();
            setEventInEventMap("isNativeOtpEnabled", "true");
            return;
        }
        if (getInstance().getVSCPEnabled()) {
            if (this.nativeFragment == null) {
                this.nativeFragment = easypay.actions.AAnYcst.ekiPo();
                this.mActivity.getSupportFragmentManager().rtsRj().ivfTYNl(this.nativeFragment, "NativeHeadLessFragment").qLLw0g();
            }
            N1vNRFSd.oZ7qYn().uTIfLNK0();
            new Handler().postDelayed(new Runnable() { // from class: easypay.manager.AssistMerchantDetails.1
                @Override // java.lang.Runnable
                public void run() {
                    if (AssistMerchantDetails.this.isOTPDetected) {
                        return;
                    }
                    N1vNRFSd.oZ7qYn().eLbhX59K(AssistMerchantDetails.this.getContext());
                }
            }, 10000L);
        }
    }

    private void initAssist() {
        NewConfigResponse newConfigResponse;
        String str;
        if (this.mActivity != null && this.context != null) {
            AssistLogs.printLog("Started initAssist", this);
            try {
                if (this.mActivity.getPackageManager() != null) {
                    this.appVersion = this.mActivity.getPackageManager().getPackageInfo(this.mActivity.getPackageName(), 0).versionName;
                    setEventInEventMap("appName", this.mActivity.getPackageName());
                    setEventInEventMap("orderId", this.orderId);
                    str = this.appVersion;
                } else {
                    setEventInEventMap("appName", this.mActivity.getPackageName());
                    setEventInEventMap("orderId", this.orderId);
                    str = "Version not found";
                }
                setEventInEventMap("appVersion", str);
                setEventInEventMap("mid", this.mid);
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
            }
            if (VVpVRy.eLbhX59K(this.context, "android.permission.RECEIVE_SMS") && (getInstance().isEasyPayEnabled() || getInstance().isNativeOtpEnabled() || getInstance().getVSCPEnabled())) {
                setEventInEventMap(Constants.EVENTS_IS_SMS_PERMISSION, "true");
            } else if (!VVpVRy.eLbhX59K(this.context, "android.permission.RECEIVE_SMS") && (getInstance().isEasyPayEnabled() || getInstance().isNativeOtpEnabled() || getInstance().getVSCPEnabled())) {
                setEventInEventMap(Constants.EVENTS_IS_SMS_PERMISSION, SDKConstants.FALSE);
                getInstance().setUseSmsConsent(true);
            }
            inflatePaytmAssist();
        }
        EasypayBrowserFragment easypayBrowserFragment = this.fragment;
        if (easypayBrowserFragment == null || this.isLoadConfiguration || (newConfigResponse = this.serverResponse) == null) {
            return;
        }
        easypayBrowserFragment.yCg4C59z(newConfigResponse);
    }

    public static void set_instance(AssistMerchantDetails assistMerchantDetails) {
        _instance = assistMerchantDetails;
    }

    public void OnBackPressClicked(Boolean bool) {
        String str;
        String str2;
        AssistLogs.printLog("AssistAnalytics:backPressClicked:" + bool, this);
        if (!this.isFragmentResumed || TextUtils.isEmpty(this.lastLoadedUrl) || this.lastLoadedUrl.contains("paytm")) {
            str = bool + "";
            str2 = Constants.EVENTS_BACK_PRESS_CLICKED;
        } else {
            str = bool + "";
            str2 = Constants.EVENTS_IS_BACK_CLICKED_ON_ACS_PAGE;
        }
        setEventInEventMap(str2, str);
    }

    public void clearInstance() {
        String str;
        String str2;
        if (this.isNativeOtpEnabled) {
            this.mAssistEventMap.put("extendedInfo", this.mExtraInfoEventMap);
            if (this.enableLogging) {
                hitEventsApi();
            }
            setBankPageType(Constants.EXTRA_BANK_PAGE_DIRECT);
            setRiskExtendedInfoParam(Constants.EXTRA_BANK_PAGE_TYPE, getBankPageType());
            if (!this.isPayTypeNB) {
                hitRiskEventsApi();
            }
            AppCompatActivity appCompatActivity = this.mActivity;
            if (appCompatActivity != null && appCompatActivity.getSupportFragmentManager().iQPti("NativeHeadLessFragment") != null) {
                try {
                    this.mActivity.getSupportFragmentManager().rtsRj().rtsRj(this.nativeFragment).qLLw0g();
                    this.nativeFragment = null;
                    AssistLogs.printLog("Deleted and removed Native HeadLess fragment", this);
                } catch (Exception e10) {
                    AssistLogs.printError("EXCEPTION", this, e10);
                }
            }
        }
        if (this.fragment != null && this.mActivity != null) {
            setRiskExtendedInfoParam(Constants.EXTRA_BANK_PAGE_TYPE, getBankPageType());
            if (!this.isPayTypeNB) {
                hitRiskEventsApi();
            }
            setEventInEventMap(Constants.EVENTS_REDIRECT_URLS, this.fragment.getRedirectUrl().toString());
            this.mAssistEventMap.put("extendedInfo", this.mExtraInfoEventMap);
            if (this.timeStart == null || this.timeFinish == null) {
                str = "time not captured";
                str2 = "time not captured";
            } else {
                str = "" + this.timeStart + "";
                str2 = "" + this.timeFinish + "";
                AssistLogs.printLog(str + str2 + " Check", this);
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                setEventInEventMap(Constants.EVENTS_ACS_URL_REQUESTED, str);
                setEventInEventMap(Constants.EVENTS_ACS_URL_LOADED, str2);
            }
            if (this.enableLogging) {
                hitEventsApi();
            }
            AppCompatActivity appCompatActivity2 = this.mActivity;
            if (appCompatActivity2 != null && appCompatActivity2.getSupportFragmentManager().iQPti(Constants.TAG) != null) {
                try {
                    this.mActivity.getSupportFragmentManager().rtsRj().rtsRj(this.fragment).qLLw0g();
                    this.fragment = null;
                    AssistLogs.printLog("Deleted and removed EasyPayBrowser fragment", this);
                } catch (Exception e11) {
                    AssistLogs.printError("EXCEPTION", this, e11);
                }
            }
        }
        if (this.context != null) {
            N1vNRFSd.oZ7qYn().uYRSwDm();
            getInstance().setListener(null);
            if (isForMiniApps()) {
                getInstance().terminateHandler();
            }
        }
        N1vNRFSd.eszJ2B0a();
        easypay.actions.MY3jR.aXYSYCVY();
        easypay.utils.MY3jR.eszJ2B0a();
        _instance = null;
        this.isLoadConfiguration = false;
    }

    public void downloadConfigFile(String str) {
        try {
            downloadFile(getInstance().getConfigUrlToHit(), str);
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    public void downloadFile(String str, String str2) {
        NetworkRequestListener networkRequestListener = new NetworkRequestListener() { // from class: easypay.manager.AssistMerchantDetails.4
            @Override // easypay.listeners.NetworkRequestListener
            public void onFailure(String str3) {
                AssistLogs.printLog("Failure in executing getUniqueAssist API: " + str3, this);
                AssistLogs.printLog("Fetching bank detail failed", this);
                if (str3 == null) {
                    AssistMerchantDetails.this.setEventInEventMap(Constants.EVENTS_API_ERROR_RECEIVED, "getUniqueAssist $ API Failed while executing");
                    return;
                }
                AssistMerchantDetails.this.setEventInEventMap(Constants.EVENTS_API_ERROR_RECEIVED, "getUniqueAssist $" + str3);
            }

            @Override // easypay.listeners.NetworkRequestListener
            public void onSuccess(String str3) {
                if (str3 != null) {
                    try {
                        AssistLogs.printLog("Succees in executing getUniqueAssist API: " + str3, this);
                        AssistLogs.printLog("Config download success", this);
                        AssistMerchantDetails.this.serverResponse = (NewConfigResponse) new Gson().fromJson(str3, NewConfigResponse.class);
                        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_RESPONSE_RECEIVED, "true");
                        AssistMerchantDetails assistMerchantDetails = AssistMerchantDetails.this;
                        EasypayBrowserFragment easypayBrowserFragment = assistMerchantDetails.fragment;
                        if (easypayBrowserFragment == null || assistMerchantDetails.isLoadConfiguration) {
                            return;
                        }
                        easypayBrowserFragment.yCg4C59z(assistMerchantDetails.serverResponse);
                    } catch (JsonSyntaxException | IllegalStateException e10) {
                        AssistLogs.printLog("downloadFile - onSuccess " + e10.getMessage(), this);
                    }
                }
            }
        };
        AssistLogs.printLog("Sending config download response to listener", this);
        easypay.actions.MY3jR.eLbhX59K(str, networkRequestListener, str2);
    }

    public String geTxnBank() {
        if (TextUtils.isEmpty(this.bankName)) {
            return null;
        }
        return this.bankName;
    }

    public AppCompatActivity getActivity() {
        return this.mActivity;
    }

    public NewConfigResponse.AssistFeatureEvents getAssistFeatureEvents() {
        return this.assistFeatureEvents;
    }

    public AssistGAEventsListener getAssistGAEventsListener() {
        return this.assistGAEventsListener;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getBankPageType() {
        return this.bankPageType;
    }

    public String getCardDetails() {
        return this.cardDetails;
    }

    public String getCardScheme() {
        return this.cardScheme;
    }

    public String getClientID() {
        return this.clientID;
    }

    public String getConfigUrlToHit() {
        return this.configUrlToHit;
    }

    public Context getContext() {
        return this.context;
    }

    public String getDetailString() {
        return this.detailString;
    }

    public EasyPayHelper getEasyPayHelper() {
        if (this.easyPayHelper == null) {
            setEasyPayHelper();
        }
        return this.easyPayHelper;
    }

    public Map<String, Object> getEventMap() {
        return this.mExtraInfoEventMap;
    }

    public EasypayBrowserFragment getFragment() {
        return this.fragment;
    }

    public boolean getIsPayTypeNB() {
        return this.isPayTypeNB;
    }

    public String getLastLoadedUrl() {
        return this.lastLoadedUrl;
    }

    public AppCallbacks getListener() {
        return this.listener;
    }

    public String getMid() {
        return this.mid;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPayType() {
        return this.payType;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public ArrayList<String> getSenderIdList() {
        return this.senderId;
    }

    public boolean getVSCPEnabled() {
        return this.vscpEnabled;
    }

    public EasypayWebViewClient getWebClientInstance() {
        if (this.webClientInstance == null) {
            setWebClientInstance(this.mActivity);
        }
        return this.webClientInstance;
    }

    public WebView getWebView() {
        return this.webView;
    }

    public ArrayList<WebClientListener> getmWcListListener() {
        return this.mWcListListener;
    }

    public void initAssistFlow() {
        Constants.setBaseUrl(this.server, this.ipAddress, this.baseUrl);
        initAssist();
    }

    public boolean isAdded(EasypayBrowserFragment easypayBrowserFragment) {
        EasypayBrowserFragment easypayBrowserFragment2;
        AppCompatActivity appCompatActivity = this.mActivity;
        if (appCompatActivity == null || (easypayBrowserFragment2 = (EasypayBrowserFragment) appCompatActivity.getSupportFragmentManager().iQPti(Constants.TAG)) == null) {
            return false;
        }
        return easypayBrowserFragment2.equals(easypayBrowserFragment);
    }

    public boolean isEasyPayEnabled() {
        return this.isEasyPayEnabled;
    }

    public boolean isEnableLogging() {
        return this.enableLogging;
    }

    public boolean isForMiniApps() {
        return this.miniAppsOtp;
    }

    public boolean isFragmentPaused() {
        return this.isFragmentStopped;
    }

    public boolean isFragmentResumed() {
        return this.isFragmentResumed;
    }

    public boolean isNativeOtpEnabled() {
        return this.isNativeOtpEnabled;
    }

    public void isOtpDetectedforMiniApps(boolean z10) {
        this.isOTPDetected = z10;
        AssistLogs.printLog(String.valueOf(z10), this);
    }

    public void isOtpDetectedforVSCP(boolean z10) {
        this.isOTPDetected = z10;
    }

    public boolean isUseSmsConsent() {
        return this.mUseSmsConsent;
    }

    public void logNewEvents(String str, Object obj) {
        this.mExtraInfoEventMap.put(str, obj);
        AssistLogs.printLog("AssistAnalytics:" + str + SFMiYa.COLON + obj, this);
    }

    public void readOtpforMiniApps() {
        if (getInstance().isForMiniApps()) {
            N1vNRFSd.oZ7qYn().uTIfLNK0();
            AssistLogs.printLog("started otp reading for miniapps", this);
            this.job = JavaCoroutine.INSTANCE.executeOnMainThreadWithDelay(this.time, new Function0() { // from class: easypay.manager.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.njNibPNp.lambda$readOtpforMiniApps$0();
                }
            });
        }
    }

    public void setAssistFeatureEvents(NewConfigResponse.AssistFeatureEvents assistFeatureEvents) {
        this.assistFeatureEvents = assistFeatureEvents;
    }

    public void setAssistGAEventsListener(AssistGAEventsListener assistGAEventsListener) {
        this.assistGAEventsListener = assistGAEventsListener;
    }

    public void setBankInfo(String str, String str2, String str3) {
        setBankName(str == null ? "" : str);
        setPayType(str2 == null ? "" : str2.toLowerCase());
        setCardScheme(str3 != null ? str3 : "");
        setEventInEventMap("cardType", str2);
        setEventInEventMap(Constants.EVENTS_CARD_ISSUER, str3);
        setEventInEventMap(Constants.EVENTS_BANK_NAME, str);
        setCardDetails(str + str3 + str2);
        String lowerCase = (str + str3 + str2).toLowerCase();
        if (lowerCase.contains("idebit") || lowerCase.contains("atm")) {
            setEventInEventMap(Constants.EVENTS_NON_OTP_REQUEST, "true");
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.EXTRA_BANK_CODE, str);
            jSONObject.put(Constants.EXTRA_BANK_PAYTYPE, str2);
            jSONObject.put(Constants.EXTRA_BANK_SCHEME, str3);
            jSONObject.put("orderId", this.orderId);
            setDetailString(jSONObject.toString());
            getInstance().setConfigUrlToHit(Constants.UNIQUE_ASSIST_URL);
            downloadConfigFile(this.detailString);
        } catch (JSONException e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    public void setBankName(String str) {
        if (!TextUtils.isEmpty(str) && str.contains(RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
            str = str.substring(0, str.indexOf(RFQ3AA8.GTM_CONSTANTS_SEPERATER));
        }
        if (str == null) {
            str = "";
        }
        this.bankName = str;
    }

    public void setBankPageType(String str) {
        this.bankPageType = str;
    }

    public void setBaseUrl(String str) {
        this.baseUrl = str;
    }

    public void setCardDetails(String str) {
        this.cardDetails = str;
    }

    public void setCardScheme(String str) {
        this.cardScheme = str;
    }

    public void setClientID(String str) {
        this.clientID = str;
    }

    public void setConfigUrlToHit(String str) {
        this.configUrlToHit = str;
    }

    public void setContext(Context context) {
        this.context = context;
        if (context instanceof AppCompatActivity) {
            this.mActivity = (AppCompatActivity) context;
        }
    }

    public void setCustomIpAddress(String str) {
        this.ipAddress = str;
    }

    public void setDetailString(String str) {
        this.detailString = str;
    }

    public void setEasyPayEnabled(boolean z10) {
        this.isEasyPayEnabled = z10;
    }

    public void setEasyPayHelper() {
        this.easyPayHelper = new EasyPayHelper();
    }

    public void setEnableLogging(boolean z10) {
        this.enableLogging = z10;
    }

    public void setEventInEventMap(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        this.mAssistEventMap.put(str, obj);
        AssistLogs.printLog("AssistAnalytics:" + str + SFMiYa.COLON + obj, this);
    }

    public void setExtraInfoForEvents() {
        this.mExtraInfoEventMap.put("deviceInfo", d.q1ORKN());
        DisplayMetrics displayMetricsOZ7qYn = d.oZ7qYn(getContext());
        double d10 = displayMetricsOZ7qYn.densityDpi;
        double d11 = ((double) displayMetricsOZ7qYn.heightPixels) / d10;
        double d12 = ((double) displayMetricsOZ7qYn.widthPixels) / d10;
        this.mExtraInfoEventMap.put("display", displayMetricsOZ7qYn.heightPixels + "|" + displayMetricsOZ7qYn.widthPixels);
        this.mExtraInfoEventMap.put("displayInInches", d11 + "|" + d12);
        String strQLLw0g = d.qLLw0g(this.context);
        if (strQLLw0g != null) {
            this.mExtraInfoEventMap.put("networkType", strQLLw0g);
        }
        setEventInEventMap("deviceId", LNd998w.yxejkub(this.context));
        setEventInEventMap("paytmUserId", this.mUserId);
    }

    public void setFragmentPaused(boolean z10) {
        this.isFragmentStopped = z10;
    }

    public void setFragmentResumed(boolean z10) {
        this.isFragmentResumed = z10;
    }

    public void setFragmentViewId(Integer num) {
        this.fragmentViewId = num;
    }

    public void setLastLoadedUrl(String str) {
        this.lastLoadedUrl = str;
    }

    public void setListener(AppCallbacks appCallbacks) {
        this.listener = appCallbacks;
    }

    public void setMid(String str) {
        this.mid = str;
    }

    public void setNativeOtpEnabled(boolean z10) {
        this.isNativeOtpEnabled = z10;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setPayType(String str) {
        AssistMerchantDetails assistMerchantDetails;
        String str2;
        this.payType = str == null ? "" : str;
        if (str.equals("nb")) {
            this.isPayTypeNB = true;
            assistMerchantDetails = getInstance();
            str2 = SDKConstants.FALSE;
        } else {
            this.isPayTypeNB = false;
            assistMerchantDetails = getInstance();
            str2 = "true";
        }
        assistMerchantDetails.setEventInEventMap(Constants.EVENTS_CARD_TRANSACTION, str2);
    }

    public void setRiskEventLinkId(String str) {
        this.riskEventLinkId = str;
    }

    public void setRiskExtendedInfoParam(String str, String str2) {
        if (this.riskExtendedInfo == null) {
            this.riskExtendedInfo = new JSONObject();
        }
        try {
            this.riskExtendedInfo.put(str, str2);
        } catch (JSONException e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    public void setSecretKey(String str) {
        this.secretKey = str;
    }

    public void setServer(String str) {
        this.server = str;
    }

    public void setTimeFinish(String str) {
        this.timeFinish = str;
    }

    public void setTimeStart(String str) {
        this.timeStart = str;
    }

    public void setTimer(long j10) {
        this.time = j10;
    }

    public void setTransactionId(String str) {
        this.transactionId = str;
    }

    public void setUseSmsConsent(boolean z10) {
        this.mUseSmsConsent = z10;
    }

    public void setUserId(String str) {
        this.mUserId = str;
    }

    public void setVSCPEnabled(boolean z10) {
        this.vscpEnabled = z10;
        this.isEasyPayEnabled = false;
        this.isNativeOtpEnabled = false;
    }

    public void setWebClientInstance(Context context) {
        if (context != null) {
            this.webClientInstance = new EasypayWebViewClient(this.mActivity);
        }
    }

    public void setWebView(WebView webView) {
        this.webView = webView;
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        this.webClientInstance = (EasypayWebViewClient) webViewClient;
    }

    public void setmWcListListener(ArrayList<WebClientListener> arrayList) {
        this.mWcListListener = arrayList;
    }

    public void startAutoReading(boolean z10) {
        this.miniAppsOtp = z10;
        this.isEasyPayEnabled = false;
        this.isNativeOtpEnabled = false;
        this.vscpEnabled = false;
        this.isOTPDetected = false;
    }

    public void storeSenderId(ArrayList<String> arrayList) {
        this.senderId = arrayList;
    }

    public void terminateHandler() {
        IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 != null) {
            iDClkQ0.dUI84(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$readOtpforMiniApps$0() {
        AssistLogs.printLog(vCeOCsg.BgnTrzbgsalFbJ, this);
        boolean z10 = this.isOTPDetected;
        if (!z10) {
            AssistLogs.printLog(String.valueOf(z10), this);
            AssistLogs.printLog("otp was not detected", this);
            AppCallbacks appCallbacks = this.listener;
            if (appCallbacks != null) {
                appCallbacks.smsNotDetected("OTP not detected");
            }
        }
        AppCallbacks appCallbacks2 = this.listener;
        if (appCallbacks2 != null) {
            appCallbacks2.onTerminateAssistLib("Assist Library Terminated");
        }
        PaytmAssist.removeAssist();
        return null;
    }
}
