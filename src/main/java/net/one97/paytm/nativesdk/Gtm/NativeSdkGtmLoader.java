package net.one97.paytm.nativesdk.Gtm;

import android.text.TextUtils;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NativeSdkGtmLoader {
    public static final String CC_UPI_CARD_LOGO = "https://staticpg.paytm.in/checkoutjs/1446/assets/images/ic_upi_rupay.png";
    public static final String CC_UPI_CARD_LOGO_PPSL = "https://staticpg.paytmpayments.com/checkoutjs/1446/assets/images/ic_upi_rupay.png";
    private static String authUrl;
    private static String saveCardBinUrl;
    private static String serverUrl;
    private static String upiUrl;
    private static String upiUrlNew;
    private static final NativeSdkGtmLoader sInstance = new NativeSdkGtmLoader();
    private static String TAG = NativeSdkGtmLoader.class.getSimpleName();
    private static String GTM_CONTAINER1 = "container1";
    private static String GTM_CONTAINER2 = "container2";
    private static String staging = "https://pgp-qa12.paytm.in/theia";
    private static String prod_url = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL) + "/theia";
    private static String pre_prod_url = "https://securegw-preprod.paytm.in/theia";
    private static String dev_pg_url = "https://dev2.paytm.in/theia";
    private static String stagingAuth = "https://accounts-staging.paytm.in";
    private static String prod_url_auth = SDKConstants.PG_ACCOUNTS_PROD_BASE_URL;
    private static String stagingUpi = "https://upisecure-staging.paytmbank.com";
    private static String prodUpi = "https://upisecure.paytmbank.com/Paytm_UPI/upi";
    private static String stagingUpiNew = "https://upipms-staging1.paytmbank.com";
    private static String prodUpiNew = GTMLoader.getString(SDKConstants.PG_KEY_UPI_PROD_BASEURL, SDKConstants.PG_UPI_PROD_BASE_URL);
    private static String miniAppStage = "https://securegw-stage.paytm.in/theia";
    private static String miniAppAuthUAT = "https://accounts-uat.paytm.com";
    public static String MPASS_API_URL = "https://mas-log.paas.paytm.com/loggw/dwcookieLogGet.do";
    public static String UILOGGER_API_URL = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL) + "/ui/logger";
    public static String PG_UILogger_URL = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL) + "/ui/applogger/log";
    public static String PG_UILogger_URL_PPSL = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL) + "/ui/applogger/log";
    public static String prod_savedCard_bin_url = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL);
    public static String staging_savedCard_bin_url = "https://pgp-staging.paytm.in";
    private static String custom_url = "";
    private static String fetchTokenDetailUrl = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL) + "/theia";

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$one97$paytm$nativesdk$Utils$Server;

        static {
            int[] iArr = new int[Server.values().length];
            $SwitchMap$net$one97$paytm$nativesdk$Utils$Server = iArr;
            try {
                iArr[Server.STAGING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$net$one97$paytm$nativesdk$Utils$Server[Server.PRODUCTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$net$one97$paytm$nativesdk$Utils$Server[Server.MINI_APP_STAGING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$net$one97$paytm$nativesdk$Utils$Server[Server.PRE_PROD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$net$one97$paytm$nativesdk$Utils$Server[Server.DEV_PG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$net$one97$paytm$nativesdk$Utils$Server[Server.CUSTOM_IP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static String fetchPaytmEmiTNCUrl(String str, String str2) {
        return getBaseUrl() + "/api/v1/fetchEmiTnc?mid=" + str + "&orderId=" + str2;
    }

    public static String fetchQRPaymentDetails() {
        return getBaseUrl() + "/api/v2/fetchQRPaymentDetails";
    }

    public static String getApplyPromoUrl(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return getBaseUrl() + "/api/v2/applyPromo?mid=" + str;
        }
        return getBaseUrl() + "/api/v2/applyPromo?mid=" + str + "&orderId=" + str2;
    }

    private static String getAuthUrl() {
        return authUrl;
    }

    public static String getBaseUrl() {
        String str = serverUrl;
        return str == null ? PaytmSDK.getServerUrl(Server.PRODUCTION) : str;
    }

    public static String getBinDetails(String str, String str2) {
        return getBaseUrl() + "/api/v1/fetchBinDetail?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getCardDetails(String str) {
        return getBaseUrl() + "/api/v1/fetchCardDetails?mid=" + str;
    }

    public static String getCloseOrderCartUrl() {
        return "https://cart.paytm.com/v1/myorders/order/cancel";
    }

    public static String getCloseOrderOffusUrl(String str, String str2) {
        return getBaseUrl() + "/api/v2/closeOrder?mid=" + str + "&orderId=" + str2;
    }

    public static String getDcEmiMobileNumberEligibilityCheckUrl(String str, String str2) {
        return getBaseUrl() + "/api/v1/checkEMIEligibility?mid=" + str + "&orderId=" + str2;
    }

    public static String getDeviceBindingUrl() {
        return getUpiUrl() + "/device-binding";
    }

    public static String getEMISubventionBankList(String str, String str2) {
        return getBaseUrl() + "/api/v1/emiSubvention/banks?mid=" + str + "&orderId=" + str2;
    }

    public static String getEMISubventionTenures(String str, String str2) {
        return getBaseUrl() + "/api/v1/emiSubvention/tenures?mid=" + str + "&orderId=" + str2;
    }

    public static String getEmiDetailsUrl(String str, String str2) {
        return getBaseUrl() + "/api/v1/fetchEMIDetail?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getFallBackMerchantLogoUrl() {
        return GTMLoader.getString(SDKConstants.FALLBACK_MERCHANT_LOGO);
    }

    public static String getFetchBalanceUrl(String str, String str2) {
        return getBaseUrl() + "/api/v1/fetchBalanceInfo?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getFetchCardDetailsUrl(String str) {
        StringBuilder sb2;
        if (MerchantBL.getMerchantInstance().getAOAMerchant()) {
            sb2 = new StringBuilder();
            sb2.append(getBaseUrl());
            sb2.append("/api/v1/fetchCardDetails?mid=");
            sb2.append(str);
            sb2.append("&orderId=");
            str = MerchantBL.getMerchantInstance().getOrderId();
        } else {
            sb2 = new StringBuilder();
            sb2.append(getBaseUrl());
            sb2.append("/api/v1/fetchCardDetails?mid=");
        }
        sb2.append(str);
        return sb2.toString();
    }

    public static String getFetchPay(String str, String str2) {
        return getBaseUrl() + "/api/v5/fetchPaymentOptions?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getFetchTokenDetailUrl() {
        return fetchTokenDetailUrl + "/api/v1/fetchTokenDetail";
    }

    public static String getFetchVpa(String str, String str2) {
        return getBaseUrl() + "/api/v1/fetchVpaDetails?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getGenerateTxnTokenUrl() {
        return getBaseUrl().replace("/theia", "") + "/link/generateTxnToken";
    }

    public static NativeSdkGtmLoader getInstance() {
        return sInstance;
    }

    public static String getItemApplyPromoUrl(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return getBaseUrl() + "/api/v1/item/level/applyPromo?mid=" + str;
        }
        return getBaseUrl() + "/api/v1/item/level/applyPromo?mid=" + str + "&orderId=" + str2;
    }

    public static String getKfsUrl() {
        return getBaseUrl() + "/api/v1/fetchKFSDetail";
    }

    public static String getLinkInfoUrl() {
        return getBaseUrl().replace("/theia", "") + "/link/linkApi/linkInfo/";
    }

    public static String getListKeysUrl() {
        return getUpiUrl() + "/list-keys";
    }

    public static String getMapingRequest(String str, String str2) {
        return getBaseUrl() + "/api/v2/fetchMerchantInfo?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getMapingRequestV1(String str, String str2) {
        return getBaseUrl() + "/api/v1/fetchMerchantInfo?mid=" + str + "&orderId=" + str2;
    }

    public static String getMerchantStaticConfig() {
        return getBaseUrl() + "/api/v1/fetchMerchantConfig";
    }

    public static String getMerchantStatusUrl() {
        String baseUrl = getBaseUrl();
        if (baseUrl != null && baseUrl.contains("/theia") && baseUrl.length() > 6) {
            baseUrl = baseUrl.substring(0, baseUrl.length() - 6);
        }
        return baseUrl + "/merchant-status/HANDLER_INTERNAL/TXNSTATUS/APP";
    }

    public static String getNBList(String str, String str2) {
        return getBaseUrl() + "/api/v1/fetchNBPaymentChannels?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getOfferApplyUrl(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(getBaseUrl() + "/api/v1/offerApply");
        sb2.append("?mid=");
        sb2.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb2.append("&orderId=");
            sb2.append(str2);
        }
        return sb2.toString();
    }

    public static String getOfferDiscoveryUrl(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(getBaseUrl() + "/api/v1/offerDiscovery");
        sb2.append("?mid=");
        sb2.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb2.append("&orderId=");
            sb2.append(str2);
        }
        return sb2.toString();
    }

    public static String getOtpUrl(String str, String str2) {
        return getBaseUrl() + "/api/v1/login/sendOtp?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getP3PostPaymentCheckStatusUrl() {
        String string = GTMLoader.getString(SDKConstants.PROD_P3_POST_PAYMENT_CHECK_STATUS_URL_KEY, "");
        return string.isEmpty() ? "https://upi.paytm.com/p3/v1/post/payment/check/status" : string;
    }

    public static String getPcfDetails(String str, String str2) {
        return getBaseUrl() + "/api/v1/fetchPcfDetails?mid=" + str + "&orderId=" + str2;
    }

    public static String getProcessTransactionUrl(String str) {
        return getBaseUrl() + "/api/v1/processTransaction?mid=" + str;
    }

    public static String getProcessTranscationUrl(String str, String str2) {
        return getBaseUrl() + "/api/v1/processTransaction?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getPromoCodeApiUrl(String str, String str2) {
        return getBaseUrl() + "/api/v1/fetchPromoCodeDetail?mid=" + str + "&orderId=" + str2 + fsCaRAQgJwKsm.urqA + str2;
    }

    public static String getPublicKeyUrl(String str) {
        return getBaseUrl() + "/api/v1/fetchPublicKey?mid=" + str;
    }

    public static String getRedirectionUrl(String str, String str2) {
        return getBaseUrl() + "/api/v2/showPaymentPage?mid=" + str + "&orderId=" + str2;
    }

    public static String getSettingSavedCardNewUrl() {
        return saveCardBinUrl + "/savedcardservice/HANDLER_INTERNAL/BIN_INFO";
    }

    public static String getSuperCashUrl() {
        return getBaseUrl() + "/api/v1/applySupercashOffers";
    }

    public static String getToken() {
        return getAuthUrl() + "/oauth2/token";
    }

    public static String getTokenUrl() {
        return getUpiUrl() + "/get-token";
    }

    public static String getTransactionStatus() {
        return getBaseUrl() + "/v1/transactionStatus";
    }

    public static String getUpiAvailabilityUrl() {
        return "";
    }

    public static String getUpiCheckStatusRequestUrl() {
        String string = GTMLoader.getString(SDKConstants.PROD_UPI_CHECK_STATUS_URL_KEY, "");
        return string.isEmpty() ? "https://upi.paytm.com/switch/upi/ext/txn/v6/transaction/status" : string;
    }

    public static String getUpiConsentApi() {
        if (getUpiUrlNew() == null) {
            return null;
        }
        return getUpiUrlNew() + "/upi/ext/meta/app/v1/user/consent";
    }

    public static String getUpiDeeplink(String str, String str2) {
        return getBaseUrl() + "/v1/createUPILink?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getUpiMandateCheckStatusRequestUrl() {
        String string = GTMLoader.getString(SDKConstants.PROD_UPI_MANDATE_CHECK_STATUS_URL_KEY, "");
        return string.isEmpty() ? "https://upi.paytm.com/switch/upi/ext/txn/v1/mandate/transaction/status" : string;
    }

    public static String getUpiTransactionStatus() {
        return getBaseUrl() + "/transactionStatus";
    }

    private static String getUpiUrl() {
        return upiUrl;
    }

    private static String getUpiUrlNew() {
        return upiUrlNew;
    }

    public static String getUpiViaCombinationUrl() {
        return "https://upi.paytm.com/combination/checkout/ext/v1/instruments";
    }

    public static String getValidateOtp(String str, String str2) {
        return getBaseUrl() + "/api/v1/login/validateOtp?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String getValidateVPAUrl(String str, String str2) {
        return getBaseUrl() + "/api/v1/vpa/validate?mid=" + str + "&orderId=" + str2 + "&ORDER_ID=" + str2;
    }

    public static String postCheckStatus(String str) {
        String baseUrl = getBaseUrl();
        if (TextUtils.isEmpty(baseUrl)) {
            return "";
        }
        return baseUrl.replace("/theia", "") + "/subscription/subscription/checkStatus";
    }

    public static String postSendOtp(String str, String str2) {
        String str3;
        if (getBaseUrl().contains(SDKConstants.SECUREGW_BASE_URL) || getBaseUrl().contains(SDKConstants.SECUREGW_ONLINE_BASE_URL) || getBaseUrl().contains(SDKConstants.SECUREGW_PAYMENT_BASE_URL)) {
            str3 = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL) + "/login/sendOtp?mid=" + str;
        } else {
            str3 = getBaseUrl() + "/api/v1/login/sendOtp?mid=" + str;
        }
        if (str2 == null) {
            return str3;
        }
        return str3 + "&orderId=" + str2;
    }

    public static String postValidateOtp(String str, String str2) {
        String str3;
        if (getBaseUrl().contains(SDKConstants.SECUREGW_BASE_URL) || getBaseUrl().contains(SDKConstants.SECUREGW_ONLINE_BASE_URL) || getBaseUrl().contains(SDKConstants.SECUREGW_PAYMENT_BASE_URL)) {
            str3 = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL) + "/login/validateOtp?mid=" + str;
        } else {
            str3 = getBaseUrl() + "/api/v1/login/validateOtp?mid=" + str + "&orderId=" + str2;
        }
        if (str2 == null) {
            return str3;
        }
        return str3 + "&orderId=" + str2;
    }

    public static void setCustomUrl(String str) {
        custom_url = str;
        setServerUrl(Server.CUSTOM_IP);
    }

    public static void setDevUrl(String str) {
        dev_pg_url = str;
        setServerUrl(Server.DEV_PG);
    }

    public static void setMiniAppStagingUrl(String str) {
        miniAppStage = str;
        setServerUrl(Server.MINI_APP_STAGING);
    }

    public static void setPreProdUrl(String str) {
        pre_prod_url = str;
        setServerUrl(Server.PRE_PROD);
    }

    public static void setProdUrl(String str) {
        setServerUrl(Server.PRODUCTION);
        prod_url = str;
        serverUrl = str;
    }

    public static void setServerUrl(Server server) {
        prod_url = GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL) + "/theia";
        switch (AnonymousClass1.$SwitchMap$net$one97$paytm$nativesdk$Utils$Server[server.ordinal()]) {
            case 1:
                String str = staging;
                serverUrl = str;
                authUrl = stagingAuth;
                upiUrl = stagingUpi;
                upiUrlNew = stagingUpiNew;
                saveCardBinUrl = staging_savedCard_bin_url;
                fetchTokenDetailUrl = str;
                break;
            case 2:
                String str2 = prod_url;
                serverUrl = str2;
                authUrl = prod_url_auth;
                upiUrl = prodUpi;
                upiUrlNew = prodUpiNew;
                saveCardBinUrl = prod_savedCard_bin_url;
                fetchTokenDetailUrl = str2;
                break;
            case 3:
                serverUrl = miniAppStage;
                authUrl = miniAppAuthUAT;
                upiUrl = stagingUpi;
                upiUrlNew = null;
                saveCardBinUrl = prod_savedCard_bin_url;
                fetchTokenDetailUrl = prod_url;
                break;
            case 4:
                serverUrl = pre_prod_url;
                authUrl = prod_url_auth;
                upiUrl = prodUpi;
                upiUrlNew = prodUpiNew;
                saveCardBinUrl = prod_savedCard_bin_url;
                fetchTokenDetailUrl = prod_url;
                break;
            case 5:
                serverUrl = dev_pg_url;
                authUrl = prod_url_auth;
                upiUrl = prodUpi;
                upiUrlNew = prodUpiNew;
                saveCardBinUrl = prod_savedCard_bin_url;
                fetchTokenDetailUrl = prod_url;
                break;
            case 6:
                serverUrl = custom_url;
                authUrl = stagingAuth;
                upiUrl = stagingUpi;
                upiUrlNew = stagingUpiNew;
                saveCardBinUrl = staging_savedCard_bin_url;
                fetchTokenDetailUrl = prod_url;
                break;
        }
    }

    public static void setStagingUrl(String str) {
        staging = str;
        setServerUrl(Server.STAGING);
    }

    public static String validateEMISubventionTenure(String str, String str2) {
        return getBaseUrl() + "/api/v1/emiSubvention/validateEmi?mid=" + str + "&orderId=" + str2;
    }

    public static String getBinDetails(String str) {
        return getBaseUrl() + "/api/v1/fetchBinDetail?mid=" + str;
    }

    public static String getEmiDetailsUrl(String str) {
        return getBaseUrl() + "/api/v1/fetchEMIDetail?mid=" + str;
    }

    public static String getFetchBalanceUrl(String str) {
        return getBaseUrl() + "/api/v1/fetchBalanceInfo?mid=" + str;
    }

    public static String getFetchPay(String str) {
        return getBaseUrl() + "/api/v5/fetchPaymentOptions?mid=" + str;
    }

    public static String getNBList(String str) {
        return getBaseUrl() + "/api/v1/fetchNBPaymentChannels?mid=" + str;
    }

    public static String getPromoCodeApiUrl(String str) {
        return getBaseUrl() + "/api/v1/fetchPromoCodeDetail?mid=" + str;
    }

    public static String getUpiTransactionStatus(String str, String str2, String str3) {
        return getBaseUrl() + "/v1/transactionStatus?mid=" + str + "&orderId=" + str2 + "&transId=" + str3;
    }

    public static String getValidateVPAUrl(String str) {
        return getBaseUrl() + "/api/v1/vpa/validate?mid=" + str;
    }

    public static String getBaseUrl(Server server) {
        setServerUrl(server);
        String str = serverUrl;
        return str == null ? "" : str;
    }

    public static void setServerUrl(String str) {
        serverUrl = "https://" + str + "/theia";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://");
        sb2.append(str);
        authUrl = sb2.toString();
    }
}
