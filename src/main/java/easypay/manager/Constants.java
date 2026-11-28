package easypay.manager;

import okhttp3.MediaType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Constants {
    public static final int ACTION_CAPTCHA_VIEWER = 149;
    public static final int ACTION_DELAY_PASSWORD_FOUND = 156;
    public static final int ACTION_DISABLE_AUTO_SUBMIT = 300;
    public static final int ACTION_INCORRECT_OTP = 158;
    public static final int ACTION_NB_NEXT_BTN_CLICKED = 159;
    public static final int ACTION_NB_PREVIOUS_BTN_CLICKED = 160;
    static final int ACTION_NB_REMOVE_LOADER = 164;
    static final int ACTION_NB_RESEND_CLICKED = 163;
    public static final int ACTION_NB_WV_LOGIN_CLICKED = 161;
    public static final int ACTION_PASSWORD_FOUND = 154;
    public static final int ACTION_PASSWORD_VIEWER = 151;
    public static final int ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN = 150;
    public static final int ACTION_READ_OTP_VIA_WEB = 201;
    public static final int ACTION_REMOVE_NB_LAYOUT = 153;
    public static final int ACTION_SAVE_CUST_ID = 157;
    public static final int ACTION_START_NB_OTP = 155;
    public static final int ACTION_SUBMIT_CLICKED = 106;
    public static final int ACTION_SUCCESS_USERID_ONLY_SCRIPTS = 100;
    static final int ACTION_SUCCESS_USERID_PWD_SCRIPT = 101;
    public static final int ACTION_UID_VIEWER = 152;
    static final int ACTION_WEB_OPTIMIZATION_EXECUTED = 165;
    public static final String ALGTHM_CBC_PAD_AES = "AES/CBC/PKCS5PADDING";
    public static final String ALGTHM_TYPE_AES = "AES";
    public static final String ASSIST_LOG_CONSTANT = "AssistLogs";
    public static final String AUTHORIZATION = "Authorization";
    public static final String AUTOFILL_USERID = "AUTOFILL_USERID";
    static final String Assist_Invoke_Exception_Message = "PaytmAssist Not Configured! Did you Missed StartConfigAssist";
    public static final String BANKPREF = "bankpref";
    public static final String CAPTCHA_PREVIOUS_BTN = "CAPTCHA_PREVIOUS_BTN";
    public static final String COULD_NOT_BE_DETECTED = "could not be Detected";
    public static final String DEFAULT_BANK = "Bank";
    public static final String DETECTED = "DETECTED";
    static final String EASYPAY_JS_INTERFACE = "EasyPay";
    public static final String EASYPAY_NEW_PREFERENCE_FILE = "com.paytm.com.paytm.pgsdk.easypay.NEW_PREFERENCE_FILE_KEY";
    public static final String EASYPAY_PAYTYPE_CREDIT_CARD = "CC";
    public static final String EASYPAY_PAYTYPE_DEBIT_CARD = "DC";
    public static final String EASYPAY_PAYTYPE_NETBANKING = "NB";
    public static final String EASY_PAY_CONFIG_BANK_LIST_KEY = "configList";
    public static final String EASY_PAY_CONFIG_PREF_KEY = "config";
    public static final int EASY_PAY_DEFAULT_COUNTDOWN_TIMER = 8;
    public static final String EASY_PAY_ETAG_PREF = "newETAGPreference";
    public static final int EASY_PAY_GENERIC_CALLBACK = 225;
    public static final int EASY_PAY_INVISIBLE_ASSIST = 224;
    public static final int EASY_PAY_MAXIMIZE_ASSIST = 222;
    public static final int EASY_PAY_MINIMIZE_ASSIST = 221;
    public static final int EASY_PAY_PREF_LIST_SIZE = 5;
    public static final int EASY_PAY_VISIBLE_ASSIST = 223;
    public static final int ERROR_OCCURRED_OTP = 109;
    public static final String EVENTS_ACS_URL = "acsUrl";
    public static final String EVENTS_ACS_URL_LOADED = "acsUrlLoaded";
    public static final String EVENTS_ACS_URL_REQUESTED = "acsUrlRequested";
    public static final String EVENTS_API_ERROR_RECEIVED = "apiErrorReceived";
    public static final String EVENTS_AUTO_SUBMIT_TIMER = "autoSubmitTimer";
    public static final String EVENTS_BACK_PRESS_CLICKED = "backPressClicked";
    public static final String EVENTS_BANK_NAME = "bankName";
    public static final String EVENTS_CALLBACK_FUNCTION = "callBackFunction";
    public static final String EVENTS_CARD_ISSUER = "cardIssuer";
    public static final String EVENTS_CARD_TRANSACTION = "isCardTransaction";
    public static final String EVENTS_CARD_TYPE = "cardType";
    public static final String EVENTS_EXTENDED_INFO = "extendedInfo";
    public static final String EVENTS_IS_ASSIST_ENABLE = "isAssistEnable";
    public static final String EVENTS_IS_ASSIST_MINIMIZED = "isAssistMinimized";
    public static final String EVENTS_IS_ASSIST_MINIMIZED_USER = "isAssistMinimizedByUser";
    public static final String EVENTS_IS_ASSIST_POPPED = "isAssistPopped";
    public static final String EVENTS_IS_ASSIST_URL_MIS_MATCH = "isAssistUrlMisMatched";
    public static final String EVENTS_IS_AUTOFILL_SUCCESS = "isAutoFillSuccess";
    public static final String EVENTS_IS_AUTOFILL_USER_ID_SUCCESS = "isAutoFillUserIdSuccess";
    public static final String EVENTS_IS_AUTO_SUBMIT_ASSIST_EVENTS = "isAutoSubmitAssistEvent";
    public static final String EVENTS_IS_BACK_CLICKED_ON_ACS_PAGE = "isBackClickedOnAcsPage";
    public static final String EVENTS_IS_BANK_ENABLED = "isBankEnabled";
    public static final String EVENTS_IS_JS_ERROR = "isJSError";
    public static final String EVENTS_IS_NATIVE_OTP_ENABLED = "isNativeOtpEnabled";
    public static final String EVENTS_IS_NB_SUBMIT_CLICKED = "isNbSubmitButtonClicked";
    public static final String EVENTS_IS_NET_BANKING = "isNetbanking";
    public static final String EVENTS_IS_PAUSE_BUTTON_TAPPED = "isPauseButtonTapped";
    public static final String EVENTS_IS_REMEMBER_USER_ID_CHECKED = "isRememberUserIdChecked";
    public static final String EVENTS_IS_RESPONSE_RECEIVED = "isUniqueAssistResponseReceived";
    public static final String EVENTS_IS_SHOW_PASSWORD_CLICKED = "isShowPasswordClicked";
    public static final String EVENTS_IS_SMS_PERMISSION = "smsPermission";
    public static final String EVENTS_IS_SMS_PERMISSION_GOOGLE_RETRIVER = "smsPermissionGoogle";
    public static final String EVENTS_IS_SMS_READ = "isSmsRead";
    public static final String EVENTS_IS_SUBMITTED = "isSubmitted";
    public static final String EVENTS_IS_SUBMIT_BUTTON_CLICKED_MANUALLY = "isSubmitButtonClickedManually";
    public static final String EVENTS_IS_VSCP_FLOW_ENABLED = "VSCPflowEnabled";
    public static final String EVENTS_IS_WRAPPER_PAGER = "isWrapperPage";
    public static final String EVENTS_JS_ERROR = "JSError";
    public static final String EVENTS_MIS_MATCH_URL = "assistMisMatchUrl";
    public static final String EVENTS_NB_PAGE_URL = "NBPageUrl";
    public static final String EVENTS_NEW_EVENTS_LOG = "newEventsLog";
    public static final String EVENTS_NON_OTP_REQUEST = "NonOTPRequest";
    public static final String EVENTS_OTP_MANUALLY_REQUESTED = "OTPManuallyEntered";
    public static final String EVENTS_REDIRECT_URLS = "redirectUrls";
    public static final String EVENTS_SMS_DETECTED = "smsDetected";
    public static final String EXTRA_APP_NAME = "appName";
    public static final String EXTRA_APP_VERSION = "appVersion";
    public static final String EXTRA_BANK_CODE = "bnkCode";
    public static final String EXTRA_BANK_PAGE_ACS = "ACS";
    public static final String EXTRA_BANK_PAGE_DIRECT = "DIRECT";
    public static final String EXTRA_BANK_PAGE_TYPE = "bankPageType";
    public static final String EXTRA_BANK_PAGE_WRAPPER = "WRAPPER";
    public static final String EXTRA_BANK_PAYTYPE = "payType";
    public static final String EXTRA_BANK_SCHEME = "cardScheme";
    public static final String EXTRA_DEVICE_TYPE = "deviceType";
    public static final String EXTRA_MID = "mid";
    public static final String EXTRA_ORDER_ID = "orderId";
    public static final String EXTRA_SENDER_INFO = "senderInfo";
    public static String EventUrl = "https://securegw-online.paytm.in/payassist/api/submit/event/logs";
    public static String FETCH_URL_API = "https://securegw-online.paytm.in/payassist/api/getURLByAppVersion";
    public static final String FILLER_FROM_CODE = "FILLER_FROM_CODE";
    public static final String FILLER_FROM_WEB = "FILLER_FROM_WEB";
    public static final String GA_EVENT_KEY_CATEGORY = "event_category";
    public static final String GA_EVENT_KEY_EVENT_ACTION = "event_action";
    public static final String GA_EVENT_KEY_LABEL = "event_label";
    public static final String GA_EVENT_KEY_LABEL2 = "event_label2";
    public static final String GA_EVENT_KEY_LABEL3 = "event_label3";
    public static final String GA_EVENT_KEY_LABEL4 = "event_label4";
    public static final String GA_EVENT_KEY_LABEL5 = "event_label5";
    public static final String GA_EVENT_KEY_LABEL6 = "event_label6";
    public static final String GA_EVENT_KEY_LABEL7 = "event_label7";
    public static final String GA_EVENT_KEY_LABEL8 = "event_label8";
    public static final String GA_EVENT_KEY_LABEL9 = "event_label9";
    public static final String GA_EVENT_KEY_VERTICAL_NAME = "vertical_name";
    public static final String GA_KEY_EVENT_CATEGORY_CARD = "Paytm_Assist_Card";
    public static final String GA_KEY_EVENT_CATEGORY_NB = "Paytm_Assist_NB";
    public static boolean IS_RELEASE_8_1_0 = false;
    public static MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    public static final String KEY_APP_VERSION = "version";
    public static final String KEY_DEVICE_TYPE = "deviceType";
    public static final String KEY_EVENT_CATEGORY = "otp";
    public static final String KEY_JWT_TOKEN = "jwt-token";
    public static final String KEY_SCREEN_NAME = "assist_screen";
    public static final String KEY_VERTICAL_NAME = "PAYTM_ASSIST";
    public static final int LOG_ERROR_OTP = 110;
    public static final String NEXT_BTN = "NEXT_BTN";
    public static final String NOT_DETECTED = "NOT DETECTED";
    public static final String ONE_TIME_PASSWORD_DETECTED = "One Time Password (OTP) Detected";
    public static final String ONE_TIME_PASSWORD_OTP = "One Time Password (OTP)";
    public static final int OTP_FILLER_WEB_SUCCESS = 107;
    public static final int OTP_FILLER_WEB_SUCCESS_WRAPER_PAGE = 112;
    public static final int OTP_PASSWORD_TXT_CHANGED = 108;
    public static final String PASSWORD_FINDER = "PASSWORD_FINDER";
    public static final String PASSWORD_INPUT_REGISTER = "PASSOWRD_INPUT_REGISTER";
    public static final String PASSWORD_NEXT_BTN = "PASSWORD_NEXT_BTN";
    public static final String PASSWORD_PREVIOUS_BTN = "PASSWORD_PREVIOUS_BTN";
    public static final String PREVIOUS_BTN = "PREVIOUS_BTN";
    public static final String READ_OTP = "READ_OTP";
    public static final String RESEND_BTN = "RESEND_BUTTON";
    public static final String RISK_ASYNC_API_URL = "https://riskengine.paytm.com/risk/policy/nonstandard/asyncConsult";
    public static final String RISK_BIZ_SCENE = "bizScene";
    public static final String RISK_CLIENT_IP = "clientIp";
    public static final String RISK_DEVICE_ID = "deviceId";
    public static final String RISK_ENV_INFO = "envInfo";
    public static final String RISK_EVENT_LINK_ID = "eventLinkId";
    public static final String RISK_EXTENDED_INFO = "extendInfo";
    public static final String RISK_MERCHANT_APP_VERSION = "merchantAppVersion";
    public static final String RISK_OCCURRENCE_TIME = "occurTime";
    public static final String RISK_OS_TYPE = "osType";
    public static final String RISK_SDK_VERSION = "sdkVersion";
    public static final String RISK_TERMINAL_TYPE = "terminalType";
    public static final String RISK_TRANSACTION_ID = "transactionId";
    public static final String RISK_USER_ID = "paytmUserId";
    public static final String RISK_WEBSITE_LANGUAGE = "websiteLanguage";
    public static final int SMS_CONSENT_REQUEST = 121;
    public static final String SUBMIT_BTN = "SUBMIT_BTN";
    public static final String SUBMIT_NOW = "Submit Now";
    public static final String SUBMIT_OTP = "Submit OTP";
    public static final String TAG = "EasyPay";
    public static final String TIMESTAMP_ASSIST_POPPED = "timeStampAssistPopped";
    public static final String TIMESTAMP_OTP_AUTO_READ = "timeStampOtpAutoRead";
    public static final String TIMESTAMP_OTP_NOT_AUTO_READ = "timeStampOtpNotAutoRead";
    public static final String TIMESTAMP_SUBMIT_OTP_AUTO = "timeStampSubmitOtpAuto";
    public static final String TIMESTAMP_SUBMIT_OTP_MANUAL = "timeStampSubmitOtpManual";
    public static final String TIMESTAMP_TAP_TO_PAUSE = "timeStampTapToPause";
    public static String UNIQUE_ASSIST_URL = "https://securegw-online.paytm.in/payassist/api/getUniqueAssist";
    public static final String UNKNOWN_ERROR = "Unknown error occurred";
    public static final String USER_ID_NET_BANK_KEY = "USER_ID_NET_BANK_KEY";
    public static final String USER_ID_NEXT_BTN = "USER_ID_NEXT_BTN";
    public static final String VALUE_DEVICE_TYPE = "android";

    public static void setBaseUrl(String str, String str2, String str3) {
        str.getClass();
        switch (str) {
            case "PRODUCTION":
                if (!str3.trim().equalsIgnoreCase("")) {
                    str2 = str3;
                    break;
                } else {
                    str2 = "https://securegw-online.paytm.in";
                    break;
                }
                break;
            case "PRE_PROD":
                str2 = "https://securegw-preprod.paytm.in";
                break;
            case "CUSTOM_IP":
                break;
            default:
                str2 = "";
                break;
        }
        updateApiUrl(str2);
    }

    public static void updateApiUrl(String str) {
        EventUrl = str + "/payassist/api/submit/event/logs";
        FETCH_URL_API = str + "/payassist/api/getURLByAppVersion";
        UNIQUE_ASSIST_URL = str + "/payassist/api/getUniqueAssist";
    }
}
