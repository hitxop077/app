package net.one97.paytm.nativesdk.common.Requester;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardData;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.GAEventUtils;
import net.one97.paytm.nativesdk.Utils.LastUsedPaymodeHelper;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.RiskExtendedInfoHolder;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.Utils.UPIErrorBottomSheetUtils;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.CreateOrderResponse;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.uilogger.UiLoggerEvent;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.TranscationListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.BankForm;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;
import net.one97.paytm.nativesdk.transcation.NativePlusPayActivity;
import net.one97.paytm.nativesdk.transcation.PayActivityNew;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class TransactionProcessor {
    private static final String TAG = "TransactionProcessor";
    private PaytmAssistParams assistParams;
    private CardData cardDetails;
    private Context context;
    private VpaBankAccountDetail currentUpiDetails;
    private String emiPlanBody;
    private boolean isLoaderVisible;
    private boolean isVisaSingleClickEnabled;
    private TranscationListener listener;
    private JSONObject offerBody;
    private PaymentInstrument paymentInstrument;
    private ArrayList<PaymentIntent> paymentIntent;
    private String paymentType;
    private String riskConvenienveFee;
    private String riskExtendInfo;
    private boolean setCancelAndDeselectWallet;
    private TransactionListener transactionListener;
    private TransactionProcessorListener transactionProcessorListener;
    private VpaBankAccountDetail upiWalletVpaDetail;
    private String instantDiscountIfAny = "";
    private boolean savedCardTransaction = false;
    private boolean isCoFTConsentGiven = false;
    private boolean isEligibleForCoFT = false;
    private long transactionStartTime = -1;
    private int errorCode = 0;
    private boolean isOfflineMerchant = false;
    private boolean userConsentOnConvertAddNPay = false;
    private boolean isMandateNativeFlow = false;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass4 implements OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener {
        final /* synthetic */ View val$buttonView;

        public AnonymousClass4(View view) {
            this.val$buttonView = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$deviceBindingFailure$0(Object obj) {
            TransactionProcessor.this.closeSDKDeviceBindingFail();
        }

        @Override // net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener
        public void deviceBindingFailure(boolean z10) {
            if (z10) {
                DirectPaymentBL.getInstance().setDeviceBindingInitiated(false);
            }
            NativeSDKRepository.INSTANCE.getInstance().notifyServerAboutCloseOrder(TransactionProcessor.this.context, new OnSuccessListener() { // from class: net.one97.paytm.nativesdk.common.Requester.MY3jR
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.eszJ2B0a.lambda$deviceBindingFailure$0(obj);
                }
            });
        }

        @Override // net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener
        public void deviceBindingSuccess(boolean z10) {
            if (z10) {
                DirectPaymentBL.getInstance().setDeviceBindingInitiated(true);
            }
            TransactionProcessor transactionProcessor = TransactionProcessor.this;
            transactionProcessor.handleProcessTransaction(transactionProcessor.paymentType, this.val$buttonView);
        }

        @Override // net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener
        public void deviceBindingSuccess(boolean z10, boolean z11) {
        }
    }

    public TransactionProcessor(Context context, TransactionListener transactionListener) {
        this.context = context;
        this.transactionListener = transactionListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPayFragment(ProcessTransactionInfo processTransactionInfo) {
        if (!(this.context instanceof PayFragmentInteractor) || DirectPaymentBL.getInstance().isStaticQrFlow()) {
            Intent intent = new Intent(this.context, (Class<?>) PayActivityNew.class);
            intent.putExtra("Recharge_Payment_info", this.paymentInstrument);
            intent.putExtra(SDKConstants.EXTRA_ASSIST_PARAMS, this.assistParams);
            intent.putExtra(SDKConstants.EXTRA_NEW_FLOW, true);
            intent.putExtra(SDKConstants.KEY_PAYMODE, this.paymentType);
            intent.putExtra(SDKConstants.EXTRA_BANK_FORM_ITEM, processTransactionInfo.getBody().getBankForm().getRedirectForm());
            ((Activity) this.context).startActivityForResult(intent, 11);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(SDKConstants.EXTRA_NEW_FLOW, true);
        bundle.putString(SDKConstants.KEY_PAYMODE, this.paymentType);
        this.paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS_REDIRECTION);
        bundle.putSerializable("Recharge_Payment_info", this.paymentInstrument);
        bundle.putSerializable(SDKConstants.EXTRA_BANK_FORM_ITEM, processTransactionInfo.getBody().getBankForm().getRedirectForm());
        PaytmAssistParams paytmAssistParams = this.assistParams;
        if (paytmAssistParams != null) {
            bundle.putString("BANK_CODE", paytmAssistParams.getBankCode());
            bundle.putString(SDKConstants.PAY_TYPE, this.assistParams.getPayType());
            bundle.putString("cardType", this.assistParams.getCardType());
        }
        if (processTransactionInfo.getBody() != null && processTransactionInfo.getBody().getRiskContent() != null) {
            bundle.putString(SDKConstants.EVENT_LINK_ID, processTransactionInfo.getBody().getRiskContent().getEventLinkId());
        }
        ((PayFragmentInteractor) this.context).addPayFragment(bundle);
    }

    private void callCoftEventAfterSuccessPayment(ProcessTransactionInfo processTransactionInfo) {
        if (processTransactionInfo == null || processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getResultInfo() == null || !Objects.equals(processTransactionInfo.getBody().getResultInfo().getResultMsg(), "Success")) {
            return;
        }
        if (DirectPaymentBL.getInstance().getCoftConsentPopUpOpened()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.ADDNEW_CARD_PAYMENT_SUCCESS_POST_POPUP));
        } else {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, "addnew_card_payment_success"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForDeviceBinding(View view) {
        PayUtility.checkIfDeviceBindingExistOAuth((Activity) this.context, new AnonymousClass4(view), SDKConstants.FLOW_NAME_RISK_VERIFIER);
    }

    private void cleanTokenforUpiU66(JSONObject jSONObject, String str) {
        if (!this.paymentType.equalsIgnoreCase(BaseViewModel.PaymentType.UPI_PUSH) || DirectPaymentBL.getInstance().isSubsCriptionFlow() || str == null || jSONObject == null) {
            return;
        }
        try {
            if (!ValidationUtils.getIfErrorCodeInList(str, GTMLoader.getString(SDKConstants.PG_UPI_CLEAN_TOKEN_ERROR_CODES, SDKConstants.PG_UPI_CLEAN_TOKEN_ERROR_DEFAULT)) || PaytmSDK.getUpiCallBackListener() == null) {
                return;
            }
            PaytmSDK.getUpiCallBackListener().onUpiPushTxnFailure((Activity) this.context, MerchantBL.getMerchantInstance().getAmount(), new CustomVolleyError(jSONObject.toString()));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeSDKDeviceBindingFail() {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onBackPressedCancelTransaction();
        }
        SDKUtility.closePGScreen(this.context);
    }

    private void createOrderFromVertical(final View view) {
        PaytmSDKRequestClient.CallbackData callbackData = new PaytmSDKRequestClient.CallbackData();
        callbackData.setPaymentIntents(getPaymentIntent());
        callbackData.setRcf(AmountFormatUtils.parseDouble(getRiskConvenienveFee()));
        try {
            JSONObject jSONObject = this.offerBody;
            if (jSONObject != null) {
                callbackData.setOfferBody(jSONObject);
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        SDKUtility.addAccessAndRefID(callbackData);
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, SDKConstants.CHECKOUT_API_REQUEST_PAYMENT_INTENT + new Gson().toJson(callbackData.getPaymentIntents()), SDKConstants.EventType.LocalLog);
        new Gson().toJson(callbackData.getPaymentIntents());
        DirectPaymentBL.getInstance().getRequestClient().doCheckout(callbackData, new PaytmSDKRequestClient.OnCheckoutResponse() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.3
            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OnCheckoutResponse
            public void onCheckoutError(PaytmSDKRequestClient.ApiResponseError apiResponseError) {
                TransactionProcessor.this.hideLoaderOnPayButton();
                if (TransactionProcessor.this.context instanceof PaytmSDKRequestClient.OnCheckoutResponse) {
                    ((PaytmSDKRequestClient.OnCheckoutResponse) TransactionProcessor.this.context).onCheckoutError(apiResponseError);
                } else {
                    SDKUtility.handleVerticalError(apiResponseError, TransactionProcessor.this.context);
                }
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OnCheckoutResponse
            public void onCheckoutSuccess(PaytmSDKRequestClient.CheckoutResponseData checkoutResponseData) {
                if (checkoutResponseData == null || checkoutResponseData.getCreateOrderResponse() == null || checkoutResponseData.getCreateOrderResponse().getNative_withdraw_details() == null) {
                    Intent intent = new Intent("kill");
                    intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
                    aedbszp.MY3jR.aXYSYCVY(TransactionProcessor.this.context).zDWsfFRp(intent);
                    if (TransactionProcessor.this.context instanceof Activity) {
                        ((Activity) TransactionProcessor.this.context).finish();
                    }
                    if (DirectPaymentBL.getInstance().getOrderCreatedListener() != null) {
                        DirectPaymentBL.getInstance().getOrderCreatedListener().onOrderCreationError(new CustomVolleyError(TransactionProcessor.this.context.getResources().getString(R.string.pg_native_disabled_error)), null);
                        return;
                    }
                    return;
                }
                CreateOrderResponse createOrderResponse = checkoutResponseData.getCreateOrderResponse();
                MerchantBL.getMerchantInstance().setTxnToken(createOrderResponse.getNative_withdraw_details().getTxnToken());
                if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && TransactionProcessor.this.isMandateNativeFlow) {
                    TransactionProcessor.this.paymentInstrument.getmPGParams().put(CJRPGTransactionRequestUtils.SUBSCRIPTION_ID, createOrderResponse.getNative_withdraw_details().getSubscriptionId());
                }
                if (DirectPaymentBL.getInstance().getOrderCreatedListener() != null) {
                    DirectPaymentBL.getInstance().getOrderCreatedListener().onOrderCreated(createOrderResponse);
                }
                MerchantBL.getMerchantInstance().setMid(checkoutResponseData.getCreateOrderResponse().getMID());
                MerchantBL.getMerchantInstance().setOrderId(checkoutResponseData.getCreateOrderResponse().getORDER_ID());
                TransactionProcessor.this.paymentInstrument.setOrderId(MerchantBL.getMerchantInstance().getOrderId());
                TransactionProcessor.this.paymentInstrument.setmPGUrlToHit(NetworkUrlUtils.addAuthDefaultParams(TransactionProcessor.this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())));
                TransactionProcessor.this.updatePGParamsAfterOrderCreation();
                if (checkoutResponseData.getCreateOrderResponse().getRiskVerificationMethod() != null && checkoutResponseData.getCreateOrderResponse().getRiskVerificationMethod().equalsIgnoreCase(SDKConstants.RISK_VERIFICATION_METHOD_DEVICE_BINDING)) {
                    TransactionProcessor.this.checkForDeviceBinding(view);
                } else {
                    TransactionProcessor transactionProcessor = TransactionProcessor.this;
                    transactionProcessor.handleProcessTransaction(transactionProcessor.paymentType, view);
                }
            }
        });
    }

    private void dismissSheet() {
        TranscationListener transcationListener = this.listener;
        if (transcationListener != null) {
            transcationListener.dismissSheet();
        }
    }

    private void doUIOperationOnRetry(ProcessTransactionInfo processTransactionInfo, Boolean bool) {
        Context context = this.context;
        if (!(context instanceof ActivityInteractor)) {
            UILoggerUtils.sendPayCompleteUILoggerEvent(context, "Failed", this.paymentInstrument, this.paymentType, processTransactionInfo.getBody().getResultCode());
            PayUtility.sendPayCompleteGAEvent(SDKConstants.GA_PAY_COMPLETE_STATUS_FAILURE, this.paymentInstrument);
            finishSdk((Activity) this.context, null, null, true);
            return;
        }
        if (this.paymentType.equals("UPI_LITE")) {
            ((ActivityInteractor) this.context).disableUpiWalletPayOption();
        }
        hideLoaderOnPayButton();
        if (bool.booleanValue() && !MerchantBL.getMerchantInstance().isOffus() && "NONE".equals(DirectPaymentBL.getInstance().getPaymentFlowBankOffer())) {
            ((ActivityInteractor) this.context).onPaymentFailed(processTransactionInfo.getBody().getResultInfo().getResultMsgRegionalSafe(), SDKConstants.DEVICE_BINDING_ERROR, this);
        } else {
            ((ActivityInteractor) this.context).onPaymentFailed(processTransactionInfo.getBody().getResultInfo().getResultMsgRegionalSafe(), processTransactionInfo.getBody().getResultInfo().getResultCode(), this);
        }
    }

    private void finishSdk(Activity activity, String str, String str2, boolean z10) {
        if (DirectPaymentBL.getInstance().isCustSdkUpiPush()) {
            if (z10) {
                sendUiLoggerLogCustomSDK("fail");
            } else {
                sendUiLoggerLogCustomSDK("success");
            }
        }
        PayUtility.finishSdk(activity, str, str2);
    }

    private String getRiskConvenienveFee() {
        return this.riskConvenienveFee;
    }

    private String getRiskInfoKey() {
        return DirectPaymentBL.getInstance().isNativeJsonRequestSupported() ? PayUtility.RISK_INFO_NATIVE_PLUS : "risk_extended_info";
    }

    private String getThreeDSDetails(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(SDKConstants.THREE_DS_DETAILS, NetworkUrlUtils.getThreeDSDetails(this.context));
            return jSONObject.toString();
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return str;
        }
    }

    private String getTransactionResponseCode(JSONObject jSONObject) {
        return jSONObject.optString(SDKConstants.GA_RESPCODE);
    }

    private String getUpdatedRequestBody(String str, String str2) {
        String threeDSDetails = getThreeDSDetails(str);
        if (this.userConsentOnConvertAddNPay) {
            threeDSDetails = getUpdatedRequestBodyForUpiConvertToAddNPay(threeDSDetails);
        }
        if (this.isEligibleForCoFT && BaseViewModel.PaymentType.CARD.equals(this.paymentType)) {
            threeDSDetails = getUpdatedRequestForCoFTConsent(threeDSDetails);
        }
        if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
            threeDSDetails = getUpdatedRequestForPennyDrop(threeDSDetails);
        }
        if ("wallet".equals(this.paymentType)) {
            threeDSDetails = getUpdatedRequestforTwoFaFlow(threeDSDetails);
        }
        if (DirectPaymentBL.getInstance().isPluginTransaction() && "UPI_LITE".equals(this.paymentType)) {
            threeDSDetails = getUpdatedRequestForUpiPluginFlow(threeDSDetails);
        }
        if (PaymentCalcUtils.getActualTransactionType().equalsIgnoreCase("HYBRID")) {
            threeDSDetails = getUpdatedRequestBodyForHybridFlow(this.paymentType, threeDSDetails, this.paymentInstrument);
        }
        if ("postpaid".equals(this.paymentType)) {
            threeDSDetails = getUpdatedRequestforPostpaidTwoFaFlow(threeDSDetails);
        }
        if ("ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && DirectPaymentBL.getInstance().isNeedToAddOneRupee()) {
            threeDSDetails = getUpdatedRequestForOneRupeeAddition(threeDSDetails);
        }
        if (TextUtils.isEmpty(str2)) {
            return threeDSDetails;
        }
        try {
            JSONObject jSONObject = new JSONObject(threeDSDetails);
            jSONObject.put("oneClickInfo", new JSONObject(str2));
            return jSONObject.toString();
        } catch (Exception unused) {
            return threeDSDetails;
        }
    }

    private String getUpdatedRequestBodyForHybridFlow(String str, String str2, PaymentInstrument paymentInstrument) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            jSONObject.put("paymentFlow", "HYBRID");
            jSONObject.put(SDKConstants.HYBRID_PAYMODE_DETAILS, PayUtility.getHybridPaymodeDetails(str, paymentInstrument));
            return jSONObject.toString();
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return str2;
        }
    }

    private String getUpdatedRequestBodyForUpiConvertToAddNPay(String str) {
        try {
            if (this.userConsentOnConvertAddNPay) {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        jSONObject.put("convertToAddAndPayTxn", this.userConsentOnConvertAddNPay);
                        str = jSONObject.toString();
                        return str;
                    } catch (Exception e10) {
                        LogUtility.printStackTrace(TAG, e10);
                    }
                } catch (JSONException e11) {
                    LogUtility.printStackTrace(TAG, e11);
                }
            }
        } catch (Exception e12) {
            LogUtility.printStackTrace(TAG, e12);
        }
        return str;
    }

    private String getUpdatedRequestForCoFTConsent(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(PayUtility.COFT_CONSENT, APIReqtGenerator.createJSONForCoFTConsent(this.context, this.isCoFTConsentGiven));
            return jSONObject.toString();
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return str;
        } catch (Exception e11) {
            LogUtility.printStackTrace(TAG, e11);
            return str;
        }
    }

    private String getUpdatedRequestForOneRupeeAddition(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(PayUtility.ADD_ONE_RUPEE, true);
            return jSONObject.toString();
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return str;
        }
    }

    private String getUpdatedRequestForPennyDrop(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("value", MerchantBL.getMerchantInstance().getAmount());
            jSONObject2.put(PayUtility.CURRENCY, "INR");
            jSONObject.put("txnAmount", jSONObject2);
            jSONObject.put(PayUtility.WEBSITE, "retail");
            return jSONObject.toString();
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return str;
        }
    }

    private String getUpdatedRequestForUpiPluginFlow(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(SDKConstants.FLOW_IDENTIFIER, SDKConstants.PLUGIN);
            return jSONObject.toString();
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return str;
        }
    }

    private String getUpdatedRequestforPostpaidTwoFaFlow(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(SDKConstants.TWOFA_CONFIG, PayUtility.getTwoFaConfigForPostpaid(this.paymentInstrument.getAuthToken(), this.context));
            return jSONObject.toString();
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return str;
        }
    }

    private String getUpdatedRequestforTwoFaFlow(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(SDKConstants.TWOFA_CONFIG, PayUtility.getTwoFaConfig(this.paymentInstrument.isTwoFaRequired(), this.paymentInstrument.getPassCodeToken()));
            return jSONObject.toString();
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBankTypeTransaction(final ProcessTransactionInfo processTransactionInfo, View view) {
        if (processTransactionInfo == null || processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getBankForm() == null) {
            handlePaymentTransaction(processTransactionInfo, null);
            return;
        }
        BankForm bankForm = processTransactionInfo.getBody().getBankForm();
        if (bankForm != null && bankForm.getDisplayField() != null && bankForm.getDisplayField().getAmount() != null && SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("transaction_amount", bankForm.getDisplayField().getAmount()));
        }
        if (!"direct".equalsIgnoreCase(bankForm.getPageType()) || bankForm.getDirectForms() == null || bankForm.getDirectForms().isEmpty()) {
            if (processTransactionInfo.getBody().getBankForm().getRedirectForm() == null) {
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, SDKConstants.HE_PTC_BANKTYPE_ERROR, SDKConstants.EventType.LocalLog);
                handleErrorResponse(processTransactionInfo, view, null);
                hideLoaderOnPayButton();
                return;
            }
            if (DirectPaymentBL.getInstance().getIsNewDebitCreditCard()) {
                callCoftEventAfterSuccessPayment(processTransactionInfo);
            }
            TranscationListener transcationListener = this.listener;
            if (transcationListener != null) {
                transcationListener.redirect(new Function0<Unit>() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.12
                    @Override // kotlin.jvm.functions.Function0
                    public Unit invoke() {
                        TransactionProcessor.this.addPayFragment(processTransactionInfo);
                        return null;
                    }
                });
                return;
            } else {
                addPayFragment(processTransactionInfo);
                return;
            }
        }
        this.paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS_DIRECT);
        if (DirectPaymentBL.getInstance().getIsNewDebitCreditCard()) {
            callCoftEventAfterSuccessPayment(processTransactionInfo);
        }
        Context context = this.context;
        if (context == null || ((Activity) context).isFinishing()) {
            return;
        }
        Intent intent = new Intent(this.context, (Class<?>) NativePlusPayActivity.class);
        intent.putExtra(SDKConstants.EXTRA_PROCESSTRANSACTION_INFO, processTransactionInfo);
        intent.putExtra(SDKConstants.KEY_PAYMODE, this.paymentType);
        intent.putExtra(SDKConstants.EXTRA_ASSIST_PARAMS, this.assistParams);
        intent.putExtra("Recharge_Payment_info", this.paymentInstrument);
        ((Activity) this.context).startActivityForResult(intent, InstrumentActivity.PAYACTIVITY_REQUEST_CODE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x004c A[PHI: r0
  0x004c: PHI (r0v1 java.lang.Boolean) = (r0v0 java.lang.Boolean), (r0v0 java.lang.Boolean), (r0v0 java.lang.Boolean), (r0v16 java.lang.Boolean) binds: [B:3:0x0005, B:5:0x000b, B:7:0x0015, B:12:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    public void handleErrorResponse(ProcessTransactionInfo processTransactionInfo, View view, String str) {
        String resultMsg;
        boolean zSendDeviceBindingTxnFailureEvent;
        Boolean retry = Boolean.FALSE;
        if (processTransactionInfo == null || processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getResultInfo() == null) {
            resultMsg = null;
        } else {
            if (processTransactionInfo.getBody().getResultInfo().getRetry() != null) {
                retry = processTransactionInfo.getBody().getResultInfo().getRetry();
            }
            if (processTransactionInfo.getBody().getResultInfo().getResultMsg() != null) {
                resultMsg = processTransactionInfo.getBody().getResultInfo().getResultMsg();
            } else {
                resultMsg = null;
            }
        }
        if (processTransactionInfo != null) {
            try {
                if (processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getTxnInfo() == null) {
                    zSendDeviceBindingTxnFailureEvent = false;
                } else {
                    JSONObject jSONObject = new JSONObject(new Gson().toJson(processTransactionInfo.getBody().getTxnInfo()));
                    zSendDeviceBindingTxnFailureEvent = sendDeviceBindingTxnFailureEvent(jSONObject);
                    try {
                        if (!jSONObject.optString("BANKRESULTINFO").isEmpty()) {
                            cleanTokenforUpiU66(jSONObject, new JSONObject(jSONObject.optString("BANKRESULTINFO")).optString("bankResultCode"));
                        }
                    } catch (Exception e10) {
                        e = e10;
                        e.printStackTrace();
                    }
                }
            } catch (Exception e11) {
                e = e11;
                zSendDeviceBindingTxnFailureEvent = false;
            }
        } else {
            zSendDeviceBindingTxnFailureEvent = false;
        }
        if (processTransactionInfo == null || processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getResultInfo() == null) {
            PayUtility.sendPayClickedErrorGAEvent(this.paymentInstrument.getGaPaymentMethod(), "timeout");
            PayUtility.sendPayCompleteGAEvent(SDKConstants.GA_PAY_COMPLETE_STATUS_FAILURE, this.paymentInstrument);
            UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, "Failed", this.paymentInstrument, this.paymentType, null);
            if (SDKUtility.isAppInvokeFlow()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PTC_ERROR, SDKConstants.API_TIME_OUT));
            }
            finishSdk((Activity) this.context, null, null, true);
            return;
        }
        if (retry.booleanValue()) {
            PayUtility.sendPayClickedErrorGAEvent(this.paymentInstrument.getGaPaymentMethod(), processTransactionInfo.getBody().getResultInfo().getResultMsg());
            if (SDKUtility.isAppInvokeFlow()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PTC_ERROR, processTransactionInfo.getBody().getResultInfo().getResultMsg()));
            }
            if (zSendDeviceBindingTxnFailureEvent || str == null || str.isEmpty()) {
                doUIOperationOnRetry(processTransactionInfo, Boolean.valueOf(zSendDeviceBindingTxnFailureEvent));
                return;
            }
            try {
                handleUpiError(str, processTransactionInfo, zSendDeviceBindingTxnFailureEvent);
                return;
            } catch (Exception e12) {
                doUIOperationOnRetry(processTransactionInfo, Boolean.valueOf(zSendDeviceBindingTxnFailureEvent));
                e12.printStackTrace();
                return;
            }
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PTC_ERROR, "Failed"));
        }
        if (processTransactionInfo.getBody().getTxnInfo() == null) {
            UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, "Failed", this.paymentInstrument, this.paymentType, null);
            PayUtility.sendPayCompleteGAEvent(SDKConstants.GA_PAY_COMPLETE_STATUS_FAILURE, this.paymentInstrument);
            if (isUpiPayMode()) {
                finishSdk((Activity) this.context, null, resultMsg, false);
                return;
            } else {
                finishSdk((Activity) this.context, null, null, false);
                return;
            }
        }
        String json = new Gson().toJson(processTransactionInfo.getBody().getTxnInfo());
        try {
            JSONObject jSONObject2 = new JSONObject(json);
            PayUtility.sendPayCompleteGAEvent(jSONObject2.optString(SDKConstants.GA_RESPCODE, SDKConstants.GA_PAY_COMPLETE_STATUS_FAILURE), this.paymentInstrument);
            UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, "Failed", this.paymentInstrument, this.paymentType, getTransactionResponseCode(jSONObject2));
        } catch (JSONException e13) {
            e13.printStackTrace();
            PayUtility.sendPayCompleteGAEvent(SDKConstants.GA_PAY_COMPLETE_STATUS_FAILURE, this.paymentInstrument);
            UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, "Failed", this.paymentInstrument, this.paymentType, null);
        }
        if (isUpiPayMode()) {
            postDataOnCallBack(processTransactionInfo, json, resultMsg, true);
        } else {
            postDataOnCallBack(processTransactionInfo, json, null, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePaymentTransaction(final ProcessTransactionInfo processTransactionInfo, View view) {
        if (processTransactionInfo != null && processTransactionInfo.getBody() != null && processTransactionInfo.getBody().getBankForm() != null) {
            BankForm bankForm = processTransactionInfo.getBody().getBankForm();
            if (bankForm != null && bankForm.getDisplayField() != null && bankForm.getDisplayField().getAmount() != null && SDKUtility.isAppInvokeFlow()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("transaction_amount", bankForm.getDisplayField().getAmount()));
            }
            if (processTransactionInfo.getBody().getBankForm().getRedirectForm() == null) {
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, SDKConstants.HE_PTC_BANKTYPE_ERROR, SDKConstants.EventType.LocalLog);
                handleErrorResponse(processTransactionInfo, view, null);
                hideLoaderOnPayButton();
                return;
            } else {
                TranscationListener transcationListener = this.listener;
                if (transcationListener != null) {
                    transcationListener.redirect(new Function0<Unit>() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.10
                        @Override // kotlin.jvm.functions.Function0
                        public Unit invoke() {
                            TransactionProcessor.this.addPayFragment(processTransactionInfo);
                            return null;
                        }
                    });
                    return;
                } else {
                    addPayFragment(processTransactionInfo);
                    return;
                }
            }
        }
        if (processTransactionInfo == null || processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getTxnInfo() == null) {
            PayUtility.sendPayCompleteGAEvent(SDKConstants.GA_PAY_COMPLETE_STATUS_UNKNOWN, this.paymentInstrument);
            UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN, this.paymentInstrument, this.paymentType, null);
            if (!isUpiPayMode() || processTransactionInfo == null || processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getResultInfo() == null) {
                finishSdk((Activity) this.context, null, null, false);
                return;
            } else {
                finishSdk((Activity) this.context, null, processTransactionInfo.getBody().getResultInfo().getResultMsg(), false);
                return;
            }
        }
        String json = new Gson().toJson(processTransactionInfo.getBody().getTxnInfo());
        String resultMsg = processTransactionInfo.getBody().getResultInfo() != null ? processTransactionInfo.getBody().getResultInfo().getResultMsg() : null;
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("STATUS");
            if (!TextUtils.isEmpty(strOptString)) {
                boolean zIsWalletForReactivation = PaymentModeUtils.isWalletForReactivation(DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey()));
                if (strOptString.equals("TXN_FAILURE")) {
                    UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, "Failed", this.paymentInstrument, this.paymentType, getTransactionResponseCode(jSONObject));
                    sendDeviceBindingTxnFailureEvent(jSONObject);
                    sendTwoFaTxnStatusEvent(SDKConstants.GA_TWO_FA_PAYMENT_FAILURE);
                    if (shouldPostpaidEventAfterOnBoardingBeSent(this.paymentType)) {
                        AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_TXN_FAILURE);
                        DirectPaymentBL.getInstance().setPPSignupSuccessEventToBeSent(false);
                    }
                    if (zIsWalletForReactivation) {
                        if (DirectPaymentBL.getInstance().isWalletChecked()) {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_TNX_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, this.paymentType, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                        } else if (DirectPaymentBL.getInstance().isWalletReactivationFailed()) {
                            AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_2ND_INS_TNX_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, this.paymentType, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable());
                        }
                    }
                } else if (strOptString.equals("TXN_SUCCESS")) {
                    UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, "Success", this.paymentInstrument, this.paymentType, getTransactionResponseCode(jSONObject));
                    sendDeviceBindingTxnStatusEvent();
                    sendTwoFaTxnStatusEvent(SDKConstants.GA_TWO_FA_PAYMENT_SUCCESSFUL);
                    putLastUsedInSharedPref();
                    if (shouldPostpaidEventAfterOnBoardingBeSent(this.paymentType)) {
                        AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_SUCCESSFULL_PAY, this.paymentType);
                        DirectPaymentBL.getInstance().setPPSignupSuccessEventToBeSent(false);
                    }
                    if (zIsWalletForReactivation) {
                        if (DirectPaymentBL.getInstance().isWalletChecked()) {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_TNX_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, this.paymentType, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                        } else if (DirectPaymentBL.getInstance().isWalletReactivationFailed()) {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_2ND_INS_TNX_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, this.paymentType, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                        }
                    }
                } else if (strOptString.equals("PENDING")) {
                    UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, "Pending", this.paymentInstrument, this.paymentType, getTransactionResponseCode(jSONObject));
                    sendTwoFaTxnStatusEvent(SDKConstants.GA_TWO_FA_PAYMENT_PENDING);
                } else {
                    UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN, this.paymentInstrument, this.paymentType, getTransactionResponseCode(jSONObject));
                }
            }
            PayUtility.sendPayCompleteGAEvent(jSONObject.optString(SDKConstants.GA_RESPCODE, SDKConstants.GA_PAY_COMPLETE_STATUS_UNKNOWN), this.paymentInstrument);
        } catch (JSONException unused) {
            UILoggerUtils.sendPayCompleteUILoggerEvent(this.context, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN, this.paymentInstrument, this.paymentType, null);
            PayUtility.sendPayCompleteGAEvent(SDKConstants.GA_PAY_COMPLETE_STATUS_UNKNOWN, this.paymentInstrument);
        }
        postDataOnCallBack(processTransactionInfo, json, resultMsg, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleProcessTransaction(String str, View view) {
        handleProcessTransaction(str, view, null);
    }

    private void handleUpiError(String str, final ProcessTransactionInfo processTransactionInfo, boolean z10) {
        try {
            if (isUpiCheckStatusPaymentType()) {
                NativeSDKRepository companion = NativeSDKRepository.INSTANCE.getInstance();
                boolean zIsSubsCriptionFlow = DirectPaymentBL.getInstance().isSubsCriptionFlow();
                VpaBankAccountDetail vpaBankAccountDetail = this.currentUpiDetails;
                companion.fetchUpiCheckStatus(str, zIsSubsCriptionFlow, UPIErrorBottomSheetUtils.isUpiCirclePaymentMode(vpaBankAccountDetail == null ? null : vpaBankAccountDetail.getPaymentMode()), new NativeSDKRepository.Callback<UpiCheckStatusResponse>() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.13
                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onErrorResponse(VolleyError volleyError, UpiCheckStatusResponse upiCheckStatusResponse) {
                        UPIErrorBottomSheetUtils.runAfterUpiCheckStatus(TransactionProcessor.this.context, TransactionProcessor.this.currentUpiDetails, UPIErrorBottomSheetUtils.isUpiCirclePaymentMode(TransactionProcessor.this.currentUpiDetails == null ? null : TransactionProcessor.this.currentUpiDetails.getPaymentMode()), new UpiCheckStatusResponse(), processTransactionInfo);
                    }

                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onResponse(UpiCheckStatusResponse upiCheckStatusResponse) {
                        boolean zIsUpiCirclePaymentMode = UPIErrorBottomSheetUtils.isUpiCirclePaymentMode(TransactionProcessor.this.currentUpiDetails == null ? null : TransactionProcessor.this.currentUpiDetails.getPaymentMode());
                        if (upiCheckStatusResponse == null) {
                            upiCheckStatusResponse = new UpiCheckStatusResponse();
                        }
                        UPIErrorBottomSheetUtils.runAfterUpiCheckStatus(TransactionProcessor.this.context, TransactionProcessor.this.currentUpiDetails, zIsUpiCirclePaymentMode, upiCheckStatusResponse, processTransactionInfo);
                        UPIErrorBottomSheetUtils.sendUpiCheckStatusFailureAnalytics(TransactionProcessor.this.paymentInstrument != null ? TransactionProcessor.this.paymentInstrument.getGaPaymentMethod() : "", upiCheckStatusResponse, MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType());
                    }
                });
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUpiIntentTransaction(ProcessTransactionInfo processTransactionInfo, View view) {
        if (processTransactionInfo != null && processTransactionInfo.getBody() != null && processTransactionInfo.getBody().getDeepLinkInfo() != null) {
            TransactionProcessorListener transactionProcessorListener = this.transactionProcessorListener;
            if (transactionProcessorListener != null) {
                transactionProcessorListener.onProcessTransactionResponse(processTransactionInfo.getBody().getDeepLinkInfo());
                return;
            }
            return;
        }
        hideLoaderOnPayButton();
        handleErrorResponse(processTransactionInfo, view, null);
        TransactionProcessorListener transactionProcessorListener2 = this.transactionProcessorListener;
        if (transactionProcessorListener2 != null) {
            transactionProcessorListener2.onIntentFlowComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUpiPushErrorResponse(ProcessTransactionInfo processTransactionInfo, View view, String str) {
        String str2;
        if (processTransactionInfo == null || processTransactionInfo.getBody() == null || processTransactionInfo.getBody().getTxnInfo() == null || !(processTransactionInfo.getBody().getTxnInfo() instanceof Map)) {
            str2 = null;
        } else {
            try {
                str2 = (String) ((Map) processTransactionInfo.getBody().getTxnInfo()).get(SDKConstants.GA_RESPCODE);
            } catch (Exception e10) {
                LogUtility.e(TAG, "TransactionProcessor Exception: " + e10.getMessage());
                str2 = null;
            }
        }
        if (str2 != null && (str2.equalsIgnoreCase(SDKConstants.FGW_NOT_SUFFICIENT_FUNDS) || str2.equalsIgnoreCase(SDKConstants.FGW_PIN_RETRY_LIMIT_BREACHED) || str2.equalsIgnoreCase("196") || str2.equalsIgnoreCase("196"))) {
            Object obj = this.context;
            if (obj instanceof ActivityInteractor) {
                ((ActivityInteractor) obj).disableSelectedUpiPayOption(str2);
            }
        }
        handleErrorResponse(processTransactionInfo, view, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUpiWalletTransaction(ProcessTransactionInfo processTransactionInfo, View view) {
        if (!DirectPaymentBL.getInstance().isPluginTransaction()) {
            handlePaymentTransaction(processTransactionInfo, view);
            return;
        }
        Bundle bundle = new Bundle();
        if (processTransactionInfo != null && processTransactionInfo.getBody() != null && processTransactionInfo.getBody().getTxnInfo() != null) {
            bundle.putString(SDKConstants.RESPONSE, new Gson().toJson(processTransactionInfo.getBody().getTxnInfo()));
        }
        PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
    }

    private boolean isUpiCheckStatusPaymentType() {
        return BaseViewModel.PaymentType.UPI_PUSH.equals(this.paymentType) || "UPI".equals(this.paymentType);
    }

    private boolean isUpiPayMode() {
        return this.paymentType.equalsIgnoreCase("UPI") || this.paymentType.equalsIgnoreCase(SDKConstants.UPI_PUSH) || this.paymentType.equalsIgnoreCase(SDKConstants.UPI_COLLECT) || this.paymentType.equalsIgnoreCase("UPI_CC");
    }

    private void makeProcessTransactionRequest(final String str, String str2, final View view) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            hideLoaderOnPayButton();
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.6
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        showLoaderOnPayButton();
        PaymentInstrument paymentInstrument = this.paymentInstrument;
        if (paymentInstrument != null && paymentInstrument.getmPGParams() != null && !TextUtils.isEmpty(this.paymentInstrument.getmPGParams().get("promo_code"))) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_PTC_HIT, this.paymentInstrument.getmPGParams().get("promo_code")));
        }
        NativeSDKRepository.INSTANCE.getInstance().fetchProcessTransactionInfo(Boolean.valueOf(this.paymentInstrument.isAddNewCardFlow()), str2, str.equalsIgnoreCase("postpaid") || DirectPaymentBL.getInstance().isWalletChecked(), new NativeSDKRepository.Callback<ProcessTransactionInfo>() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.7
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError volleyError, ProcessTransactionInfo processTransactionInfo) {
                NetworkResponse networkResponse;
                try {
                    if (DirectPaymentBL.getInstance().isPluginTransaction()) {
                        Bundle bundle = new Bundle();
                        if (processTransactionInfo != null && processTransactionInfo.getBody() != null && processTransactionInfo.getBody().getTxnInfo() != null) {
                            bundle.putString(SDKConstants.RESPONSE, new Gson().toJson(processTransactionInfo.getBody().getTxnInfo()));
                        }
                        PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
                        return;
                    }
                    PayUtility.sendMultiPtcCalledEvent(processTransactionInfo, TransactionProcessor.this.paymentInstrument.getGaPaymentMethod());
                    if (processTransactionInfo != null && processTransactionInfo.getBody() != null && processTransactionInfo.getBody().getResultInfo() != null && !TextUtils.isEmpty(processTransactionInfo.getBody().getResultInfo().getResultCode())) {
                        TransactionProcessor.this.errorCode = Integer.parseInt(processTransactionInfo.getBody().getResultInfo().getResultCode());
                    } else if (volleyError != null && (networkResponse = volleyError.networkResponse) != null) {
                        TransactionProcessor.this.errorCode = networkResponse.statusCode;
                    }
                    if (str.equalsIgnoreCase(BaseViewModel.PaymentType.UPI_PUSH)) {
                        TransactionProcessor.this.handleUpiPushErrorResponse(processTransactionInfo, view, null);
                    } else {
                        TransactionProcessor.this.handleErrorResponse(processTransactionInfo, view, null);
                    }
                    if (TransactionProcessor.this.shouldPostpaidEventAfterOnBoardingBeSent(str)) {
                        AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_TXN_FAILURE);
                        DirectPaymentBL.getInstance().setPPSignupSuccessEventToBeSent(false);
                    }
                    TransactionProcessor.this.sendTwoFaTxnStatusEvent(SDKConstants.GA_TWO_FA_PAYMENT_FAILURE);
                } catch (NumberFormatException e10) {
                    LogUtility.printStackTrace(TransactionProcessor.TAG, e10);
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(ProcessTransactionInfo processTransactionInfo) {
                PayUtility.sendMultiPtcCalledEvent(null, TransactionProcessor.this.paymentInstrument.getGaPaymentMethod());
                String str3 = str;
                str3.getClass();
                switch (str3) {
                    case "upi_collect":
                        TransactionProcessor.this.handleBankTypeTransaction(processTransactionInfo, view);
                        break;
                    case "UPI_LITE":
                        TransactionProcessor.this.handleUpiWalletTransaction(processTransactionInfo, view);
                        break;
                    case "PAYTM_EMI":
                        TransactionProcessor.this.handlePaymentTransaction(processTransactionInfo, view);
                        break;
                    case "wallet":
                        TransactionProcessor.this.handlePaymentTransaction(processTransactionInfo, view);
                        break;
                    case "Net banking":
                        TransactionProcessor.this.handleBankTypeTransaction(processTransactionInfo, view);
                        break;
                    case "ppb":
                        TransactionProcessor.this.handleBankTypeTransaction(processTransactionInfo, view);
                        break;
                    case "card":
                        TransactionProcessor.this.handleBankTypeTransaction(processTransactionInfo, view);
                        break;
                    case "postpaid":
                        TransactionProcessor.this.handlePaymentTransaction(processTransactionInfo, view);
                        break;
                    case "Gift Voucher":
                        TransactionProcessor.this.handlePaymentTransaction(processTransactionInfo, view);
                        break;
                    case "WALLETTP":
                        TransactionProcessor.this.handleBankTypeTransaction(processTransactionInfo, view);
                        break;
                    case "upi_push":
                        TransactionProcessor.this.handlePaymentTransaction(processTransactionInfo, view);
                        break;
                    case "upi_intent":
                        TransactionProcessor.this.handleUpiIntentTransaction(processTransactionInfo, view);
                        break;
                }
            }
        });
    }

    private void onSubscriptionPostTransaction() {
        PayUtility.showTxnSummary(this.context);
    }

    private void openNativeFlow(String str, View view) {
        updateRequestForNativeFlow();
        Intent intent = new Intent(this.context, (Class<?>) PayActivityNew.class);
        intent.putExtra("Recharge_Payment_info", this.paymentInstrument);
        if (this.isEligibleForCoFT && BaseViewModel.PaymentType.CARD.equals(this.paymentType)) {
            intent.putExtra(PayUtility.COFT_CONSENT, APIReqtGenerator.createJSONForCoFTConsent(this.context, this.isCoFTConsentGiven).toString());
        }
        intent.putExtra(SDKConstants.KEY_PAYMODE, str);
        Context context = this.context;
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, InstrumentActivity.PAYACTIVITY_REQUEST_CODE);
        } else {
            context.startActivity(intent);
        }
        if (!PayUtility.isTransparentWebivewPaymode(str).booleanValue() || this.isMandateNativeFlow) {
            hideLoaderOnPayButton();
        }
    }

    private void postDataOnCallBack(ProcessTransactionInfo processTransactionInfo, String str, String str2, boolean z10) {
        if (processTransactionInfo == null || processTransactionInfo.getBody() == null || (TextUtils.isEmpty(processTransactionInfo.getBody().getCallBackUrl()) && TextUtils.isEmpty(processTransactionInfo.getBody().getCallbackUrl()))) {
            finishSdk((Activity) this.context, str, str2, z10);
        } else if (MerchantBL.getMerchantInstance().ismWebAppInvoke() || DirectPaymentBL.getInstance().isStaticQrFlow()) {
            finishSdk((Activity) this.context, str, str2, z10);
        } else {
            NativeSDKRepository.INSTANCE.getInstance().postDataOnCallBack(processTransactionInfo, new NativeSDKRepository.Callback<Object>() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.11
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(Object obj) {
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, Object obj) {
                }
            });
            finishSdk((Activity) this.context, str, str2, z10);
        }
    }

    private void putLastUsedInSharedPref() {
        LastUsedPaymodeHelper.INSTANCE.putLastUsedPaymodeInPref(this.paymentType, this.currentUpiDetails, this.paymentInstrument);
    }

    private boolean sendDeviceBindingTxnFailureEvent(JSONObject jSONObject) {
        try {
            if (!jSONObject.getString(SDKConstants.GA_RESPCODE).equalsIgnoreCase(SDKConstants.DEVICE_BINDING_ERROR)) {
                return false;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_TXN_FAILURE));
            return true;
        } catch (Exception e10) {
            LogUtility.e(TAG, "TransactionProcessor Exception: " + e10.getMessage());
            return false;
        }
    }

    private void sendDeviceBindingTxnStatusEvent() {
        if (DirectPaymentBL.getInstance().isDeviceBindingInitiated()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_TXN_SUCCESS));
            DirectPaymentBL.getInstance().setDeviceBindingInitiated(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTwoFaTxnStatusEvent(String str) {
        PaymentInstrument paymentInstrument = this.paymentInstrument;
        if (paymentInstrument == null || !paymentInstrument.isTwoFaRequired()) {
            return;
        }
        PayUtility.sendTwoFaEvent(str);
    }

    private void sendUiLoggerLogCustomSDK(String str) {
        UiLoggerEvent uiLoggerEvent = UiLoggerEvent.INSTANCE;
        uiLoggerEvent.initializeLogger(this.context, MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getMid());
        uiLoggerEvent.setCustSDKVersion(DirectPaymentBL.getInstance().getCustSdkVersion());
        uiLoggerEvent.setSdkFlow(SDKConstants.CUI_EVENT_CATEGORY);
        uiLoggerEvent.setEventAction("pay_clicked");
        HashMap map = new HashMap();
        map.put(SDKConstants.CUI_KEY_PAYMENT_OPTION_TYPE, BaseViewModel.PaymentType.UPI_PUSH);
        map.put(SDKConstants.CUI_KEY_PAYMENT_STATUS, str);
        uiLoggerEvent.sendLog(map);
    }

    private void showAlertDialog(String str, final boolean z10) {
        if (TextUtils.isEmpty(str)) {
            str = this.context.getString(R.string.pg_something_went_wrong);
        }
        DialogUtility.showDialog(this.context, str, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
                if (z10) {
                    Intent intent = new Intent("kill");
                    intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
                    aedbszp.MY3jR.aXYSYCVY(TransactionProcessor.this.context).zDWsfFRp(intent);
                }
            }
        });
    }

    private void showLoaderOnPayButton() {
        if (this.transactionListener == null || this.isLoaderVisible) {
            return;
        }
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, SDKConstants.HE_SHOW_PROGRESSBAR, SDKConstants.EventType.LocalLog);
        this.transactionListener.onProgressStart();
        this.isLoaderVisible = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePGParamsAfterOrderCreation() {
        if (this.paymentInstrument.getmPGParams() != null) {
            this.paymentInstrument.getmPGParams().put("mid", MerchantBL.getMerchantInstance().getMid());
            this.paymentInstrument.getmPGParams().put("orderId", MerchantBL.getMerchantInstance().getOrderId());
            this.paymentInstrument.getmPGParams().put("txnToken", MerchantBL.getMerchantInstance().getToken());
            if (this.paymentType.equals("wallet")) {
                this.paymentInstrument.getmPGParams().put(SDKConstants.DEVICE_ID, DeviceInfoUtils.getDeviceID(this.context));
                this.paymentInstrument.getmPGParams().put(SDKConstants.SIM_SUBSCRIPTION_ID, DeviceInfoUtils.getSimRegisterInfo(this.context));
            }
            if (TextUtils.isEmpty(this.riskExtendInfo)) {
                return;
            }
            this.paymentInstrument.setRiskExtendInfo(this.riskExtendInfo);
            this.paymentInstrument.getmPGParams().put(PayUtility.RISK_INFO_NATIVE_PLUS, this.riskExtendInfo);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.paymentInstrument.getRequestBody());
            jSONObject.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
            jSONObject.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            jSONObject.put("mid", MerchantBL.getMerchantInstance().getMid());
            if (this.paymentType.equals("wallet")) {
                jSONObject.put(SDKConstants.SIM_SUBSCRIPTION_ID, DeviceInfoUtils.getSimRegisterInfo(this.context));
                jSONObject.put(SDKConstants.DEVICE_ID, DeviceInfoUtils.getDeviceID(this.context));
            }
            this.paymentInstrument.setRequestBody(jSONObject.toString());
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private void updatePGParamsWithRiskInfoAndBinding() {
        if (this.paymentInstrument.getmPGParams() == null) {
            try {
                JSONObject jSONObject = new JSONObject(this.paymentInstrument.getRequestBody());
                jSONObject.put(getRiskInfoKey(), RiskExtendedInfoHolder.INSTANCE.getPipedRiskParams());
                if (DirectPaymentBL.getInstance().isWalletChecked()) {
                    jSONObject.put(SDKConstants.SIM_SUBSCRIPTION_ID, DeviceInfoUtils.getSimRegisterInfo(this.context));
                    if (!this.paymentType.equals(BaseViewModel.PaymentType.UPI_PUSH)) {
                        jSONObject.put(SDKConstants.DEVICE_ID, DeviceInfoUtils.getDeviceID(this.context));
                    }
                }
                if (this.paymentType.equals("postpaid")) {
                    jSONObject.put(SDKConstants.DEVICE_ID, DeviceInfoUtils.getDeviceID(this.context));
                    if (!DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
                        jSONObject.put(SDKConstants.REQUEST_TIMESTAMP, System.currentTimeMillis() + "");
                    }
                }
                this.paymentInstrument.setRequestBody(jSONObject.toString());
                return;
            } catch (JSONException e10) {
                LogUtility.printStackTrace(TAG, e10);
                return;
            }
        }
        String pipedRiskParams = RiskExtendedInfoHolder.INSTANCE.getPipedRiskParams();
        if (!TextUtils.isEmpty(this.paymentInstrument.getmPGParams().get(getRiskInfoKey()))) {
            pipedRiskParams = pipedRiskParams + this.paymentInstrument.getmPGParams().get(getRiskInfoKey());
        }
        this.paymentInstrument.getmPGParams().put(getRiskInfoKey(), pipedRiskParams);
        if (DirectPaymentBL.getInstance().isWalletChecked()) {
            if (!this.paymentInstrument.getmPGParams().containsKey(SDKConstants.DEVICE_ID)) {
                this.paymentInstrument.getmPGParams().put(SDKConstants.DEVICE_ID, DeviceInfoUtils.getDeviceID(this.context));
            }
            this.paymentInstrument.getmPGParams().put(SDKConstants.SIM_SUBSCRIPTION_ID, DeviceInfoUtils.getSimRegisterInfo(this.context));
        }
        if (this.paymentType.equals("postpaid")) {
            this.paymentInstrument.getmPGParams().put(SDKConstants.DEVICE_ID, DeviceInfoUtils.getDeviceID(this.context));
            if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
                return;
            }
            this.paymentInstrument.getmPGParams().put(SDKConstants.REQUEST_TIMESTAMP, System.currentTimeMillis() + "");
        }
    }

    private void updateRequestForNativeFlow() {
        if (this.userConsentOnConvertAddNPay) {
            if (this.paymentInstrument.getmPGParams() == null) {
                try {
                    JSONObject jSONObject = new JSONObject(this.paymentInstrument.getRequestBody());
                    jSONObject.put("convertToAddAndPayTxn", this.userConsentOnConvertAddNPay);
                    this.paymentInstrument.setRequestBody(jSONObject.toString());
                } catch (Exception e10) {
                    LogUtility.printStackTrace(TAG, e10);
                }
            } else {
                this.paymentInstrument.getmPGParams().put("convertToAddAndPayTxn", "true");
            }
        }
        if (PaymentCalcUtils.getActualTransactionType().equalsIgnoreCase("HYBRID")) {
            if (this.paymentInstrument.getmPGParams() != null) {
                this.paymentInstrument.getmPGParams().put("paymentFlow", "HYBRID");
                this.paymentInstrument.getmPGParams().put(SDKConstants.HYBRID_PAYMODE_DETAILS, String.valueOf(PayUtility.getHybridPaymodeDetails(this.paymentType, this.paymentInstrument)));
                return;
            }
            try {
                this.paymentInstrument.setRequestBody(getUpdatedRequestBodyForHybridFlow(this.paymentType, String.valueOf(new JSONObject(this.paymentInstrument.getRequestBody())), this.paymentInstrument));
            } catch (Exception e11) {
                LogUtility.printStackTrace(TAG, e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void upiIntentShowEmiLoanStatusPayFragment(ProcessTransactionInfo processTransactionInfo) {
        Intent intent = new Intent(this.context, (Class<?>) PayActivityNew.class);
        intent.putExtra(SDKConstants.EXTRA_NEW_FLOW, true);
        intent.putExtra(SDKConstants.KEY_ISPAYTMEMIADVANCEFLOW, true);
        intent.putExtra(SDKConstants.KEY_PAYTM_EMI_SHOW_ADVANCE_EMI_STATUS_URL, processTransactionInfo.getBody().getCallbackUrl());
        intent.putExtra(SDKConstants.KEY_ADVANCE_PAYTM_EMI_TRANSACTION_INFO, (Serializable) processTransactionInfo.getBody().getTxnInfo());
        intent.putExtra(SDKConstants.KEY_IS_REDIRECTION_FROM_NATIVE, true);
        ((Activity) this.context).startActivityForResult(intent, 11);
    }

    public ArrayList<PaymentIntent> getPaymentIntent() {
        return this.paymentIntent;
    }

    public TransactionListener getTransactionListener() {
        return this.transactionListener;
    }

    public void hideLoaderOnPayButton() {
        if (this.transactionListener != null && this.isLoaderVisible) {
            HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, SDKConstants.HE_HIDE_PROGRESSBAR, SDKConstants.EventType.LocalLog);
            this.transactionListener.onProgressStop();
            this.isLoaderVisible = false;
        }
        dismissSheet();
    }

    public boolean isMandateNativeFlow() {
        return this.isMandateNativeFlow;
    }

    public boolean isNativeJsonFlowEnabled() {
        return DirectPaymentBL.getInstance().isNativeJsonRequestSupported();
    }

    public boolean isOnClickFlow() {
        return this.isVisaSingleClickEnabled;
    }

    public boolean isSetCancelAndDeselectWallet() {
        return this.setCancelAndDeselectWallet;
    }

    public void makeTransactionStatusRequest(String str, final String str2) {
        if (NetworkUrlUtils.isNetworkAvailable(this.context)) {
            NativeSDKRepository.INSTANCE.getInstance().makeUpiTransactionStatusRequest(str, new NativeSDKRepository.Callback<ProcessTransactionInfo>() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.9
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, ProcessTransactionInfo processTransactionInfo) {
                    PayUtility.sendTransactionStatusEvent(processTransactionInfo, TransactionProcessor.this.paymentInstrument.getGaPaymentMethod());
                    PaytmSDK.getUpiWalletCallBackListener().syncLiteSilently(TransactionProcessor.this.context);
                    if (TransactionProcessor.this.paymentType.equalsIgnoreCase(BaseViewModel.PaymentType.UPI_PUSH)) {
                        TransactionProcessor.this.handleUpiPushErrorResponse(processTransactionInfo, null, str2);
                    } else {
                        TransactionProcessor.this.handleErrorResponse(processTransactionInfo, null, str2);
                    }
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(ProcessTransactionInfo processTransactionInfo) {
                    PayUtility.sendTransactionStatusEvent(processTransactionInfo, TransactionProcessor.this.paymentInstrument.getGaPaymentMethod());
                    PaytmSDK.getUpiWalletCallBackListener().syncLiteSilently(TransactionProcessor.this.context);
                    if (DirectPaymentBL.getInstance().isStaticQrFlow() && processTransactionInfo != null && processTransactionInfo.getBody() != null) {
                        if (((processTransactionInfo.getBody().getTxnInfo() != null) & (processTransactionInfo.getBody().getCallbackUrl() != null)) && processTransactionInfo.getBody().getCallbackUrl().contains(SDKConstants.ADVANCE_PAYTM_EMI_STATUS)) {
                            TransactionProcessor.this.upiIntentShowEmiLoanStatusPayFragment(processTransactionInfo);
                            return;
                        }
                    }
                    TransactionProcessor.this.handlePaymentTransaction(processTransactionInfo, null);
                }
            });
        } else {
            hideLoaderOnPayButton();
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.8
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
        }
    }

    public void setAssistParams(PaytmAssistParams paytmAssistParams) {
        this.assistParams = paytmAssistParams;
    }

    public void setCardDetails(CardData cardData) {
        this.cardDetails = cardData;
    }

    public void setCoFTConsentGiven(boolean z10) {
        this.isCoFTConsentGiven = z10;
    }

    public void setCurrentUpiDetails(VpaBankAccountDetail vpaBankAccountDetail) {
        this.currentUpiDetails = vpaBankAccountDetail;
    }

    public void setEligibleForCoFT(boolean z10) {
        this.isEligibleForCoFT = z10;
    }

    public void setEmiPlanData(String str) {
        this.emiPlanBody = str;
    }

    public void setMandateNativeFlow(boolean z10) {
        this.isMandateNativeFlow = z10;
    }

    public void setOfferBody(ApplyPromoResponse.PaymentOffer paymentOffer) {
        if (OfferPromoUtils.isOfferValid(paymentOffer)) {
            this.instantDiscountIfAny = paymentOffer.getTotalInstantDiscount();
            setUnifiedOfferBody(paymentOffer.getUnifiedOfferObject());
        }
    }

    public void setOfflineMerchant(boolean z10) {
        this.isOfflineMerchant = z10;
    }

    public void setPaymentInstruments(PaymentInstrument paymentInstrument) {
        this.paymentInstrument = paymentInstrument;
    }

    public void setPaymentIntent(ArrayList<PaymentIntent> arrayList) {
        this.paymentIntent = arrayList;
    }

    public void setPaymentType(String str) {
        this.paymentType = str;
    }

    public void setRiskConvenienveFee(String str) {
        this.riskConvenienveFee = str;
    }

    public void setRiskExtendInfo(String str) {
        this.riskExtendInfo = str;
    }

    public void setSavedCardTransaction(boolean z10) {
        this.savedCardTransaction = z10;
    }

    public void setSetCancelAndDeselectWallet(boolean z10) {
        this.setCancelAndDeselectWallet = z10;
    }

    public void setTransactionListener(TransactionListener transactionListener) {
        this.transactionListener = transactionListener;
    }

    public void setTransactionProcessorListener(TransactionProcessorListener transactionProcessorListener) {
        this.transactionProcessorListener = transactionProcessorListener;
    }

    public void setTranscationListener(TranscationListener transcationListener) {
        this.listener = transcationListener;
    }

    public void setUnifiedOfferBody(UnifiedOfferBody unifiedOfferBody) {
        JSONObject jSONObjectPrepareOfferBodyForCart;
        if (unifiedOfferBody == null || (jSONObjectPrepareOfferBodyForCart = OfferPromoUtils.prepareOfferBodyForCart(unifiedOfferBody)) == null) {
            return;
        }
        this.offerBody = jSONObjectPrepareOfferBodyForCart;
    }

    public void setUpiWalletVpaDetail(VpaBankAccountDetail vpaBankAccountDetail) {
        this.upiWalletVpaDetail = vpaBankAccountDetail;
    }

    public void setUserConsentOnConvertAddNPay(boolean z10) {
        this.userConsentOnConvertAddNPay = z10;
    }

    public void startTransaction() {
        startTransaction(null);
    }

    private void handleProcessTransaction(String str, View view, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        updatePGParamsWithRiskInfoAndBinding();
        DirectPaymentBL.getInstance().txnStartTimestamp = Long.valueOf(System.currentTimeMillis());
        if (this.isMandateNativeFlow) {
            openNativeFlow(str, view);
        } else if (isNativeJsonFlowEnabled()) {
            makeProcessTransactionRequest(str, getUpdatedRequestBody(this.paymentInstrument.getRequestBody(), str2), view);
        } else {
            openNativeFlow(str, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldPostpaidEventAfterOnBoardingBeSent(String str) {
        return str.equals(DxFIWmn.FykwINEvUt) && DirectPaymentBL.getInstance().isPPSignupSuccessEventToBeSent();
    }

    public void startTransaction(View view) {
        ArrayList<PaymentIntent> arrayList;
        if (PaymentModeUtils.isWalletForReactivation(DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey())) && !DirectPaymentBL.getInstance().isWalletChecked() && DirectPaymentBL.getInstance().isWalletReactivationFailed()) {
            AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_2ND_INS_CLICKED, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, this.paymentType, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable());
        }
        UILoggerUtils.sendPayClickedUILoggerEvent(this.context, this.paymentInstrument, this.paymentType);
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            hideLoaderOnPayButton();
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        if (SDKUtility.isAppInvokeFlow() && (arrayList = this.paymentIntent) != null && arrayList.get(0) != null) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("transaction_amount", this.paymentIntent.get(0).getTxnAmount() + ""));
        }
        showLoaderOnPayButton();
        if (!DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
            handleProcessTransaction(this.paymentType, view);
            return;
        }
        if (DirectPaymentBL.getInstance().getRequestClient() != null) {
            createOrderFromVertical(view);
            return;
        }
        if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getOrderId()) && !TextUtils.isEmpty(MerchantBL.getMerchantInstance().getToken())) {
            handleProcessTransaction(this.paymentType, view);
            return;
        }
        Context context = this.context;
        DialogUtility.showDialog(context, context.getString(R.string.pg_generic_checkout_error_msg), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.Requester.TransactionProcessor.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                Intent intent = new Intent("kill");
                intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
                aedbszp.MY3jR.aXYSYCVY(TransactionProcessor.this.context).zDWsfFRp(intent);
                if (DirectPaymentBL.getInstance().getDeferredCheckoutCallbackListener() != null) {
                    DirectPaymentBL.getInstance().getDeferredCheckoutCallbackListener().finishActivity();
                }
            }
        });
        AnalyticsEventUtils.dropBreadCrumbs(TAG, MerchantBL.getMerchantInstance().getMid() + " Request client can't be null ");
    }

    public TransactionProcessor(Context context, String str, PaymentInstrument paymentInstrument) {
        this.context = context;
        this.paymentType = str;
        this.paymentInstrument = paymentInstrument;
    }
}
