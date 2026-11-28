package easypay.manager;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import easypay.listeners.AppCallbacks;
import easypay.listeners.AssistBuilderCallBack;
import easypay.listeners.AssistGAEventsListener;
import easypay.listeners.WebClientListener;
import easypay.utils.AssistLogs;
import easypay.utils.d;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PaytmAssist {
    private static AssistMerchantDetails merchantDetails;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Builder {
        private AssistGAEventsListener assistGAEventsListener;
        private AssistBuilderCallBack callBackListener;
        private Context context;
        private String mid;
        private String orderId;
        private String riskEventLinkId;
        private String transactionId;
        private String userId;
        private Integer viewId;
        private WebView webView;
        private boolean isAssistEnabled = true;
        private boolean isNativeEnabled = false;
        private String server = "PRODUCTION";
        private boolean enableLogging = false;
        private String baseUrl = "";
        private String bankName = "";
        private String payType = "";
        private String cardScheme = "";
        private String clientID = "";
        private String secretKey = "";

        public Builder(Context context, String str, String str2) {
            this.context = context;
            this.mid = str;
            this.orderId = str2;
        }

        public PaytmAssist build() {
            return new PaytmAssist(this);
        }

        public String getBankName() {
            return this.bankName;
        }

        public String getCardScheme() {
            return this.cardScheme;
        }

        public String getClientID() {
            return this.clientID;
        }

        public String getMid() {
            return this.mid;
        }

        public String getPayType() {
            return this.payType;
        }

        public String getSecretKey() {
            return this.secretKey;
        }

        public void setAssistEnabled(boolean z10) {
            this.isAssistEnabled = z10;
        }

        public void setAssistGAEventsListener(AssistGAEventsListener assistGAEventsListener) {
            this.assistGAEventsListener = assistGAEventsListener;
        }

        public void setBankName(String str) {
            this.bankName = str;
        }

        public void setBaseUrl(String str) {
            this.baseUrl = str;
        }

        public void setCallBackListener(AssistBuilderCallBack assistBuilderCallBack) {
            this.callBackListener = assistBuilderCallBack;
        }

        public void setCardScheme(String str) {
            this.cardScheme = str;
        }

        public void setClientID(String str) {
            this.clientID = str;
        }

        public void setContext(Context context) {
            this.context = context;
        }

        public void setEnableLogging(boolean z10) {
            this.enableLogging = z10;
        }

        public void setMid(String str) {
            this.mid = str;
        }

        public void setNativeEnabled(boolean z10) {
            this.isNativeEnabled = z10;
        }

        public void setOrderId(String str) {
            this.orderId = str;
        }

        public void setPayType(String str) {
            this.payType = str;
        }

        public void setRiskEventLinkId(String str) {
            this.riskEventLinkId = str;
        }

        public void setSecretKey(String str) {
            this.secretKey = str;
        }

        public void setServer(String str) {
            this.server = str;
        }

        public void setTransactionId(String str) {
            this.transactionId = str;
        }

        public void setUserId(String str) {
            this.userId = str;
        }

        public void setViewId(Integer num) {
            this.viewId = num;
        }

        public void setWebView(WebView webView) {
            this.webView = webView;
        }
    }

    private PaytmAssist(Builder builder) {
        merchantDetails = AssistMerchantDetails.getInstance();
        if (builder.context == null) {
            AssistBuilderCallBack assistBuilderCallBack = builder.callBackListener;
            if (assistBuilderCallBack != null) {
                assistBuilderCallBack.onBuilderStartFailure("Context cannot be null", new IllegalArgumentException("Context cannot be null"));
            }
            throw new IllegalArgumentException("Context cannot be null");
        }
        String str = builder.mid;
        if (str == null || TextUtils.isEmpty(str)) {
            AssistBuilderCallBack assistBuilderCallBack2 = builder.callBackListener;
            if (assistBuilderCallBack2 != null) {
                assistBuilderCallBack2.onBuilderStartFailure("Merchant ID cannot be null or empty.", new IllegalArgumentException("Merchant ID cannot be null or empty."));
            }
            builder.setAssistEnabled(false);
        }
        merchantDetails.setAssistGAEventsListener(builder.assistGAEventsListener);
        AssistMerchantDetails assistMerchantDetails = merchantDetails;
        String str2 = builder.bankName;
        assistMerchantDetails.setBankName(str2 == null ? "" : str2);
        AssistMerchantDetails assistMerchantDetails2 = merchantDetails;
        String str3 = builder.cardScheme;
        assistMerchantDetails2.setCardScheme(str3 == null ? "" : str3);
        AssistMerchantDetails assistMerchantDetails3 = merchantDetails;
        String str4 = builder.payType;
        assistMerchantDetails3.setPayType(str4 == null ? "" : str4);
        merchantDetails.setMid(builder.mid);
        merchantDetails.setOrderId(builder.orderId);
        merchantDetails.setContext(builder.context);
        merchantDetails.setWebView(builder.webView);
        merchantDetails.setFragmentViewId(builder.viewId);
        merchantDetails.setmWcListListener(new ArrayList<>());
        merchantDetails.setEasyPayHelper();
        merchantDetails.setWebClientInstance(builder.context);
        merchantDetails.setEasyPayEnabled(builder.isAssistEnabled);
        merchantDetails.setEventInEventMap(Constants.EVENTS_IS_ASSIST_ENABLE, builder.isAssistEnabled + "");
        if (builder.isAssistEnabled) {
            easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(merchantDetails, Constants.EVENTS_IS_ASSIST_ENABLE);
        }
        merchantDetails.setEventInEventMap("isNativeOtpEnabled", builder.isNativeEnabled + "");
        merchantDetails.setServer("PRODUCTION");
        merchantDetails.setBaseUrl(builder.baseUrl);
        merchantDetails.setEnableLogging(builder.enableLogging);
        merchantDetails.setNativeOtpEnabled(builder.isNativeEnabled);
        merchantDetails.setUserId(builder.userId);
        merchantDetails.setTransactionId(builder.transactionId);
        merchantDetails.setRiskEventLinkId(builder.riskEventLinkId);
        merchantDetails.setClientID(builder.clientID);
        merchantDetails.setSecretKey(builder.secretKey);
        merchantDetails.setExtraInfoForEvents();
    }

    public static void addWebClientListeners(WebClientListener webClientListener) {
        AssistMerchantDetails assistMerchantDetails = merchantDetails;
        if (assistMerchantDetails != null) {
            assistMerchantDetails.getWebClientInstance().addAssistWebClientListener(webClientListener);
        }
    }

    public static int deleteNbUserId(Context context, String str, String str2) {
        return d.eszJ2B0a(context, str, str2);
    }

    public static Map<String, ArrayList<String>> fetchNBUserIds(Context context) {
        return d.eLbhX59K(context);
    }

    public static EasypayWebViewClient getWebViewClientInstance() {
        AssistMerchantDetails assistMerchantDetails = merchantDetails;
        if (assistMerchantDetails != null) {
            return assistMerchantDetails.getWebClientInstance();
        }
        return null;
    }

    public static void initOTPAutoReading(long j10, ArrayList<String> arrayList) {
        AssistMerchantDetails assistMerchantDetails = merchantDetails;
        if (assistMerchantDetails != null) {
            assistMerchantDetails.startAutoReading(true);
            merchantDetails.setTimer(j10);
            merchantDetails.storeSenderId(arrayList);
            merchantDetails.readOtpforMiniApps();
        }
    }

    public static void initialiseAssist() {
        merchantDetails = AssistMerchantDetails.getInstance();
    }

    public static void removeAssist() {
        AssistMerchantDetails.getInstance().clearInstance();
        if (merchantDetails != null) {
            merchantDetails = null;
        }
        AssistLogs.printLog("terminated assist", PaytmAssist.class);
    }

    public static void removeWebClientListeners(WebClientListener webClientListener) {
        AssistMerchantDetails assistMerchantDetails = merchantDetails;
        if (assistMerchantDetails != null) {
            assistMerchantDetails.getWebClientInstance().removeAssistWebClientListener(webClientListener);
        }
    }

    public static int saveUserId(Context context, String str, String str2) {
        return d.dUI84(context, str2, str);
    }

    public static void setBankInfo(String str, String str2, String str3) {
        AssistMerchantDetails assistMerchantDetails = merchantDetails;
        if (assistMerchantDetails != null) {
            assistMerchantDetails.setBankInfo(str, str2, str3);
        }
    }

    public static void setSmsListener(AppCallbacks appCallbacks) {
        AssistMerchantDetails assistMerchantDetails = merchantDetails;
        if (assistMerchantDetails != null) {
            assistMerchantDetails.setListener(appCallbacks);
        }
    }

    public static void setVSCPEnabled(boolean z10) {
        AssistMerchantDetails assistMerchantDetails = merchantDetails;
        if (assistMerchantDetails != null) {
            assistMerchantDetails.setVSCPEnabled(z10);
        }
    }

    public static void startAssist() {
        AssistMerchantDetails assistMerchantDetails = merchantDetails;
        if (assistMerchantDetails != null) {
            assistMerchantDetails.initAssistFlow();
        }
    }
}
