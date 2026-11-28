package net.one97.paytm.nativesdk.transcation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.gson.Gson;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import easypay.manager.Constants;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Objects;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.CryptoIdUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener;
import net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.BankMandatePTCModel;
import net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.UIModel.FDUIModel;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upipush.model.BaseVpaDetail;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaDetail;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;
import net.one97.paytm.nativesdk.transactionsummary.TxnSummaryActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PayUtility {
    public static final String ACCOUNT_NUMBER = "account_number";
    public static final String ACCOUNT_NUMBER_NEW = "accountNumber";
    public static final String ADD_ONE_RUPEE = "addOneRupee";
    public static final String APP_VERSION = "appVersion";
    public static final String ARQC = "arqc";
    public static final String AUTH_MODE = "authMode";
    public static final String AVAILABLE_BALANCE = "availableBalance";
    public static final String BANK_NAME = "bank_name";
    public static final String BANK_NAME_NEW = "bank_name";
    public static final String CARD_INFO = "cardInfo";
    public static final String CHANNEL_CODE = "channelCode";
    public static final String CHANNEL_ID = "channelId";
    public static final String COFT_CONSENT = "coftConsent";
    public static final String CREATED_AT = "createdAt";
    public static final String CREDIT_BLOCK = "credit_block";
    public static final String CREDIT_BLOCK_NEW = "creditBlock";
    public static final String CURRENCY = "currency";
    public static final String DEVICE_ID = "device_id";
    public static final String DEVICE_ID_NEW = "deviceId";
    public static final String DEVICE_NAME = "deviceName";
    public static final String EMI_SUBVENTION_INFO = "emiSubventionInfo";
    public static final String EMI_TYPE = "EMI_TYPE";
    public static final String EMI_TYPE_NATIVE_PLUS = "emiType";
    public static final String EXTEND_INFO = "extendInfo";
    public static final String INDUSTRY_TYPE_ID = "INDUSTRY_TYPE_ID";
    public static final String IS_UPI_CREDIT_LINE = "isUpiCreditLine";
    public static final String LANGUAGE = "language";
    public static final String LOCALE = "locale";
    public static final String LRN = "lrn";
    public static final String MID = "mid";
    public static final String MPIN = "mpin";
    public static final String ORDER_ID = "orderId";
    public static final String OS = "os";
    public static final String PAYER_ACCOUNT = "payerAccount";
    public static final String PAYMENT_FLOW = "paymentFlow";
    public static final String PAYMENT_MODE = "paymentMode";
    public static final String PLAN_ID = "planId";
    public static final String PLATFORM = "platform";
    public static final String PROMO_CODE = "promo_code";
    public static final String REQUEST_TYPE = "REQUEST_TYPE";
    public static final String REQUEST_TYPE_NEW = "requestType";
    public static final String RISK_INFO_NATIVE = "risk_extended_info";
    public static final String RISK_INFO_NATIVE_PLUS = "riskExtendInfo";
    public static final String SEQ_NUMBER = "seq_number";
    public static final String SEQ_NUMBER_NEW = "seqNumber";
    public static final String SHORTCUTS_TRANSACTION = "shortcutsTransaction";
    public static final String STORE_INSTRUMENT = "storeInstrument";
    private static final String TAG = "PayUtility";
    public static final String TEMPLATE_ID = "templateId";
    public static final String TXN_AMOUNT = "txnAmount";
    public static final String TXN_TOKEN = "txnToken";
    public static final String UPI_ACC_REF_IF = "upiAccRefId";
    public static final String UPI_LITE_REQUEST_DATA = "upiLiteRequestData";
    public static final String USER_CONSENT = "userConsent";
    public static final String USE_FD_PAYMODE = "useInvestmentAsFundingSource";
    public static final String VALUE = "value";
    public static final String WALLET_TYPE = "walletType";
    public static final String WEBSITE = "website";
    public static final String save_this_Card = "saveThisCard";

    private static void addPaymentFlowToBundle(HashMap<String, String> map, String str) {
        if (str == null) {
            map.put("paymentFlow", PaymentCalcUtils.getFlowTypeWallet());
        } else {
            map.put("paymentFlow", str);
        }
    }

    public static void checkIfDeviceBindingExist(Activity activity, BankAuthFlowCallbackListener.DeviceBindingListener deviceBindingListener) {
        if (PaytmSDK.getmBankAuthFlowCallbackListener() != null) {
            PaytmSDK.getmBankAuthFlowCallbackListener().isDeviceBindingExist(activity, deviceBindingListener);
        }
    }

    public static void checkIfDeviceBindingExistForPostpaid(Activity activity, double d10, boolean z10, boolean z11, OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener oAuthDeviceBindingListener) {
        if (PaytmSDK.getmOAuthDeviceBindingCallbackListener() != null) {
            PaytmSDK.getmOAuthDeviceBindingCallbackListener().isDeviceBindingExist(activity, z10, z11, oAuthDeviceBindingListener);
        }
    }

    public static void checkIfDeviceBindingExistOAuth(Activity activity, OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener oAuthDeviceBindingListener, String str) {
        if (PaytmSDK.getmOAuthDeviceBindingCallbackListener() != null) {
            PaytmSDK.getmOAuthDeviceBindingCallbackListener().isDeviceBindingExist(activity, oAuthDeviceBindingListener, str);
        }
    }

    public static String filterUpiPayMethod(String str) {
        return (str.equalsIgnoreCase(SDKConstants.GA_KEY_UPI) || str.equalsIgnoreCase(SDKConstants.GA_KEY_UPI_CC) || str.equalsIgnoreCase(SDKConstants.GA_KEY_UPI_WALLET)) ? SDKConstants.GA_KEY_UPI : str;
    }

    public static void finishSdk(Activity activity, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(SDKConstants.RESPONSE, str);
        if (PaytmSDK.getCallbackListener() == null) {
            killBroadcast(activity);
            return;
        }
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, activity.getClass().getSimpleName() + SDKConstants.HE_FINISH_SDK, SDKConstants.EventType.LocalLog);
        if (!DeviceInfoUtils.isPaytmApp(activity)) {
            PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
            killBroadcast(activity);
            return;
        }
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
            return;
        }
        if (isTxnStatusFlow(activity)) {
            openTxnSummaryActivity(activity);
            return;
        }
        if (SDKUtility.isLinkPostScreenFlow(bundle)) {
            SDKUtility.openLinkPostPaymentActivity(activity, bundle);
            return;
        }
        if (MerchantBL.getMerchantInstance().isAppInvoke()) {
            bundle.putString(SDKConstants.RESULT_MSG, str2);
            PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
        } else {
            SDKUtility.callbackHawkeyeEvent(activity.getClass().getSimpleName());
            if (DirectPaymentBL.getInstance().isTransactionResponseRequired()) {
                PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
            } else {
                PaytmSDK.getCallbackListener().onTransactionResponse(null);
            }
        }
        killBroadcast(activity);
    }

    public static HashMap<String, String> getAoaWalletParams(String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("paymentMode", str);
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("REQUEST_TYPE", SDKConstants.AOA_REQUEST_TYPE);
        map.put("INDUSTRY_TYPE_ID", "retail");
        map.put("walletType", "PAYTMPG");
        map.put(WEBSITE, "retail");
        return map;
    }

    public static HashMap<String, String> getBalanceParam(String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("paymentMode", str);
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        return map;
    }

    public static HashMap<String, String> getBankMandatePtcParam(String str, BankMandatePTCModel bankMandatePTCModel) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", SDKConstants.TYPE_BANK_MANDATE);
        map.put("REQUEST_TYPE", "NATIVE_SUBSCRIPTION");
        map.put("appCallbackUrl", "1");
        map.put("mandateAuthMode", bankMandatePTCModel.getMandateAuthMode());
        map.put("bankIfsc", bankMandatePTCModel.getBankIfsc());
        map.put("channelCode", bankMandatePTCModel.getChannelCode());
        map.put("account_number", bankMandatePTCModel.getAccountNumber());
        map.put("ACCOUNT_TYPE", bankMandatePTCModel.getAccountType());
        map.put("mandateAuthMode", bankMandatePTCModel.getAuthType());
        map.put("USER_NAME", bankMandatePTCModel.getUserName());
        map.put("ACCOUNT_HOLDER_NAME", bankMandatePTCModel.getAccountHolderName());
        map.put(CJRPGTransactionRequestUtils.SUBSCRIPTION_ID, bankMandatePTCModel.getSubsId());
        map.put("saveForFuture", "1");
        map.put("storeInstrument", "1");
        map.put("paymentFlow", PaymentCalcUtils.getFlowTypeWallet());
        return map;
    }

    public static HashMap<String, String> getCardsTranscationParam(String str, String str2, String str3, String str4, String str5, boolean z10) {
        return getCardsTranscationParam(null, str, str2, str3, str4, str5, z10);
    }

    public static HashMap<String, String> getDigitalCreditParam(String str, String str2) {
        return getDigitalCreditParam(str, str2, null);
    }

    public static HashMap<String, String> getEmiTransactionParam(String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        HashMap<String, String> cardsTranscationParam = getCardsTranscationParam(str, str2, str3, str4, str5, z10);
        if (!TextUtils.isEmpty(str6)) {
            cardsTranscationParam.put(SDKConstants.MOBILE_NUMBER, str6.trim());
        }
        return cardsTranscationParam;
    }

    public static HashMap<String, String> getGiftVoucherParam(String str, String str2) {
        return getGiftVoucherParam(str, str2);
    }

    public static JSONArray getHybridPaymodeDetails(String str, PaymentInstrument paymentInstrument) {
        String strOptString;
        JSONArray jSONArray = new JSONArray();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            strOptString = new JSONObject(paymentInstrument.getRequestBody()).optString("paymentMode");
        } catch (Exception unused) {
            strOptString = str;
        }
        if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            map.put(SDKConstants.HYBRID_PAYMODE_SEQUENCE, 1);
            map.put("paymentMode", BaseViewModel.PaymentType.STORE_CASH);
            map.put(SDKConstants.HYBRID_AMOUNT, AmountFormatUtils.priceWithoutComma(DirectPaymentBL.getInstance().getStoreCashRedeemPoints()));
            map.put(SDKConstants.HYBRID_LEVEL, SDKConstants.HYBRID_LEVEL_PRIMARY);
            map2.put(SDKConstants.HYBRID_PAYMODE_SEQUENCE, 2);
            map2.put("paymentMode", strOptString);
            if (PaymentModeUtils.isWalletPaymode(str)) {
                map2.put(SDKConstants.HYBRID_LEVEL, DirectPaymentBL.getInstance().getHybridModeForInstrument("BALANCE"));
            } else {
                map2.put(SDKConstants.HYBRID_LEVEL, SDKConstants.HYBRID_LEVEL_SECONDARY);
            }
        } else {
            map.put(SDKConstants.HYBRID_PAYMODE_SEQUENCE, 1);
            map.put("paymentMode", "BALANCE");
            map.put(SDKConstants.HYBRID_AMOUNT, DirectPaymentBL.getInstance().getInstrumentBalance(PaymentModeUtils.getWalletPaymodeKey()));
            map.put(SDKConstants.HYBRID_LEVEL, SDKConstants.HYBRID_LEVEL_PRIMARY);
            map2.put(SDKConstants.HYBRID_PAYMODE_SEQUENCE, 2);
            map2.put("paymentMode", strOptString);
            map2.put(SDKConstants.HYBRID_LEVEL, SDKConstants.HYBRID_LEVEL_SECONDARY);
        }
        jSONArray.put(new JSONObject(map));
        jSONArray.put(new JSONObject(map2));
        return jSONArray;
    }

    public static HashMap<String, String> getNBTranscationParam(String str, String str2) {
        return getNBTranscationParam(str, str2, null);
    }

    public static String getPaymentFlow() {
        return (!DirectPaymentBL.getInstance().isPaytmWalletChecked() || DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) ? "NONE" : DirectPaymentBL.getInstance().getPaymentFlowAvailable();
    }

    public static HashMap<String, String> getPaymentsBankParam(String str, String str2) {
        return getPaymentsBankParam(str, str2, null);
    }

    public static HashMap<String, String> getPaytmEmiParam(String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("isEmi", "true");
        map.put("planId", str2);
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", str);
        addPaymentFlowToBundle(map, null);
        return map;
    }

    public static HashMap<String, String> getRedirectionParam() {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        return map;
    }

    public static HashMap<String, String> getSavedMandatePtcParam(String str, BankMandatePTCModel bankMandatePTCModel) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", SDKConstants.TYPE_BANK_MANDATE);
        map.put("REQUEST_TYPE", "NATIVE_SUBSCRIPTION");
        map.put("appCallbackUrl", "1");
        map.put("mandateAuthMode", bankMandatePTCModel.getMandateAuthMode());
        map.put("bankIfsc", bankMandatePTCModel.getBankIfsc());
        map.put("channelCode", bankMandatePTCModel.getChannelCode());
        map.put("ACCOUNT_TYPE", BankSharedPrefs.SOURCE_SAVINGS);
        map.put("USER_NAME", bankMandatePTCModel.getUserName());
        map.put("ACCOUNT_HOLDER_NAME", bankMandatePTCModel.getAccountHolderName());
        map.put(CJRPGTransactionRequestUtils.SUBSCRIPTION_ID, bankMandatePTCModel.getSubsId());
        map.put("saveForFuture", "1");
        map.put(UPI_ACC_REF_IF, bankMandatePTCModel.getUpiAccRefId());
        map.put("paymentFlow", PaymentCalcUtils.getFlowTypeWallet());
        return map;
    }

    public static HashMap<String, String> getTPWalletTranscationParam(String str, String str2, String str3) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", str);
        map.put("channelCode", str2);
        addPaymentFlowToBundle(map, str3);
        if (MerchantBL.getMerchantInstance().isAoaEnabled()) {
            map.put("REQUEST_TYPE", SDKConstants.AOA_REQUEST_TYPE);
        }
        return map;
    }

    public static JSONObject getTwoFaConfig(boolean z10, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SDKConstants.TWOFA_REQUIRED, z10);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(SDKConstants.PASSCODE_TOKEN, str);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static JSONObject getTwoFaConfigForPostpaid(String str, Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SDKConstants.POSTPAID_IS_SECURITY_SHIELD_VERIFIED, DirectPaymentBL.getInstance().isSecurityShieldVerifiedForPostpaid());
            if (str != null && !str.isEmpty()) {
                jSONObject.put(SDKConstants.POSTPAID_AUTH_TOKEN, str);
                return jSONObject;
            }
            DirectPaymentBL.getInstance().setHashGeneratedForPostpaidTransaction(true);
            DirectPaymentBL.getInstance().setTimeStampAtHashGeneration(System.currentTimeMillis() + "");
            jSONObject.put(SDKConstants.POSTPAID_AUTH_TOKEN, CryptoIdUtils.generateSHA256Hash(DeviceInfoUtils.getDeviceID(context) + DirectPaymentBL.getInstance().getCustomerId() + DirectPaymentBL.getInstance().getTimeStampAtHashGeneration()));
            return jSONObject;
        } catch (NoSuchAlgorithmException | JSONException unused) {
            return null;
        }
    }

    public static HashMap<String, String> getUPITransactionRequest(String str, String str2, String str3, String str4, BaseVpaDetail baseVpaDetail) {
        return DirectPaymentBL.getInstance().isNativeJsonRequestSupported() ? getUpiPushRequestParam(str, str2, str3, str4, baseVpaDetail) : getUpiPushRequestParamWebRedirection(str, str2, str3, baseVpaDetail, str4);
    }

    public static HashMap<String, String> getUpiCollectParam(String str) {
        return getUpiCollectParam(str, null);
    }

    public static HashMap<String, String> getUpiCollectWithAppParam(String str, String str2) {
        return getUpiCollectWithAppParam(str, str2, null);
    }

    public static HashMap<String, String> getUpiLiteParam(LRNDetail lRNDetail, String str, String str2) {
        VpaBankAccountDetail vPAAccount = UpiWalletHelper.INSTANCE.getVPAAccount(lRNDetail);
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", "UPI_LITE");
        map.put("channelCode", "push");
        map.put("requestType", "NATIVE");
        map.put(SEQ_NUMBER_NEW, str);
        map.put("deviceId", str2);
        if (vPAAccount != null) {
            map.put("payerAccount", vPAAccount.getVpaId());
            map.put(UPI_ACC_REF_IF, vPAAccount.getAccRefId());
            map.put("bank_name", vPAAccount.getBank());
            map.put(CREDIT_BLOCK_NEW, new Gson().toJson(vPAAccount));
        }
        if (SDKUtility.isAppInvokeFlow() && !TextUtils.isEmpty(DirectPaymentBL.getInstance().getPromoCodeBankOfferAI())) {
            map.put("promo_code", DirectPaymentBL.getInstance().getPromoCodeBankOfferAI());
        }
        addPaymentFlowToBundle(map, null);
        return map;
    }

    public static HashMap<String, String> getUpiPushParam(BaseVpaDetail baseVpaDetail) {
        return getUpiPushParam(baseVpaDetail, null);
    }

    public static HashMap<String, String> getUpiPushRequestParam(String str, String str2, String str3, String str4, BaseVpaDetail baseVpaDetail) {
        HashMap<String, String> upiPushParam = getUpiPushParam(baseVpaDetail, str4);
        upiPushParam.put("mpin", str);
        upiPushParam.put(SEQ_NUMBER_NEW, str2);
        upiPushParam.put("deviceId", str3);
        upiPushParam.put("requestType", "NATIVE");
        if (baseVpaDetail instanceof VpaDetail) {
            upiPushParam.put("accountNumber", upiPushParam.get("account_number"));
            upiPushParam.remove("account_number");
        }
        upiPushParam.put(Constants.EVENTS_BANK_NAME, upiPushParam.get("bank_name"));
        upiPushParam.remove("bank_name");
        upiPushParam.put(CREDIT_BLOCK_NEW, upiPushParam.get(CREDIT_BLOCK));
        upiPushParam.remove(CREDIT_BLOCK);
        upiPushParam.put("requestType", "NATIVE");
        return upiPushParam;
    }

    public static HashMap<String, String> getUpiPushRequestParamWebRedirection(String str, String str2, String str3, BaseVpaDetail baseVpaDetail) {
        return getUpiPushRequestParamWebRedirection(str, str2, str3, baseVpaDetail, null);
    }

    public static Boolean isTransparentWebivewPaymode(String str) {
        return (!DirectPaymentBL.getInstance().isTransparentWebviewEnabled() || str == null || !(str.equals("wallet") || str.equals(BaseViewModel.PaymentType.PPB) || str.equals("postpaid")) || DirectPaymentBL.getInstance().isStaticQrFlow()) ? Boolean.FALSE : Boolean.TRUE;
    }

    public static boolean isTxnStatusFlow(Context context) {
        return DirectPaymentBL.getInstance().isSubsCriptionFlow() && DeviceInfoUtils.isPaytmApp(context) && DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getAppInvokeDevice() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getAppInvokeDevice().equals(SDKConstants.DEEP_LINK_QR);
    }

    public static void killBroadcast(Activity activity) {
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        aedbszp.MY3jR.aXYSYCVY(activity.getApplicationContext()).zDWsfFRp(intent);
        if (!MerchantBL.getMerchantInstance().isTransparentAppInvoke() && !DirectPaymentBL.getInstance().isStaticQrFlow()) {
            activity.finish();
        }
        if (DirectPaymentBL.getInstance().isPennyDropFlow() && (activity instanceof PayActivityNew)) {
            activity.finish();
        }
    }

    public static void killPaytmSDK(Context context) {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().networkError();
        }
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).zDWsfFRp(intent);
    }

    public static void open2FAScreen(Activity activity, String str, String str2, Boolean bool, String str3) {
        open2FAScreen(activity, str, str2, bool, str3, null);
    }

    public static void openTxnSummaryActivity(Context context) {
        if (context != null) {
            showTxnSummary(context);
        }
    }

    public static void sendBackButtonClickedEvent(boolean z10, String str) {
        if (z10) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.BACK_FROM_OPT_SCREEN, str, "", AnalyticsEventUtils.getGAFlowType(), "", "", MerchantBL.getMerchantInstance().getMid()));
        } else {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "back_button_clicked", str, "", AnalyticsEventUtils.getGAFlowType(), "", "", MerchantBL.getMerchantInstance().getMid()));
        }
    }

    public static void sendCancelPaymentEvent(String str, String str2) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "cancel_payment", str2, str, UILoggerUtils.getPPIOwnerShipOrder(), AmountFormatUtils.findSum(UpiUtils.getUpiInstrumentCount()), AmountFormatUtils.findSum(UILoggerUtils.getCardCount()), MerchantBL.getMerchantInstance().getMid(), ConvenienceFeeController.getInstance().getCurrentConvFee() > 0.0d ? "Y" : "N", String.valueOf((System.currentTimeMillis() - DirectPaymentBL.getInstance().getTimeOfEnteringPGPage()) / 1000), DirectPaymentBL.getInstance().isPaytmIntentSupported() ? SDKConstants.GA_YES : SDKConstants.GA_NO));
    }

    public static void sendDefaultPaymodeGAEvent() {
        if (DirectPaymentBL.getInstance().getIsDefaultPaymodeEventTriggered().booleanValue() || MerchantBL.getMerchantInstance().isOffus() || DirectPaymentBL.getInstance().isPennyDropFlow() || DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap() == null || DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT) == null || DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT).first == null) {
            return;
        }
        boolean zEquals = PaymentCalcUtils.getFlowTypeWallet().equals("ADDANDPAY");
        String str = zEquals ? "ADD_MONEY" : "MERCHANT";
        DirectPaymentBL.getInstance().setDefaultPaymentInstrument((PaytmBaseView) DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT).first);
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.PG_DEFAULT_SELECTION, PaymentModeUtils.getPaymentInstrumentType(DirectPaymentBL.getInstance().getDefaultPaymentInstrument()), zEquals ? "Y" : "N", "", String.valueOf(CardEmiUtils.countSavedUpiWithMpinSet(str, true)), String.valueOf(CardEmiUtils.countSavedCardInstruments(str, "Debit Card")), MerchantBL.getMerchantInstance().getMid(), String.valueOf(CardEmiUtils.countSavedUpiWithMpinSet(str, false)), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME, ""));
        DirectPaymentBL.getInstance().setIsDefaultPaymodeEventTriggered(Boolean.TRUE);
    }

    public static void sendMultiPtcCalledEvent(ProcessTransactionInfo processTransactionInfo, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String orderId;
        if (str.equals(SDKConstants.GA_KEY_UPI) || str.equals(SDKConstants.GA_KEY_UPI_CC) || str.equals(SDKConstants.GA_KEY_UPI_WALLET)) {
            if (MerchantBL.getMerchantInstance().getMultiPTCEventStatus() == null) {
                MerchantBL.getMerchantInstance().setMultiPTCEventStatus(SDKConstants.MULTI_PTC_STATUS);
                return;
            }
            if (MerchantBL.getMerchantInstance().getMultiPTCEventStatus().equals(SDKConstants.MULTI_PTC_STATUS_PAY) || MerchantBL.getMerchantInstance().getMultiPTCEventStatus().equals(SDKConstants.MULTI_PTC_STATUS_SEND)) {
                return;
            }
            String str7 = "";
            if (processTransactionInfo != null) {
                if (processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getResultInfo() == null) {
                    str6 = "";
                    orderId = str6;
                } else {
                    String resultMsg = processTransactionInfo.getBody().getResultInfo().getResultMsg();
                    String resultCode = processTransactionInfo.getBody().getResultInfo().getResultCode();
                    orderId = MerchantBL.getMerchantInstance().getOrderId();
                    str7 = resultCode;
                    str6 = resultMsg;
                }
                str2 = SDKConstants.GA_MULTI_PTC_ERROR_CASE;
                str4 = str6;
                str3 = str7;
                str5 = orderId;
            } else {
                str2 = SDKConstants.GA_MULTI_PTC_FIRE;
                str3 = "";
                str4 = str3;
                str5 = str4;
            }
            String str8 = str2;
            MerchantBL.getMerchantInstance().setMultiPTCEventStatus(SDKConstants.MULTI_PTC_STATUS_SEND);
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", str8, str, (!DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk() || DirectPaymentBL.getInstance().getRequestClient() == null) ? SDKConstants.KEY_NON_DEFERRED : SDKConstants.KEY_DEFERRED, str3, str4, str5, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
        }
    }

    public static void sendOpenMpinErrorEvent(String str, String str2) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_MPIN_SCREEN_OPEN_ERROR, str, str2, Objects.equals(str, SDKConstants.MPIN_DEVICE_BINDING_ERROR) ? "Y" : "N", "", "", MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
    }

    public static void sendOpenMpinEvent() {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_MPIN_SCREEN_OPEN, "", "", "", "", "", MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
    }

    public static void sendPayClickedErrorGAEvent(String str, String str2) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.NATIVESDK_PAY_CLICKED_ERROR, filterUpiPayMethod(str), str2, AnalyticsEventUtils.getGAFlowType(), "", "", "", UpiUtils.getUpiSubPaymentType(str)));
    }

    public static void sendPayClickedGAEvent(String str, String str2) {
        sendPayClickedGAEvent(str, str2, "");
    }

    public static void sendPayCompleteGAEvent(String str, PaymentInstrument paymentInstrument) {
        if (paymentInstrument != null) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "pay_complete", paymentInstrument.getGaPaymentMethod() != null ? paymentInstrument.getGaPaymentMethod() : "", paymentInstrument.getGaPaymentMode(), AnalyticsEventUtils.getGAFlowType(), !TextUtils.isEmpty(str) ? str : SDKConstants.GA_PAY_COMPLETE_STATUS_UNKNOWN, PaymentCalcUtils.getFlowTypeWallet(), MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME, "", DirectPaymentBL.getInstance().isPaytmIntentSupported() ? SDKConstants.GA_YES : SDKConstants.GA_NO));
        } else {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "pay_complete", "", "", AnalyticsEventUtils.getGAFlowType(), !TextUtils.isEmpty(str) ? str : SDKConstants.GA_PAY_COMPLETE_STATUS_UNKNOWN, PaymentCalcUtils.getFlowTypeWallet(), MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME, "", DirectPaymentBL.getInstance().isPaytmIntentSupported() ? SDKConstants.GA_YES : SDKConstants.GA_NO));
        }
        if (DirectPaymentBL.getInstance().isPostpaidDeviceBindingInitiated()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.POSTPAID_DEVICE_BINDING_TXN_SUCCESS));
            DirectPaymentBL.getInstance().setPostpaidDeviceBindingInitiated(false);
        }
        if (DirectPaymentBL.getInstance().isDeviceBindingInitiated()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_TXN_SUCCESS));
            DirectPaymentBL.getInstance().setDeviceBindingInitiated(false);
        }
    }

    public static void sendPaymentOptionChangedGAEvent(PaytmBaseView paytmBaseView, String str) {
        if (DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap() == null || DirectPaymentBL.getInstance().isPennyDropFlow() || DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.SOURCE_PAYMENT_INSTRUMENT).first == null || DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.SOURCE_PAYMENT_INSTRUMENT).second == null) {
            return;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getItineraryEventsParams("", SDKConstants.NATIVESDK_USER_CHANGES, PaymentModeUtils.getPaymentInstrumentType(paytmBaseView), PaymentModeUtils.isInstrumentDefault(paytmBaseView) ? "Default" : str, AnalyticsEventUtils.getGAFlowType(), PaymentModeUtils.getPaymentInstrumentType((PaytmBaseView) DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.SOURCE_PAYMENT_INSTRUMENT).first), PaymentModeUtils.isInstrumentDefault((PaytmBaseView) DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.SOURCE_PAYMENT_INSTRUMENT).first) ? "Default" : (String) DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.SOURCE_PAYMENT_INSTRUMENT).second, MerchantBL.getMerchantInstance().getMid(), ""));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec  */
    public static void sendTransactionStatusEvent(ProcessTransactionInfo processTransactionInfo, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Exception exc;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String str7 = "N";
        String str8 = "";
        if (processTransactionInfo != null && processTransactionInfo.getBody() != null && processTransactionInfo.getBody().getTxnInfo() != null) {
            try {
                JSONObject jSONObject = new JSONObject(new Gson().toJson(processTransactionInfo.getBody().getTxnInfo()));
                strOptString = jSONObject.optString("STATUS");
                try {
                    if (strOptString.equals("TXN_FAILURE")) {
                        strOptString3 = jSONObject.optString(SDKConstants.GA_RESPCODE);
                        try {
                            strOptString2 = jSONObject.optString(SDKConstants.RESPMSG);
                            try {
                                if (processTransactionInfo.getBody().getResultInfo() == null) {
                                    str7 = "";
                                } else if (Boolean.TRUE.equals(processTransactionInfo.getBody().getResultInfo().getRetry())) {
                                    str7 = "Y";
                                }
                                str8 = strOptString3;
                            } catch (Exception e10) {
                                exc = e10;
                                LogUtility.printStackTrace(TAG, exc);
                                str5 = "";
                                str2 = strOptString;
                                str4 = strOptString2;
                                str3 = strOptString3;
                            }
                        } catch (Exception e11) {
                            exc = e11;
                            strOptString2 = "";
                        }
                    } else {
                        str7 = "";
                        strOptString2 = str7;
                    }
                    str5 = str7;
                    str3 = str8;
                    str2 = strOptString;
                    str4 = strOptString2;
                } catch (Exception e12) {
                    exc = e12;
                    strOptString2 = "";
                    strOptString3 = strOptString2;
                    LogUtility.printStackTrace(TAG, exc);
                    str5 = "";
                    str2 = strOptString;
                    str4 = strOptString2;
                    str3 = strOptString3;
                    String mid = MerchantBL.getMerchantInstance().getMid();
                    if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                        str6 = SDKConstants.GA_FLOWTYPE_SUBSCRIPTION;
                    } else {
                        str6 = SDKConstants.GA_FLOWTYPE_ONE_TIME;
                    }
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_TRANSACTION_STATUS_API_RESPONSE, str, str2, str3, str4, str5, mid, str6));
                }
            } catch (Exception e13) {
                exc = e13;
                strOptString = "";
                strOptString2 = strOptString;
            }
        } else if (processTransactionInfo == null || processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getResultInfo() == null) {
            str2 = "";
            str3 = str2;
            str4 = str3;
            str5 = str4;
        } else {
            String resultMsg = processTransactionInfo.getBody().getResultInfo().getResultMsg();
            String resultCode = processTransactionInfo.getBody().getResultInfo().getResultCode();
            str5 = Boolean.TRUE.equals(processTransactionInfo.getBody().getResultInfo().getRetry()) ? "Y" : "N";
            str2 = "";
            str4 = resultMsg;
            str3 = resultCode;
        }
        String mid2 = MerchantBL.getMerchantInstance().getMid();
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            str6 = SDKConstants.GA_FLOWTYPE_SUBSCRIPTION;
        } else {
            str6 = SDKConstants.GA_FLOWTYPE_ONE_TIME;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_TRANSACTION_STATUS_API_RESPONSE, str, str2, str3, str4, str5, mid2, str6));
    }

    public static void sendTwoFaEvent(String str) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "", str, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), "android", MerchantBL.getMerchantInstance().getMid()));
    }

    public static void sendUpiTransactionErrorEvent(JSONObject jSONObject, boolean z10, String str, String str2) {
        String strOptString;
        try {
            strOptString = jSONObject.optString("refId");
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            strOptString = "";
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_COMMON_PAY_API_ERROR, str, str2, strOptString, z10 ? "Y" : "N", "", MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
    }

    public static void sendUpiTransactionEvent(JSONObject jSONObject, boolean z10) {
        Exception exc;
        String strOptString;
        String str = "";
        try {
            strOptString = jSONObject.optString(z10 ? SDKConstants.PAYEE_VPA : "payeeVa");
            try {
                String strOptString2 = jSONObject.optString(z10 ? SDKConstants.PAYER_VPA : "payerVa");
                if (!TextUtils.isEmpty(strOptString2)) {
                    str = strOptString2.split("@")[1];
                }
            } catch (Exception e10) {
                exc = e10;
                LogUtility.printStackTrace(TAG, exc);
            }
        } catch (Exception e11) {
            exc = e11;
            strOptString = "";
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_UPI_TRANSACTION_SUBMITTED, strOptString, str, "", z10 ? "Y" : "N", "", MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
    }

    public static void setRenewMsg(View view, Context context) {
        if (DirectPaymentBL.getInstance().getSelectedPaymentMode() != null && DirectPaymentBL.getInstance().getSelectedPaymentMode().equals("ADDANDPAY") && DirectPaymentBL.getInstance().isPaytmOtpValidated() && MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo() != null && MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().containsKey(SDKConstants.KEY_SUBS_PAYMENT_VIA_WALLET) && MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.KEY_SUBS_PAYMENT_VIA_WALLET) != null) {
            ((TextView) view).setText(MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.KEY_SUBS_PAYMENT_VIA_WALLET));
            return;
        }
        if (DirectPaymentBL.getInstance().getSelectedPaymentMode() == null || !DirectPaymentBL.getInstance().getSelectedPaymentMode().equals("ADDANDPAY") || !DirectPaymentBL.getInstance().isPaytmOtpValidated() || DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getRenewMessage() == null) {
            view.setVisibility(8);
        } else {
            ((TextView) view).setText(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getRenewMessage());
        }
    }

    public static void showTxnSummary(Context context) {
        context.startActivity(new Intent(context, (Class<?>) TxnSummaryActivity.class));
    }

    public static HashMap<String, String> getCardsTranscationParam(String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        if (str2 != null) {
            map.put("authMode", str2);
        }
        if (z10) {
            map.put(SHORTCUTS_TRANSACTION, String.valueOf(true));
        }
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", str3);
        map.put("cardInfo", str4);
        map.put("storeInstrument", str5);
        if (!TextUtils.isEmpty(str6)) {
            map.put("planId", str6);
        }
        addPaymentFlowToBundle(map, str);
        if (MerchantBL.getMerchantInstance().isAoaEnabled()) {
            map.put("REQUEST_TYPE", SDKConstants.AOA_REQUEST_TYPE);
        }
        if (SDKUtility.isAppInvokeFlow() && !TextUtils.isEmpty(DirectPaymentBL.getInstance().getPromoCodeBankOfferAI())) {
            map.put("promo_code", DirectPaymentBL.getInstance().getPromoCodeBankOfferAI());
        }
        return map;
    }

    public static HashMap<String, String> getDigitalCreditParam(String str, String str2, String str3) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", str);
        map.put("mpin", str2);
        addPaymentFlowToBundle(map, null);
        if (MerchantBL.getMerchantInstance().isAoaEnabled()) {
            map.put("REQUEST_TYPE", SDKConstants.AOA_REQUEST_TYPE);
        }
        return map;
    }

    public static HashMap<String, String> getGiftVoucherParam(String str, String str2, String str3) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("paymentMode", str);
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        if (!TextUtils.isEmpty(str2)) {
            map.put("templateId", str2);
        }
        addPaymentFlowToBundle(map, str3);
        return map;
    }

    public static HashMap<String, String> getNBTranscationParam(String str, String str2, String str3) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", str);
        map.put("channelCode", str2);
        addPaymentFlowToBundle(map, str3);
        if (MerchantBL.getMerchantInstance().isAoaEnabled()) {
            map.put("REQUEST_TYPE", SDKConstants.AOA_REQUEST_TYPE);
        }
        if (SDKUtility.isAppInvokeFlow() && !TextUtils.isEmpty(DirectPaymentBL.getInstance().getPromoCodeBankOfferAI())) {
            map.put("promo_code", DirectPaymentBL.getInstance().getPromoCodeBankOfferAI());
        }
        return map;
    }

    public static HashMap<String, String> getPaymentsBankParam(String str, String str2, String str3) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        try {
            map.put("extendInfo", new JSONObject().put(USE_FD_PAYMODE, MerchantBL.getMerchantInstance().isUseFDasPaymode()).toString());
        } catch (JSONException unused) {
        }
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", str);
        map.put("mpin", str2);
        if (SDKUtility.isAppInvokeFlow() && !TextUtils.isEmpty(DirectPaymentBL.getInstance().getPromoCodeBankOfferAI())) {
            map.put("promo_code", DirectPaymentBL.getInstance().getPromoCodeBankOfferAI());
        }
        addPaymentFlowToBundle(map, str3);
        return map;
    }

    public static HashMap<String, String> getUpiCollectParam(String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", "UPI");
        map.put("channelCode", SDKConstants.PUSH_FROM_COLLECT);
        map.put("payerAccount", str);
        addPaymentFlowToBundle(map, str2);
        if (MerchantBL.getMerchantInstance().isAoaEnabled()) {
            map.put("REQUEST_TYPE", SDKConstants.AOA_REQUEST_TYPE);
        }
        if (SDKUtility.isAppInvokeFlow() && !TextUtils.isEmpty(DirectPaymentBL.getInstance().getPromoCodeBankOfferAI())) {
            map.put("promo_code", DirectPaymentBL.getInstance().getPromoCodeBankOfferAI());
        }
        return map;
    }

    public static HashMap<String, String> getUpiCollectWithAppParam(String str, String str2, String str3) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put(SDKConstants.KEY_MERCHANT_ID, MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", "UPI");
        map.put(SDKConstants.KEY_TRANS_ID, str);
        map.put(SDKConstants.KEY_CASHIER_REQUEST_ID, str2);
        if (str3 != null) {
            map.put("paymentFlow", str3);
        }
        return map;
    }

    public static HashMap<String, String> getUpiPushParam(BaseVpaDetail baseVpaDetail, String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("paymentMode", "UPI");
        map.put("channelCode", "push");
        if (baseVpaDetail instanceof VpaBankAccountDetail) {
            VpaBankAccountDetail vpaBankAccountDetail = (VpaBankAccountDetail) baseVpaDetail;
            map.put("payerAccount", vpaBankAccountDetail.getVpaId());
            map.put("ifsc", vpaBankAccountDetail.getIfsc());
            map.put(UPI_ACC_REF_IF, vpaBankAccountDetail.getAccRefId());
            map.put("bank_name", vpaBankAccountDetail.getBank());
            map.put(CREDIT_BLOCK, new Gson().toJson(vpaBankAccountDetail));
            if (vpaBankAccountDetail.isUpiCreditLine() != null && Boolean.TRUE.equals(vpaBankAccountDetail.isUpiCreditLine())) {
                map.put(IS_UPI_CREDIT_LINE, String.valueOf(vpaBankAccountDetail.isUpiCreditLine()));
            }
        } else if (baseVpaDetail instanceof VpaDetail) {
            VpaDetail vpaDetail = (VpaDetail) baseVpaDetail;
            map.put("payerAccount", vpaDetail.getName());
            map.put("ifsc", vpaDetail.getDefaultDebit().getIfsc());
            map.put("account_number", vpaDetail.getDefaultDebit().getAccount());
            map.put("bank_name", vpaDetail.getDefaultDebit().getBank());
            map.put(CREDIT_BLOCK, new Gson().toJson(vpaDetail));
        }
        if (SDKUtility.isAppInvokeFlow() && !TextUtils.isEmpty(DirectPaymentBL.getInstance().getPromoCodeBankOfferAI())) {
            map.put("promo_code", DirectPaymentBL.getInstance().getPromoCodeBankOfferAI());
        }
        addPaymentFlowToBundle(map, str);
        return map;
    }

    public static HashMap<String, String> getUpiPushRequestParamWebRedirection(String str, String str2, String str3, BaseVpaDetail baseVpaDetail, String str4) {
        HashMap<String, String> upiPushParam = getUpiPushParam(baseVpaDetail, str4);
        upiPushParam.put("mpin", str);
        upiPushParam.put(SEQ_NUMBER, str2);
        upiPushParam.put("device_id", str3);
        return upiPushParam;
    }

    public static void open2FAScreen(Activity activity, String str, String str2, Boolean bool, String str3, FDUIModel fDUIModel) {
        if (activity == null || !DeviceInfoUtils.isPaytmApp(activity)) {
            return;
        }
        if (str.equals(SDKConstants.WALLET_SCOPE_BANK_AUTH)) {
            sendTwoFaEvent(SDKConstants.GA_TWO_FA_WALLET_PAY_INITIATE);
        }
        if (bool != null && !bool.booleanValue()) {
            sendTwoFaEvent(SDKConstants.GA_TWO_FA_PASSCODE_SET_FLOW);
        }
        Bundle bundle = new Bundle();
        bundle.putString("scope", str);
        bundle.putSerializable(SDKConstants.AUTH_PASS_CODE_EXIST, bool);
        bundle.putString("flowType", str2);
        String merchantNameRegional = DirectPaymentBL.getInstance().getMerchantDetails() != null ? DirectPaymentBL.getInstance().getMerchantDetails().getMerchantNameRegional() : null;
        if (!TextUtils.isEmpty(str3)) {
            if (TextUtils.isEmpty(ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), merchantNameRegional))) {
                if (str.equals(SDKConstants.WALLET_SCOPE_BANK_AUTH)) {
                    bundle.putString("title", activity.getString(R.string.pg_passcode_screen_title_no_merchant_name, str3));
                } else if (str.equals("bank_txn") || str.equals(SDKConstants.DC_TXN_SCOPE)) {
                    bundle.putString("title", activity.getString(R.string.pg_passcode_screen_title_bank_no_merchant_name, str3));
                }
            } else if (str.equals(SDKConstants.WALLET_SCOPE_BANK_AUTH)) {
                bundle.putString("title", activity.getString(R.string.pg_passcode_screen_title, str3, ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), merchantNameRegional)));
            } else if (str.equals("bank_txn") || str.equals(SDKConstants.DC_TXN_SCOPE)) {
                bundle.putString("title", activity.getString(R.string.pg_passcode_screen_title_bank, str3, ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), merchantNameRegional)));
            }
        }
        if (PaytmSDK.getmBankAuthFlowCallbackListener() != null) {
            PaytmSDK.getmBankAuthFlowCallbackListener().openBankPasscodeScreen(activity, bundle, fDUIModel);
        }
    }

    public static void sendPayClickedGAEvent(String str, String str2, String str3) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "pay_clicked", str, str2, AnalyticsEventUtils.getGAFlowType(), ConvenienceFeeController.getInstance().getCurrentConvFee() > 0.0d ? "Y" : "N", PaymentCalcUtils.getFlowTypeWallet(), MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME, str3, DirectPaymentBL.getInstance().isPaytmIntentSupported() ? SDKConstants.GA_YES : SDKConstants.GA_NO));
    }

    public static HashMap<String, String> getUpiPushRequestParam(String str, String str2, String str3, BaseVpaDetail baseVpaDetail) {
        return getUpiPushRequestParam(str, str2, str3, null, baseVpaDetail);
    }

    public static void startPayActivity(Context context) {
    }
}
