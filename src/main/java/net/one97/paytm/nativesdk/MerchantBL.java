package net.one97.paytm.nativesdk;

import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.PGOverlayPromoFlow;
import net.one97.paytm.nativesdk.common.model.VerticalAdditionalInfoModel;
import net.one97.paytm.nativesdk.common.model.VerticalFeeDisplayModel;
import net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo.Config;
import net.one97.paytm.nativesdk.common.model.fetchMerchantInfo.MerchantInfoResp;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class MerchantBL {
    private static final String TAG = "MerchantBL";
    private static MerchantBL _instance;
    private String RSAkey;
    private String accessToken;
    private String advanceEmiAmount;
    private String amount;
    private String appInvokeFrom;
    private Object appInvokePromoCode;
    private String authentication;
    private String cardType;
    private String clientId;
    private String deviceId;
    private boolean isAOAMerchant;
    private boolean isAppInvoke;
    private boolean isAppInvokeTransparent;
    private boolean isAuthenticated;
    private boolean isBankOfferNew;
    private boolean isPriorityEnableForAppInvokeFull;
    private boolean isPriorityEnableForOnUS;
    private boolean isValidatePromo;
    private String linkDescription;
    private String linkId;
    private String linkName;
    private String linkQuery;
    private boolean mIsLoginRequired;
    private boolean mWebAppInvoke;
    private String mcc;
    private MerchantInfoResp merchantInfoResp;
    private int merchantLogo;
    private String merchantName;
    private String mid;
    private String mobileNumber;
    private String multiPTCEventStatus;
    private String orderId;
    private double originalAmount;
    private PGOverlayPromoFlow pgOverlayPromoFlow;
    private String promoContext;
    private boolean pushUpiEnabled;
    private String refId;
    private String ssoMobileNumber;
    private String ssoToken;
    private String subscriptionId;
    private String token;
    private VerticalAdditionalInfoModel verticalAdditionalInfoModel;
    private VerticalFeeDisplayModel verticalFeeDisplayModel;
    private VpaFetch vpaFetch;
    private boolean useFDasPaymode = false;
    private boolean isTpapUpiFlow = false;
    private HashMap<String, String> map = new HashMap<>();
    private boolean showLogin = true;
    private boolean isOffus = false;
    private boolean isOffusAndNotDeeplink = false;
    private boolean isPaytmAssistEnabled = false;
    private boolean isAoaEnabled = false;
    private String merchantLogoUrl = "";
    private boolean isRetryTransaction = false;
    private String retryErrorMsg = "";
    private Double totalCashBackAmount = Double.valueOf(0.0d);
    private boolean isWalletOtpFlow = true;
    private String callbackUrl = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL) + "/theia/paytmCallback";
    public boolean isZeroSubscriptionFlow = false;
    private boolean isFromAllInOneSDK = false;
    private double totalEmiCashback = 0.0d;
    private SDKConstants.MerchantType merchantType = SDKConstants.MerchantType.P;
    private boolean isAOAOnusFlow = false;
    private String checkoutProduct = "";
    private String aioSDKVersion = "";
    private String customUISDKVersion = "";
    private String appInvokeUrl = "";
    private double verticalPlatformFee = 0.0d;
    private double customerSavingsAmount = 0.0d;
    private double customerCashbackPoints = 0.0d;
    private String retentionHeaderText = "";
    private String retentionBodyText = "";
    private String cancellationBottomsheetHeader = "";
    private String cancellationBottomsheetBody = "";

    private void checkForZeroAmountTransaction(double d10) {
        if (Math.floor(d10) == 0.0d) {
            this.originalAmount = 1.0d;
            this.isZeroSubscriptionFlow = true;
        }
    }

    public static MerchantBL getMerchantInstance() {
        if (_instance == null) {
            _instance = new MerchantBL();
        }
        return _instance;
    }

    public void clearInstance() {
        this.vpaFetch = null;
        this.authentication = null;
        this.RSAkey = null;
        this.clientId = null;
        this.mobileNumber = null;
        _instance = null;
    }

    public void enableAOA(boolean z10) {
        this.isAoaEnabled = z10;
    }

    public boolean getAOAMerchant() {
        return this.isAOAMerchant;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getAdvanceEmiAmount() {
        return this.advanceEmiAmount;
    }

    public String getAioSDKVersion() {
        return this.aioSDKVersion;
    }

    public String getAmount() {
        try {
            return getWithoutDoubleAmount(Double.valueOf(this.amount).doubleValue());
        } catch (Exception unused) {
            return CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
    }

    public String getAppInvokeFrom() {
        return this.appInvokeFrom;
    }

    public Object getAppInvokePromoCode() {
        Object obj = this.appInvokePromoCode;
        return obj == null ? "" : obj;
    }

    public String getAppInvokeUrl() {
        return this.appInvokeUrl;
    }

    public String getAuthentication() {
        return this.authentication;
    }

    public boolean getBossPreference(String str, boolean z10) {
        String str2;
        HashMap<String, String> map = this.map;
        return (map == null || !map.containsKey(str) || (str2 = this.map.get(str)) == null) ? z10 : str2.equalsIgnoreCase("Y");
    }

    public String getCallbackUrl() {
        return this.callbackUrl;
    }

    public String getCancellationBottomsheetBody() {
        return this.cancellationBottomsheetBody;
    }

    public String getCancellationBottomsheetHeader() {
        return this.cancellationBottomsheetHeader;
    }

    public String getCardType() {
        return this.cardType;
    }

    public String getCheckoutProduct() {
        return this.checkoutProduct;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getCustomUISDKVersion() {
        return this.customUISDKVersion;
    }

    public double getCustomerCashbackPoints() {
        return this.customerCashbackPoints;
    }

    public double getCustomerSavingsAmount() {
        return this.customerSavingsAmount;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getLinkDescription() {
        return this.linkDescription;
    }

    public String getLinkId() {
        return this.linkId;
    }

    public String getLinkName() {
        return this.linkName;
    }

    public String getLinkQuery() {
        return this.linkQuery;
    }

    public String getMcc() {
        return this.mcc;
    }

    public MerchantInfoResp getMerchantInfoResp() {
        return this.merchantInfoResp;
    }

    public int getMerchantLogo() {
        return this.merchantLogo;
    }

    public String getMerchantLogoUrl() {
        return this.merchantLogoUrl;
    }

    public String getMerchantName() {
        return this.merchantName;
    }

    public HashMap<String, String> getMerchantStaticConfigInfo() {
        return this.map;
    }

    public SDKConstants.MerchantType getMerchantType() {
        return this.merchantType;
    }

    public String getMid() {
        return this.mid;
    }

    public String getMobileNumber() {
        return this.mobileNumber;
    }

    public String getMultiPTCEventStatus() {
        return this.multiPTCEventStatus;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getParentOrderId() {
        return this.orderId;
    }

    public PGOverlayPromoFlow getPgOverlayPromoFlow() {
        return this.pgOverlayPromoFlow;
    }

    public String getPromoContext() {
        return this.promoContext;
    }

    public boolean getPromoteBhimFlag() {
        if (this.map.containsKey(SDKConstants.PROMOTE_BHIM_KEY)) {
            return this.map.get(SDKConstants.PROMOTE_BHIM_KEY).equalsIgnoreCase("true");
        }
        return false;
    }

    public String getRSAkey() {
        return this.RSAkey;
    }

    public String getRefId() {
        return this.refId;
    }

    public String getRetentionBodyText() {
        return this.retentionBodyText;
    }

    public String getRetentionHeaderText() {
        return this.retentionHeaderText;
    }

    public String getRetryErrorMsg() {
        return this.retryErrorMsg;
    }

    public String getSsoMobileNumber() {
        return this.ssoMobileNumber;
    }

    public String getSsoToken() {
        return this.ssoToken;
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public boolean getSupressUpiAppsFlag() {
        HashMap<String, String> map = this.map;
        if (map == null || map.isEmpty() || !this.map.containsKey(SDKConstants.SUPRESS_3P_UPI_APPS)) {
            return false;
        }
        String str = this.map.get(SDKConstants.SUPRESS_3P_UPI_APPS);
        Objects.requireNonNull(str);
        return str.equalsIgnoreCase("Y");
    }

    public String getToken() {
        return this.token;
    }

    public Double getTotalCashBackAmount() {
        return this.totalCashBackAmount;
    }

    public double getTotalEmiCashback() {
        return this.totalEmiCashback;
    }

    public VerticalAdditionalInfoModel getVerticalAdditionalInfoModel() {
        return this.verticalAdditionalInfoModel;
    }

    public VerticalFeeDisplayModel getVerticalFeeDisplayModel() {
        return this.verticalFeeDisplayModel;
    }

    public double getVerticalPlatformFee() {
        return this.verticalPlatformFee;
    }

    public VpaFetch getVpaFetch() {
        return this.vpaFetch;
    }

    public String getWithoutDoubleAmount() {
        double d10 = this.originalAmount;
        try {
            if (this.isZeroSubscriptionFlow) {
                d10 = 0.0d;
            }
            DecimalFormat decimalFormat = new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US));
            decimalFormat.setDecimalSeparatorAlwaysShown(false);
            return decimalFormat.format(d10).replace(",", "");
        } catch (Exception unused) {
            return String.valueOf(d10);
        }
    }

    public boolean isAOAOnusFlow() {
        return this.isAOAOnusFlow;
    }

    public boolean isAoaEnabled() {
        return this.isAoaEnabled;
    }

    public boolean isAppInvoke() {
        return this.isAppInvoke;
    }

    public boolean isAuthenticated() {
        return this.isAuthenticated;
    }

    public boolean isBankOfferNew() {
        return this.isBankOfferNew;
    }

    public boolean isFetchUpiProfile() {
        HashMap<String, String> map = this.map;
        if (map == null || map.size() <= 0 || !this.map.containsKey("IS_AGGREGATED_CHECKOUT_ENABLED")) {
            return false;
        }
        return Objects.equals(this.map.get("IS_AGGREGATED_CHECKOUT_ENABLED"), "Y");
    }

    public boolean isFromAllInOneSDK() {
        return this.isFromAllInOneSDK;
    }

    public boolean isMerchantVerified() {
        HashMap<String, String> map = this.map;
        if (map == null || map.size() <= 0 || !this.map.containsKey("UPI_VERIFIED_MERCHANT")) {
            return false;
        }
        return Objects.equals(this.map.get("UPI_VERIFIED_MERCHANT"), "Y");
    }

    public boolean isOffus() {
        return this.isOffus;
    }

    public boolean isOffusAndNotDeeplink() {
        return this.isOffusAndNotDeeplink;
    }

    public boolean isPPblLogoEnabledForMerchant() {
        HashMap<String, String> map = this.map;
        return map != null && map.size() > 0 && this.map.containsKey(SDKConstants.PAYTM_PPBL_LOGO_ENABLED) && Objects.equals(this.map.get(SDKConstants.PAYTM_PPBL_LOGO_ENABLED), "Y");
    }

    public boolean isPaytmAssistEnabled() {
        return this.isPaytmAssistEnabled;
    }

    public boolean isPriorityEnableForAppInvokeFull() {
        return this.isPriorityEnableForAppInvokeFull;
    }

    public boolean isPriorityEnableForOnUS() {
        return this.isPriorityEnableForOnUS;
    }

    public boolean isPushUpiEnabled() {
        return this.pushUpiEnabled;
    }

    public boolean isRetryTransaction() {
        return this.isRetryTransaction;
    }

    public boolean isShowLogin() {
        return this.showLogin;
    }

    public boolean isTpapUpiFlow() {
        return this.isTpapUpiFlow;
    }

    public boolean isTransparentAppInvoke() {
        return this.isAppInvokeTransparent;
    }

    public boolean isUpiLiteEligible() {
        HashMap<String, String> map = this.map;
        if (map == null || map.size() <= 0 || !this.map.containsKey("UPI_LITE_DISABLED")) {
            return true;
        }
        return !Objects.equals(this.map.get("UPI_LITE_DISABLED"), "Y");
    }

    public boolean isUseFDasPaymode() {
        return this.useFDasPaymode;
    }

    public boolean isValidatePromo() {
        return this.isValidatePromo;
    }

    public boolean isWalletOtpFlow() {
        return this.isWalletOtpFlow;
    }

    public boolean ismIsLoginRequired() {
        return this.mIsLoginRequired;
    }

    public boolean ismWebAppInvoke() {
        return this.mWebAppInvoke;
    }

    public void setAOAMerchant(boolean z10) {
        this.isAOAMerchant = z10;
    }

    public void setAOAOnusFlow(boolean z10) {
        if (z10) {
            this.isAOAMerchant = true;
        }
        this.isAOAOnusFlow = z10;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setAdvanceEmiAmount(String str) {
        this.advanceEmiAmount = str;
    }

    public void setAioSDKVersion(String str) {
        this.aioSDKVersion = str;
    }

    public void setAmount(Double d10) {
        this.originalAmount = d10.doubleValue();
        checkForZeroAmountTransaction(d10.doubleValue());
        this.amount = AmountFormatUtils.getDoubleFormaAmount(this.originalAmount);
    }

    public void setAppInvoke(boolean z10) {
        this.isAppInvoke = z10;
    }

    public void setAppInvokeFrom(String str) {
        this.appInvokeFrom = str;
    }

    public void setAppInvokePromoCode(Object obj) {
        this.appInvokePromoCode = obj;
    }

    public void setAppInvokeUrl(String str) {
        this.appInvokeUrl = str;
    }

    public void setAuthenticated(boolean z10) {
        this.isAuthenticated = z10;
    }

    public void setBankOfferNew(boolean z10) {
        this.isBankOfferNew = z10;
    }

    public void setBankParams(String str, String str2, String str3, String str4) {
        this.authentication = str;
        this.RSAkey = str2;
        this.clientId = str3;
        this.mobileNumber = str4;
    }

    public void setCallbackUrl(String str) {
        this.callbackUrl = str;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setCheckoutProduct(String str) {
        this.checkoutProduct = str;
    }

    public void setCustomUISDKVersion(String str) {
        this.customUISDKVersion = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setIsFromAllInOneSDK(boolean z10) {
        this.isFromAllInOneSDK = z10;
    }

    public void setLinkDescription(String str) {
        this.linkDescription = str;
    }

    public void setLinkId(String str) {
        this.linkId = str;
    }

    public void setLinkName(String str) {
        this.linkName = str;
    }

    public void setLinkQuery(String str) {
        this.linkQuery = str;
    }

    public void setMWebAppInvoke(boolean z10) {
        this.mWebAppInvoke = z10;
    }

    public void setMcc(String str) {
        this.mcc = str;
    }

    public void setMerchantConfig(ArrayList<Config> arrayList) {
        if (arrayList == null) {
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Config config = arrayList.get(i10);
            if (config != null) {
                this.map.put(config.getKey(), config.getValue());
            }
        }
    }

    public void setMerchantInfoResp(MerchantInfoResp merchantInfoResp) {
        this.merchantInfoResp = merchantInfoResp;
    }

    public void setMerchantLogo(int i10) {
        this.merchantLogo = i10;
    }

    public void setMerchantLogoUrl(String str) {
        this.merchantLogoUrl = str;
    }

    public void setMerchantName(String str) {
        this.merchantName = str;
    }

    public void setMerchantType(String str) {
        if (str.equalsIgnoreCase("O")) {
            this.merchantType = SDKConstants.MerchantType.O;
        } else if (str.equalsIgnoreCase(PaymentBankConstants.EXTRA_ALL_SLFD)) {
            this.merchantType = SDKConstants.MerchantType.A;
        } else {
            this.merchantType = SDKConstants.MerchantType.P;
        }
    }

    public void setMid(String str) {
        this.mid = str;
    }

    public void setMobileNumber(String str) {
        this.mobileNumber = str;
    }

    public void setMultiPTCEventStatus(String str) {
        this.multiPTCEventStatus = str;
    }

    public void setOffus(boolean z10) {
        this.isOffus = z10;
    }

    public void setOffusAndNotDeeplink(boolean z10) {
        this.isOffusAndNotDeeplink = z10;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setParseData(String str, double d10, String str2, String str3, String str4) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(ScanNPayPaymentsConstants.BODY);
            if (jSONObjectOptJSONObject != null) {
                this.token = jSONObjectOptJSONObject.optString("txnToken");
                this.isAuthenticated = jSONObjectOptJSONObject.optBoolean(p497q7.SFMiYa.WX_AUTHENTICATE_KEY);
                this.mIsLoginRequired = jSONObjectOptJSONObject.optBoolean("isLoginRequired");
                this.orderId = str2;
            }
            this.mid = str3;
            this.merchantName = str4;
            this.originalAmount = d10;
            checkForZeroAmountTransaction(d10);
            this.amount = AmountFormatUtils.getDoubleFormaAmount(this.originalAmount);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public void setPaytmAssistEnabled(boolean z10) {
        this.isPaytmAssistEnabled = z10;
    }

    public void setPgOverlayPromoFlow(PGOverlayPromoFlow pGOverlayPromoFlow) {
        this.pgOverlayPromoFlow = pGOverlayPromoFlow;
    }

    public void setPriorityEnableForAppInvokeFull(boolean z10) {
        this.isPriorityEnableForAppInvokeFull = z10;
    }

    public void setPriorityEnableForOnUS(boolean z10) {
        this.isPriorityEnableForOnUS = z10;
    }

    public void setPromoContext(String str) {
        this.promoContext = str;
    }

    public void setPushUpiEnabled(boolean z10) {
        this.pushUpiEnabled = z10;
    }

    public void setRefId(String str) {
        this.refId = str;
    }

    public void setRetryErrorMsg(String str) {
        this.retryErrorMsg = str;
    }

    public void setRetryTransaction(boolean z10) {
        this.isRetryTransaction = z10;
    }

    public void setShowLogin(boolean z10) {
        this.showLogin = z10;
    }

    public void setSsoMobileNumber(String str) {
        this.ssoMobileNumber = str;
    }

    public void setSsoToken(String str) {
        this.ssoToken = str;
    }

    public void setSubscriptionId(String str) {
        this.subscriptionId = str;
    }

    public void setTotalCashBackAmount(Double d10) {
        this.totalCashBackAmount = d10;
    }

    public void setTpapUpiFlow(boolean z10) {
        this.isTpapUpiFlow = z10;
    }

    public void setTransparentAppInvoke(boolean z10) {
        this.isAppInvokeTransparent = z10;
    }

    public void setTxnToken(String str) {
        this.token = str;
    }

    public void setUseFDasPaymode(boolean z10) {
        this.useFDasPaymode = z10;
    }

    public void setValidatePromo(boolean z10) {
        this.isValidatePromo = z10;
    }

    public void setVerticalAdditionalInfoModel(VerticalAdditionalInfoModel verticalAdditionalInfoModel) {
        this.verticalAdditionalInfoModel = verticalAdditionalInfoModel;
    }

    public void setVerticalAdditionalModel(VerticalAdditionalInfoModel verticalAdditionalInfoModel) {
        if (verticalAdditionalInfoModel != null) {
            this.verticalAdditionalInfoModel = verticalAdditionalInfoModel;
            if (verticalAdditionalInfoModel.getCustomerCashbackPoints() != null) {
                this.customerCashbackPoints = verticalAdditionalInfoModel.getCustomerCashbackPoints().doubleValue();
            }
            if (verticalAdditionalInfoModel.getCustomerSavingsAmount() != null) {
                this.customerSavingsAmount = verticalAdditionalInfoModel.getCustomerSavingsAmount().doubleValue();
            }
            if (verticalAdditionalInfoModel.getRetentionHeaderText() != null) {
                this.retentionHeaderText = verticalAdditionalInfoModel.getRetentionHeaderText();
            }
            if (verticalAdditionalInfoModel.getRetentionBodyText() != null) {
                this.retentionBodyText = verticalAdditionalInfoModel.getRetentionBodyText();
            }
            if (verticalAdditionalInfoModel.getCancellationBottomsheetHeader() != null) {
                this.cancellationBottomsheetHeader = verticalAdditionalInfoModel.getCancellationBottomsheetHeader();
            }
            if (verticalAdditionalInfoModel.getCancellationBottomsheetBody() != null) {
                this.cancellationBottomsheetBody = verticalAdditionalInfoModel.getCancellationBottomsheetBody();
            }
        }
    }

    public void setVerticalFeeDisplayModel(VerticalFeeDisplayModel verticalFeeDisplayModel) {
        this.verticalFeeDisplayModel = verticalFeeDisplayModel;
        if (verticalFeeDisplayModel == null || verticalFeeDisplayModel.getPlatformFee() == null) {
            this.verticalPlatformFee = 0.0d;
        } else {
            this.verticalPlatformFee = verticalFeeDisplayModel.getPlatformFee().doubleValue();
        }
    }

    public void setVpaFetch(VpaFetch vpaFetch) {
        this.vpaFetch = vpaFetch;
    }

    public void setWalletOtpFlow(boolean z10) {
        this.isWalletOtpFlow = z10;
    }

    public String getWithoutDoubleAmount(double d10) {
        DecimalFormat decimalFormat;
        if (d10 == 0.0d) {
            return "0";
        }
        try {
            if (d10 == Math.floor(d10) && !Double.isInfinite(d10)) {
                decimalFormat = new DecimalFormat("#0.00", new DecimalFormatSymbols(Locale.US));
                decimalFormat.setDecimalSeparatorAlwaysShown(false);
            } else {
                decimalFormat = new DecimalFormat("#0.00", new DecimalFormatSymbols(Locale.US));
                decimalFormat.setDecimalSeparatorAlwaysShown(false);
            }
            return decimalFormat.format(d10).replace(",", "");
        } catch (Exception unused) {
            return String.valueOf(d10);
        }
    }

    public void setParseData(double d10, String str, String str2, String str3) {
        this.mid = str;
        this.merchantName = str2;
        this.originalAmount = d10;
        this.amount = AmountFormatUtils.getDoubleFormaAmount(d10);
        checkForZeroAmountTransaction(d10);
        this.ssoToken = str3;
    }

    public void setParseData(String str, boolean z10, double d10, String str2, String str3, String str4) {
        this.token = str;
        this.isAuthenticated = z10;
        this.orderId = str2;
        this.mid = str3;
        this.merchantName = str4;
        this.originalAmount = d10;
        checkForZeroAmountTransaction(d10);
        this.amount = AmountFormatUtils.getDoubleFormaAmount(this.originalAmount);
    }
}
