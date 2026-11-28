package net.one97.paytm.nativesdk.instruments.upipush.view;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.text.Html;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.W7Cnq5;
import androidx.lifecycle.RNKsLmd;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.FeesAndDiscountsManager;
import net.one97.paytm.nativesdk.Utils.HealthType;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.AddNPayConsentAvailability;
import net.one97.paytm.nativesdk.common.model.NativePostpaidEligibilityBaseResponse;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.RiskConvenienceFeeItem;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.SingleVpaLayoutBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.AddMoneyFeeBottomSheet;
import net.one97.paytm.nativesdk.instruments.upipush.UpiPushCheckBalancePolicy;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.BankHealth;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.viewmodel.UpiPushViewModel;
import net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.paymethods.views.fragments.SubsCriptionDetailsBsheet;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.util.ImageLoaderHelper;
import net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiPushView extends PGBaseView implements SetOnUpiPushListener, UpiPushCallbackListener.CheckBalanceListener, AddMoneyFeeBottomSheet.AddMoneyBottomSheetListener, SubsCriptionDetailsBsheet.SubscriptionDetailsListener, UPIErrorBottomSheet.WrongPinListener {
    public static final int REQUEST_CODE_UPI_CHECK_BALANCE = 233;
    protected double availableBalance;
    protected boolean isErrorWhileFetchingBalance;
    private boolean isLayoutManuallyClicked;
    private boolean isMPinReset;
    private boolean isPostpaid;
    private boolean isProceedClicked;
    private boolean isUpiWarning;
    private SingleVpaLayoutBinding lastProceedButton;
    private long mLastClickTime;
    protected UpiPushViewModel model;
    private BroadcastReceiver networkConnectivityReceiver;
    private ViewGroup parentViewGroup;
    private PaymentModes paymentModes;
    private BroadcastReceiver refreshUpiLimit;
    private boolean showCCUpiLogo;
    protected SingleVpaLayoutBinding singleVpaLayoutBinding;
    private RNKsLmd totalAmountObserver;
    private String transactionErrorCode;
    private VpaBankAccountDetail vpaDetail;

    public UpiPushView(Context context, VpaBankAccountDetail vpaBankAccountDetail, PaymentModes paymentModes, Instruments instruments, ViewGroup viewGroup) {
        super(instruments, context);
        this.parentViewGroup = null;
        this.isMPinReset = false;
        this.availableBalance = -1.0d;
        this.isUpiWarning = false;
        this.isErrorWhileFetchingBalance = false;
        this.mLastClickTime = 0L;
        this.showCCUpiLogo = false;
        this.isLayoutManuallyClicked = true;
        this.isProceedClicked = false;
        this.isPostpaid = false;
        this.networkConnectivityReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                UpiPushView upiPushView;
                UpiPushViewModel upiPushViewModel;
                if ("android.net.conn.CONNECTIVITY_CHANGE".equalsIgnoreCase(intent.getAction()) && NetworkUrlUtils.isNetworkAvailable(context2) && (upiPushViewModel = (upiPushView = UpiPushView.this).model) != null && upiPushViewModel.isSelected) {
                    upiPushView.fetchChargesAndOffer();
                }
            }
        };
        this.refreshUpiLimit = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (SDKConstants.REFRESH_UPI.equalsIgnoreCase(intent.getAction())) {
                    UpiPushView.this.setSelected(false);
                    UpiPushView.this.toggleOnSelectionAndClosing(false);
                    UpiPushView.this.refreshLayout();
                }
            }
        };
        this.vpaDetail = vpaBankAccountDetail;
        this.paymentModes = paymentModes;
        this.parentViewGroup = viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyPostpaidEligibility(boolean z10) {
        NativePostpaidEligibilityBaseResponse eligibilityPayload;
        if (UpiUtils.isVpaTpvNotApplicable(this.vpaDetail) || !this.isPostpaid || (eligibilityPayload = UpiPostpaidEligibilityHelper.getEligibilityPayload()) == null) {
            return;
        }
        if (shouldBlockPostpaidInstrument()) {
            String greyOutMessage = UpiPostpaidEligibilityHelper.getGreyOutMessage(eligibilityPayload);
            if (TextUtils.isEmpty(greyOutMessage)) {
                greyOutMessage = this.context.getResources().getString(R.string.pg_native_insufficent_balance);
            }
            setErrorMessageProperties(getNegativeStrongTextColor(), greyOutMessage);
            disableView(z10);
            return;
        }
        try {
            Double availableLimitForEnabledPostpaid = UpiPostpaidEligibilityHelper.getAvailableLimitForEnabledPostpaid(getPostpaidTxnAmount());
            if (availableLimitForEnabledPostpaid != null) {
                this.availableBalance = availableLimitForEnabledPostpaid.doubleValue();
                this.model.isBalanceFetchHit = true;
                updateCheckBalanceLayout();
            }
        } catch (Exception unused) {
        }
        if (((Boolean) this.model.isLimitExhaust().first).booleanValue() || this.transactionErrorCode != null) {
            return;
        }
        enableView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickOnLayout(boolean z10) {
        if (UpiUtils.isVpaTpvNotApplicable(this.vpaDetail) || ((Boolean) this.model.isLimitExhaust().first).booleanValue() || shouldBlockPostpaidInstrument() || !setHealthDataAndReturnIsEnabled(z10)) {
            return;
        }
        toggleOnSelectionAndClosing(true);
        setSelected(true);
        sendClickedEvent();
        if (this.lastProceedButton == this.singleVpaLayoutBinding) {
            if (DirectPaymentBL.getInstance().isBankOffersAvailable() || !(DirectPaymentBL.getInstance().getPaytmBaseView() instanceof PPBLUpiPushView)) {
                fetchChargesAndOffer();
                return;
            } else {
                if (this.availableBalance != -1.0d) {
                    getConvenienceFeeForPPBL();
                    return;
                }
                return;
            }
        }
        if (DirectPaymentBL.getInstance().lastInsufficuentAmountError != null) {
            DirectPaymentBL.getInstance().lastInsufficuentAmountError.set("");
        }
        DirectPaymentBL.getInstance().closeOpnedView();
        setLastProceedButton();
        selectedView();
        setAmountIfNeeded();
        if (this.isLayoutManuallyClicked && !z10) {
            PayUtility.sendDefaultPaymodeGAEvent();
            PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
            PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
        }
        this.model.setSelected();
        sendAccessibilityEvent();
        this.isLayoutManuallyClicked = true;
    }

    private void enableView() {
        if (UpiUtils.isVpaTpvNotApplicable(this.vpaDetail) || ((Boolean) this.model.isLimitExhaust().first).booleanValue()) {
            return;
        }
        setDisabled(false);
        this.model.setDisable(false);
        if (this.transactionErrorCode != null) {
            return;
        }
        if (isSelected()) {
            this.singleVpaLayoutBinding.rbCheck.setChecked(true);
        } else {
            this.singleVpaLayoutBinding.rbCheck.setChecked(false);
        }
        this.singleVpaLayoutBinding.vpaTopLayout.setClickable(true);
        this.singleVpaLayoutBinding.vpaTopLayout.setAlpha(1.0f);
        this.singleVpaLayoutBinding.bankLogoContainerSavedVpa.setAlpha(1.0f);
        this.singleVpaLayoutBinding.upiAddNPayConsentBox.enableDisableView(true);
        if (this.isUpiWarning) {
            return;
        }
        this.singleVpaLayoutBinding.tvInsufficientBalance.setVisibility(8);
    }

    private void fetchPostpaidBalanceViaEligibility() {
        if (UpiPostpaidEligibilityHelper.getEligibilityPayload() != null) {
            applyPostpaidEligibility(false);
        } else {
            showCheckBalanceLoader();
            UpiPostpaidEligibilityHelper.fetchPostpaidEligibilityForBalance(this.context, new UpiPostpaidEligibilityHelper.PostpaidBalanceFetchListener() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView.7
                @Override // net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper.PostpaidBalanceFetchListener
                public void onError(boolean z10) {
                    UpiPushView.this.hideCheckBalanceLoader();
                    UpiPushView.this.onError(0, ((PaytmBaseView) UpiPushView.this).context != null ? ((PaytmBaseView) UpiPushView.this).context.getResources().getString(R.string.pg_something_went_wrong) : "", true);
                }

                @Override // net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper.PostpaidBalanceFetchListener
                public void onSuccess() {
                    if (((PaytmBaseView) UpiPushView.this).context == null) {
                        return;
                    }
                    UpiPushView.this.hideCheckBalanceLoader();
                    UpiPushView.this.applyPostpaidEligibility(false);
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, UpiPushView.this.vpaDetail.getBank(), "UPI", "success", "", "", ""));
                }
            });
        }
    }

    private void getConvenienceFeeForPPBL() {
        if (this.model.checkIfAmountSufficient(this.availableBalance + "")) {
            fetchChargesAndOffer();
        } else {
            disableView();
            openNextInstrument();
        }
    }

    private int getNegativeStrongTextColor() {
        return SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong);
    }

    private int getNoticeStrongTextColor() {
        return SafeColors.color(this.context, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong);
    }

    private double getPostpaidTxnAmount() {
        return PaymentCalcUtils.getNetPayableAmountInDouble(this.model.getTotalInstantDiscount(), this.model.getInstrumentConvenienceFee());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideCheckBalanceLoader() {
        ViewKeyboardUtils.stopAnimation(this.singleVpaLayoutBinding.ltvLoadingCheckbalance);
        this.singleVpaLayoutBinding.ltvLoadingCheckbalance.setVisibility(8);
        this.singleVpaLayoutBinding.tvCheckBalance.setVisibility(0);
    }

    private void hideExtraViewsInflated() {
        this.singleVpaLayoutBinding.upiAddNPayConsentBox.setVisibility(8);
    }

    private boolean isPPBLUpiPushView() {
        return this instanceof PPBLUpiPushView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onProceedClicked$2(boolean z10, TransactionProcessor transactionProcessor, boolean z11) {
        if (z11) {
            proceed(z10, transactionProcessor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onProceedClicked$3(final boolean z10, final TransactionProcessor transactionProcessor, boolean z11) {
        if (z11) {
            isDeviceBindingRequiredForAddNPay(this.context, new OnDeviceBindingInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.RFQ3AA8
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener
                public final void onStatusReceived(boolean z12) {
                    this.eszJ2B0a.lambda$onProceedClicked$2(z10, transactionProcessor, z12);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendAccessibilityEvent$0() {
        this.singleVpaLayoutBinding.llTopLayout.sendAccessibilityEvent(8);
        this.singleVpaLayoutBinding.llTopLayout.setContentDescription(this.context.getString(R.string.pg_instrument_selected, ExtensionsKt.getSafeString(this.vpaDetail.getBankRegional(), this.vpaDetail.getBank()) + this.context.getString(R.string.pg_upi_label)));
    }

    private void onProceedClicked(final TransactionProcessor transactionProcessor) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isWalletChecked() && !ValidationUtils.isPaytmOtpValidated(this.context)) {
            return;
        }
        final boolean z10 = this.singleVpaLayoutBinding.upiAddNPayConsentBox.getVisibility() == 0 && this.singleVpaLayoutBinding.upiAddNPayConsentBox.isConsentCheckBoxChecked();
        sendUpiOnboardConsentEvents(Boolean.valueOf(z10));
        if (this.model.checkValidatePromoText()) {
            return;
        }
        if (!isWalletReactivateFlowForAddNPay()) {
            proceed(z10, transactionProcessor);
        } else {
            registerWalletEventFlux(new OnWalletReactivationInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.AAnYcst
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener
                public final void onStatusReceived(boolean z11) {
                    this.eszJ2B0a.lambda$onProceedClicked$3(z10, transactionProcessor, z11);
                }
            });
            openWallReactivationFlow();
        }
    }

    private void proceed(boolean z10, TransactionProcessor transactionProcessor) {
        if (!DeviceInfoUtils.isPaytmApp(this.context) || !PaymentModeUtils.isUpiPushEnabled() || this.vpaDetail == null) {
            this.model.proceedClicked(this.vpaDetail, z10, transactionProcessor);
            return;
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && PaytmSDK.isSubsDetailAvailable()) {
            startSubscriptionFlow();
            return;
        }
        if (this.vpaDetail.getMpinSet() != null && this.vpaDetail.getMpinSet().equalsIgnoreCase("Y")) {
            UpiPushViewModel upiPushViewModel = this.model;
            upiPushViewModel.startUpiPush(this.context, this.vpaDetail, "push", upiPushViewModel.getNetPayableAmount(), z10, new TransactionProcessor(this.context, this));
        } else {
            this.isProceedClicked = true;
            UpiUtils.setUpiMPin(this.context, this.vpaDetail);
            DirectPaymentBL.getInstance().setAccRefId(this.vpaDetail.getAccRefId());
        }
    }

    private void registerTotalAmountObserver() {
        if (this.totalAmountObserver != null) {
            return;
        }
        this.totalAmountObserver = new RNKsLmd() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView.8
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(Double d10) {
                UpiPushViewModel upiPushViewModel;
                if (d10 != null && UpiPushView.this.isSelected() && (upiPushViewModel = UpiPushView.this.model) != null) {
                    upiPushViewModel.updateBioMetricUI(AmountFormatUtils.priceWithDecimal(d10.doubleValue()));
                }
                if (UpiPushView.this.isPostpaid) {
                    UpiPushView upiPushView = UpiPushView.this;
                    if (upiPushView.model != null) {
                        upiPushView.applyPostpaidEligibility(true);
                    }
                }
            }
        };
        FeesAndDiscountsManager.getTotalAmount().observeForever(this.totalAmountObserver);
    }

    private void sendAccessibilityEvent() {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$sendAccessibilityEvent$0();
            }
        }, 400L);
    }

    private void sendClickedEvent() {
        if (SDKUtility.isAppInvokeFlow()) {
            String str = isPPBLUpiPushView() ? "PPBL" : "UPI";
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, str, "YES"));
            if ("ADDANDPAY".equals(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_ADDANDPAY_CLICKED, str));
            }
        }
    }

    private void sendUpiOnboardConsentEvents(Boolean bool) {
        if (DirectPaymentBL.getInstance().isUpiOnBoarded()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.GA_UPI_ONBOARDING_PAY_CLICKED, MerchantBL.getMerchantInstance().getOrderId(), this.vpaDetail.getBank(), MerchantBL.getMerchantInstance().getMid()));
            DirectPaymentBL.getInstance().setUpiOnBoarded(false);
        }
        if (SDKUtility.isAppInvokeFlow() && this.singleVpaLayoutBinding.upiAddNPayConsentBox.getVisibility() == 0) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", isPPBLUpiPushView() ? "PPBL" : "UPI"));
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.GA_U2W_PUSH_PAY_CLICK, bool.booleanValue() ? "checked" : "unchecked", DirectPaymentBL.getInstance().getCustomerId()));
        }
    }

    private void setAmountIfNeeded() {
        this.model.setPaySecurelyText();
    }

    private void setErrorMessageProperties(int i10, String str) {
        this.singleVpaLayoutBinding.tvInsufficientBalance.setLetterSpacing(0.0f);
        this.singleVpaLayoutBinding.tvInsufficientBalance.setTextColor(i10);
        this.singleVpaLayoutBinding.tvInsufficientBalance.setText(str);
        this.singleVpaLayoutBinding.tvInsufficientBalance.setVisibility(0);
    }

    private boolean setHealthDataAndReturnIsEnabled() {
        return setHealthDataAndReturnIsEnabled(false);
    }

    private void setLastProceedButton() {
        SingleVpaLayoutBinding singleVpaLayoutBinding = this.lastProceedButton;
        if (singleVpaLayoutBinding != null && singleVpaLayoutBinding != this.singleVpaLayoutBinding) {
            singleVpaLayoutBinding.rbCheck.setChecked(false);
        }
        this.singleVpaLayoutBinding.rbCheck.setChecked(true);
        this.lastProceedButton = this.singleVpaLayoutBinding;
    }

    private boolean shouldBlockPostpaidInstrument() {
        if (this.isPostpaid && UpiPostpaidEligibilityHelper.getEligibilityPayload() != null) {
            return !UpiPostpaidEligibilityHelper.isPostpaidInstrumentUsable(getPostpaidTxnAmount());
        }
        return false;
    }

    private void showCheckBalanceLoader() {
        ViewKeyboardUtils.startAnimation(this.singleVpaLayoutBinding.ltvLoadingCheckbalance);
        this.singleVpaLayoutBinding.ltvLoadingCheckbalance.setVisibility(0);
        this.singleVpaLayoutBinding.tvCheckBalance.setVisibility(8);
    }

    private void showRiskConvFeeInfo() {
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        PayMethodType payMethodType = PayMethodType.UPI;
        RiskConvenienceFeeItem riskConvenienceFeeItem = directPaymentBL.getRiskConvenienceFeeItem(payMethodType.name());
        AddMoneyFeeBottomSheet companion = AddMoneyFeeBottomSheet.INSTANCE.getInstance(riskConvenienceFeeItem.getFeePercent(), riskConvenienceFeeItem.getReason(), payMethodType.name());
        Context context = this.context;
        if (context instanceof AppCompatActivity) {
            companion.show(((AppCompatActivity) context).getSupportFragmentManager(), AddMoneyFeeBottomSheet.TAG);
            companion.setCallbackListener(this);
        }
    }

    private void startSubscriptionFlow() {
        onSubscriptionDetailsProceedClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleOnSelectionAndClosing(boolean z10) {
        if (!z10) {
            this.singleVpaLayoutBinding.tvProceedDeductInfo.setVisibility(8);
            this.singleVpaLayoutBinding.tvLenderName.setVisibility(8);
            return;
        }
        if (SDKUtility.isSubscriptionAmountDeductionInfoApplicable()) {
            this.singleVpaLayoutBinding.tvProceedDeductInfo.setVisibility(0);
        }
        if (!this.isPostpaid || TextUtils.isEmpty(this.singleVpaLayoutBinding.tvLenderName.getText().toString())) {
            return;
        }
        this.singleVpaLayoutBinding.tvLenderName.setVisibility(0);
    }

    private void unregisterTotalAmountObserver() {
        if (this.totalAmountObserver != null) {
            FeesAndDiscountsManager.getTotalAmount().removeObserver(this.totalAmountObserver);
            this.totalAmountObserver = null;
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener
    public void clearAllSelection() {
        SingleVpaLayoutBinding singleVpaLayoutBinding = this.lastProceedButton;
        if (singleVpaLayoutBinding != null) {
            singleVpaLayoutBinding.rbCheck.setChecked(false);
            this.lastProceedButton = null;
        }
        this.model.setSelected(false);
        this.isDefaultSelect = false;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        toggleOnSelectionAndClosing(false);
        setSelected(false);
        clearAllSelection();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        this.model.updateProceedButtonState(true);
    }

    public void disableSelectedUpiPayOption(String str) {
        this.transactionErrorCode = str;
        if (SDKConstants.FGW_NOT_SUFFICIENT_FUNDS.equalsIgnoreCase(str)) {
            setErrorMessageProperties(getNoticeStrongTextColor(), this.context.getResources().getString(R.string.pg_native_insufficent_balance));
            if (!PaymentCalcUtils.isHybridSupported() || PaymentCalcUtils.isHybridCase()) {
                disableView();
            } else {
                this.singleVpaLayoutBinding.tvInsufficientBalance.setVisibility(0);
            }
        } else if (SDKConstants.FGW_PIN_RETRY_LIMIT_BREACHED.equalsIgnoreCase(str)) {
            setErrorMessageProperties(getNegativeStrongTextColor(), this.context.getResources().getString(R.string.pg_native_pin_upi_limit_breached));
            disableView();
        } else if ("196".equalsIgnoreCase(str)) {
            setErrorMessageProperties(getNegativeStrongTextColor(), this.context.getResources().getString(R.string.pg_native_payment_limit_exceeds));
            disableView();
        } else {
            setErrorMessageProperties(getNegativeStrongTextColor(), this.context.getResources().getString(R.string.pg_default_upi_bank_disable_error_code));
            disableView();
        }
        checkForScrollTo(this.singleVpaLayoutBinding.getRoot());
    }

    public void disableView() {
        disableView(false);
    }

    public void disableViewForTpvIneligible() {
        setDisabled(true);
        this.singleVpaLayoutBinding.rbCheck.setChecked(false);
        this.singleVpaLayoutBinding.tvInsufficientBalance.setVisibility(0);
        this.singleVpaLayoutBinding.llCheckBalanceContainer.setVisibility(8);
        this.singleVpaLayoutBinding.tvInsufficientBalance.setAlpha(0.6f);
        this.singleVpaLayoutBinding.vpaTopLayout.setClickable(false);
        this.singleVpaLayoutBinding.vpaTopLayout.setAlpha(0.4f);
        this.singleVpaLayoutBinding.ivBankIconSavedVpa.setAlpha(0.4f);
        this.singleVpaLayoutBinding.upiAddNPayConsentBox.enableDisableView(false);
        this.model.setDisable(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        this.model.updateProceedButtonState(false);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public AddNPayConsentAvailability getAddNPayConsentData() {
        if (UpiUtils.isCCUpi(this.vpaDetail)) {
            return null;
        }
        return SDKUtils.getAddNPayConsentDataForPayMethod(SDKConstants.UPIPUSHEXPRESS);
    }

    public void getBalance() {
        if (PaytmSDK.getUpiCallBackListener() == null) {
            return;
        }
        if (this.isPostpaid && UpiPostpaidEligibilityHelper.shouldShowPostpaidAvailableLimit() && DeviceInfoUtils.isPaytmApp(this.context)) {
            fetchPostpaidBalanceViaEligibility();
        } else {
            PaytmSDK.getUpiCallBackListener().checkBalance((Activity) this.context, this.vpaDetail.getAccRefId(), 233, this, "PG", !this.model.isBioAuthApplicable);
        }
    }

    public String getPgBankCode() {
        VpaBankAccountDetail vpaBankAccountDetail = this.vpaDetail;
        if (vpaBankAccountDetail == null) {
            return null;
        }
        return vpaBankAccountDetail.getPgBankCode();
    }

    public String getTransactionErrorCode() {
        return this.transactionErrorCode;
    }

    public PaytmBaseView getUpiPushView() {
        this.singleVpaLayoutBinding = (SingleVpaLayoutBinding) W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.single_vpa_layout, null, false);
        UpiPushViewModel upiPushViewModel = new UpiPushViewModel(this.context, this.vpaDetail, this.paymentModes, this);
        this.model = upiPushViewModel;
        this.singleVpaLayoutBinding.setModel(upiPushViewModel);
        this.view = this.singleVpaLayoutBinding.getRoot();
        initializeChargesAndOfferDetailView(this.singleVpaLayoutBinding.llChangesAndOfferDetail, this.model.getChangesAndOfferDataListener(), ViewKeyboardUtils.getChargesAndOfferBottomView());
        if (UpiUtils.isCCUpi(this.vpaDetail) || Boolean.TRUE.equals(this.vpaDetail.isUpiCreditLine())) {
            this.singleVpaLayoutBinding.rbBankName.setText(UpiUtils.getTitleForSavedVpa(this.context, this.vpaDetail));
            this.singleVpaLayoutBinding.tvSavedVpaAccountInfo.setVisibility(8);
        } else {
            this.singleVpaLayoutBinding.rbBankName.setText(UpiUtils.getUpiTitleFirstLine(this.context, this.vpaDetail));
            String savedVpaAccountSubtitle = UpiUtils.getSavedVpaAccountSubtitle(this.context, this.vpaDetail);
            if (TextUtils.isEmpty(savedVpaAccountSubtitle)) {
                this.singleVpaLayoutBinding.tvSavedVpaAccountInfo.setVisibility(8);
            } else {
                this.singleVpaLayoutBinding.tvSavedVpaAccountInfo.setText(savedVpaAccountSubtitle);
                this.singleVpaLayoutBinding.tvSavedVpaAccountInfo.setVisibility(0);
            }
        }
        this.singleVpaLayoutBinding.rbBankName.setContentDescription(SDKUtility.wordInAString(UpiUtils.getTitleForSavedVpa(this.context, this.vpaDetail), this.vpaDetail.getMaskedAccountNumber().substring(this.vpaDetail.getMaskedAccountNumber().length() - 4)));
        this.singleVpaLayoutBinding.rbBankName.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView.3
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                String strTrim;
                UpiPushView.this.singleVpaLayoutBinding.rbBankName.getViewTreeObserver().removeOnPreDrawListener(this);
                if (UpiPushView.this.singleVpaLayoutBinding.rbBankName.getLayout() != null && UpiPushView.this.singleVpaLayoutBinding.rbBankName.getLineCount() > 1) {
                    int left = UpiPushView.this.singleVpaLayoutBinding.rbCheck.getLeft() - UpiPushView.this.singleVpaLayoutBinding.rbBankName.getLeft();
                    if (left <= 0) {
                        left = UpiPushView.this.singleVpaLayoutBinding.rbBankName.getWidth();
                    }
                    String string = UpiPushView.this.singleVpaLayoutBinding.rbBankName.getText().toString();
                    int lineEnd = StaticLayout.Builder.obtain(string, 0, string.length(), UpiPushView.this.singleVpaLayoutBinding.rbBankName.getPaint(), left).build().getLineEnd(0);
                    if (lineEnd > 0) {
                        String strTrim2 = string.substring(0, lineEnd).trim();
                        String strTrim3 = lineEnd < string.length() ? string.substring(lineEnd).trim() : "";
                        if (strTrim3.isEmpty()) {
                            int iLastIndexOf = strTrim2.lastIndexOf(32);
                            if (iLastIndexOf <= 0) {
                                iLastIndexOf = strTrim2.lastIndexOf(45);
                            }
                            if (iLastIndexOf <= 0 || iLastIndexOf >= strTrim2.length() - 1) {
                                int iMax = Math.max(1, strTrim2.length() - 2);
                                strTrim = strTrim2.substring(iMax).trim();
                                strTrim2 = strTrim2.substring(0, iMax).trim();
                            } else {
                                int i10 = iLastIndexOf + 1;
                                strTrim = strTrim2.substring(i10).trim();
                                strTrim2 = strTrim2.substring(0, i10).trim();
                            }
                            strTrim3 = strTrim;
                        }
                        UpiPushView.this.singleVpaLayoutBinding.rbBankName.setText(strTrim2);
                        UpiPushView.this.singleVpaLayoutBinding.tvBankNameLine2.setText(strTrim3);
                        UpiPushView.this.singleVpaLayoutBinding.tvBankNameLine2.setVisibility(0);
                        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
                        rfq3aa8.mTWLV(UpiPushView.this.singleVpaLayoutBinding.vpaTopLayout);
                        int i11 = R.id.rb_bank_name;
                        rfq3aa8.uYRSwDm(i11, 7);
                        rfq3aa8.rtsRj(i11, 7, R.id.rb_check, 6);
                        int i12 = R.id.tv_bank_name_line2;
                        int i13 = R.id.ivBhimUpiIcon;
                        rfq3aa8.rtsRj(i12, 7, i13, 6);
                        rfq3aa8.wZvYQ(i12, 2);
                        rfq3aa8.kOOHmYh(i12, 0.0f);
                        rfq3aa8.rtsRj(i13, 6, i12, 7);
                        rfq3aa8.rtsRj(i13, 3, i12, 3);
                        rfq3aa8.rtsRj(i13, 4, i12, 4);
                        int i14 = R.id.tvLastUsedTag;
                        rfq3aa8.rtsRj(i14, 3, i12, 3);
                        rfq3aa8.rtsRj(i14, 4, i12, 4);
                        rfq3aa8.rtsRj(R.id.llAcNumberMultilineCaseContainer, 3, i12, 4);
                        rfq3aa8.rjljd6i(UpiPushView.this.singleVpaLayoutBinding.vpaTopLayout);
                    }
                }
                return true;
            }
        });
        this.singleVpaLayoutBinding.vpaTopLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UpiPushView.this.clickOnLayout(false);
            }
        });
        ImageLoaderHelper.with(this.context).load(this.vpaDetail.getBankLogoUrl()).error(NetworkUrlUtils.generateUrlForSavedInstruments(this.vpaDetail.getPgBankCode())).placeholder(Integer.valueOf(R.drawable.ic_bank_default_icon)).cacheType(B7.AAnYcst.AUTOMATIC).into(this.singleVpaLayoutBinding.ivBankIconSavedVpa);
        updateCheckBalanceLayout();
        this.showCCUpiLogo = GTMLoader.getBoolean(SDKConstants.KEY_GTM_SHOW_CREDIT_UPI_CARD_LOGO, true);
        setUpiAddNPayConsentView(getAddNPayConsentData(), this.singleVpaLayoutBinding.upiAddNPayConsentBox);
        if (((Boolean) this.model.isLimitExhaust().first).booleanValue()) {
            disableView();
            this.singleVpaLayoutBinding.tvLimitExhaust.setVisibility(0);
            this.singleVpaLayoutBinding.tvLimitExhaust.setText((CharSequence) this.model.isLimitExhaust().second);
            this.singleVpaLayoutBinding.tvInsufficientBalance.setVisibility(8);
        } else if (UpiUtils.isVpaTpvNotApplicable(this.vpaDetail)) {
            setErrorMessageProperties(getNegativeStrongTextColor(), this.context.getResources().getString(R.string.pg_native_tpv_not_applicable_for_transaction));
            disableViewForTpvIneligible();
        } else {
            enableView();
            this.singleVpaLayoutBinding.tvLimitExhaust.setVisibility(8);
            setHealthDataAndReturnIsEnabled();
        }
        String amountDeductionInfo = SDKUtility.setAmountDeductionInfo(this.context);
        if (amountDeductionInfo != null) {
            this.singleVpaLayoutBinding.tvProceedDeductInfo.setText(amountDeductionInfo);
        }
        VpaBankAccountDetail vpaBankAccountDetail = this.vpaDetail;
        boolean z10 = (vpaBankAccountDetail == null || vpaBankAccountDetail.getSourceMeta() == null || !this.vpaDetail.getSourceMeta().isPostpaidUser()) ? false : true;
        this.isPostpaid = z10;
        if (z10 && this.vpaDetail.getSourceDetails() != null && this.vpaDetail.getSourceDetails().getSubheader2() != null && this.vpaDetail.getSourceDetails().getSubheader2().getSubHeaderText() != null) {
            this.singleVpaLayoutBinding.tvLenderName.setText(this.vpaDetail.getSourceDetails().getSubheader2().getSubHeaderText());
        }
        applyPostpaidEligibility(false);
        registerTotalAmountObserver();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public Object getVerifyResponseModel() {
        return this.model.getVerifyResponseModel();
    }

    public VpaBankAccountDetail getVpaDetail() {
        return this.vpaDetail;
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener
    public void hasSufficientBalance() {
        double d10 = this.availableBalance;
        if (d10 == -1.0d) {
            return;
        }
        UpiPushViewModel upiPushViewModel = this.model;
        if (upiPushViewModel.isBalanceFetchHit) {
            boolean zCheckIfAmountSufficient = upiPushViewModel.checkIfAmountSufficient(Double.toString(d10));
            if (UpiPushCheckBalancePolicy.shouldDisableForInsufficientBalance(this.availableBalance, this.model.isBalanceFetchHit, zCheckIfAmountSufficient)) {
                setErrorMessageProperties(getNoticeStrongTextColor(), this.context.getResources().getString(R.string.pg_native_insufficent_balance));
                disableView();
                hideExtraViewsInflated();
            } else if (zCheckIfAmountSufficient) {
                enableView();
            }
        }
    }

    public void mPinResetFailed() {
        if (this.isMPinReset) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_RESET_FLOW_STATUS, "Failed", "", "", "", "", MerchantBL.getMerchantInstance().getMid()));
        }
    }

    public void makeUpiPushPayment(String str, String str2, String str3, String str4) {
        if ((DirectPaymentBL.getInstance().getPaytmBaseView() instanceof UpiPushView) && this.model.isSelected) {
            this.model.callMtCommonPayApi(this.vpaDetail, str2, str, str3, this.singleVpaLayoutBinding.upiAddNPayConsentBox.getVisibility() == 0 && this.singleVpaLayoutBinding.upiAddNPayConsentBox.isConsentCheckBoxChecked());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.AddMoneyFeeBottomSheet.AddMoneyBottomSheetListener
    public void onAddMoneyProceedClicked() {
        onProceedClicked(new TransactionProcessor(this.context, this));
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onDestroy() {
        unRegisterBroadcast();
        unregisterTotalAmountObserver();
        super.onDestroy();
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onError(int i10, String str, boolean z10) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, this.vpaDetail.getBank(), "UPI", "failure", "", "", ""));
        hideCheckBalanceLoader();
        if (this.context == null || TextUtils.isEmpty(str) || !z10 || !isSelected()) {
            return;
        }
        if (i10 != 4) {
            Toast.makeText(this.context, str, 0).show();
        } else if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onSessionExpire(null);
        }
    }

    public void onFetchBalanceSuccess(String str) {
        if (this.context == null) {
            return;
        }
        hideCheckBalanceLoader();
        try {
            UpiPushViewModel upiPushViewModel = this.model;
            upiPushViewModel.isBalanceFetchHit = true;
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, this.vpaDetail.getBank(), "UPI", "success", upiPushViewModel.checkIfAmountSufficient(str) ? this.context.getString(R.string.pg_native_sufficent_balance) : this.context.getString(R.string.pg_native_insufficent_balance), "", ""));
            this.availableBalance = Double.parseDouble(str);
            updateCheckBalanceLayout();
        } catch (Exception e10) {
            LogUtility.e(UpiPushView.class.getSimpleName(), e10.getLocalizedMessage());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onPause() {
        super.onPause();
        unRegisterBroadcast();
        unregisterTotalAmountObserver();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        if (System.currentTimeMillis() - this.mLastClickTime < 1000) {
            return;
        }
        this.mLastClickTime = System.currentTimeMillis();
        if (DirectPaymentBL.getInstance().isRiskConvenienceFeeApplied(PayMethodType.UPI.name())) {
            showRiskConvFeeInfo();
        } else {
            onProceedClicked(proceedButtonInfo.getTransactionProcessor());
        }
    }

    public void onRequestEnd() {
        hideCheckBalanceLoader();
    }

    public void onRequestStart() {
        showCheckBalanceLoader();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onResume() {
        super.onResume();
        registerBroadcast();
        if (this.totalAmountObserver == null) {
            registerTotalAmountObserver();
        }
    }

    @Override // net.one97.paytm.nativesdk.paymethods.views.fragments.SubsCriptionDetailsBsheet.SubscriptionDetailsListener
    public void onSubscriptionDetailsProceedClicked() {
        boolean z10 = this.singleVpaLayoutBinding.upiAddNPayConsentBox.getVisibility() == 0 && this.singleVpaLayoutBinding.upiAddNPayConsentBox.isConsentCheckBoxChecked();
        if (this.vpaDetail.getMpinSet() != null && this.vpaDetail.getMpinSet().equalsIgnoreCase("Y")) {
            UpiPushViewModel upiPushViewModel = this.model;
            upiPushViewModel.startUpiPush(this.context, this.vpaDetail, "push", upiPushViewModel.getNetPayableAmount(), z10, new TransactionProcessor(this.context, this));
        } else {
            this.isProceedClicked = true;
            UpiUtils.setUpiMPin(this.context, this.vpaDetail);
            DirectPaymentBL.getInstance().setAccRefId(this.vpaDetail.getAccRefId());
        }
    }

    public void onWalletStateChange() {
        hasSufficientBalance();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        if (UpiUtils.isVpaTpvNotApplicable(this.vpaDetail)) {
            return;
        }
        PaymentModeUtils.updatePaymentOptionChangedHashmap(this, SDKConstants.GA_KEY_SAVED_CARDS);
        this.isLayoutManuallyClicked = false;
        this.isDefaultSelect = z10;
        toggleOnSelectionAndClosing(true);
        setSelected(true);
        if (setHealthDataAndReturnIsEnabled()) {
            this.singleVpaLayoutBinding.vpaTopLayout.performClick();
        }
    }

    public void openNextInstrument() {
        if (this.context == null || !isSelected()) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction(SDKConstants.OPEN_AUTO_INSTRUMENT_PPB_POSTPAID);
        intent.putExtra(SDKConstants.IS_POSTPAID, this.isPostpaid);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        if (this.lastProceedButton != null) {
            clickOnLayout(true);
            return;
        }
        if (setHealthDataAndReturnIsEnabled(true) && isSelected()) {
            fetchChargesAndOffer();
        }
        updateCheckBalanceLayout();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void registerBroadcast() {
        Context context;
        if (this.isRegistered || (context = this.context) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            context.registerReceiver(this.networkConnectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null, 4);
        } else {
            context.registerReceiver(this.networkConnectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.REFRESH_UPI);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).eLbhX59K(this.refreshUpiLimit, intentFilter);
        super.registerBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet.WrongPinListener
    public void resetMPin() {
        if (System.currentTimeMillis() - this.mLastClickTime < 1000) {
            return;
        }
        this.mLastClickTime = System.currentTimeMillis();
        this.isMPinReset = true;
        UpiUtils.setUpiMPin(this.context, this.vpaDetail);
        DirectPaymentBL.getInstance().setAccRefId(this.vpaDetail.getAccRefId());
        String str = UpiUtils.isCCUpi(this.vpaDetail) ? "UPI_CC" : "UPI";
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_RESET_CLICK, str, CardEmiUtils.countSavedUpiWithMpinSetForEvent() + "", CardEmiUtils.getTotalSavedCardCountForEvent() + "", "", "", MerchantBL.getMerchantInstance().getMid()));
    }

    @Override // net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet.WrongPinListener
    public void retryTransaction() {
        proceedButtonClicked(true);
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_RETRY_CLICK, UpiUtils.getUpiGaPaymethodType(this.vpaDetail), CardEmiUtils.countSavedUpiWithMpinSetForEvent() + "", CardEmiUtils.getTotalSavedCardCountForEvent() + "", "", "", MerchantBL.getMerchantInstance().getMid()));
    }

    public void selectUpiEncouragementView() {
        this.singleVpaLayoutBinding.vpaTopLayout.performClick();
    }

    public void selectedView() {
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        checkForScrollTo(this.singleVpaLayoutBinding.getRoot());
        PaytmBaseView.isOnceClicked = true;
        if (DeviceInfoUtils.isPaytmApp(this.context)) {
            this.singleVpaLayoutBinding.llCheckBalanceContainer.setVisibility(0);
        } else {
            this.singleVpaLayoutBinding.llCheckBalanceContainer.setVisibility(8);
        }
        updateCheckBalanceLayout();
    }

    public void setVpaDetail(VpaBankAccountDetail vpaBankAccountDetail) {
        this.vpaDetail = vpaBankAccountDetail;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void unRegisterBroadcast() {
        super.unRegisterBroadcast();
        try {
            Context context = this.context;
            if (context != null) {
                context.unregisterReceiver(this.refreshUpiLimit);
                this.context.unregisterReceiver(this.networkConnectivityReceiver);
            }
        } catch (Exception e10) {
            LogUtility.e(UpiPushView.class.getSimpleName(), e10.getLocalizedMessage());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener
    public void updateCheckBalanceLayout() {
        if (isDisabled()) {
            return;
        }
        this.singleVpaLayoutBinding.llCheckBalanceContainer.setVisibility(0);
        if (this.availableBalance == -1.0d) {
            this.singleVpaLayoutBinding.tvCheckBalance.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
            if ("Y".equalsIgnoreCase(this.vpaDetail.getMpinSet())) {
                this.singleVpaLayoutBinding.tvCheckBalance.setText(this.context.getResources().getString(R.string.pg_check_balance));
                this.singleVpaLayoutBinding.tvCheckBalance.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        DirectPaymentBL.getInstance().setAccRefId(UpiPushView.this.vpaDetail.getAccRefId());
                        UpiPushView.this.getBalance();
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, UpiPushView.this.vpaDetail.getBank(), "UPI", "init", "", "", ""));
                    }
                });
                return;
            } else {
                this.singleVpaLayoutBinding.tvCheckBalance.setText(this.context.getResources().getString(R.string.pg_set_upi_pin));
                this.singleVpaLayoutBinding.tvCheckBalance.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        UpiUtils.setUpiMPin(((PaytmBaseView) UpiPushView.this).context, UpiPushView.this.vpaDetail);
                        DirectPaymentBL.getInstance().setAccRefId(UpiPushView.this.vpaDetail.getAccRefId());
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("payment_gateway", SDKConstants.GA_SET_UPI_PIN_CLICKED, MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS, UpiPushView.this.vpaDetail.getPgBankCode(), AnalyticsEventUtils.getGAFlowType(), "", MerchantBL.getMerchantInstance().getOrderId() == null ? "" : MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getMid(), UpiUtils.getUpiSubPaymentType(UpiUtils.getUpiGaPaymethodType(UpiPushView.this.vpaDetail))));
                    }
                });
                return;
            }
        }
        if (this.isErrorWhileFetchingBalance) {
            return;
        }
        String upiBalanceText = UpiUtils.getUpiBalanceText(this.context, UpiUtils.isCCUpi(this.vpaDetail), AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount(this.availableBalance)));
        this.singleVpaLayoutBinding.tvCheckBalance.setText(upiBalanceText);
        this.singleVpaLayoutBinding.tvCheckBalance.announceForAccessibility(Html.fromHtml(upiBalanceText).toString());
        this.singleVpaLayoutBinding.tvCheckBalance.setTextColor(UpiUtils.getBalanceTextColor(this.context, UpiUtils.isCCUpi(this.vpaDetail)));
        this.singleVpaLayoutBinding.tvCheckBalance.setOnClickListener(null);
        if (UpiPushCheckBalancePolicy.shouldEvaluateSufficientBalance(DirectPaymentBL.getInstance().isBankOffersAvailable(), this.model.isChargesAndOfferFetched)) {
            hasSufficientBalance();
        }
    }

    public void updateSetPinLayout() {
        if (isSelected()) {
            if (this.isMPinReset) {
                Context context = this.context;
                if (context instanceof InstrumentActivity) {
                    ((InstrumentActivity) context).showSuccessTopSnackBar(context.getString(R.string.pg_upi_pin_set_successfully), 4000L);
                    UPIErrorBottomSheet uPIErrorBottomSheet = (UPIErrorBottomSheet) ((InstrumentActivity) this.context).getSupportFragmentManager().iQPti(UPIErrorBottomSheet.class.getSimpleName());
                    if (uPIErrorBottomSheet != null) {
                        uPIErrorBottomSheet.dismissAllowingStateLoss();
                    }
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_RESET_FLOW_STATUS, "Success", "", "", "", "", MerchantBL.getMerchantInstance().getMid()));
                    return;
                }
                return;
            }
            this.vpaDetail.setMpinSet("Y");
            updateCheckBalanceLayout();
            if (this.isProceedClicked) {
                boolean z10 = this.singleVpaLayoutBinding.upiAddNPayConsentBox.getVisibility() == 0 && this.singleVpaLayoutBinding.upiAddNPayConsentBox.isConsentCheckBoxChecked();
                UpiPushViewModel upiPushViewModel = this.model;
                upiPushViewModel.startUpiPush(this.context, this.vpaDetail, "push", upiPushViewModel.getNetPayableAmount(), z10, new TransactionProcessor(this.context, this));
                this.isProceedClicked = false;
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet.WrongPinListener
    public void upiBalanceFetched(String str) {
        onFetchBalanceSuccess(str);
    }

    public void wrongPinListener(UpiCheckStatusResponse upiCheckStatusResponse) {
        UPIErrorBottomSheet.newInstance(getVpaDetail(), upiCheckStatusResponse, this).show(((AppCompatActivity) this.context).getSupportFragmentManager(), UPIErrorBottomSheet.class.getSimpleName());
    }

    private boolean setHealthDataAndReturnIsEnabled(boolean z10) {
        if (UpiUtils.isVpaTpvNotApplicable(this.vpaDetail)) {
            return false;
        }
        this.transactionErrorCode = null;
        if (!PaymentModeUtils.isUpiPushEnabled()) {
            setErrorMessageProperties(getNegativeStrongTextColor(), this.context.getString(R.string.pg_disable_paymode_error_message));
            disableView(z10);
            return false;
        }
        BankHealth bankHealth = UpiUtils.getBankHealth(this.context, this.vpaDetail);
        if (bankHealth == null || bankHealth.getCategory() == null) {
            enableView();
            this.singleVpaLayoutBinding.tvInsufficientBalance.setVisibility(8);
            PaymentModes paymentModes = this.paymentModes;
            if (paymentModes != null && TextUtils.isEmpty(paymentModes.getRemainingLimit()) && this.vpaDetail.getPerTxnLimit() != null && !TextUtils.isEmpty(this.vpaDetail.getPerTxnLimit().toString()) && PaymentCalcUtils.isUpiLimitLessThanDiffAmount(this.vpaDetail.getPerTxnLimit().toString())) {
                setErrorMessageProperties(getNegativeStrongTextColor(), this.context.getString(R.string.pg_upi_limit_msg, AmountFormatUtils.priceWithDecimal(this.vpaDetail.getPerTxnLimit().toString())));
                this.transactionErrorCode = SDKConstants.UPI_LIMIT_EXCEED_ERROR;
                disableView(z10);
                return false;
            }
            setDisabled(false);
        } else {
            if (bankHealth.getCategory().equalsIgnoreCase(HealthType.RED.name())) {
                setErrorMessageProperties(getNegativeStrongTextColor(), ExtensionsKt.getSafeString(bankHealth.getDisplayMsgRegional(), bankHealth.getDisplayMsg()));
                disableView(z10);
                return false;
            }
            if (bankHealth.getCategory().equalsIgnoreCase(HealthType.YELLOW.name())) {
                setErrorMessageProperties(getNoticeStrongTextColor(), ExtensionsKt.getSafeString(bankHealth.getDisplayMsgRegional(), bankHealth.getDisplayMsg()));
                this.singleVpaLayoutBinding.tvInsufficientBalance.setBackgroundColor(SafeColors.color(this.context, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak));
                this.singleVpaLayoutBinding.tvInsufficientBalance.setPadding(ViewKeyboardUtils.convertDpToPixel(this.context, 9), ViewKeyboardUtils.convertDpToPixel(this.context, 4), ViewKeyboardUtils.convertDpToPixel(this.context, 8), ViewKeyboardUtils.convertDpToPixel(this.context, 4));
                this.singleVpaLayoutBinding.tvInsufficientBalance.setTextSize(2, 12.0f);
                this.isUpiWarning = true;
                enableView();
            } else {
                this.singleVpaLayoutBinding.tvInsufficientBalance.setVisibility(8);
                enableView();
            }
        }
        return true;
    }

    public void disableView(boolean z10) {
        setDisabled(true);
        if (!z10) {
            openNextInstrument();
        }
        this.singleVpaLayoutBinding.rbCheck.setChecked(false);
        if (!((Boolean) this.model.isLimitExhaust().first).booleanValue()) {
            this.singleVpaLayoutBinding.tvInsufficientBalance.setVisibility(0);
        }
        if (this.availableBalance < 0.0d) {
            this.singleVpaLayoutBinding.llCheckBalanceContainer.setVisibility(8);
        } else {
            this.singleVpaLayoutBinding.llCheckBalanceContainer.setVisibility(0);
        }
        this.singleVpaLayoutBinding.tvInsufficientBalance.setAlpha(0.6f);
        this.singleVpaLayoutBinding.vpaTopLayout.setClickable(false);
        this.singleVpaLayoutBinding.vpaTopLayout.setAlpha(0.4f);
        this.singleVpaLayoutBinding.bankLogoContainerSavedVpa.setAlpha(0.4f);
        this.singleVpaLayoutBinding.upiAddNPayConsentBox.enableDisableView(false);
        this.model.setDisable(true);
        if (DirectPaymentBL.getInstance().isShowMoreInstrumentClicked) {
            return;
        }
        clearChargesAndOffer();
    }
}
