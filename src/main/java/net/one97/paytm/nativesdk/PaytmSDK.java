package net.one97.paytm.nativesdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.NetworkHandler.VolleyRequestQueue;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.PublicKeyRequest;
import net.one97.paytm.nativesdk.Utils.RiskInfoCache;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener;
import net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener;
import net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener;
import net.one97.paytm.nativesdk.app.OnOrderCreatedListener;
import net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper;
import net.one97.paytm.nativesdk.common.listeners.GTMHelper;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.Details;
import net.one97.paytm.nativesdk.common.model.EnabledPaymentMode;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.VerticalAdditionalInfoModel;
import net.one97.paytm.nativesdk.common.theme.AssistDarkModeSync;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.dataSource.models.PaymentRequestModel;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickTransactionInfo;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.UpiProfileDefaultBank;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.nativesdk.interfaces.CommonReviewViewListener;
import net.one97.paytm.nativesdk.linkPayments.view.EnterAmountActivity;
import net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener;
import net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionActivity;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.trace.NativeSdkLoadTimeTrace;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PaytmSDK {
    private static final String TAG = "PaytmSDK";
    private static Application appContext = null;
    private static GTMHelper gtmHelper = null;
    private static boolean isDarkModeEnabled = false;
    private static String mApi = "production";
    private static BankAuthFlowCallbackListener mBankAuthFlowCallbackListener = null;
    private static String mCashierRequestId = null;
    private static List<EnabledPaymentMode> mEnabledPayMode = null;
    private static OAuthDeviceBindingCallbackListener mOAuthDeviceBindingCallbackListener = null;
    private static PaytmSDKCallbackListener mPaytmSDKCallbackListener = null;
    private static String mUPITransId = null;
    private static UpiPushCallbackListener mUpiPushCallBackListener = null;
    private static UpiWalletCallbackListener mUpiWalletCallBackListener = null;
    private static boolean showOrderInfoPopup = true;
    private boolean isSubscriptioFlow;
    private WeakReference<Context> mActivityContext;
    private double mAmount;
    private boolean mIsAuthenticated;
    private boolean mIsLoginRequired;
    private String mTransactionJson;
    private String mTransactionToken;
    private int merchantLogo;
    private String merchantName;
    private String mid;
    private String orderId;
    private String ssoToken;
    private static Map<String, List<String>> mEnabledPayModeMap = new HashMap();
    private static boolean isRecordingDisable = false;
    private static String version = "";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static class Builder {
        private double amount;
        private String appVersion;
        private PaytmSDKCallbackListener callbackListener;
        private Context context;
        private boolean enableLogging;
        private HashMap<String, Object> extraParamsPTC;
        private boolean isAssistEnabled;
        private boolean isNativePlusEnabled;
        private String langCode;
        private String merchantCallbackUrl;
        private String mid;
        private String orderId;
        private String serverUrl;
        private String txnToken;
        private String verticalName;

        public Builder(Context context, String str, String str2, String str3, double d10, PaytmSDKCallbackListener paytmSDKCallbackListener) {
            this.context = context;
            this.mid = str;
            this.orderId = str2;
            this.txnToken = str3;
            this.amount = d10;
            this.callbackListener = paytmSDKCallbackListener;
        }

        public PaytmSDK build() {
            return new PaytmSDK(this);
        }

        public void setAppVersion(String str) {
            this.appVersion = str;
        }

        public void setAssistEnabled(boolean z10) {
            this.isAssistEnabled = z10;
        }

        public void setCustomEndPoint(String str) {
            this.serverUrl = str;
        }

        public void setExtraParamsPTC(HashMap<String, Object> map) {
            this.extraParamsPTC = map;
        }

        public void setLangCode(String str) {
            this.langCode = str;
        }

        public void setLoggingEnabled(boolean z10) {
            this.enableLogging = z10;
        }

        public void setMerchantCallbackUrl(String str) {
            this.merchantCallbackUrl = str;
        }

        public void setNativePlusEnabled(boolean z10) {
            this.isNativePlusEnabled = z10;
        }

        public void setVerticalName(String str) {
            this.verticalName = str;
        }
    }

    public static void clearInstance() {
        mPaytmSDKCallbackListener = null;
        mUpiPushCallBackListener = null;
        VolleyRequestQueue.destroyInstance();
    }

    public static Context getAppContext() {
        return appContext;
    }

    public static String getAppVersion() {
        return version;
    }

    public static PaytmSDKCallbackListener getCallbackListener() {
        return mPaytmSDKCallbackListener;
    }

    public static String getCashierRequestId() {
        return mCashierRequestId;
    }

    public static PaytmSDKRequestClient getCheckoutCallbackListener() {
        return DirectPaymentBL.getInstance().getRequestClient();
    }

    private Context getContext() {
        WeakReference<Context> weakReference = this.mActivityContext;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.mActivityContext.get();
    }

    public static GTMHelper getGtmHelper() {
        return gtmHelper;
    }

    public static String getNativeSdkVersion() {
        return BuildConfig.artifactoryVersion;
    }

    public static String getServerUrl(Server server) {
        return setPGServer(server);
    }

    public static String getTransId() {
        return mUPITransId;
    }

    public static UpiPushCallbackListener getUpiCallBackListener() {
        return mUpiPushCallBackListener;
    }

    public static UpiWalletCallbackListener getUpiWalletCallBackListener() {
        return mUpiWalletCallBackListener;
    }

    public static BankAuthFlowCallbackListener getmBankAuthFlowCallbackListener() {
        return mBankAuthFlowCallbackListener;
    }

    public static List<EnabledPaymentMode> getmEnabledPayMode() {
        return mEnabledPayMode;
    }

    public static Map<String, List<String>> getmEnabledPayModeMap() {
        return mEnabledPayModeMap;
    }

    public static OAuthDeviceBindingCallbackListener getmOAuthDeviceBindingCallbackListener() {
        return mOAuthDeviceBindingCallbackListener;
    }

    public static void init(String str, Application application) {
        version = str;
        appContext = application;
    }

    public static boolean isIsDarkModeEnabled() {
        return isDarkModeEnabled;
    }

    public static boolean isRecordingDisable() {
        return isRecordingDisable;
    }

    public static boolean isShowOrderInfoPopup() {
        return showOrderInfoPopup;
    }

    public static boolean isSubsDetailAvailable() {
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || cjPayMethodResponse.getBody() == null || cjPayMethodResponse.getBody().getSubscriptionDetailsInfo() == null || cjPayMethodResponse.getBody().getSubscriptionDetailsInfo().getDetails() == null) {
            return false;
        }
        Details details = cjPayMethodResponse.getBody().getSubscriptionDetailsInfo().getDetails();
        return (TextUtils.isEmpty(details.getFrequencyValue()) && TextUtils.isEmpty(details.getNextPaymentValue())) ? false : true;
    }

    public static void parseAndSetInstruments(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Gson gson = new Gson();
            long jCurrentTimeMillis = System.currentTimeMillis();
            CJPayMethodResponse cJPayMethodResponse = (CJPayMethodResponse) gson.fromJson(str, CJPayMethodResponse.class);
            HawkEyeEvent.getInstance(getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), 200, SDKConstants.HE_INSTRUMENT_PARSE, SDKConstants.EventType.LocalLog);
            setResponse(cJPayMethodResponse, null);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private void parseJSON() {
        if (getContext() == null) {
            return;
        }
        if (!ValidationUtils.isValidJSON(this.mTransactionJson)) {
            mPaytmSDKCallbackListener.onTransactionCancel(getContext().getString(R.string.pg_transaction_json_not_valid_message));
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(this.mTransactionJson).optJSONObject(ScanNPayPaymentsConstants.BODY);
            if (jSONObjectOptJSONObject != null) {
                this.mTransactionToken = jSONObjectOptJSONObject.optString("txnToken");
                this.mIsAuthenticated = jSONObjectOptJSONObject.optBoolean(p497q7.SFMiYa.WX_AUTHENTICATE_KEY);
                this.mIsLoginRequired = jSONObjectOptJSONObject.optBoolean("isLoginRequired");
            }
            if (TextUtils.isEmpty(this.mTransactionJson)) {
                mPaytmSDKCallbackListener.onTransactionCancel(getContext().getString(R.string.pg_transaction_token_null_message));
            }
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static CJPayMethodResponse parsePaymentInstrument(String str) {
        Gson gson = new Gson();
        long jCurrentTimeMillis = System.currentTimeMillis();
        CJPayMethodResponse cJPayMethodResponse = (CJPayMethodResponse) gson.fromJson(str, CJPayMethodResponse.class);
        HawkEyeEvent.getInstance(getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), 200, SDKConstants.HE_INSTRUMENT_PARSE, SDKConstants.EventType.LocalLog);
        return cJPayMethodResponse;
    }

    private void pgInitialisedEvent() {
        HawkEyeEvent.getInstance(getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, SDKConstants.HE_PG_CALLED, SDKConstants.EventType.LocalLog);
    }

    public static void setCashierRequestId(String str) {
        mCashierRequestId = str;
    }

    public static void setCheckoutCallbackListener(PaytmSDKRequestClient paytmSDKRequestClient) {
        DirectPaymentBL.getInstance().setRequestClient(paytmSDKRequestClient);
    }

    private static String setCustomServer(String str) {
        NativeSdkGtmLoader.setServerUrl(str);
        return NativeSdkGtmLoader.getBaseUrl(Server.CUSTOM_IP);
    }

    private void setExtraParamsPTC(HashMap<String, Object> map) {
        DirectPaymentBL.getInstance().setExtraParamsPTC(map);
    }

    public static void setGtmHelper(GTMHelper gTMHelper) {
        gtmHelper = gTMHelper;
    }

    public static void setIsDarkModeEnabled(boolean z10) {
        isDarkModeEnabled = z10;
        AssistDarkModeSync.apply(z10);
    }

    private static String setPGServer(Server server) {
        DirectPaymentBL.getInstance().setServer(server);
        return NativeSdkGtmLoader.getBaseUrl(server);
    }

    public static void setResponse(CJPayMethodResponse cJPayMethodResponse, VpaFetch vpaFetch) {
        DirectPaymentBL.getInstance().setResponse(cJPayMethodResponse);
        DirectPaymentBL.getInstance().setFetchPayCallRequired(false);
    }

    public static void setSDKCallbackListener(PaytmSDKCallbackListener paytmSDKCallbackListener) {
        mPaytmSDKCallbackListener = paytmSDKCallbackListener;
    }

    public static void setServer(Server server) {
        setPGServer(server);
    }

    public static void setShowOrderInfoPopup(boolean z10) {
        showOrderInfoPopup = z10;
    }

    public static void setTransId(String str) {
        mUPITransId = str;
    }

    public static void setmEnabledPayMode(String str) {
        try {
            for (EnabledPaymentMode enabledPaymentMode : (EnabledPaymentMode[]) new Gson().fromJson(str, EnabledPaymentMode[].class)) {
                mEnabledPayModeMap.put(enabledPaymentMode.getMode(), enabledPaymentMode.getChannels());
            }
        } catch (JsonParseException unused) {
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private void startInstrumentActivity() {
        if (getContext() != null) {
            Intent intent = new Intent(getContext(), (Class<?>) InstrumentActivity.class);
            intent.putExtra(SDKConstants.KEY_INSTRUMENT_PRIMARY_INFO, "Paytm Wallet");
            intent.putExtra(SDKConstants.KEY_INSTRUMENT_SECONDARY_INFO, "Balance Rs 1200");
            intent.putExtra(SDKConstants.MERCHANT_LOGO, this.merchantLogo);
            intent.putExtra("start_time", System.currentTimeMillis());
            getContext().startActivity(intent);
        }
    }

    private void startLinkActivity() {
        Intent intent = new Intent(getContext(), (Class<?>) EnterAmountActivity.class);
        intent.putExtra("start_time", System.currentTimeMillis());
        getContext().startActivity(intent);
    }

    public void disableRecording(boolean z10) {
        isRecordingDisable = z10;
    }

    public void enableAOA(boolean z10) {
        MerchantBL.getMerchantInstance().enableAOA(z10);
    }

    public void enablePushUpi(String str, String str2) throws IllegalArgumentException {
        MerchantBL.getMerchantInstance().setSsoToken(str);
        MerchantBL.getMerchantInstance().setSsoMobileNumber(str2);
        if (getContext() != null) {
            MerchantBL.getMerchantInstance().setPushUpiEnabled(true);
        }
    }

    public PaytmSDKRequestClient getRequestClient(PaytmSDKRequestClient paytmSDKRequestClient) {
        return DirectPaymentBL.getInstance().getRequestClient();
    }

    public void registerOneClickTranscationListener(OneClickTransactionInfo oneClickTransactionInfo) {
        DirectPaymentBL.getInstance().setOneClickTranscationListener(oneClickTransactionInfo);
    }

    public void setAioSDKVersion(String str) {
        MerchantBL.getMerchantInstance().setAioSDKVersion(str);
    }

    public void setAppInvokeFrom(String str) {
        MerchantBL.getMerchantInstance().setAppInvokeFrom(str);
    }

    public void setAppInvokeUrl(String str) {
        MerchantBL.getMerchantInstance().setAppInvokeUrl(str);
    }

    public void setBankParams(String str, String str2, String str3, String str4, String str5) {
        if (getContext() != null) {
            MerchantBL.getMerchantInstance().setSsoToken(str5);
            MerchantBL.getMerchantInstance().setSsoMobileNumber(str4);
            MerchantBL.getMerchantInstance().setBankParams(str2, str, str3, str4);
        }
    }

    public void setCheckoutProduct(String str) {
        MerchantBL.getMerchantInstance().setCheckoutProduct(str);
    }

    public void setCommonReviewViewListener(CommonReviewViewListener commonReviewViewListener) {
        if (commonReviewViewListener == null) {
            throw new IllegalStateException("commonOrderSummaryViewListener can't be null");
        }
        DirectPaymentBL.getInstance().setCommonReviewViewListener(commonReviewViewListener);
    }

    public void setCustomUISDKVersion(String str) {
        MerchantBL.getMerchantInstance().setCustomUISDKVersion(str);
    }

    public void setCustomerId(String str) {
        DirectPaymentBL.getInstance().setCustomerId(str);
    }

    public void setDeferredCheckoutCallbackListener(DeferredCheckoutCallbackListener deferredCheckoutCallbackListener) {
        DirectPaymentBL.getInstance().setDeferredCheckoutCallbackListener(deferredCheckoutCallbackListener);
    }

    public void setDeviceBindingStatus(boolean z10) {
        DirectPaymentBL.getInstance().setDeviceBindingExist(z10);
    }

    public void setDeviceId(String str) {
        MerchantBL.getMerchantInstance().setDeviceId(str);
    }

    public void setEnablePaytmAssist(boolean z10) {
        MerchantBL.getMerchantInstance().setPaytmAssistEnabled(z10);
    }

    public void setExtraParamsFromSdk(HashMap<String, Object> map) {
        DirectPaymentBL.getInstance().setExtraParamsFromSdk(map);
    }

    public void setGTMStringValues(HashMap<String, Object> map) {
        DirectPaymentBL.getInstance().setGTMStringValues(map);
    }

    public void setGender(String str) {
        DirectPaymentBL.getInstance().setGender(str);
    }

    public void setHeaderLabelText(String str) {
        DirectPaymentBL.getInstance().setHeaderLabelText(str);
    }

    public void setIsAOAMerchant(boolean z10) {
        MerchantBL.getMerchantInstance().setAOAMerchant(z10);
    }

    public void setIsAppInvoke(boolean z10) {
        MerchantBL.getMerchantInstance().setAppInvoke(z10);
    }

    public void setIsBankOfferNew(boolean z10) {
        MerchantBL.getMerchantInstance().setBankOfferNew(z10);
    }

    public void setIsDeviceRooted(boolean z10) {
        RiskInfoCache.INSTANCE.setRoot(z10);
    }

    public void setIsFromAllInOneSDK(boolean z10) {
        MerchantBL.getMerchantInstance().setIsFromAllInOneSDK(z10);
        if (z10) {
            MerchantBL.getMerchantInstance().setCheckoutProduct("aio");
        }
    }

    public void setIsOffus(boolean z10, boolean z11) {
        MerchantBL.getMerchantInstance().setOffus(z10);
        NativeSdkLoadTimeTrace.INSTANCE.updateFlowName(z10);
        MerchantBL.getMerchantInstance().setOffusAndNotDeeplink(z11);
    }

    public void setIsRetryTransaction(boolean z10) {
        MerchantBL.getMerchantInstance().setRetryTransaction(z10);
    }

    public void setMWebAppInvoke(boolean z10) {
        MerchantBL.getMerchantInstance().setMWebAppInvoke(z10);
    }

    public void setMerchantLogo(int i10) {
        this.merchantLogo = this.merchantLogo;
    }

    public void setMerchantLogoUrl(String str) {
        MerchantBL.getMerchantInstance().setMerchantLogoUrl(str);
    }

    public void setMerchantType(String str) {
        MerchantBL.getMerchantInstance().setMerchantType(str);
    }

    public void setNativePlusEnabled(boolean z10) {
        DirectPaymentBL.getInstance().setNativePlusEnabled(z10);
    }

    public void setOrFlowCallbackListener(OrFlowCallbackListener orFlowCallbackListener) {
        DirectPaymentBL.getInstance().setOrFlowCallbackListener(orFlowCallbackListener);
    }

    public void setOrderCreatedListener(OnOrderCreatedListener onOrderCreatedListener) {
        DirectPaymentBL.getInstance().setOrderCreatedListener(onOrderCreatedListener);
    }

    public void setPriorityEnableForAppInvokeFull(boolean z10) {
        MerchantBL.getMerchantInstance().setPriorityEnableForAppInvokeFull(z10);
    }

    public void setPriorityEnabledForOnUs(boolean z10) {
        MerchantBL.getMerchantInstance().setPriorityEnableForOnUS(z10);
    }

    public void setPromoContext(String str) {
        MerchantBL.getMerchantInstance().setPromoContext(str);
    }

    public void setRequestClient(PaytmSDKRequestClient paytmSDKRequestClient) {
        if (paytmSDKRequestClient == null) {
            throw new IllegalStateException("Native sdk Request client can't be null");
        }
        DirectPaymentBL.getInstance().setRequestClient(paytmSDKRequestClient);
    }

    public void setRetryErrorMsg(String str) {
        MerchantBL.getMerchantInstance().setRetryErrorMsg(str);
    }

    public void setShowLogin(boolean z10) {
        MerchantBL.getMerchantInstance().setShowLogin(z10);
    }

    public void setSubscriptionFlow(boolean z10) {
        this.isSubscriptioFlow = z10;
        DirectPaymentBL.getInstance().setSubsCriptionFlow(true);
    }

    public void setSubventionProvider(ISubventionProvider iSubventionProvider) throws IllegalStateException {
        if (iSubventionProvider == null) {
            throw new IllegalStateException("subventionProvider cant be null");
        }
        DirectPaymentBL.getInstance().setSubventionProvider(iSubventionProvider);
    }

    public void setTotalCashBackAmount(double d10) {
        MerchantBL.getMerchantInstance().setTotalCashBackAmount(Double.valueOf(d10));
    }

    public void setTransparentAppInvoke(boolean z10) {
        MerchantBL.getMerchantInstance().setTransparentAppInvoke(z10);
    }

    public void setUpiPushCallBackListener(UpiPushCallbackListener upiPushCallbackListener) {
        mUpiPushCallBackListener = upiPushCallbackListener;
    }

    public void setUpiWalletCallBackListener(UpiWalletCallbackListener upiWalletCallbackListener) {
        mUpiWalletCallBackListener = upiWalletCallbackListener;
        DirectPaymentBL.getInstance().setArqcFetchErrorCount(0);
        DirectPaymentBL.getInstance().setSyncErrorCount(0);
    }

    public void setVerticalAdditionalInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            MerchantBL.getMerchantInstance().setVerticalFeeDisplayModel(null);
            MerchantBL.getMerchantInstance().setVerticalAdditionalModel(null);
            MerchantBL.getMerchantInstance().setRefId(null);
            MerchantBL.getMerchantInstance().setAOAOnusFlow(false);
            DirectPaymentBL.getInstance().setPGOverlayFlow(false);
            return;
        }
        try {
            VerticalAdditionalInfoModel verticalAdditionalInfoModel = (VerticalAdditionalInfoModel) new Gson().fromJson(str, VerticalAdditionalInfoModel.class);
            MerchantBL.getMerchantInstance().setVerticalFeeDisplayModel(verticalAdditionalInfoModel.getVerticalFeeDisplayModel());
            MerchantBL.getMerchantInstance().setPgOverlayPromoFlow(verticalAdditionalInfoModel.getPgOverlayPromoFlow());
            MerchantBL.getMerchantInstance().setVerticalAdditionalModel(verticalAdditionalInfoModel);
            MerchantBL.getMerchantInstance().setRefId(verticalAdditionalInfoModel.getReferenceId());
            if (verticalAdditionalInfoModel.getPgHost() != null && SDKUtility.getRouterBaseUrl().contains(verticalAdditionalInfoModel.getPgHost())) {
                MerchantBL.getMerchantInstance().setAOAOnusFlow(true);
            }
            DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
            Boolean bool = Boolean.TRUE;
            directPaymentBL.setPGOverlayFlow(bool.equals(verticalAdditionalInfoModel.isPGOverlayFlow()));
            if (bool.equals(verticalAdditionalInfoModel.isPGOverlayFlow())) {
                SDKUtils.setMerchantDetails(DirectPaymentBL.getInstance().getCjPayMethodResponse());
                String str2 = this.merchantName;
                if (str2 == null || str2.isEmpty()) {
                    this.merchantName = MerchantBL.getMerchantInstance().getMerchantName();
                }
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public void setVisaOneClickEnabled(boolean z10) {
        DirectPaymentBL.getInstance().setVisaOneClickEnabledGTM(z10);
    }

    public void setmBankAuthFlowCallbackListener(BankAuthFlowCallbackListener bankAuthFlowCallbackListener) {
        mBankAuthFlowCallbackListener = bankAuthFlowCallbackListener;
    }

    public void setmOAuthDeviceBindingCallbackListener(OAuthDeviceBindingCallbackListener oAuthDeviceBindingCallbackListener) {
        mOAuthDeviceBindingCallbackListener = oAuthDeviceBindingCallbackListener;
    }

    public void startTransaction(Context context, PaymentRequestModel paymentRequestModel) {
        PaymentUtility.INSTANCE.startTransaction(context, paymentRequestModel);
    }

    public void startTransactionOrFlow() {
        if (!TextUtils.isEmpty(this.mTransactionJson)) {
            parseJSON();
            MerchantBL.getMerchantInstance().setParseData(this.mTransactionJson, this.mAmount, this.orderId, this.mid, this.merchantName);
        } else if (TextUtils.isEmpty(this.mTransactionToken)) {
            MerchantBL.getMerchantInstance().setParseData(this.mAmount, this.mid, this.merchantName, this.ssoToken);
        } else {
            MerchantBL.getMerchantInstance().setParseData(this.mTransactionToken, this.mIsAuthenticated, this.mAmount, this.orderId, this.mid, this.merchantName);
        }
        MerchantBL.getMerchantInstance().setTxnToken(null);
        MerchantBL.getMerchantInstance().setOrderId(null);
        if (getContext() != null) {
            getContext().startActivity(new Intent(getContext(), (Class<?>) BankOfferTransactionActivity.class));
            new PublicKeyRequest().executePTCRequest(getContext());
        }
    }

    public void startTransactionUpiPluginFlow(Activity activity, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3, UpiWalletCallbackListener upiWalletCallbackListener) {
        DirectPaymentBL.getInstance().setPluginTransaction(true);
        DirectPaymentBL.getInstance().setSdkName(str2);
        DirectPaymentBL.getInstance().setSdkVersion(str3);
        if (TextUtils.isEmpty(this.mTransactionToken)) {
            MerchantBL.getMerchantInstance().setParseData(this.mAmount, this.mid, this.merchantName, this.ssoToken);
        } else {
            MerchantBL.getMerchantInstance().setParseData(this.mTransactionToken, this.mIsAuthenticated, this.mAmount, this.orderId, this.mid, this.merchantName);
        }
        try {
            jSONObject2.getString("arqc");
            jSONObject2.getString(SDKConstants.SEQUENCE_NUMBER);
            PaymentModes paymentModes = new PaymentModes();
            Gson gson = new Gson();
            LRNDetail lRNDetail = (LRNDetail) gson.fromJson(jSONObject.getString(SDKConstants.UPI_LITE_LRN_DETAIL), LRNDetail.class);
            lRNDetail.setVpaBankAccountDetail((VpaBankAccountDetail) gson.fromJson(jSONObject.getString(SDKConstants.UPI_LITE_VPA_DETAIL), VpaBankAccountDetail.class));
            paymentModes.setLrnDetails(lRNDetail);
            String accRefId = lRNDetail.getAccRefId();
            if (accRefId == null) {
                return;
            }
            double d10 = AmountFormatUtils.parseDouble(upiWalletCallbackListener.getUpiLiteBalance(accRefId)) - this.mAmount;
            setUpiWalletCallBackListener(upiWalletCallbackListener);
            new UpiWalletHelper(activity, paymentModes, upiWalletCallbackListener).proceedClicked(null, null, null, null, null, String.valueOf(d10));
        } catch (Exception unused) {
            mPaytmSDKCallbackListener.networkError();
        }
    }

    public void startTransactionUpiTokenFlow(String str, String str2, String str3, String str4, String str5) {
        PaymentInstrument paymentInstrument;
        DirectPaymentBL.getInstance().setUpiPushCustomSDKFlow(true);
        DirectPaymentBL.getInstance().setCustSdKVersion(str5);
        if (TextUtils.isEmpty(this.mTransactionToken)) {
            MerchantBL.getMerchantInstance().setParseData(this.mAmount, this.mid, this.merchantName, this.ssoToken);
        } else {
            MerchantBL.getMerchantInstance().setParseData(this.mTransactionToken, this.mIsAuthenticated, this.mAmount, this.orderId, this.mid, this.merchantName);
        }
        UpiProfileDefaultBank upiProfileDefaultBank = (UpiProfileDefaultBank) new Gson().fromJson(str4, UpiProfileDefaultBank.class);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, PayUtility.getUpiPushRequestParam(str, str2, str3, UpiUtils.convertPojoToVpa(upiProfileDefaultBank)));
        } else {
            paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(getContext(), NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getUpiPushRequestParamWebRedirection(str, str2, str3, UpiUtils.convertPojoToVpa(upiProfileDefaultBank)));
        }
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI);
        paymentInstrument.setGaPaymentMode(PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        new TransactionProcessor(getContext(), BaseViewModel.PaymentType.UPI_PUSH, paymentInstrument).startTransaction(null);
    }

    public PaytmSDK(Context context, String str, boolean z10, double d10, String str2, String str3, PaytmSDKCallbackListener paytmSDKCallbackListener) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        if (paytmSDKCallbackListener == null) {
            throw new IllegalArgumentException("Callback listener cannot be null");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("Invalid Mid");
        }
        if (TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Invalid orderId");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Invalid txn token");
        }
        this.mActivityContext = new WeakReference<>(context);
        this.mTransactionToken = str;
        mPaytmSDKCallbackListener = paytmSDKCallbackListener;
        this.mAmount = d10;
        this.mid = str2;
        SDKUtility.isAddMoneyFlow(str2);
        DirectPaymentBL.getInstance().setToCreateOrderPaytmSdk(false);
        this.orderId = str3;
        this.merchantName = "";
        this.merchantLogo = 0;
        this.mIsAuthenticated = z10;
        setPGServer(Server.PRODUCTION);
        NativeSDKRepository.INSTANCE.init(context, false);
        DirectPaymentBL.getInstance().generateRequestId();
    }

    public static String getServerUrl(String str) {
        return setCustomServer(str);
    }

    public void startTransaction(Long l10) {
        if (!TextUtils.isEmpty(this.mTransactionJson)) {
            parseJSON();
            MerchantBL.getMerchantInstance().setParseData(this.mTransactionJson, this.mAmount, this.orderId, this.mid, this.merchantName);
        } else if (!TextUtils.isEmpty(this.mTransactionToken)) {
            MerchantBL.getMerchantInstance().setParseData(this.mTransactionToken, this.mIsAuthenticated, this.mAmount, this.orderId, this.mid, this.merchantName);
        } else if (!DirectPaymentBL.getInstance().isLinkPaymentFlow()) {
            MerchantBL.getMerchantInstance().setParseData(this.mAmount, this.mid, this.merchantName, this.ssoToken);
        }
        NativeSdkLoadTimeTrace.INSTANCE.sendTimeTakenEvent(NativeSdkLoadTimeTrace.INITIATE_CASHIER_ACTIVITY, System.currentTimeMillis() - l10.longValue());
        if (DirectPaymentBL.getInstance().isLinkPaymentFlow()) {
            startLinkActivity();
        } else {
            startInstrumentActivity();
        }
    }

    public PaytmSDK(Context context, String str, boolean z10, double d10, String str2, String str3, String str4, PaytmSDKCallbackListener paytmSDKCallbackListener) {
        this(context, str, z10, d10, str2, str3, paytmSDKCallbackListener);
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        DirectPaymentBL.getInstance().setVerticalName(str4);
    }

    public PaytmSDK(Context context, String str, boolean z10, double d10, String str2, String str3, String str4, PaytmSDKCallbackListener paytmSDKCallbackListener, String str5) {
        this(context, str, z10, d10, str2, str3, str4, paytmSDKCallbackListener);
        if (TextUtils.isEmpty(str5)) {
            return;
        }
        DirectPaymentBL.getInstance().setLangCode(str5);
    }

    public PaytmSDK(Context context, String str, String str2, String str3, boolean z10, PaytmSDKCallbackListener paytmSDKCallbackListener) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        if (paytmSDKCallbackListener != null) {
            if (!TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    if (!TextUtils.isEmpty(str3)) {
                        this.merchantName = "";
                        this.merchantLogo = 0;
                        this.mIsAuthenticated = z10;
                        DirectPaymentBL.getInstance().generateRequestId();
                        mPaytmSDKCallbackListener = paytmSDKCallbackListener;
                        this.mActivityContext = new WeakReference<>(context);
                        MerchantBL.getMerchantInstance().setLinkId(str);
                        MerchantBL.getMerchantInstance().setLinkName(str2);
                        DirectPaymentBL.getInstance().setLinkPaymentFlow(true);
                        setPGServer(Server.PRODUCTION);
                        this.ssoToken = str3;
                        MerchantBL.getMerchantInstance().setSsoToken(str3);
                        NativeSDKRepository.INSTANCE.init(context, false);
                        return;
                    }
                    throw new IllegalArgumentException("Invalid sso token");
                }
                throw new IllegalArgumentException("Invalid linkName");
            }
            throw new IllegalArgumentException("Invalid LinkId");
        }
        throw new IllegalArgumentException("Callback listener cannot be null");
    }

    public PaytmSDK(Context context, String str, String str2, String str3, boolean z10, String str4, String str5, String str6, String str7, PaytmSDKCallbackListener paytmSDKCallbackListener) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        if (paytmSDKCallbackListener != null) {
            if (!TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    if (!TextUtils.isEmpty(str3)) {
                        if (!TextUtils.isEmpty(str5)) {
                            this.orderId = str5;
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            this.mTransactionToken = str6;
                            DirectPaymentBL.getInstance().setLinkPaymentFromJSCheckout(true);
                        }
                        if (!TextUtils.isEmpty(str7)) {
                            this.mAmount = AmountFormatUtils.parseDouble(str7);
                        }
                        this.merchantName = "";
                        this.merchantLogo = 0;
                        this.mIsAuthenticated = z10;
                        DirectPaymentBL.getInstance().generateRequestId();
                        mPaytmSDKCallbackListener = paytmSDKCallbackListener;
                        this.mActivityContext = new WeakReference<>(context);
                        MerchantBL.getMerchantInstance().setLinkId(str);
                        MerchantBL.getMerchantInstance().setLinkName(str2);
                        MerchantBL.getMerchantInstance().setLinkQuery(str4);
                        DirectPaymentBL.getInstance().setLinkPaymentFlow(true);
                        setPGServer(Server.PRODUCTION);
                        this.ssoToken = str3;
                        MerchantBL.getMerchantInstance().setSsoToken(str3);
                        NativeSDKRepository.INSTANCE.init(context, false);
                        return;
                    }
                    throw new IllegalArgumentException("Invalid sso token");
                }
                throw new IllegalArgumentException("Invalid linkName");
            }
            throw new IllegalArgumentException("Invalid LinkId");
        }
        throw new IllegalArgumentException("Callback listener cannot be null");
    }

    private PaytmSDK(Builder builder) {
        clearInstance();
        if (builder.context != null) {
            if (builder.callbackListener != null) {
                if (!TextUtils.isEmpty(builder.mid)) {
                    if (!TextUtils.isEmpty(builder.orderId)) {
                        if (!TextUtils.isEmpty(builder.txnToken)) {
                            if (!TextUtils.isEmpty(builder.verticalName)) {
                                DirectPaymentBL.getInstance().setVerticalName(builder.verticalName);
                            }
                            if (!TextUtils.isEmpty(builder.langCode)) {
                                DirectPaymentBL.getInstance().setLangCode(builder.langCode);
                            }
                            appContext = (Application) builder.context.getApplicationContext();
                            mPaytmSDKCallbackListener = builder.callbackListener;
                            NativeSDKRepository.INSTANCE.init(appContext, false);
                            DirectPaymentBL.getInstance().generateRequestId();
                            if (!TextUtils.isEmpty(builder.txnToken)) {
                                MerchantBL.getMerchantInstance().setParseData(builder.txnToken, true, builder.amount, builder.orderId, builder.mid, "");
                            } else {
                                MerchantBL.getMerchantInstance().setParseData(builder.amount, builder.mid, "", "");
                            }
                            setEnablePaytmAssist(builder.isAssistEnabled);
                            setNativePlusEnabled(builder.isNativePlusEnabled);
                            setExtraParamsPTC(builder.extraParamsPTC);
                            setPGServer(Server.PRODUCTION);
                            if (!TextUtils.isEmpty(builder.serverUrl)) {
                                setCustomServer(builder.serverUrl);
                            }
                            pgInitialisedEvent();
                            return;
                        }
                        throw new IllegalArgumentException("Invalid txn token");
                    }
                    throw new IllegalArgumentException("Invalid orderId");
                }
                throw new IllegalArgumentException("Invalid Mid");
            }
            throw new IllegalArgumentException("Callback listener cannot be null");
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    @Deprecated
    public PaytmSDK(boolean z10, Context context, String str, PaytmSDKCallbackListener paytmSDKCallbackListener, double d10, String str2, String str3, String str4, int i10, Server server) {
        if (context != null) {
            if (!TextUtils.isEmpty(str) && ValidationUtils.isValidJSON(str)) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(ScanNPayPaymentsConstants.BODY);
                    if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("txnToken") || TextUtils.isEmpty(jSONObjectOptJSONObject.getString("txnToken"))) {
                        throw new IllegalArgumentException("Invalid Transaction response: \n" + str);
                    }
                    if (paytmSDKCallbackListener != null) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (!TextUtils.isEmpty(str3)) {
                                if (TextUtils.isEmpty(str4)) {
                                    throw new IllegalArgumentException("Invalid merchant name");
                                }
                                if (server != null) {
                                    this.mActivityContext = new WeakReference<>(context);
                                    this.mTransactionJson = str;
                                    mPaytmSDKCallbackListener = paytmSDKCallbackListener;
                                    this.mAmount = d10;
                                    this.mid = str2;
                                    SDKUtility.isAddMoneyFlow(str2);
                                    DirectPaymentBL.getInstance().setToCreateOrderPaytmSdk(false);
                                    this.orderId = str3;
                                    this.merchantName = str4;
                                    this.merchantLogo = i10;
                                    NativeSdkGtmLoader.setServerUrl(server);
                                    MerchantBL.getMerchantInstance().setAppInvoke(z10);
                                    NativeSDKRepository.INSTANCE.init(context, false);
                                    pgInitialisedEvent();
                                    DirectPaymentBL.getInstance().generateRequestId();
                                    return;
                                }
                                throw new IllegalArgumentException("Invalid Server arguement");
                            }
                            throw new IllegalArgumentException("Invalid orderId");
                        }
                        throw new IllegalArgumentException("Invalid Mid");
                    }
                    throw new IllegalArgumentException("Callback listener cannot be null");
                } catch (JSONException unused) {
                    throw new IllegalArgumentException("Invalid Transaction response: \n" + str);
                }
            }
            throw new IllegalArgumentException("Invalid Transaction response: \n" + str);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    @Deprecated
    public PaytmSDK(boolean z10, Context context, String str, PaytmSDKCallbackListener paytmSDKCallbackListener, double d10, String str2, String str3, String str4, String str5, int i10, Server server) {
        this(z10, context, str, paytmSDKCallbackListener, d10, str2, str3, str4, i10, server);
        if (TextUtils.isEmpty(str5)) {
            return;
        }
        DirectPaymentBL.getInstance().setVerticalName(str5);
    }

    @Deprecated
    public PaytmSDK(boolean z10, Context context, String str, PaytmSDKCallbackListener paytmSDKCallbackListener, double d10, String str2, String str3, String str4, String str5, int i10, Server server, String str6) {
        this(z10, context, str, paytmSDKCallbackListener, d10, str2, str3, str4, i10, server);
        if (!TextUtils.isEmpty(str5)) {
            DirectPaymentBL.getInstance().setVerticalName(str5);
        }
        if (TextUtils.isEmpty(str6)) {
            return;
        }
        DirectPaymentBL.getInstance().setLangCode(str6);
    }

    public PaytmSDK(Context context, double d10, String str, String str2, PaytmSDKCallbackListener paytmSDKCallbackListener) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str2)) {
                    throw new IllegalArgumentException("Invalid sso token");
                }
                if (paytmSDKCallbackListener != null) {
                    this.mActivityContext = new WeakReference<>(context);
                    mPaytmSDKCallbackListener = paytmSDKCallbackListener;
                    this.mAmount = d10;
                    this.ssoToken = str2;
                    this.mid = str;
                    SDKUtility.isAddMoneyFlow(str);
                    DirectPaymentBL.getInstance().setToCreateOrderPaytmSdk(true);
                    NativeSDKRepository.INSTANCE.init(context, true);
                    this.merchantName = "";
                    this.merchantLogo = 0;
                    setPGServer(Server.PRODUCTION);
                    DirectPaymentBL.getInstance().generateRequestId();
                    pgInitialisedEvent();
                    MerchantBL.getMerchantInstance().setSsoToken(str2);
                    MerchantBL.getMerchantInstance().setAuthenticated(true);
                    return;
                }
                throw new IllegalArgumentException("Callback listener cannot be null");
            }
            throw new IllegalArgumentException("Invalid Mid");
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public PaytmSDK(Context context, double d10, String str, String str2, String str3, PaytmSDKCallbackListener paytmSDKCallbackListener) {
        this(context, d10, str, str2, paytmSDKCallbackListener);
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        DirectPaymentBL.getInstance().setVerticalName(str3);
    }

    public PaytmSDK(Context context, double d10, String str, String str2, String str3, PaytmSDKCallbackListener paytmSDKCallbackListener, String str4) {
        this(context, d10, str, str2, paytmSDKCallbackListener);
        if (!TextUtils.isEmpty(str3)) {
            DirectPaymentBL.getInstance().setVerticalName(str3);
        }
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        DirectPaymentBL.getInstance().setLangCode(str4);
    }
}
