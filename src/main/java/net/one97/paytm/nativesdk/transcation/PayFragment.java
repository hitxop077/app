package net.one97.paytm.nativesdk.transcation;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.gson.Gson;
import easypay.listeners.AssistBuilderCallBack;
import easypay.listeners.AssistGAEventsListener;
import easypay.listeners.WebClientListener;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.PaytmAssist;
import easypay.utils.AssistLogs;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.GAEventUtils;
import net.one97.paytm.nativesdk.Utils.LastUsedPaymodeHelper;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.RiskExtendedInfoHolder;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor;
import net.one97.paytm.nativesdk.common.model.BankOTPPageRedirection;
import net.one97.paytm.nativesdk.common.model.OneClickResponse;
import net.one97.paytm.nativesdk.common.model.TransactionResponse;
import net.one97.paytm.nativesdk.common.theme.AssistDarkModeSync;
import net.one97.paytm.nativesdk.common.theme.PgWebProgressTheme;
import net.one97.paytm.nativesdk.common.view.activity.BaseActivity;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionActivity;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.BankFormItem;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PayFragment extends p562sd.HicDZW implements WebClientListener, Response.Listener, Response.ErrorListener {
    private static final String JAVA_SCRIPT = "javascript:window.HTMLOUT.processResponse(document.getElementById('response').value);";
    private static final String JAVA_SCRIPT_DEVICE_RES_NOTIFY = "(function() { checkSelfPushFlag(); } )()";
    public static final String JAVA_SCRIPT_SET_TRANSACTION_DETAILS = "javascript:window.biometric.setTransactionDetails(";
    public static final String JAVA_SCRIPT_UPI = "javascript:window.upiIntent.setUpiIntentApps(";
    private static final Set<String> PAY_FRAGMENT_DISALLOWED_URL_SCHEMES = new HashSet(Arrays.asList("file", "content", "jar", "vbscript"));
    public static final int REQUEST_CODE_CUSTOM_TAB = 106;
    public static final int REQUEST_CODE_UPI_APP = 105;
    private static final String TAG = "PayFragment";
    private String bankCode;
    private BankFormItem bankFormItem;
    private String cardType;
    private String eventLinkId;
    private String lastOtp;
    private Activity mActivity;
    private AlertDialog mAlertDialog;
    private Context mContext;
    private AssistMerchantDetails mPaytmAssist;
    private View mView;
    private WebView mWebView;
    private String maskMobileNo;
    String merchantCallbackUrl;
    private OneClickResponse oneClickResponse;
    private PayFragmentInteractor payFragmentInteractor;
    private String payType;
    private PaymentInstrument paymentInstrument;
    private String paymode;
    private String seqNo;
    private String showAdvancePaytmEmiStatusUrl;
    private String transactionId;
    private Object txnInfoAdvancePaytmEmi;
    private String mAllUrls = "";
    private final String otpRegEx = "^[0-9]{6,8}$";
    String callBackJs = "javascript:window.upiIntent.intentAppClosed(";
    private boolean mIsShowedOnce = false;
    private boolean isRetryEnabled = false;
    private boolean isCollectApp = false;
    private boolean isNewFlow = false;
    private boolean isRedirectionFromNative = false;
    private HashMap<String, ResolveInfo> mResolveInfoMap = new HashMap<>();
    private boolean callbackSent = false;
    boolean isMWebAppInvoke = false;
    boolean isWebViewNotInflated = false;
    private boolean isNbPageLoaded = false;
    private String coftConsent = null;
    private boolean isAdvanceEmiFlow = false;
    private boolean isPayCompleteEventSent = false;
    private boolean isPayCompleteUILoggerEventSent = false;
    private AtomicBoolean transactionProcessed = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Obfuscated */
    public static class MyJavaScriptInterface {
        private final PayFragment host;

        public MyJavaScriptInterface(PayFragment payFragment) {
            this.host = payFragment;
        }

        @JavascriptInterface
        public void showHTML(String str) {
            try {
                str.replaceAll("<script.*?script>", "");
                str.replaceAll("<style.*?style>", "");
                Matcher matcher = Pattern.compile(GTMLoader.getString(SDKConstants.TRUST_LIST_RGX)).matcher(str.replaceAll("<(.*?)\\>", "").replaceAll("<(.*?)\\\n", "").replaceFirst("(.*?)\\>", "").replaceFirst("&.*? ", "").replaceAll("\\r\\n", "").replaceAll("\\n", "").replaceAll("\\r", "").replaceAll("\\s+", "").toLowerCase());
                matcher.find();
                if (this.host.maskMobileNo == null) {
                    this.host.maskMobileNo = matcher.group(0);
                    if (TextUtils.isEmpty(this.host.maskMobileNo)) {
                        return;
                    }
                    Matcher matcher2 = Pattern.compile("[x|\\d]{3,10}").matcher(this.host.maskMobileNo);
                    if (matcher2.find()) {
                        this.host.maskMobileNo = matcher2.group(0);
                    }
                }
            } catch (Exception e10) {
                LogUtility.e(PayFragment.TAG, "PayFragment Exception: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class OTPInterface {
        private final PayFragment host;

        public OTPInterface(PayFragment payFragment) {
            this.host = payFragment;
        }

        @JavascriptInterface
        public void otpFound(String str) {
            if (!TextUtils.isEmpty(str)) {
                Objects.requireNonNull(this.host);
                if (str.matches("^[0-9]{6,8}$")) {
                    this.host.lastOtp = str;
                    return;
                }
            }
            this.host.lastOtp = "";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class PaytmInterface {
        private final PayFragment host;

        public PaytmInterface(PayFragment payFragment) {
            this.host = payFragment;
        }

        @JavascriptInterface
        public String getRiskParamsFromAndroid() {
            return RiskExtendedInfoHolder.INSTANCE.getJSONRiskParamsForRedirection();
        }

        @JavascriptInterface
        public void getUpiConsentData() {
            final String deviceData = this.host.getDeviceData();
            this.host.mWebView.post(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.PaytmInterface.1
                @Override // java.lang.Runnable
                public void run() {
                    PaytmInterface.this.host.mWebView.evaluateJavascript("(function() { setUpiConsentData('" + deviceData + "'); } )();", null);
                }
            });
        }

        @JavascriptInterface
        public synchronized void processResponse(String str) {
            this.host.processInterfaceResponse(str);
        }

        @JavascriptInterface
        public void setMerchantCallBackUrl(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.host.merchantCallbackUrl = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class PaytmJavaScriptInterface {
        private final PayFragment host;

        public PaytmJavaScriptInterface(PayFragment payFragment) {
            this.host = payFragment;
        }

        @JavascriptInterface
        public void getUpiConsentData() {
            final String deviceData = this.host.getDeviceData();
            this.host.mWebView.post(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.PaytmJavaScriptInterface.1
                @Override // java.lang.Runnable
                public void run() {
                    PaytmJavaScriptInterface.this.host.mWebView.evaluateJavascript("(function() { setUpiConsentData('" + deviceData + "'); } )();", null);
                }
            });
        }

        @JavascriptInterface
        public synchronized void inVokeUpiFlow(String str) {
            try {
                if (this.host.mContext != null) {
                    PayFragment payFragment = this.host;
                    final String str2 = "javascript:window.upiIntent.setUpiIntentApps('" + payFragment.getUpiAppList(payFragment.mContext) + "')";
                    this.host.mWebView.post(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.PaytmJavaScriptInterface.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (PayFragment.isPayFragmentWebNavigationUrlAllowed(str2)) {
                                PaytmJavaScriptInterface.this.host.mWebView.loadUrl(str2);
                            }
                        }
                    });
                }
            } catch (Exception e10) {
                LogUtility.e(PayFragment.TAG, "PayFragment Exception: " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public synchronized void processResponse(String str) {
            this.host.processInterfaceResponse(str);
        }

        @JavascriptInterface
        public void setSecureUrl(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strTrim = jSONObject.optString("secureUrl", "").trim();
                if (TextUtils.isEmpty(strTrim)) {
                    strTrim = jSONObject.optString(CustomTabHandlerActivity.SECURE_URL, "").trim();
                }
                if (TextUtils.isEmpty(strTrim)) {
                    return;
                }
                PayFragment.this.openCustomTabHandlerActivity(strTrim);
            } catch (Exception e10) {
                LogUtility.d(PayFragment.TAG, "setSecureUrl parse error: " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public synchronized void upiAppClicked(String str, String str2) {
            try {
                if (this.host.mContext != null) {
                    this.host.mContext.getPackageManager();
                    Intent intent = new Intent("android.intent.action.VIEW");
                    if (!this.host.mResolveInfoMap.isEmpty()) {
                        ActivityInfo activityInfo = ((ResolveInfo) this.host.mResolveInfoMap.get(str)).activityInfo;
                        ComponentName componentName = new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name);
                        new Uri.Builder().scheme("upi").authority("pay");
                        intent.setData(Uri.parse(Uri.parse(str2).buildUpon().toString()));
                        intent.addCategory("android.intent.category.LAUNCHER");
                        intent.setComponent(componentName);
                        LogUtility.d(PayFragment.TAG, "App click package:" + str);
                        LogUtility.d(PayFragment.TAG, "App click deeplink:" + str2);
                        this.host.mActivity.startActivityForResult(intent, 105);
                    }
                }
            } catch (Exception e10) {
                LogUtility.e(PayFragment.TAG, "PayFragment Exception: " + e10.getMessage());
            }
        }
    }

    private void CheckPayCompleteGAEvent(String str, PaymentInstrument paymentInstrument) {
        if (!this.isPayCompleteEventSent) {
            PayUtility.sendPayCompleteGAEvent(str, paymentInstrument);
            this.isPayCompleteEventSent = true;
        }
        if (this.isPayCompleteUILoggerEventSent) {
            return;
        }
        UILoggerUtils.sendPayCompleteUILoggerEvent(this.mContext, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN, paymentInstrument, this.payType, str);
        this.isPayCompleteUILoggerEventSent = true;
    }

    private static void applyPayFragmentWebViewFileAccessLocks(WebSettings webSettings) {
        webSettings.setAllowFileAccess(false);
        webSettings.setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT < 30) {
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callCloseOrder() {
        if (DirectPaymentBL.getInstance().isLinkPaymentFlow()) {
            NativeSDKRepository.INSTANCE.getInstance().notifyServerAboutCloseOrder(this.mContext, new OnSuccessListener() { // from class: net.one97.paytm.nativesdk.transcation.SFMiYa
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.eszJ2B0a.lambda$callCloseOrder$0(obj);
                }
            });
        } else {
            NativeSDKRepository.INSTANCE.getInstance().notifyServerAboutCloseOrder(this.mContext, new OnSuccessListener() { // from class: net.one97.paytm.nativesdk.transcation.U080F
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.eszJ2B0a.lambda$callCloseOrder$1(obj);
                }
            });
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CLOSE_ORDER, "cancel_payment", "", "", "", "", MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType()));
    }

    private void closeAppInvoke(WebView webView, String str) {
        if (!this.isMWebAppInvoke) {
            processInterceptedUrl(str, webView, true);
        } else {
            stopLoading(webView);
            processInterceptedUrl(str, webView, true);
        }
    }

    private void dismissAlertDialog() {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onBackPressedCancelTransaction();
        }
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        aedbszp.MY3jR.aXYSYCVY(this.mContext.getApplicationContext()).zDWsfFRp(intent);
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dismissAlertDialogForLinkPostTxn, reason: merged with bridge method [inline-methods] */
    public void lambda$callCloseOrder$0(String str) {
        if (TextUtils.isEmpty(str) || !SDKUtility.isLinkPostScreenFlow(null)) {
            dismissAlertDialog();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(SDKConstants.RESPONSE, str);
        SDKUtility.openLinkPostPaymentActivity(this.mActivity, bundle);
    }

    private void finishSdk(String str) {
        String string;
        if (this.callbackSent) {
            return;
        }
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, PayFragment.class.getSimpleName() + SDKConstants.HE_FINISH_SDK, SDKConstants.EventType.LocalLog);
        this.callbackSent = true;
        sendHawkeyeEvent(str);
        final Bundle bundle = new Bundle();
        try {
            JSONObject jSONObject = new JSONObject(str);
            string = jSONObject.getString(SDKConstants.TXN_ID);
            if (jSONObject.has("STATUS")) {
                AssistMerchantDetails.getInstance().setEventInEventMap("transaction_status", jSONObject.getString("STATUS"));
            }
            if (jSONObject.has(SDKConstants.RESPMSG)) {
                AssistMerchantDetails.getInstance().setEventInEventMap(SDKConstants.TRANSACTION_RESPONSE_MSG, jSONObject.getString(SDKConstants.RESPMSG));
            }
        } catch (JSONException unused) {
            string = "";
        }
        AssistMerchantDetails.getInstance().setTransactionId(string);
        bundle.putString(SDKConstants.RESPONSE, str);
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
                return;
            }
            return;
        }
        if (DirectPaymentBL.getInstance().getBankOtpPageVertical() != null) {
            if (BankOTPPageRedirection.RU.equalsIgnoreCase(DirectPaymentBL.getInstance().getBankOtpPageVertical()) && (this.mContext instanceof PayActivityNew)) {
                DirectPaymentBL.getInstance().setBankOtpPageVertical(null);
                Intent intent = new Intent();
                intent.putExtra(SDKConstants.TRANSACTION_INFO_DATA, bundle);
                ((PayActivityNew) this.mContext).setResult(-1, intent);
                ((PayActivityNew) this.mContext).finish();
                return;
            }
            return;
        }
        if (PaytmSDK.getCallbackListener() == null || SDKUtility.isLinkPostScreenFlow(bundle)) {
            if (SDKUtility.isLinkPostScreenFlow(bundle)) {
                SDKUtility.openLinkPostPaymentActivity(getActivity(), bundle);
                return;
            }
            return;
        }
        if (!DeviceInfoUtils.isPaytmApp(this.mContext)) {
            PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
            PayUtility.killBroadcast(this.mActivity);
            return;
        }
        if (PayUtility.isTxnStatusFlow(this.mContext)) {
            PayUtility.openTxnSummaryActivity(this.mContext);
            return;
        }
        if (MerchantBL.getMerchantInstance().isAppInvoke()) {
            PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
        } else if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
            SDKUtility.callbackHawkeyeEvent(PayFragment.class.getSimpleName());
            FragmentActivity activity = getActivity();
            Objects.requireNonNull(activity);
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.14
                @Override // java.lang.Runnable
                public void run() {
                    PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
                }
            });
        } else {
            SDKUtility.callbackHawkeyeEvent(PayFragment.class.getSimpleName());
            PaytmSDK.getCallbackListener().onTransactionResponse(null);
        }
        PayUtility.killBroadcast(this.mActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDeviceData() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("custId", DirectPaymentBL.getInstance().getCustomerId());
            jSONObject.put(SDKConstants.SEQUENCE_NUMBER, getUpiSequenceNo());
            jSONObject.put("deviceId", p497q7.LNd998w.rrOpSI(this.mContext));
            jSONObject.put("originChannel", "PAYTM");
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    private byte[] getPostData() throws UnsupportedEncodingException {
        if (this.bankFormItem.getContent() == null) {
            return null;
        }
        Map map = (Map) this.bankFormItem.getContent();
        StringBuilder sb2 = new StringBuilder();
        int size = map.size();
        int i10 = 0;
        for (String str : map.keySet()) {
            if (map.get(str) != null) {
                sb2.append(URLEncoder.encode(str, "UTF-8") + p497q7.SFMiYa.EQUAL_TO + URLEncoder.encode((String) map.get(str), "UTF-8"));
                if (i10 < size - 1) {
                    sb2.append("&");
                }
                i10++;
            }
        }
        if (MerchantBL.getMerchantInstance().isAppInvoke()) {
            sb2.append("&appCallbackUrl=true");
        }
        return sb2.toString().getBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getUpiAppList(Context context) {
        String[] strArr = {""};
        if (context != null) {
            try {
                Gson gson = new Gson();
                HashMap map = new HashMap();
                Uri.Builder builder = new Uri.Builder();
                builder.scheme("upi").authority("pay");
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(builder.toString()));
                PackageManager packageManager = context.getPackageManager();
                for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
                    map.put(resolveInfo.loadLabel(packageManager).toString(), resolveInfo.activityInfo.packageName);
                    this.mResolveInfoMap.put(resolveInfo.activityInfo.packageName, resolveInfo);
                }
                strArr[0] = gson.toJson(map);
                LogUtility.d(TAG, "Upi App List" + strArr[0]);
            } catch (Exception e10) {
                LogUtility.e(TAG, "PayFragment Exception: " + e10.getMessage());
            }
        }
        return strArr[0];
    }

    private void hideLoaderDialog() {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.15
            @Override // java.lang.Runnable
            public void run() {
                if (PayFragment.this.mView != null) {
                    PayFragment.this.mView.findViewById(R.id.dialog_web_progress_fragment_pay).setVisibility(8);
                }
            }
        });
    }

    private void hitTransactionStatusAPI() {
        Activity activity = this.mActivity;
        if (activity != null && !activity.isFinishing()) {
            this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.18
                @Override // java.lang.Runnable
                public void run() {
                    PayFragment.this.showLoaderDialog();
                }
            });
        }
        NativeSDKRepository.INSTANCE.getInstance().makeTransactionRequest(new NativeSDKRepository.Callback<ProcessTransactionInfo>() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.19
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError volleyError, ProcessTransactionInfo processTransactionInfo) {
                LogUtility.d("PayFragment", "Transaction Status Error Response");
                PayFragment.this.processTransactionStatusApiResponse(processTransactionInfo);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(ProcessTransactionInfo processTransactionInfo) {
                LogUtility.d("PayFragment", "Transaction Status Success");
                PayFragment.this.processTransactionStatusApiResponse(processTransactionInfo);
            }
        });
    }

    private void initWebView() {
        this.mWebView = (WebView) this.mView.findViewById(R.id.wv_payment);
        if (PayUtility.isTransparentWebivewPaymode(this.paymode).booleanValue()) {
            this.mView.findViewById(R.id.parentLayout).setVisibility(8);
        }
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        applyPayFragmentWebViewFileAccessLocks(settings);
        this.mWebView.addJavascriptInterface(new PaytmJavaScriptInterface(this), "HTMLOUT");
        this.mWebView.addJavascriptInterface(new PaytmInterface(this), "HtmlOut");
        this.mWebView.addJavascriptInterface(new OTPInterface(this), "OTPInterface");
        this.mWebView.addJavascriptInterface(new MyJavaScriptInterface(this), "HtmlViewer");
        this.mWebView.requestFocus(130);
        this.mPaytmAssist = AssistMerchantDetails.getInstance();
        PaymentInstrument paymentInstrument = this.paymentInstrument;
        PaytmAssist.Builder builder = (paymentInstrument == null || TextUtils.isEmpty(paymentInstrument.getMid())) ? new PaytmAssist.Builder(this.mActivity, MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()) : new PaytmAssist.Builder(this.mActivity, this.paymentInstrument.getMid(), this.paymentInstrument.getOrderId());
        builder.setViewId(Integer.valueOf(R.id.easypayBrowserFragment));
        builder.setServer("PRODUCTION");
        builder.setBaseUrl(GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL));
        builder.setClientID(GTMLoader.getString(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, ""));
        builder.setSecretKey(GTMLoader.getString(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, ""));
        builder.setWebView(this.mWebView);
        builder.setAssistEnabled(MerchantBL.getMerchantInstance().isPaytmAssistEnabled());
        builder.setNativeEnabled(false);
        String str = this.paymode;
        if (str == null || !str.equals(BaseViewModel.PaymentType.PPB)) {
            builder.setEnableLogging(true);
        } else {
            builder.setEnableLogging(false);
        }
        builder.setRiskEventLinkId(this.eventLinkId);
        builder.setUserId(DirectPaymentBL.getInstance().getCustomerId());
        builder.setCallBackListener(new AssistBuilderCallBack() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.1
            @Override // easypay.listeners.AssistBuilderCallBack
            public void onBuilderStartFailure(String str2, Exception exc) {
                SDKUtility.logCrashAndException(getClass().getSimpleName(), "MID from MerchantBL:" + MerchantBL.getMerchantInstance().getMid() + " and mid from payment instrument:" + (PayFragment.this.paymentInstrument != null ? PayFragment.this.paymentInstrument.getMid() : ""), exc);
            }
        });
        builder.setAssistGAEventsListener(new AssistGAEventsListener() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.2
            @Override // easypay.listeners.AssistGAEventsListener
            public void sendGaEvents(Map<String, Object> map) {
                map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
                map.put("event_label4", MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS);
                map.put("event_label7", MerchantBL.getMerchantInstance().getAmount());
                map.put("event_label8", MerchantBL.getMerchantInstance().getMid());
                map.put("event_label9", MerchantBL.getMerchantInstance().getOrderId());
                AssistLogs.printLog(map.toString(), this);
                AnalyticsEventUtils.sendGaEvents(map);
            }
        });
        builder.setPayType(!TextUtils.isEmpty(this.payType) ? this.payType : "");
        builder.setCardScheme(!TextUtils.isEmpty(this.cardType) ? this.cardType : "");
        builder.setBankName(!TextUtils.isEmpty(this.bankCode) ? this.bankCode : "");
        AssistDarkModeSync.applyFromPaytmSdk();
        builder.build();
        PaytmAssist.startAssist();
        AssistMerchantDetails.getInstance().setEventInEventMap("transaction_status", "Initiated");
        if (this.isRedirectionFromNative) {
            AssistMerchantDetails.getInstance().setEventInEventMap(SDKConstants.KEY_IS_REDIRECTION_FROM_NATIVE, Boolean.TRUE);
        }
        if (TextUtils.isEmpty(this.cardType)) {
            this.cardType = "";
        }
        if (!TextUtils.isEmpty(this.bankCode) && !TextUtils.isEmpty(this.payType)) {
            PaytmAssist.setBankInfo(this.bankCode, this.payType, this.cardType);
        }
        String callbackUrl = MerchantBL.getMerchantInstance().getCallbackUrl();
        this.merchantCallbackUrl = callbackUrl;
        if (!TextUtils.isEmpty(callbackUrl)) {
            this.merchantCallbackUrl = this.merchantCallbackUrl.toLowerCase();
        }
        this.isMWebAppInvoke = MerchantBL.getMerchantInstance().ismWebAppInvoke();
        this.mWebView.setWebViewClient(new AssistUrlGuardWebViewClient(PaytmAssist.getWebViewClientInstance()));
        this.mWebView.setWebChromeClient(new WebChromeClient());
        PaytmAssist.getWebViewClientInstance().addAssistWebClientListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPayFragmentWebNavigationUrlAllowed(String str) {
        Uri uri;
        String scheme;
        String host;
        if (TextUtils.isEmpty(str) || (scheme = (uri = Uri.parse(str.trim())).getScheme()) == null) {
            return false;
        }
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        if ("javascript".equals(lowerCase)) {
            return true;
        }
        if (PAY_FRAGMENT_DISALLOWED_URL_SCHEMES.contains(lowerCase)) {
            return false;
        }
        if ("about".equals(lowerCase) && "blank".equalsIgnoreCase(uri.getSchemeSpecificPart())) {
            return true;
        }
        return ((!"https".equals(lowerCase) && !"http".equals(lowerCase)) || (host = uri.getHost()) == null || host.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callCloseOrder$1(Object obj) {
        dismissAlertDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openCustomTabHandlerActivity(String str) {
        try {
            Intent intent = new Intent(this.mContext, (Class<?>) CustomTabHandlerActivity.class);
            intent.putExtra(CustomTabHandlerActivity.SECURE_URL, str);
            Activity activity = this.mActivity;
            intent.putExtra(CustomTabHandlerActivity.EXTRA_CALLING_ACTIVITY, activity != null ? activity.getClass().getSimpleName() : "PayFragment");
            startActivityForResult(intent, 106);
        } catch (Exception e10) {
            LogUtility.d(TAG, "Unable to open custom tab" + e10.toString());
        }
    }

    private void postPgdata() {
        BankFormItem bankFormItem = this.bankFormItem;
        if (bankFormItem == null || bankFormItem.getActionUrl() == null) {
            return;
        }
        try {
            final byte[] postData = getPostData();
            Activity activity = this.mActivity;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (PayFragment.isPayFragmentWebNavigationUrlAllowed(PayFragment.this.bankFormItem.getActionUrl())) {
                            PayFragment.this.mWebView.postUrl(PayFragment.this.bankFormItem.getActionUrl(), postData);
                        }
                    } catch (Exception e10) {
                        LogUtility.d(PayFragment.TAG, e10.getMessage());
                    }
                }
            });
        } catch (UnsupportedEncodingException e10) {
            LogUtility.d(TAG, e10.getMessage());
        } catch (Exception e11) {
            LogUtility.d(TAG, e11.getMessage());
        }
    }

    private void postShowAdvancePaytmEmiStatus() {
        if (this.showAdvancePaytmEmiStatusUrl == null || this.txnInfoAdvancePaytmEmi == null) {
            return;
        }
        try {
            final byte[] advanceEmiPostData = getAdvanceEmiPostData();
            Activity activity = this.mActivity;
            if (activity != null && !activity.isFinishing()) {
                this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.12
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            PayFragment.this.mView.findViewById(R.id.parentLayout).setVisibility(0);
                            if (PayFragment.isPayFragmentWebNavigationUrlAllowed(PayFragment.this.showAdvancePaytmEmiStatusUrl)) {
                                PayFragment.this.mWebView.postUrl(PayFragment.this.showAdvancePaytmEmiStatusUrl, advanceEmiPostData);
                            }
                        } catch (Exception e10) {
                            LogUtility.d(PayFragment.TAG, e10.getMessage());
                        }
                    }
                });
            }
        } catch (Exception e10) {
            LogUtility.d(TAG, e10.getMessage());
        }
        Toast.makeText(this.mContext, "postShowAdvancePaytmEmiStatus", 0).show();
    }

    private void processInterceptedUrl(String str, final WebView webView, boolean z10) {
        try {
            if (this.transactionProcessed.get()) {
                return;
            }
            this.transactionProcessed.set(true);
            LogUtility.d("PayFragment", "Dynamic callBackURL intercepted - before finishing");
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("retryAllowed");
            final String queryParameter2 = uri.getQueryParameter("errorMessage");
            Activity activity = this.mActivity;
            if (activity != null && !activity.isFinishing()) {
                this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.16
                    @Override // java.lang.Runnable
                    public void run() {
                        PayFragment.this.showLoaderDialog();
                    }
                });
            }
            LogUtility.d("PayFragment", "Retry Allowed:" + queryParameter);
            if (TextUtils.isEmpty(queryParameter) || !Boolean.valueOf(queryParameter).booleanValue()) {
                if (!z10) {
                    this.transactionProcessed.set(false);
                    return;
                }
                this.isRetryEnabled = false;
                LogUtility.d("PayFragment", "CallBackUrl intercepted - Hitting Api Call");
                hitTransactionStatusAPI();
                return;
            }
            this.isRetryEnabled = true;
            hideLoaderDialog();
            Activity activity2 = this.mActivity;
            if (activity2 == null || activity2.isFinishing()) {
                return;
            }
            this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.17
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        webView.stopLoading();
                        if (PayFragment.this.paymentInstrument != null) {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.NATIVESDK_PAY_CLICKED_ERROR, PayUtility.filterUpiPayMethod(PayFragment.this.paymentInstrument.getGaPaymentMethod()), queryParameter2, PayFragment.this.paymentInstrument.getGaFlowType(), "", "", "", UpiUtils.getUpiSubPaymentType(PayFragment.this.paymentInstrument.getGaPaymentMethod())));
                        }
                        PayFragment.this.payFragmentInteractor.backToCashierPage(PayFragment.this, queryParameter2, true);
                    } catch (Exception e10) {
                        LogUtility.d("PayFragment", "Unable to stop webview" + e10.toString());
                    }
                }
            });
        } catch (Exception unused) {
            stopLoading(webView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processTransactionStatusApiResponse(ProcessTransactionInfo processTransactionInfo) {
        LogUtility.d("PayFragment", "Dynamic callBackURL finished and Txn Status API response received");
        processTxnStatusResponse(processTransactionInfo);
    }

    private void processTxnStatusResponse(ProcessTransactionInfo processTransactionInfo) {
        LogUtility.d("PayFragment", "Sending response back" + new Gson().toJson(processTransactionInfo));
        if (this.isRetryEnabled) {
            return;
        }
        String str = "";
        if (processTransactionInfo == null || processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getTxnInfo() == null) {
            CheckPayCompleteGAEvent("", this.paymentInstrument);
            finishSdk(null);
            return;
        }
        String json = new Gson().toJson(processTransactionInfo.getBody().getTxnInfo());
        try {
            JSONObject jSONObject = new JSONObject(json);
            String string = jSONObject.getString(SDKConstants.TXN_ID);
            jSONObject.getString("STATUS");
            if (jSONObject.has("STATUS")) {
                String string2 = jSONObject.getString("STATUS");
                if (string2.equals("TXN_SUCCESS")) {
                    putLastUsedPaymodeInPref();
                }
                AssistMerchantDetails.getInstance().setEventInEventMap("transaction_status", string2);
            }
            if (jSONObject.has(SDKConstants.RESPMSG)) {
                AssistMerchantDetails.getInstance().setEventInEventMap(SDKConstants.TRANSACTION_RESPONSE_MSG, jSONObject.getString(SDKConstants.RESPMSG));
            }
            CheckPayCompleteGAEvent(jSONObject.optString(SDKConstants.GA_RESPCODE), this.paymentInstrument);
            str = string;
        } catch (JSONException unused) {
            CheckPayCompleteGAEvent("", this.paymentInstrument);
        }
        AssistMerchantDetails.getInstance().setTransactionId(str);
        finishSdk(json);
    }

    private void putLastUsedPaymodeInPref() {
        LastUsedPaymodeHelper.INSTANCE.putLastUsedPaymodeInPref(this.paymode, null, this.paymentInstrument);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeWebViewJavascriptInterfaces() {
        WebView webView = this.mWebView;
        if (webView == null) {
            return;
        }
        webView.removeJavascriptInterface("HTMLOUT");
        this.mWebView.removeJavascriptInterface("HtmlOut");
        this.mWebView.removeJavascriptInterface("OTPInterface");
        this.mWebView.removeJavascriptInterface("HtmlViewer");
    }

    private void sendHawkeyeEvent(String str) {
        PaymentInstrument paymentInstrument = this.paymentInstrument;
        if (paymentInstrument == null || paymentInstrument.getOneClickInfo() == null || this.oneClickResponse == null) {
            return;
        }
        int iOptInt = 0;
        boolean zEqualsIgnoreCase = true;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                zEqualsIgnoreCase = "SUCCESS".equalsIgnoreCase(jSONObject.optString("STATUS"));
                iOptInt = jSONObject.optInt(SDKConstants.GA_RESPCODE, 0);
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
        int i10 = iOptInt;
        long transactionStartTime = this.paymentInstrument.getTransactionStartTime();
        if (!zEqualsIgnoreCase) {
            HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(System.currentTimeMillis() - transactionStartTime), i10, "Failure", SDKConstants.EventType.LocalLog);
            return;
        }
        OneClickResponse oneClickResponse = this.oneClickResponse;
        if (oneClickResponse != null) {
            if (oneClickResponse.getStatusCode() == 101) {
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(System.currentTimeMillis() - transactionStartTime), 200, SDKConstants.ENROLLMENT, SDKConstants.EventType.LocalLog);
            } else {
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(System.currentTimeMillis() - transactionStartTime), 200, SDKConstants.REPEAT, SDKConstants.EventType.LocalLog);
            }
        }
    }

    private void sendTxnEvent(boolean z10) {
        String str;
        if (this.paymentInstrument.getGaPaymentMethod().equalsIgnoreCase(SDKConstants.GA_KEY_UPI_COllECT)) {
            if (z10) {
                str = this.paymentInstrument.getPayerCmid() != null ? SDKConstants.GA_KEY_UPI_NUMBER_TXN_SUCCESS : SDKConstants.GA_KEY_VPA_TXN_SUCCESS;
            } else {
                str = this.paymentInstrument.getPayerCmid() != null ? SDKConstants.GA_KEY_UPI_NUMBER_TXN_FAILURE : SDKConstants.GA_KEY_VPA_TXN_FAILURE;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_EVENT_CATEGORY_UPI_COLLECT, str, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), "android", MerchantBL.getMerchantInstance().isOffus()));
            return;
        }
        if (this.paymentInstrument.getGaPaymentMethod().equalsIgnoreCase(SDKConstants.GA_KEY_BALANCE) && this.paymentInstrument.isTwoFaRequired()) {
            if (z10) {
                PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_PAYMENT_SUCCESSFUL);
            } else {
                PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_PAYMENT_FAILURE);
            }
        }
    }

    private void setTransactionDetail() {
        if (this.mContext != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("mid", MerchantBL.getMerchantInstance().getMid());
                jSONObject.putOpt("orderId", MerchantBL.getMerchantInstance().getOrderId());
                jSONObject.putOpt("txnToken", MerchantBL.getMerchantInstance().getToken());
                final String str = "javascript:window.biometric.setTransactionDetails('" + jSONObject + "')";
                this.mWebView.post(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.3
                    @Override // java.lang.Runnable
                    public void run() {
                        PayFragment.this.mWebView.loadUrl(str);
                    }
                });
            } catch (JSONException e10) {
                LogUtility.e(TAG, e10.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLoaderDialog() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.mView.findViewById(R.id.ltv_loading);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
        View viewFindViewById = this.mView.findViewById(R.id.dialog_web_progress_fragment_pay);
        PgWebProgressTheme.apply(viewFindViewById);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    private void stopLoading(final WebView webView) {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    webView.stopLoading();
                } catch (Exception e10) {
                    LogUtility.d("PayFragment", "Unable to stop webview" + e10.toString());
                }
            }
        });
    }

    private String stringDefaultValue(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcPageFinish(WebView webView, String str) {
        try {
            if (!this.mActivity.isFinishing() && !this.isRetryEnabled) {
                boolean z10 = !TextUtils.isEmpty(this.merchantCallbackUrl) && str.contains(this.merchantCallbackUrl);
                if (!this.mIsShowedOnce && !z10) {
                    hideLoaderDialog();
                }
                this.mIsShowedOnce = true;
                if (!this.paymode.equals(BaseViewModel.PaymentType.PPB)) {
                    PayFragmentInteractor payFragmentInteractor = this.payFragmentInteractor;
                    if (payFragmentInteractor instanceof BankOfferTransactionActivity) {
                        payFragmentInteractor.onWebPageFinish();
                    } else {
                        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.6
                            @Override // java.lang.Runnable
                            public void run() {
                                if (PayFragment.this.payFragmentInteractor != null) {
                                    PayFragment.this.payFragmentInteractor.onWebPageFinish();
                                }
                            }
                        }, 200L);
                    }
                }
                View view = this.mView;
                int i10 = R.id.parentLayout;
                if (view.findViewById(i10).getVisibility() == 4) {
                    this.mView.findViewById(i10).setVisibility(0);
                    this.mView.findViewById(i10).startAnimation(AnimationUtils.loadAnimation(this.mContext, R.anim.slide_in_right));
                    PayFragmentInteractor payFragmentInteractor2 = this.payFragmentInteractor;
                    if (payFragmentInteractor2 != null) {
                        payFragmentInteractor2.addPageVisibleGAEvent();
                    }
                }
                if (str != null && ((str.contains(SDKConstants.PG_STATIC_CALLBACK) || (str.contains(this.merchantCallbackUrl) && SDKUtility.isAppInvokeRedirectionflow())) && isPayFragmentWebNavigationUrlAllowed(JAVA_SCRIPT))) {
                    webView.loadUrl(JAVA_SCRIPT);
                }
                if ("Net banking".equals(this.paymode)) {
                    this.isNbPageLoaded = true;
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_LOGIN, SDKConstants.GA_NB_BANK_PAGE_LOADED, DirectPaymentBL.getInstance().getBankName()));
                }
            }
        } catch (Exception e10) {
            LogUtility.d(TAG, e10.toString());
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcPageStart(WebView webView, String str, Bitmap bitmap) {
        try {
            if (this.mActivity.isFinishing()) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.mAllUrls);
            sb2.append(this.mAllUrls.length() > 0 ? "|" : "");
            sb2.append(str);
            this.mAllUrls = sb2.toString();
            if (this.isRetryEnabled) {
                return;
            }
            LogUtility.d(RkpDetection.RKP_TAG, str);
            if (str != null) {
                if (!str.toLowerCase().contains("http://trans-") && !str.toLowerCase().contains(GTMLoader.getString(SDKConstants.PG_SHOP_SUMMARY_CALL_BACK))) {
                    if (TextUtils.isEmpty(this.merchantCallbackUrl) || !str.toLowerCase().contains(this.merchantCallbackUrl.toLowerCase()) || str.contains(SDKConstants.PG_STATIC_CALLBACK)) {
                        return;
                    }
                    closeAppInvoke(webView, str);
                    return;
                }
                webView.stopLoading();
                if (PaytmSDK.getCallbackListener() != null) {
                    SDKUtility.callbackHawkeyeEvent(PayFragment.class.getSimpleName());
                    PaytmSDK.getCallbackListener().onTransactionResponse(null);
                }
                AssistMerchantDetails.getInstance().setEventInEventMap("transaction_status", "TRANS_URL");
                CheckPayCompleteGAEvent("", this.paymentInstrument);
                Intent intent = new Intent("kill");
                intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
                aedbszp.MY3jR.aXYSYCVY(this.mContext.getApplicationContext()).zDWsfFRp(intent);
            }
        } catch (Exception e10) {
            LogUtility.d(TAG, e10.toString());
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.cancel();
    }

    @Override // easypay.listeners.WebClientListener
    public void WcshouldInterceptRequest(final WebView webView, String str) {
        Activity activity;
        AssistMerchantDetails assistMerchantDetails;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty("js/hideloader.js") && str.contains("js/hideloader.js")) {
            hideLoaderDialog();
            return;
        }
        if (str.toLowerCase().contains(p497q7.SFMiYa.PG_CALL_BACK_RISK)) {
            processInterceptedUrl(str, webView, false);
            return;
        }
        if (str.toLowerCase().contains("https://cart-staging.paytm.com/dev2/payment/status")) {
            processInterceptedUrl(str, webView, false);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.contains("http://trans-")) {
            Activity activity2 = this.mActivity;
            if (activity2 == null || activity2.isFinishing()) {
                return;
            }
            this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        webView.stopLoading();
                    } catch (Exception e10) {
                        LogUtility.d("PayFragment", "Unable to stop webview" + e10.toString());
                    }
                }
            });
            return;
        }
        if (!TextUtils.isEmpty(this.merchantCallbackUrl) && str.toLowerCase().contains(this.merchantCallbackUrl.toLowerCase()) && !str.contains(SDKConstants.PG_STATIC_CALLBACK)) {
            closeAppInvoke(webView, str);
            return;
        }
        if (str.contains(SDKConstants.LOADING_URL) && (assistMerchantDetails = this.mPaytmAssist) != null && assistMerchantDetails.getFragment() != null) {
            this.mPaytmAssist.getFragment().removeAssist();
        } else {
            if (!str.startsWith(SDKConstants.DEEP_LINK_UPI_QUERY) || (activity = this.mActivity) == null || activity.isFinishing()) {
                return;
            }
            this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        webView.stopLoading();
                    } catch (Exception e10) {
                        LogUtility.d("PayFragment", "Unable to stop webview" + e10.toString());
                    }
                }
            });
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    @Override // easypay.listeners.WebClientListener
    public boolean WcshouldOverrideUrlLoading(WebView webView, Object obj) {
        try {
            return this.mActivity.isFinishing();
        } catch (Exception e10) {
            LogUtility.d(TAG, e10.toString());
            return false;
        }
    }

    public byte[] getAdvanceEmiPostData() throws UnsupportedEncodingException {
        Map map = (Map) this.txnInfoAdvancePaytmEmi;
        StringBuilder sb2 = new StringBuilder();
        int size = map.size();
        int i10 = 0;
        for (String str : map.keySet()) {
            if (map.get(str) != null) {
                sb2.append(URLEncoder.encode(str, "UTF-8") + p497q7.SFMiYa.EQUAL_TO + URLEncoder.encode((String) map.get(str), "UTF-8"));
                if (i10 < size - 1) {
                    sb2.append("&");
                }
                i10++;
            }
        }
        if (MerchantBL.getMerchantInstance().isAppInvoke()) {
            sb2.append("&appCallbackUrl=true");
        }
        return sb2.toString().getBytes();
    }

    public String getUpiSequenceNo() {
        String strReplace = UUID.randomUUID().toString().replace(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "");
        int length = strReplace.length();
        if (length >= 32) {
            strReplace = strReplace.substring(0, 32);
        } else {
            int i10 = 32 - length;
            for (int i11 = 1; i11 <= i10; i11++) {
                strReplace = strReplace + (i11 + 97);
            }
        }
        return "PTM" + strReplace;
    }

    public void loadPG() {
        PayFragmentInteractor payFragmentInteractor;
        if (!NetworkUrlUtils.isNetworkAvailable(this.mContext) && (payFragmentInteractor = this.payFragmentInteractor) != null) {
            if (payFragmentInteractor instanceof BankOfferTransactionActivity) {
                payFragmentInteractor.backToCashierPage(this, "", true);
                return;
            } else {
                DialogUtility.showNoInternetDialog(this.mContext, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.10
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i10) {
                        if (PayFragment.this.payFragmentInteractor != null) {
                            PayFragment.this.payFragmentInteractor.backToCashierPage(PayFragment.this, "", false);
                        }
                    }
                });
                return;
            }
        }
        if (this.isAdvanceEmiFlow && this.showAdvancePaytmEmiStatusUrl != null) {
            postShowAdvancePaytmEmiStatus();
            return;
        }
        if (this.isNewFlow && this.bankFormItem != null) {
            postPgdata();
            return;
        }
        PaymentInstrument paymentInstrument = this.paymentInstrument;
        if (paymentInstrument != null) {
            postPgdata(paymentInstrument);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (this.isWebViewNotInflated) {
            return;
        }
        hideLoaderDialog();
        initWebView();
        loadPG();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 != 105) {
            if (i10 == 106) {
                setTransactionDetail();
                return;
            }
            return;
        }
        String str = this.callBackJs + i11 + ");";
        this.callBackJs = str;
        if (isPayFragmentWebNavigationUrlAllowed(str)) {
            this.mWebView.loadUrl(this.callBackJs);
        }
        this.mWebView.loadUrl(this.callBackJs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
        Activity activity = (Activity) context;
        this.mActivity = activity;
        if (activity instanceof PayFragmentInteractor) {
            this.payFragmentInteractor = (PayFragmentInteractor) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        if (bundle != null) {
            this.paymentInstrument = (PaymentInstrument) bundle.getSerializable("Recharge_Payment_info");
            this.paymode = bundle.getString(SDKConstants.KEY_PAYMODE);
            this.coftConsent = bundle.getString(PayUtility.COFT_CONSENT);
            this.isAdvanceEmiFlow = bundle.getBoolean(SDKConstants.KEY_ISPAYTMEMIADVANCEFLOW, false);
            this.showAdvancePaytmEmiStatusUrl = bundle.getString(SDKConstants.KEY_PAYTM_EMI_SHOW_ADVANCE_EMI_STATUS_URL, null);
            this.txnInfoAdvancePaytmEmi = bundle.getSerializable(SDKConstants.KEY_ADVANCE_PAYTM_EMI_TRANSACTION_INFO);
        }
        PaymentInstrument paymentInstrument = this.paymentInstrument;
        if (paymentInstrument != null) {
            this.bankCode = paymentInstrument.getBankCode();
            this.payType = this.paymentInstrument.getPayType();
            this.cardType = this.paymentInstrument.getCardType();
        } else if (bundle != null) {
            this.bankCode = stringDefaultValue(bundle.getString("BANK_CODE"), "");
            this.payType = stringDefaultValue(bundle.getString(SDKConstants.PAY_TYPE), "");
            this.cardType = stringDefaultValue(bundle.getString("cardType"), "");
        }
        this.eventLinkId = bundle != null ? stringDefaultValue(bundle.getString(SDKConstants.EVENT_LINK_ID), "") : "";
        if (bundle != null && bundle.getSerializable(SDKConstants.EXTRA_BANK_FORM_ITEM) != null) {
            this.bankFormItem = (BankFormItem) bundle.getSerializable(SDKConstants.EXTRA_BANK_FORM_ITEM);
        }
        if (bundle != null) {
            this.isNewFlow = bundle.getBoolean(SDKConstants.EXTRA_NEW_FLOW, false);
            this.isRedirectionFromNative = bundle.getBoolean(SDKConstants.KEY_IS_REDIRECTION_FROM_NATIVE, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            this.mView = layoutInflater.inflate(R.layout.fragment_pay_layout, viewGroup, false);
        } catch (Exception e10) {
            SDKUtility.logCrashAndException(getClass().getSimpleName(), "PayFragment#onCreateView", e10);
            this.isWebViewNotInflated = true;
            PayFragmentInteractor payFragmentInteractor = this.payFragmentInteractor;
            if (payFragmentInteractor != null) {
                payFragmentInteractor.backToCashierPage(this, getString(R.string.pg_webview_unavailable), true);
            }
        }
        if (DirectPaymentBL.getInstance().getCommonReviewViewListener() != null) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "screen_loaded", "bank_page", "", "", SDKConstants.GA_NATIVE_PLUS, "", "", "Y", "", DirectPaymentBL.getInstance().isPaytmIntentSupported() ? SDKConstants.GA_YES : SDKConstants.GA_NO));
        } else {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "screen_loaded", "bank_page", "", "", SDKConstants.GA_NATIVE_PLUS, "", "", "N", "", DirectPaymentBL.getInstance().isPaytmIntentSupported() ? SDKConstants.GA_YES : SDKConstants.GA_NO));
        }
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, PayFragment.class.getSimpleName() + SDKConstants.HE_LOADED, SDKConstants.EventType.LocalLog);
        return this.mView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        removeWebViewJavascriptInterfaces();
        if (PaytmAssist.getWebViewClientInstance() != null) {
            PaytmAssist.getWebViewClientInstance().removeAssistWebClientListener(this);
        }
        PaytmAssist.removeAssist();
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, PayFragment.class.getSimpleName() + SDKConstants.HE_DESTROYED, SDKConstants.EventType.LocalLog);
        this.payFragmentInteractor = null;
        this.mAlertDialog = null;
        this.paymentInstrument = null;
        super.onDestroy();
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        if (PaytmSDK.getCallbackListener() != null) {
            SDKUtility.callbackHawkeyeEvent(PayFragment.class.getSimpleName());
            PaytmSDK.getCallbackListener().onTransactionResponse(null);
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        LogUtility.d("PayFragment", "Inside onReceivedError:ErrorCode:" + i10 + "\tDescription:" + str + ":\tFailing url:" + str2);
    }

    @Override // com.android.volley.Response.Listener
    public void onResponse(Object obj) {
        if (PaytmSDK.getCallbackListener() != null) {
            SDKUtility.callbackHawkeyeEvent(PayFragment.class.getSimpleName());
            PaytmSDK.getCallbackListener().onTransactionResponse(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Activity activity = this.mActivity;
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).hideKeyboard();
        }
    }

    public void onUserLeaveHint() {
        if (!"Net banking".equals(this.paymode) || this.isNbPageLoaded) {
            return;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_HOME_CLICKED, DirectPaymentBL.getInstance().getBankName()));
    }

    public void processInterfaceResponse(String str) {
        LogUtility.d(TAG, str);
        try {
            TransactionResponse transactionResponse = (TransactionResponse) new Gson().fromJson(str, TransactionResponse.class);
            boolean z10 = (transactionResponse == null || transactionResponse.getStatus() == null || !transactionResponse.getStatus().equalsIgnoreCase("TXN_SUCCESS")) ? false : true;
            sendTxnEvent(z10);
            boolean zIsWalletForReactivation = PaymentModeUtils.isWalletForReactivation(DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey()));
            if (z10) {
                putLastUsedPaymodeInPref();
                UILoggerUtils.sendPayCompleteUILoggerEvent(this.mContext, "Success", this.paymentInstrument, this.payType, transactionResponse.getRespCode());
                this.isPayCompleteUILoggerEventSent = true;
                if (zIsWalletForReactivation) {
                    if (DirectPaymentBL.getInstance().isWalletChecked()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_TNX_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, this.paymode, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                    } else if (DirectPaymentBL.getInstance().isWalletReactivationFailed()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_2ND_INS_TNX_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, this.paymode, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                    }
                }
            } else {
                UILoggerUtils.sendPayCompleteUILoggerEvent(this.mContext, "Failed", this.paymentInstrument, this.payType, transactionResponse.getRespCode());
                this.isPayCompleteUILoggerEventSent = true;
                if (zIsWalletForReactivation && DirectPaymentBL.getInstance().isWalletReactivationFailed()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_2ND_INS_TNX_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, this.paymode, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                }
            }
            if (transactionResponse == null || transactionResponse.getRetryAllowed() == null || !transactionResponse.getRetryAllowed().booleanValue() || TextUtils.isEmpty(transactionResponse.getErrorMessage())) {
                CheckPayCompleteGAEvent(transactionResponse != null ? transactionResponse.getRespCode() : "", this.paymentInstrument);
                finishSdk(str);
                return;
            }
            HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, PayFragment.class.getSimpleName() + SDKConstants.HE_RETRY_PROCESS_RESPONSE, SDKConstants.EventType.LocalError);
            if (transactionResponse.getInternalErrorCodeId() == null || !GTMLoader.getString(SDKConstants.GTM_INTERNAL_ERROR_CODE_ID, "").contains(transactionResponse.getInternalErrorCodeId())) {
                this.payFragmentInteractor.backToCashierPage(this, transactionResponse.getErrorMessage(), true);
            } else {
                this.payFragmentInteractor.backToCashierPage(this, transactionResponse.getInternalErrorCodeId(), true);
            }
        } catch (Exception unused) {
            CheckPayCompleteGAEvent("", this.paymentInstrument);
            finishSdk(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AssistUrlGuardWebViewClient extends WebViewClient {
        private final WebViewClient assist;

        public AssistUrlGuardWebViewClient(WebViewClient webViewClient) {
            this.assist = webViewClient;
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.doUpdateVisitedHistory(webView, str, z10);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onFormResubmission(webView, message, message2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onLoadResource(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView webView, String str) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onPageCommitVisible(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onPageFinished(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onPageStarted(webView, str, bitmap);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onReceivedError(webView, i10, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f10, float f11) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onScaleChanged(webView, f10, f11);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onTooManyRedirects(WebView webView, Message message, Message message2) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onTooManyRedirects(webView, message, message2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onUnhandledKeyEvent(webView, keyEvent);
            }
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                return webViewClient.shouldInterceptRequest(webView, str);
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                return webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!PayFragment.isPayFragmentWebNavigationUrlAllowed(str)) {
                return true;
            }
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                return webViewClient.shouldOverrideUrlLoading(webView, str);
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                return webViewClient.shouldInterceptRequest(webView, webResourceRequest);
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (!PayFragment.isPayFragmentWebNavigationUrlAllowed(webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null)) {
                return true;
            }
            WebViewClient webViewClient = this.assist;
            if (webViewClient != null) {
                return webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    public void onBackPressed() {
        String str;
        if (this.isWebViewNotInflated) {
            return;
        }
        DirectPaymentBL.getInstance().setBackPressedOnPGPage(true);
        if ("Net banking".equals(this.paymode)) {
            if (this.isNbPageLoaded) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_LOGIN, vCeOCsg.aBcRK, DirectPaymentBL.getInstance().getBankName()));
            } else {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_BACK_CLICKED, DirectPaymentBL.getInstance().getBankName()));
            }
        }
        PaymentInstrument paymentInstrument = this.paymentInstrument;
        if (paymentInstrument == null || paymentInstrument.getGaPaymentMethod() == null) {
            str = "";
        } else if (this.paymentInstrument.getGaPaymentMethod().equalsIgnoreCase(SDKConstants.GA_KEY_NETBANKING)) {
            str = SDKConstants.UPI_NET_BANKING;
        } else if (this.paymentInstrument.getGaPaymentMethod().equalsIgnoreCase("Credit Card") || this.paymentInstrument.getGaPaymentMethod().equalsIgnoreCase("Debit Card")) {
            str = SDKConstants.GA_NATIVE_OTP;
        } else if (this.paymentInstrument.getGaPaymentMethod().equalsIgnoreCase(SDKConstants.GA_KEY_UPI_COllECT)) {
            str = "upi_collect";
        } else if (this.paymentInstrument.getGaPaymentMethod().equalsIgnoreCase("Payments Bank")) {
            str = "ppbl";
        } else if (this.paymentInstrument.getGaPaymentMethod().equalsIgnoreCase(SDKConstants.GA_KEY_BANK_MANDATE)) {
            str = SDKConstants.BANK_MANDATE;
        } else {
            str = "";
        }
        PayUtility.sendBackButtonClickedEvent(true, str);
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().onBackPressedCancelTransaction();
                return;
            }
            return;
        }
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.dialog_back_press, (ViewGroup) null, false);
        this.mAlertDialog = new AlertDialog.Builder(this.mContext).setView(viewInflate).create();
        viewInflate.findViewById(R.id.tv_yes).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DirectPaymentBL.getInstance().getBankOtpPageVertical() == null) {
                    PayFragment.this.callCloseOrder();
                } else if (BankOTPPageRedirection.RU.equalsIgnoreCase(DirectPaymentBL.getInstance().getBankOtpPageVertical()) && (PayFragment.this.mContext instanceof PayActivityNew)) {
                    DirectPaymentBL.getInstance().setBankOtpPageVertical(null);
                    Intent intent = new Intent();
                    intent.putExtra(SDKConstants.BACKPRESS_CANCEL, true);
                    ((PayActivityNew) PayFragment.this.mContext).setResult(-1, intent);
                    ((PayActivityNew) PayFragment.this.mContext).finish();
                }
                if ("Net banking".equals(PayFragment.this.paymode)) {
                    if (PayFragment.this.isNbPageLoaded) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_LOGIN, SDKConstants.GA_NB_BANK_PAGE_LOADED_BACK_CLICKED_CONFIRMED, DirectPaymentBL.getInstance().getBankName()));
                    } else {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_BACK_CLICKED_CONFIRMED, DirectPaymentBL.getInstance().getBankName()));
                    }
                }
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, PayFragment.class.getSimpleName() + SDKConstants.HE_BACK_PRESSED_OK, SDKConstants.EventType.LocalLog);
                PayUtility.sendCancelPaymentEvent(SDKConstants.GA_AFTER_PAY_CLICKED, SDKConstants.GA_YES);
                AssistMerchantDetails.getInstance().OnBackPressClicked(Boolean.TRUE);
                if (PayFragment.this.mWebView != null) {
                    LogUtility.d(PayFragment.TAG, "Back pressed, Webview not null, stop loading");
                    PayFragment.this.mWebView.stopLoading();
                    PayFragment.this.removeWebViewJavascriptInterfaces();
                    PayFragment.this.mWebView.destroy();
                }
            }
        });
        viewInflate.findViewById(R.id.tv_no).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PayFragment.this.mAlertDialog != null) {
                    PayFragment.this.mAlertDialog.dismiss();
                }
                if ("Net banking".equals(PayFragment.this.paymode)) {
                    if (PayFragment.this.isNbPageLoaded) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_LOGIN, SDKConstants.GA_NB_BANK_PAGE_LOADED_BACK_CLICKED_CANCELLED, DirectPaymentBL.getInstance().getBankName()));
                    } else {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_BACK_CLICKED_CANCELLED, DirectPaymentBL.getInstance().getBankName()));
                    }
                }
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, PayFragment.class.getSimpleName() + SDKConstants.HE_BACK_PRESSED_CANCEL, SDKConstants.EventType.LocalLog);
                PayUtility.sendCancelPaymentEvent(SDKConstants.GA_AFTER_PAY_CLICKED, SDKConstants.GA_NO);
            }
        });
        if (this.mAlertDialog.getWindow() != null) {
            this.mAlertDialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            Window window = this.mAlertDialog.getWindow();
            window.addFlags(2);
            window.setDimAmount(0.5f);
            window.setLayout((int) (((double) Resources.getSystem().getDisplayMetrics().widthPixels) * 0.7d), -2);
        }
        if (this.mActivity.isFinishing()) {
            return;
        }
        this.mAlertDialog.show();
    }

    private void postPgdata(PaymentInstrument paymentInstrument) {
        try {
            final byte[] postData = getPostData(paymentInstrument);
            final String strAddAuthDefaultParamsWebViewUrl = NetworkUrlUtils.addAuthDefaultParamsWebViewUrl(this.mContext, paymentInstrument.getmPGUrlToHit());
            Activity activity = this.mActivity;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            this.mActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.PayFragment.13
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (PayFragment.isPayFragmentWebNavigationUrlAllowed(strAddAuthDefaultParamsWebViewUrl)) {
                            PayFragment.this.mWebView.postUrl(strAddAuthDefaultParamsWebViewUrl, postData);
                        }
                    } catch (Exception e10) {
                        LogUtility.d(PayFragment.TAG, e10.getMessage());
                    }
                }
            });
        } catch (UnsupportedEncodingException e10) {
            LogUtility.d(TAG, e10.getMessage());
        } catch (Exception e11) {
            LogUtility.d(TAG, e11.getMessage());
        }
    }

    private byte[] getPostData(PaymentInstrument paymentInstrument) throws UnsupportedEncodingException {
        HashMap<String, String> map = paymentInstrument.getmPGParams();
        StringBuilder sb2 = new StringBuilder();
        int size = map.size();
        int i10 = 0;
        for (String str : map.keySet()) {
            if (map.get(str) != null) {
                sb2.append(URLEncoder.encode(str, "UTF-8"));
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(URLEncoder.encode(map.get(str), "UTF-8"));
                if (i10 < size - 1) {
                    sb2.append("&");
                }
            }
            i10++;
        }
        if (this.coftConsent != null) {
            sb2.append("&");
            sb2.append(URLEncoder.encode(PayUtility.COFT_CONSENT, "UTF-8"));
            sb2.append(p497q7.SFMiYa.EQUAL_TO);
            sb2.append(URLEncoder.encode(this.coftConsent, "UTF-8"));
        }
        if ("wallet".equalsIgnoreCase(this.paymode)) {
            try {
                sb2.append("&");
                sb2.append(URLEncoder.encode(SDKConstants.TWOFA_CONFIG, "UTF-8"));
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(URLEncoder.encode(PayUtility.getTwoFaConfig(paymentInstrument.isTwoFaRequired(), paymentInstrument.getPassCodeToken()).toString(), "UTF-8"));
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
        sb2.append("&");
        sb2.append(URLEncoder.encode(SDKConstants.THREE_DS_DETAILS, "UTF-8"));
        sb2.append(p497q7.SFMiYa.EQUAL_TO);
        sb2.append(URLEncoder.encode(NetworkUrlUtils.getThreeDSDetails(this.mContext).toString(), "UTF-8"));
        if (MerchantBL.getMerchantInstance().isAppInvoke()) {
            sb2.append("&appCallbackUrl=true");
        }
        return sb2.toString().getBytes();
    }
}
