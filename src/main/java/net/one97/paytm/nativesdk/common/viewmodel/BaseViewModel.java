package net.one97.paytm.nativesdk.common.viewmodel;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Pair;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import java.util.Objects;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.model.KYCDataUpdateModel;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.GAEventUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.helpers.SuperCashHelper;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.flux.PGWalletReactivationEventFluxSubscriber;
import net.one97.paytm.nativesdk.instruments.upi_wallet.viewmodel.UpiWalletViewModel;
import net.one97.paytm.nativesdk.instruments.upicircle.viewmodel.UpiCircleViewModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.viewmodel.UpiPushViewModel;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.DeeplinkInfo;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet;
import org.json.JSONObject;
import p176fn.XDu.zkhTrzmEWKTQ;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BaseViewModel extends androidx.databinding.MY3jR {
    private Context context;
    protected DeeplinkInfo deeplinkInfo;
    public boolean isEmiView;
    private BaseViewActions listener;
    public SpannableString payButtonText;
    protected ArrayList<PaymentIntent> paymentIntents;
    private double totalDiscount = 0.0d;
    private double convenienceFee = 0.0d;
    public boolean isEmiEnabled = false;
    public boolean isSelected = false;
    public boolean isDisable = false;
    public boolean isPayButtonDisable = false;
    public JQAVH paySecurelyText = new JQAVH();
    public boolean isNumericIDSelected = false;
    protected String proceedBtnText = null;
    public ObservableInt disableMessageVisibility = new ObservableInt(8);
    public JQAVH disableMessage = new JQAVH("");
    protected boolean isMultiEmiFlow = false;
    protected boolean isEventReceived = false;
    public ObservableInt offerAnimationVisibility = new ObservableInt(8);
    public boolean isBioAuthApplicable = false;
    IDClkQ0 subscribeJob = null;
    private final BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (SDKConstants.HYBRID_WALLET_CHECKED_UNCHECKED.equalsIgnoreCase(intent.getAction())) {
                BaseViewModel.this.onWalletCheckChange();
                return;
            }
            if (!SDKConstants.UNREGISTER_BROADCAST.equalsIgnoreCase(intent.getAction()) || context == null) {
                return;
            }
            try {
                aedbszp.MY3jR.aXYSYCVY(context).osx7Pl0E(BaseViewModel.this.broadcastReceiver);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public @interface PaymentType {
        public static final String BALANCE = "BALANCE";
        public static final String CARD = "card";
        public static final String GIFT_VOUCHER = "Gift Voucher";
        public static final String NB = "Net banking";
        public static final String NEW_BANK_MANDATE = "BANK_MANDATE ";
        public static final String PAYTM_EMI = "PAYTM_EMI";
        public static final String POSTPAID = "postpaid";
        public static final String PPB = "ppb";
        public static final String PPBL = "PPBL";
        public static final String SAVED_BANK_MANDATE = "SAVED_BANK_MANDATE";
        public static final String STORE_CASH = "STORE_CASH";
        public static final String UPI = "UPI";
        public static final String UPI_COLLECT = "upi_collect";
        public static final String UPI_INTENT = "upi_intent";
        public static final String UPI_LITE = "UPI_LITE";
        public static final String UPI_PUSH = "upi_push";
        public static final String WALLET = "wallet";
        public static final String WALLETTP = "WALLETTP";
    }

    public BaseViewModel(Context context, BaseViewActions baseViewActions) {
        this.listener = baseViewActions;
        this.context = context;
        setBroadcastReceiver();
    }

    private void bringPgPageToFrontInternal() {
        if (MerchantBL.getMerchantInstance().isTransparentAppInvoke()) {
            return;
        }
        SDKUtility.bringPgPageToFront(this.context);
    }

    private void clearData() {
        this.convenienceFee = 0.0d;
        this.totalDiscount = 0.0d;
        this.paymentIntents = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDisable() {
        return this.isDisable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerWalletEventFlux$1(OnWalletReactivationInternalListener onWalletReactivationInternalListener) {
        if (DirectPaymentBL.getInstance().isWalletOnly()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable() + " isWalletOnly"));
            bringPgPageToFrontInternal();
            return;
        }
        bringPgPageToFrontInternal();
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
        Intent intent = new Intent();
        intent.setAction(SDKConstants.DESELECT_WALLET_H5_FAILED);
        aedbszp.MY3jR.aXYSYCVY(this.context).ivfTYNl(intent);
        onWalletReactivationInternalListener.onStatusReceived(false);
        DirectPaymentBL.getInstance().setIsReactivated(false);
        DirectPaymentBL.getInstance().setShouldContinueReactivation(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerWalletEventFlux$2(final OnWalletReactivationInternalListener onWalletReactivationInternalListener, KYCDataUpdateModel kYCDataUpdateModel) {
        if (this.isEventReceived) {
            return;
        }
        this.isEventReceived = true;
        if (kYCDataUpdateModel.getStatus()) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.common.viewmodel.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$registerWalletEventFlux$0(onWalletReactivationInternalListener);
                }
            }, 2L);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.common.viewmodel.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$registerWalletEventFlux$1(onWalletReactivationInternalListener);
                }
            }, 2L);
        }
        IDClkQ0 iDClkQ0 = this.subscribeJob;
        if (iDClkQ0 != null) {
            iDClkQ0.dUI84(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeTxnStatusRequest(VpaBankAccountDetail vpaBankAccountDetail, String str) {
        DeeplinkInfo deeplinkInfo = this.deeplinkInfo;
        if (deeplinkInfo != null && deeplinkInfo.getTransId() == null && this.deeplinkInfo.getCashierRequestId() == null) {
            return;
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(this.context, null);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NativeSdkGtmLoader.getUpiTransactionStatus(), PayUtility.getUpiCollectWithAppParam(this.deeplinkInfo.getTransId(), this.deeplinkInfo.getCashierRequestId()));
        paymentInstrument.setGaPaymentMethod(UpiUtils.getUpiGaPaymethodType(vpaBankAccountDetail));
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        paymentInstrument.setPutInLastUsed(true);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(PaymentType.UPI_PUSH);
        transactionProcessor.setCurrentUpiDetails(vpaBankAccountDetail);
        transactionProcessor.makeTransactionStatusRequest(this.deeplinkInfo.getTransId(), str);
    }

    private void setBroadcastReceiver() {
        BaseViewActions baseViewActions = this.listener;
        if (baseViewActions != null) {
            baseViewActions.registerBroadcastReceiver(this.broadcastReceiver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUpiErrorMessage(String str, String str2, VpaBankAccountDetail vpaBankAccountDetail, UpiCheckStatusResponse upiCheckStatusResponse) {
        Object obj = this.context;
        if (obj instanceof ActivityInteractor) {
            ActivityInteractor activityInteractor = (ActivityInteractor) obj;
            if (ValidationUtils.getIfUpiDisableErrorCode(str)) {
                activityInteractor.disableSelectedUpiPayOption(str);
            }
            if (!(this.context instanceof AppCompatActivity)) {
                activityInteractor.onPaymentFailed(str2, null, null);
                return;
            }
            if (upiCheckStatusResponse == null) {
                upiCheckStatusResponse = new UpiCheckStatusResponse();
            }
            upiCheckStatusResponse.setDefaultMessage(str2);
            upiCheckStatusResponse.setCustomErrorTitle(this.context.getString(R.string.pg_default_bottomsheet_tile));
            activityInteractor.enableUiAndHidePaymentsLoader();
            UPIErrorBottomSheet.newInstance(vpaBankAccountDetail, upiCheckStatusResponse, null).show(((AppCompatActivity) this.context).getSupportFragmentManager(), UPIErrorBottomSheet.class.getSimpleName());
        }
    }

    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        return null;
    }

    public void callMtCommonPayApi(VpaBankAccountDetail vpaBankAccountDetail, String str, String str2, String str3, boolean z10) {
        final VpaBankAccountDetail vpaBankAccountDetail2;
        final String str4;
        final JSONObject jSONObjectFetchMandatePayJson;
        boolean z11;
        DeeplinkInfo deeplinkInfo = this.deeplinkInfo;
        if (deeplinkInfo != null && deeplinkInfo.getDeepLink() == null && this.deeplinkInfo.getTransId() == null && this.deeplinkInfo.getCashierRequestId() == null) {
            return;
        }
        if (MerchantBL.getMerchantInstance().getMultiPTCEventStatus() != null && MerchantBL.getMerchantInstance().getMultiPTCEventStatus().equals(SDKConstants.MULTI_PTC_STATUS)) {
            MerchantBL.getMerchantInstance().setMultiPTCEventStatus(SDKConstants.MULTI_PTC_STATUS_PAY);
        }
        if (Objects.equals(vpaBankAccountDetail.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE)) {
            vpaBankAccountDetail2 = vpaBankAccountDetail;
            str4 = str3;
            jSONObjectFetchMandatePayJson = UpiUtils.fetchCommonPayJson(this.context, vpaBankAccountDetail2, this.deeplinkInfo.getDeepLink(), null, null, str4, false);
            z11 = true;
        } else {
            vpaBankAccountDetail2 = vpaBankAccountDetail;
            str4 = str3;
            jSONObjectFetchMandatePayJson = DirectPaymentBL.getInstance().isSubsCriptionFlow() ? UpiUtils.fetchMandatePayJson(this.context, vpaBankAccountDetail2, this.deeplinkInfo.getDeepLink(), str, str4) : UpiUtils.fetchCommonPayJson(this.context, vpaBankAccountDetail2, this.deeplinkInfo.getDeepLink(), str, str2, str4, z10);
            z11 = false;
        }
        if (jSONObjectFetchMandatePayJson == null) {
            return;
        }
        PayUtility.sendUpiTransactionEvent(jSONObjectFetchMandatePayJson, false);
        PaytmSDK.getUpiCallBackListener().callMtForCommonPay(this.context, z11, jSONObjectFetchMandatePayJson, new UpiPushCallbackListener.CommonPayResponseListener() { // from class: net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel.5
            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CommonPayResponseListener
            public void onError(String str5, String str6) {
                PayUtility.sendUpiTransactionErrorEvent(jSONObjectFetchMandatePayJson, false, str5, str6);
                if (BaseViewModel.this.context != null) {
                    BaseViewModel.this.callUpiCheckStatus(str5, str6, str4, vpaBankAccountDetail2);
                } else {
                    BaseViewModel.this.makeTxnStatusRequest(vpaBankAccountDetail2, str4);
                }
            }

            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CommonPayResponseListener
            public void onResponse() {
                BaseViewModel.this.makeTxnStatusRequest(vpaBankAccountDetail2, str4);
            }
        });
    }

    public void callUpiCheckStatus(final String str, final String str2, String str3, final VpaBankAccountDetail vpaBankAccountDetail) {
        final String[] strArr = {this.context.getString(R.string.pg_default_bottomsheet_subtitle)};
        final String upiGaPaymethodType = UpiUtils.getUpiGaPaymethodType(vpaBankAccountDetail);
        if (!TextUtils.isEmpty(str2) && ValidationUtils.getIfNonGenericErrorCode(str)) {
            strArr[0] = str2;
        }
        if (!DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
            updateUpiErrorMessage(str, strArr[0], vpaBankAccountDetail, null);
            return;
        }
        if (PaytmSDK.getGtmHelper().getBoolean(SDKConstants.GTM_KEY_CALL_UPI_CHECK_STATUS, true)) {
            Context context = this.context;
            final ProgressDialog progressDialogShowProgressDialog = DialogUtility.showProgressDialog(context, context.getResources().getString(R.string.pg_please_wait_progress_msg));
            NativeSDKRepository.INSTANCE.getInstance().fetchUpiCheckStatus(str3, DirectPaymentBL.getInstance().isSubsCriptionFlow(), useP3PostPaymentCheckStatus(), new NativeSDKRepository.Callback<UpiCheckStatusResponse>() { // from class: net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel.6
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, UpiCheckStatusResponse upiCheckStatusResponse) {
                    BaseViewModel.this.updateUpiErrorMessage(str, strArr[0], vpaBankAccountDetail, null);
                    NativeSDKRepository.INSTANCE.getInstance().dismissDialog(BaseViewModel.this.context, progressDialogShowProgressDialog);
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(UpiCheckStatusResponse upiCheckStatusResponse) {
                    Pair<String, String> upiCheckStatusBottomSheetErrors = UpiUtils.INSTANCE.getUpiCheckStatusBottomSheetErrors(upiCheckStatusResponse);
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.INSTANCE.getGenericEventParams("", SDKConstants.KEY_CHECK_STATUS_API_RESPONSE, SDKConstants.GA_COMMONPAY_API_FAILURE, upiGaPaymethodType, upiCheckStatusResponse != null ? upiCheckStatusResponse.getRc() : "", (String) upiCheckStatusBottomSheetErrors.first, (String) upiCheckStatusBottomSheetErrors.second, MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType(), str, str2, DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_LABEL_CREATE_MANDATE : SDKConstants.GA_LABEL_COMMON_PAY_FLOW));
                    if (upiCheckStatusResponse != null && upiCheckStatusResponse.getBottomSheet() != null && upiCheckStatusResponse.getBottomSheet().getMessage() != null && upiCheckStatusResponse.getBottomSheet().getMessage().getTitle() != null) {
                        strArr[0] = upiCheckStatusResponse.getBottomSheet().getMessage().getTitle();
                    }
                    BaseViewModel.this.updateUpiErrorMessage(str, strArr[0], vpaBankAccountDetail, upiCheckStatusResponse);
                    NativeSDKRepository.INSTANCE.getInstance().dismissDialog(BaseViewModel.this.context, progressDialogShowProgressDialog);
                }
            });
        } else {
            updateUpiErrorMessage(str, strArr[0], vpaBankAccountDetail, null);
        }
        NativeSDKRepository.INSTANCE.getInstance().closeOrderTheia(new NativeSDKRepository.Callback<Object>() { // from class: net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel.7
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(Object obj) {
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError volleyError, Object obj) {
            }
        });
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CLOSE_ORDER, SDKConstants.GA_COMMONPAY_API_FAILURE, upiGaPaymethodType, "", "", MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType()));
    }

    public boolean checkValidatePromoText() {
        return this.listener.checkValidatePromoText(true);
    }

    public void clearChargesAndOffer() {
        clearData();
        this.listener.clearChargesAndOffer();
        setPaySecurelyText();
    }

    public abstract void completeTransaction(AppCompatActivity appCompatActivity);

    public abstract void deselectView();

    public void fetchChargesAndOffer() {
        this.listener.fetchChargesAndOffer();
    }

    public ChargesAndOfferDetailView.ChargesAndOfferDataListener getChangesAndOfferDataListener() {
        if (isChargesOrOfferApplicable()) {
            return new ChargesAndOfferDetailView.ChargesAndOfferDataListener() { // from class: net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel.2
                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public void enableDisableProceedButton(boolean z10) {
                    BaseViewModel baseViewModel = BaseViewModel.this;
                    baseViewModel.isPayButtonDisable = !z10;
                    if (z10) {
                        baseViewModel.listener.enableProceedButton();
                    } else {
                        baseViewModel.listener.disableProceedButton();
                    }
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public Context getContext() {
                    return BaseViewModel.this.context;
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public String getPayMethod() {
                    return BaseViewModel.this.getPayMethod();
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public ArrayList<PaymentIntent> getPaymentIntent() {
                    if (BaseViewModel.this.isChargesFetchAble()) {
                        return BaseViewModel.this.getPaymentIntent();
                    }
                    return null;
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public ApplyPromoRequest.PaymentOption getPaymentOption() {
                    if (BaseViewModel.this.isOfferFetchAble()) {
                        return BaseViewModel.this.buildPaymentOption();
                    }
                    return null;
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public boolean isDisable() {
                    return BaseViewModel.this.isDisable();
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public boolean isSelected() {
                    return BaseViewModel.this.listener.getViewSelected();
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public void onChargesAndOfferFetched() {
                    BaseViewModel.this.onChargesAndOfferFetched();
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public void onOfferNotApplicable() {
                    BaseViewModel.this.onOfferNotApplicable();
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public void setConvenienceFee(double d10) {
                    BaseViewModel.this.setConvenienceFee(d10);
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public void setTotalDiscount(double d10) {
                    BaseViewModel.this.setInstantDiscount(d10);
                }

                @Override // net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView.ChargesAndOfferDataListener
                public void showOfferAnimation(boolean z10) {
                    if (z10) {
                        BaseViewModel.this.offerAnimationVisibility.set(0);
                    } else {
                        BaseViewModel.this.offerAnimationVisibility.set(8);
                    }
                }
            };
        }
        return null;
    }

    public double getInstrumentConvenienceFee() {
        return this.convenienceFee;
    }

    public String getPayMethod() {
        return null;
    }

    public ArrayList<PaymentIntent> getPaymentIntent() {
        if (this.paymentIntents == null) {
            buildPaymentIntent();
        }
        return this.paymentIntents;
    }

    public ApplyPromoResponse.PaymentOffer getPaymentOffer() {
        ApplyPromoRequest.PaymentOption paymentOptionBuildPaymentOption = buildPaymentOption();
        if (paymentOptionBuildPaymentOption == null) {
            return null;
        }
        ApplyPromoResponse.PaymentOffer paymentOffer = ApiSession.getInstance().getPaymentOffer(paymentOptionBuildPaymentOption);
        if (OfferPromoUtils.isFetchedOfferValid(paymentOffer)) {
            return paymentOffer;
        }
        return null;
    }

    public ApplyPromoResponse.PaymentOffer getPaymentOfferByTenure(String str) {
        ArrayList<String> applicableTenures;
        ApplyPromoResponse.PaymentOffer paymentOffer = getPaymentOffer();
        if (paymentOffer == null || paymentOffer.getOfferBreakup() == null || paymentOffer.getOfferBreakup().size() <= 0 || (applicableTenures = paymentOffer.getOfferBreakup().get(0).getApplicableTenures()) == null || applicableTenures.size() == 0 || applicableTenures.contains(str)) {
            return paymentOffer;
        }
        return null;
    }

    public ProceedButtonState getPaytmEmiProceedButtonState(boolean z10, String str) {
        return new ProceedButtonState(isPayButtonDisable(z10), null, str);
    }

    public ProceedButtonState getProceedButtonState(boolean z10) {
        return new ProceedButtonState(isPayButtonDisable(z10), null, getProceedButtonText(), getInstrumentConvenienceFee(), getTotalInstantDiscount(), getUpdatedPlatformFee(), Boolean.valueOf(this.isBioAuthApplicable));
    }

    public String getProceedButtonText() {
        return this.proceedBtnText;
    }

    public String getString(int i10) {
        return this.context.getString(i10);
    }

    public double getTotalInstantDiscount() {
        return this.totalDiscount;
    }

    public ArrayList<PaymentIntent> getUpdatedPaymentIntent() {
        return getUpdatedPaymentIntent(false);
    }

    public double getUpdatedPlatformFee() {
        if (!isChargesFetchAble() || this.isMultiEmiFlow) {
            return 0.0d;
        }
        return VerticalFeeUtility.INSTANCE.getPlatformFee();
    }

    public ArrayList<PaymentIntent> getUpiPaymentIntent() {
        return ((this instanceof UpiPushViewModel) || (this instanceof UpiWalletViewModel) || (this instanceof UpiCircleViewModel)) ? getUpdatedPaymentIntent(true) : ConvenienceFeeController.getInstance().buildPaymentIntent(PayMethodType.UPI.name(), null, null, null, null, null, null);
    }

    public boolean isBankOfferApplicable() {
        return DirectPaymentBL.getInstance().isBankOffersAvailable();
    }

    public boolean isBankOfferNotFetch() {
        ApplyPromoRequest.PaymentOption paymentOptionBuildPaymentOption = buildPaymentOption();
        return paymentOptionBuildPaymentOption == null || ApiSession.getInstance().getPaymentOffer(paymentOptionBuildPaymentOption) == null;
    }

    public boolean isChargesFetchAble() {
        return true;
    }

    public boolean isChargesOrOfferApplicable() {
        if (DirectPaymentBL.getInstance().isBankOffersAvailable()) {
            return true;
        }
        return (OfferPromoUtils.isSuperCashSupportedPayMethod(getPayMethod()) && SuperCashHelper.INSTANCE.isOfferApplicable(getPayMethod())) || ConvenienceFeeController.getInstance().isConvenienceFeeEnabled() || VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable() || OfferPromoUtils.shouldShowValidatePromoError();
    }

    public void isDeviceBindingRequiredForAddNPay(final Context context, final OnDeviceBindingInternalListener onDeviceBindingInternalListener) {
        PayUtility.checkIfDeviceBindingExist((Activity) context, new BankAuthFlowCallbackListener.DeviceBindingListener() { // from class: net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel.3
            @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
            public void deviceBindingFailure(boolean z10) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                if (z10) {
                    UILoggerUtils.sendDeviceBindingUILoggerEvent(context, 3, PayMethodType.BALANCE.toString());
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_BACK_BUTTON));
                } else {
                    UILoggerUtils.sendDeviceBindingUILoggerEvent(context, 2, PayMethodType.BALANCE.toString());
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_FAILURE));
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
            }

            @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
            public void deviceBindingSuccess(boolean z10) {
                if (z10) {
                    UILoggerUtils.sendDeviceBindingUILoggerEvent(context, 1, PayMethodType.BALANCE.toString());
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_SUCCESS));
                    DirectPaymentBL.getInstance().setDeviceBindingInitiated(true);
                } else {
                    UILoggerUtils.sendDeviceBindingUILoggerEvent(context, 0, PayMethodType.BALANCE.toString());
                }
                onDeviceBindingInternalListener.onStatusReceived(true);
            }
        });
    }

    public boolean isEmiHybridDisabled() {
        return false;
    }

    public boolean isHybridDisabled() {
        return false;
    }

    public boolean isNativeJsonFlowEnabled() {
        return DirectPaymentBL.getInstance().isNativeJsonRequestSupported();
    }

    public boolean isOfferFetchAble() {
        return true;
    }

    public boolean isPayButtonDisable(boolean z10) {
        return this.isPayButtonDisable || z10;
    }

    public boolean isWalletReactivateFlowForAddNPay() {
        return DirectPaymentBL.getInstance().isWalletChecked() && DirectPaymentBL.getInstance().isReactivationFlow() && !DirectPaymentBL.getInstance().isReactivated() && DirectPaymentBL.getInstance().isShouldContinueReactivation() && "ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable());
    }

    public void onChargesAndOfferFetched() {
        setPaySecurelyText();
        if (ConvenienceFeeController.getInstance().isConvenienceFeeEnabled() && DirectPaymentBL.getInstance().isNeedToAddOneRupee() == DirectPaymentBL.getInstance().isNeedToUpdateHeader()) {
            DirectPaymentBL.getInstance().setNeedToUpdateHeader(!DirectPaymentBL.getInstance().isNeedToUpdateHeader());
            Intent intent = new Intent();
            intent.setAction(SDKConstants.REFRESH_WALLET_CONV_FEE);
            aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
        }
        this.listener.updateBottomSheetHeader();
        if (DirectPaymentBL.getInstance().getPGOverlayCallback() != null) {
            DirectPaymentBL.getInstance().getPGOverlayCallback().onAmountChange(PaymentCalcUtils.getNetPayableAmountInDouble(getTotalInstantDiscount(), getInstrumentConvenienceFee()), getTotalInstantDiscount());
        }
    }

    public void onOfferNotApplicable() {
        if (DirectPaymentBL.getInstance().getPGOverlayCallback() != null) {
            DirectPaymentBL.getInstance().getPGOverlayCallback().onAmountChange(PaymentCalcUtils.getNetPayableAmountInDouble(getTotalInstantDiscount(), getInstrumentConvenienceFee()), getTotalInstantDiscount());
        }
    }

    public void onWalletCheckChange() {
        clearData();
        fetchChargesAndOffer();
    }

    public void openWallReactivationFlow() {
        String string;
        if (DirectPaymentBL.getInstance().getServer() == Server.PRODUCTION) {
            string = GTMLoader.getString("JRWalletReactivationDeeplink");
            if (TextUtils.isEmpty(string)) {
                string = SDKConstants.WALLET_REACTIVATION_PROD_DEEPLINK;
            }
        } else {
            string = GTMLoader.getString("JRWalletReactivationDeeplink");
            if (TextUtils.isEmpty(string)) {
                string = SDKConstants.WALLET_REACTIVATION_STAG_DEEPLINK;
            }
        }
        PaytmSDK.getCallbackListener().openScreenViaDeeplink(this.context, string);
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_ACTIVATE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
    }

    public void registerWalletEventFlux(final OnWalletReactivationInternalListener onWalletReactivationInternalListener) {
        this.isEventReceived = false;
        this.subscribeJob = new PGWalletReactivationEventFluxSubscriber(new OnWalletReactivationListener() { // from class: net.one97.paytm.nativesdk.common.viewmodel.MY3jR
            @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener
            public final void onStatusReceived(KYCDataUpdateModel kYCDataUpdateModel) {
                this.eszJ2B0a.lambda$registerWalletEventFlux$2(onWalletReactivationInternalListener, kYCDataUpdateModel);
            }
        }).subscribe();
    }

    public void setConvenienceFee(double d10) {
        this.convenienceFee = d10;
    }

    public void setDisable(boolean z10) {
        this.isDisable = z10;
    }

    public void setInstantDiscount(double d10) {
        this.totalDiscount = d10;
    }

    public void setPaySecurelyText() {
        this.paySecurelyText.set(PaymentCalcUtils.getNetPaySecurelyText(this.context, getTotalInstantDiscount(), getInstrumentConvenienceFee()));
        updateProceedButtonState(false);
    }

    public void setProceedBtnText(String str) {
        this.proceedBtnText = str;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
        this.listener.isViewSelected(z10);
    }

    public void startUpiPush(final Context context, final VpaBankAccountDetail vpaBankAccountDetail, final String str, String str2, final boolean z10, TransactionProcessor transactionProcessor) {
        PayUtility.sendPayClickedGAEvent(UpiUtils.getUpiGaPaymethodType(vpaBankAccountDetail), PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, null);
        paymentInstrument.setRequestBody(PaymentUtility.INSTANCE.getUpiIntentRequestBody(null));
        paymentInstrument.setGaPaymentMethod(UpiUtils.getUpiGaPaymethodType(vpaBankAccountDetail));
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(PaymentType.UPI_INTENT);
        transactionProcessor.setTransactionProcessorListener(new TransactionProcessorListener() { // from class: net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel.4
            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onProcessTransactionResponse(Object obj) {
                BaseViewModel.this.deeplinkInfo = UpiUtils.getDeeplinkInfo(obj);
                DeeplinkInfo deeplinkInfo = BaseViewModel.this.deeplinkInfo;
                if (deeplinkInfo == null || deeplinkInfo.getDeepLink() != null) {
                    Uri uri = Uri.parse(BaseViewModel.this.deeplinkInfo.getDeepLink());
                    String queryParameter = uri.getQueryParameter(SFMiYa.EDC_TID);
                    ArrayList<PaymentIntent> arrayList = BaseViewModel.this.paymentIntents;
                    String queryParameter2 = (arrayList == null || arrayList.isEmpty()) ? uri.getQueryParameter("am") : UpiUtils.getNetAmountForUPIIntent(uri, BaseViewModel.this.paymentIntents.get(0));
                    String strCheckForBioAuth = UpiUtils.checkForBioAuth(vpaBankAccountDetail, queryParameter2);
                    UpiUtils.startUpiPush(context, vpaBankAccountDetail, str, queryParameter2, UpiUtils.getMerchantDetail(uri, z10), queryParameter, UpiUtils.getMandatePayNote(context, uri), strCheckForBioAuth);
                }
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onIntentFlowComplete() {
            }
        });
        transactionProcessor.setOfferBody(getPaymentOffer());
        transactionProcessor.setPaymentIntent(getUpiPaymentIntent());
        transactionProcessor.startTransaction(null);
    }

    public void updateProceedButtonEmiAmount(boolean z10, double d10) {
        ProceedButtonState proceedButtonState = getProceedButtonState(z10);
        proceedButtonState.setEmiAmount(Double.valueOf(d10));
        BaseViewActions baseViewActions = this.listener;
        if (baseViewActions != null) {
            baseViewActions.updateProceedButtonState(proceedButtonState);
        }
    }

    public void updateProceedButtonState(boolean z10) {
        ProceedButtonState proceedButtonState = getProceedButtonState(z10);
        BaseViewActions baseViewActions = this.listener;
        if (baseViewActions != null) {
            baseViewActions.updateProceedButtonState(proceedButtonState);
        }
    }

    public boolean useP3PostPaymentCheckStatus() {
        return false;
    }

    public boolean checkValidatePromoText(boolean z10) {
        return this.listener.checkValidatePromoText(z10);
    }

    public String getString(int i10, Object... objArr) {
        return this.context.getString(i10, objArr);
    }

    public ArrayList<PaymentIntent> getUpdatedPaymentIntent(boolean z10) {
        ArrayList<PaymentIntent> paymentIntent = getPaymentIntent();
        if (ConvenienceFeeController.getInstance().isConvenienceFeeEnabled()) {
            ArrayList<PaymentIntent> cachedConvenienceFeeIntent = paymentIntent != null ? ConvenienceFeeController.getInstance().getCachedConvenienceFeeIntent(paymentIntent, z10) : null;
            if (cachedConvenienceFeeIntent != null) {
                return cachedConvenienceFeeIntent;
            }
        }
        return paymentIntent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerWalletEventFlux$0(OnWalletReactivationInternalListener onWalletReactivationInternalListener) {
        bringPgPageToFrontInternal();
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
        Intent intent = new Intent();
        intent.setAction(zkhTrzmEWKTQ.XqdDeiZiADWqNNN);
        aedbszp.MY3jR.aXYSYCVY(this.context).ivfTYNl(intent);
        onWalletReactivationInternalListener.onStatusReceived(true);
        DirectPaymentBL.getInstance().setIsReactivated(true);
    }

    public ProceedButtonState getProceedButtonState(boolean z10, String str) {
        return new ProceedButtonState(isPayButtonDisable(z10), null, str, getInstrumentConvenienceFee(), getTotalInstantDiscount(), getUpdatedPlatformFee(), Boolean.valueOf(this.isBioAuthApplicable));
    }

    public void updateProceedButtonState(ProceedButtonState proceedButtonState) {
        BaseViewActions baseViewActions = this.listener;
        if (baseViewActions != null) {
            baseViewActions.updateProceedButtonState(proceedButtonState);
        }
    }

    public void buildPaymentIntent() {
    }
}
