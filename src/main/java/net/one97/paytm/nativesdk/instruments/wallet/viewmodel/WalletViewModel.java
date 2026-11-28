package net.one97.paytm.nativesdk.instruments.wallet.viewmodel;

import Kc.AAnYcst;
import aedbszp.MY3jR;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AfGFIA;
import com.android.volley.VolleyError;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.WalletStateChangeListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.IsActive;
import net.one97.paytm.nativesdk.common.model.IsDisabled;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SelectedInstrument;
import net.one97.paytm.nativesdk.common.model.TwoFAConfig;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager;
import net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView;
import net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.nativesdk.walletOtp.model.WalletOtpResponse;
import net.one97.paytm.nativesdk.widget.WalletErrorSheetDialog;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class WalletViewModel extends BaseViewModel {
    public ObservableInt availableVisibilityBalance;
    public boolean hasWalletOtpSent;
    private InstrumentsSelectionManager instrumentsSelectionManager;
    private IsActive isActive;
    private boolean isAlreadySelected;
    private IsDisabled isDisabled;
    public AfGFIA isIncorrectText;
    private boolean isValid;
    public ObservableInt isWalletErrorVisibility;
    public AfGFIA isWalletOtpTextVisible;
    private Context mContext;
    public JQAVH mPrimaryInformation;
    public JQAVH mSecondaryInformation;
    public AfGFIA mWalletOtpResponse;
    public AfGFIA mWalletValidateOtpResponse;
    public ObservableInt otpViewVisibilty;
    private PaymentModes paymentModes;
    public JQAVH walletErrorMsg;
    private WalletListener walletListener;
    public ObservableInt walletOtpTxtVisibility;
    public ObservableInt walletSendOtpButtVisibility;

    public WalletViewModel(Context context, PaymentModes paymentModes, WalletListener walletListener, boolean z10, InstrumentsSelectionManager instrumentsSelectionManager) {
        super(context, walletListener);
        this.mPrimaryInformation = new JQAVH();
        this.mSecondaryInformation = new JQAVH();
        this.availableVisibilityBalance = new ObservableInt(8);
        this.walletOtpTxtVisibility = new ObservableInt(8);
        this.walletSendOtpButtVisibility = new ObservableInt(8);
        this.otpViewVisibilty = new ObservableInt(8);
        this.mWalletOtpResponse = new AfGFIA();
        this.mWalletValidateOtpResponse = new AfGFIA();
        this.isWalletOtpTextVisible = new AfGFIA();
        this.walletErrorMsg = new JQAVH(new SpannableString(""));
        this.isWalletErrorVisibility = new ObservableInt(8);
        this.isIncorrectText = new AfGFIA();
        this.mContext = context;
        this.paymentModes = paymentModes;
        this.walletListener = walletListener;
        this.isValid = z10;
        this.instrumentsSelectionManager = instrumentsSelectionManager;
        init();
    }

    private boolean checkIfTwoFAIsValidForHybrid(TwoFAConfig twoFAConfig) {
        return !DirectPaymentBL.getInstance().isSubsCriptionFlow() && "HYBRID".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && PaymentModeUtils.isTwoFaRequired(twoFAConfig, Double.valueOf(AmountFormatUtils.parseDouble(DirectPaymentBL.getInstance().getInstrumentBalance(PaymentModeUtils.getWalletPaymodeKey()))));
    }

    private boolean disabledDueToBalance() {
        return PaymentModeUtils.disabledDueToBalance(this.paymentModes);
    }

    private TwoFAConfig getTwoFaConfig() {
        PaymentModes paymentModes = this.paymentModes;
        if (paymentModes == null || paymentModes.getPayChannelOptions() == null || this.paymentModes.getPayChannelOptions().size() <= 0) {
            return null;
        }
        return this.paymentModes.getPayChannelOptions().get(0).getTwoFAConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goForTransaction(TransactionProcessor transactionProcessor, boolean z10, String str) {
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_BALANCE, PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.mContext, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getBalanceParam(this.paymentModes.getPaymentMode()));
        paymentInstrument.setTwoFaRequired(z10);
        paymentInstrument.setPassCodeToken(str);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_BALANCE);
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        DirectPaymentBL.getInstance().setPromoCodeBankOfferAI("");
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentType("wallet");
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        if (!PaymentCalcUtils.isHybridCase()) {
            transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent(true));
        }
        transactionProcessor.startTransaction(null);
    }

    private void handleConvFeeOverflowScenario() {
        if (!ConvenienceFeeController.getInstance().isConvenienceFeeHybridCase()) {
            setValid(false);
            this.walletListener.disableView(true);
            payMethodSelected();
        }
        Intent intent = new Intent();
        intent.setAction(SDKConstants.SELECT_NEXT_INSTRUMENT);
        intent.putExtra(SDKConstants.SELECTED_INSTRUMENT, SDKConstants.GA_KEY_BALANCE);
        MY3jR.aXYSYCVY(this.mContext.getApplicationContext()).zDWsfFRp(intent);
    }

    private void init() {
        this.mPrimaryInformation.set(PaymentModeUtils.getConfigurableDisplayName(this.mContext, this.paymentModes));
        PaymentModes paymentModes = this.paymentModes;
        if (paymentModes == null || paymentModes.getPayChannelOptions() == null || this.paymentModes.getPayChannelOptions().size() <= 0) {
            return;
        }
        this.isDisabled = this.paymentModes.getIsDisabled();
        setBalanceText();
        setPaySecurelyText();
        if (disabledDueToBalance()) {
            this.walletListener.disableView(true);
        }
        if (disabledDueToDeviceBindingInHybrid()) {
            this.walletListener.disableView(true);
        }
        if (PaymentModeUtils.isDebitCreditFrozen(DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey()))) {
            if (this.isValid) {
                this.availableVisibilityBalance.set(0);
                return;
            }
            IsActive isActive = this.paymentModes.getIsActive();
            this.isActive = isActive;
            setWalletErrorMsg(isActive.getMsg());
            this.isWalletErrorVisibility.set(0);
            this.walletListener.disableView(true);
            return;
        }
        if (!isWalletInactive()) {
            if (PaymentModeUtils.isWalletForReactivation(this.paymentModes) && PaymentModeUtils.isAllowReactivation()) {
                this.availableVisibilityBalance.set(0);
                return;
            } else {
                this.availableVisibilityBalance.set(0);
                return;
            }
        }
        if (isPositiveBalance()) {
            this.availableVisibilityBalance.set(0);
        }
        IsActive isActive2 = this.paymentModes.getIsActive();
        this.isActive = isActive2;
        setWalletErrorMsg(isActive2.getMsg());
        this.isWalletErrorVisibility.set(0);
        this.walletListener.disableView(true);
    }

    private void invalidatePaymentIntent() {
        this.paymentIntents = null;
        setPaySecurelyText();
    }

    private void sendBroadcast(String str) {
        Intent intent = new Intent();
        intent.setAction(str);
        MY3jR.aXYSYCVY(this.mContext.getApplicationContext()).zDWsfFRp(intent);
    }

    private void sendEventForNextInstrumentSelection() {
        Intent intent = new Intent();
        intent.setAction(SDKConstants.SELECT_NEXT_INSTRUMENT);
        intent.putExtra(SDKConstants.SELECTED_INSTRUMENT, SDKConstants.GA_KEY_BALANCE);
        MY3jR.aXYSYCVY(this.mContext.getApplicationContext()).zDWsfFRp(intent);
    }

    private void sendTwoFaRequiredEvent() {
        PaymentModes paymentModes;
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() || DirectPaymentBL.getInstance().isTwoFaEventSent() || (paymentModes = this.paymentModes) == null || paymentModes.getPayChannelOptions() == null || this.paymentModes.getPayChannelOptions().size() <= 0 || !PaymentModeUtils.isTwoFaRequired(this.paymentModes.getPayChannelOptions().get(0).getTwoFAConfig(), Double.valueOf(PaymentCalcUtils.getNetPayableAmountInDouble(getTotalInstantDiscount(), getInstrumentConvenienceFee())))) {
            return;
        }
        PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_REQUIRED_TXN_CF);
        DirectPaymentBL.getInstance().setTwoFaEventSent(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showWalletErrorDialog() {
        WalletErrorSheetDialog.INSTANCE.getInstance().show(((AppCompatActivity) this.mContext).getSupportFragmentManager(), WalletErrorSheetDialog.class.toString());
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        if (PaymentCalcUtils.isHybridCase()) {
            return;
        }
        this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(PaymentModeUtils.getWalletPaymodeKey().name(), null, null, null, null, Double.valueOf(getTotalInstantDiscount()), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        return null;
    }

    public boolean canEnableWallet() {
        return (!DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() || disabledDueToBalance() || disabledDueToDeviceBindingInHybrid()) ? false : true;
    }

    public boolean checkForPasscodeFlow(TwoFAConfig twoFAConfig) {
        return (DirectPaymentBL.getInstance().isSubsCriptionFlow() || "ADDANDPAY".equalsIgnoreCase(PaymentCalcUtils.getFlowTypeWallet()) || !PaymentModeUtils.isTwoFaRequired(twoFAConfig, Double.valueOf(PaymentCalcUtils.getNetPayableAmountInDouble(getTotalInstantDiscount(), getInstrumentConvenienceFee())))) ? false : true;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
        TwoFAConfig twoFaConfig = getTwoFaConfig();
        if (checkForPasscodeFlow(twoFaConfig)) {
            PayUtility.open2FAScreen((Activity) this.mContext, SDKConstants.WALLET_SCOPE_BANK_AUTH, SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH, twoFaConfig.getPassCodeExist(), PaymentCalcUtils.getNetPayableAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee()));
        } else {
            goForTransaction(new TransactionProcessor(appCompatActivity, null), false, null);
        }
    }

    public boolean disabledDueToDeviceBindingInHybrid() {
        return PaymentModeUtils.disabledWalletDueToDeviceBinding(checkIfTwoFAIsValidForHybrid(getTwoFaConfig()));
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PaymentModeUtils.getWalletPaymodeKey().name();
    }

    public Object getVerifyResponseModel() {
        return ConvenienceFeeController.INSTANCE.getInstance().getVerifyResponseModel(getPaymentIntent());
    }

    public void hideOtpView() {
        this.otpViewVisibilty.set(8);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isEmiHybridDisabled() {
        return this.paymentModes.isEmiHybridDisabled();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isHybridDisabled() {
        return this.paymentModes.isHybridDisabled();
    }

    public boolean isLimitExhaust() {
        return PaymentCalcUtils.isLimitExhaust(this.paymentModes);
    }

    public boolean isPositiveBalance() {
        PaymentModes paymentModes = this.paymentModes;
        return (paymentModes == null || paymentModes.getPayChannelOptions() == null || this.paymentModes.getPayChannelOptions().size() <= 0 || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo() == null || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance() == null || AmountFormatUtils.parseDouble(this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance().getValue()) <= 0.0d) ? false : true;
    }

    public boolean isWalletInactive() {
        return PaymentModeUtils.isWalletInActive(this.paymentModes);
    }

    public boolean isWalletSelected() {
        return this.isAlreadySelected;
    }

    public void makePayment(TransactionProcessor transactionProcessor, String str) {
        goForTransaction(transactionProcessor, true, str);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onChargesAndOfferFetched() {
        super.onChargesAndOfferFetched();
        sendTwoFaRequiredEvent();
        checkOverFlow();
    }

    public void onWalletCheckChanged(boolean z10) {
        DirectPaymentBL.getInstance().setWalletChecked(z10);
        if (DirectPaymentBL.getInstance().isSubsCriptionFlowWrapper()) {
            if (!z10) {
                this.walletSendOtpButtVisibility.set(8);
                this.walletOtpTxtVisibility.set(8);
                this.otpViewVisibilty.set(8);
            } else if (DirectPaymentBL.getInstance().isPaytmOtpValidated()) {
                this.walletSendOtpButtVisibility.set(8);
                this.walletOtpTxtVisibility.set(8);
            } else {
                this.walletOtpTxtVisibility.set(0);
                this.walletSendOtpButtVisibility.set(0);
            }
            updateProceedButtonState(false);
        }
    }

    public void payMethodSelected() {
        if (disabledDueToBalance()) {
            this.walletListener.disableView(true);
            DirectPaymentBL.getInstance().setWalletDisbledDueToBalance(true);
            if (!DirectPaymentBL.getInstance().isSubsCriptionFlow() || DirectPaymentBL.getInstance().isPaytmOtpValidated()) {
                selectNextInstrument();
                return;
            } else {
                hideOtpView();
                return;
            }
        }
        if (disabledDueToDeviceBindingInHybrid()) {
            this.isValid = false;
            this.walletListener.disableView(true);
            ((WalletStateChangeListener) this.mContext).onWalletStateChange();
        }
        if (!this.isValid) {
            this.walletListener.deselectView();
            this.isAlreadySelected = false;
            ((WalletStateChangeListener) this.mContext).onWalletStateChange();
            DirectPaymentBL.getInstance().setPaytmWalletChecked(false, this.mContext);
            if (DirectPaymentBL.getInstance().isSubsCriptionFlowWrapper()) {
                hideOtpView();
                this.walletOtpTxtVisibility.set(8);
                this.walletSendOtpButtVisibility.set(8);
            }
            if (DirectPaymentBL.getInstance().getPaytmBaseView() != null) {
                DirectPaymentBL.getInstance().getPaytmBaseView().refreshLayout();
                if (!(DirectPaymentBL.getInstance().getPaytmBaseView() instanceof UpiPushView)) {
                    sendBroadcast(SDKConstants.REFRESH_UPI);
                }
            }
            selectNextInstrument();
            return;
        }
        sendBroadcast(SDKConstants.EMI_REFRESH_FILTER);
        if (PaymentCalcUtils.isHybridSupported()) {
            sendBroadcast(SDKConstants.HYBRID_WALLET_CHECKED_UNCHECKED);
        }
        if (this.isAlreadySelected) {
            if (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null) {
                return;
            }
            if (DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().isWalletOnly() && "ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable())) {
                return;
            }
            if (PaymentCalcUtils.isOnlyWalletPresent() || PaymentCalcUtils.isOnlyWalletEnabled()) {
                Context context = this.mContext;
                ExtensionsKt.showLongToast(context, context.getString(R.string.pg_wallet_unselect_restrict));
                return;
            }
            this.walletListener.deselectView();
            this.isAlreadySelected = false;
            DirectPaymentBL.getInstance().setPaytmWalletChecked(false, this.mContext);
            invalidatePaymentIntent();
            ConvenienceFeeController.getInstance().resetConvenienceFee();
            if (!DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && !"HYBRID".equals(DirectPaymentBL.getInstance().getSelectedPaymentMode()) && !PaymentCalcUtils.isHybridSupported()) {
                this.walletListener.loadInstruments(false);
            }
            ((WalletStateChangeListener) this.mContext).onWalletStateChange();
            if (DirectPaymentBL.getInstance().getPaytmBaseView() != null) {
                DirectPaymentBL.getInstance().getPaytmBaseView().refreshLayout();
                if (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof UpiPushView) {
                    return;
                }
                sendBroadcast(SDKConstants.REFRESH_UPI);
                return;
            }
            return;
        }
        IsDisabled isDisabled = this.isDisabled;
        if (isDisabled == null || !isDisabled.getStatus()) {
            this.isAlreadySelected = true;
            DirectPaymentBL.getInstance().setPaytmWalletChecked(true, this.mContext);
            if (DirectPaymentBL.getInstance().getPaymentFlowAvailable().equalsIgnoreCase("HYBRID")) {
                ((WalletStateChangeListener) this.mContext).onWalletStateChange();
            }
            invalidatePaymentIntent();
            ConvenienceFeeController.getInstance().resetConvenienceFee();
            if (!PaymentCalcUtils.isHybridSupported()) {
                setSelectedInstrument();
            }
            fetchChargesAndOffer();
            setPaySecurelyText();
            if (!DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
                if ("ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && (!DirectPaymentBL.getInstance().isSubsCriptionFlowWrapper() || DirectPaymentBL.getInstance().isPaytmOtpValidated())) {
                    this.walletListener.loadInstruments(true);
                    return;
                } else {
                    this.walletListener.setSelectedView();
                    setSelectedInstrument();
                }
            }
            PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
            PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
            setPaySecurelyText();
            ((WalletStateChangeListener) this.mContext).onWalletStateChange();
            if (DirectPaymentBL.getInstance().getPaytmBaseView() != null) {
                DirectPaymentBL.getInstance().getPaytmBaseView().refreshLayout();
                if (!(DirectPaymentBL.getInstance().getPaytmBaseView() instanceof UpiPushView)) {
                    sendBroadcast(SDKConstants.REFRESH_UPI);
                }
            }
        }
        if (PaymentCalcUtils.isHybridSupported()) {
            sendBroadcast(SDKConstants.REFRESH_PPB_POSTPAID_FILTER);
        }
        selectNextInstrument();
    }

    public void proceedClicked(final TransactionProcessor transactionProcessor) {
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", "WALLET"));
        }
        if (checkValidatePromoText(false)) {
            return;
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlowWrapper() && DirectPaymentBL.getInstance().isWalletChecked() && !ValidationUtils.isPaytmOtpValidated(this.mContext)) {
            return;
        }
        TwoFAConfig twoFaConfig = getTwoFaConfig();
        if (checkForPasscodeFlow(twoFaConfig)) {
            PayUtility.open2FAScreen((Activity) this.mContext, SDKConstants.WALLET_SCOPE_BANK_AUTH, SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH, twoFaConfig.getPassCodeExist(), PaymentCalcUtils.getNetPayableAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee()));
        } else if (DirectPaymentBL.getInstance().isSubsCriptionFlow() || !"NONE".equalsIgnoreCase(PaymentCalcUtils.getFlowTypeWallet())) {
            goForTransaction(transactionProcessor, false, null);
        } else {
            PayUtility.checkIfDeviceBindingExist((Activity) this.mContext, new BankAuthFlowCallbackListener.DeviceBindingListener() { // from class: net.one97.paytm.nativesdk.instruments.wallet.viewmodel.WalletViewModel.1
                @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
                public void deviceBindingFailure(boolean z10) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                    if (z10) {
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(WalletViewModel.this.mContext, 3, PayMethodType.BALANCE.toString());
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_BACK_BUTTON));
                    } else {
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(WalletViewModel.this.mContext, 2, PayMethodType.BALANCE.toString());
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_FAILURE));
                    }
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                }

                @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
                public void deviceBindingSuccess(boolean z10) {
                    if (z10) {
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(WalletViewModel.this.mContext, 1, PayMethodType.BALANCE.toString());
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_SUCCESS));
                        DirectPaymentBL.getInstance().setDeviceBindingInitiated(true);
                    } else {
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(WalletViewModel.this.mContext, 0, PayMethodType.BALANCE.toString());
                    }
                    WalletViewModel.this.goForTransaction(transactionProcessor, false, null);
                }
            });
        }
    }

    public void selectNextInstrument() {
        int totalInstrumentsSelected;
        if (!(DirectPaymentBL.getInstance().isSubsCriptionFlowWrapper() && "ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && !DirectPaymentBL.getInstance().isPaytmOtpValidated()) && (totalInstrumentsSelected = this.instrumentsSelectionManager.getTotalInstrumentsSelected()) <= 1) {
            if (totalInstrumentsSelected != 1 || isWalletSelected()) {
                if ((!DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() || !this.isValid || DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() || (!DirectPaymentBL.getInstance().isPaytmWalletChecked() && PaymentCalcUtils.getWalletBalance() >= 1.0d)) && this.isValid) {
                    return;
                }
                sendEventForNextInstrumentSelection();
            }
        }
    }

    public void selectPayMethod() {
        payMethodSelected();
    }

    public void sendToggleStateEvent() {
        ((WalletStateChangeListener) this.mContext).onWalletStateChange();
    }

    public void sendWalletOtp() {
        NativeSDKRepository.INSTANCE.getInstance().sendWalletOtpRequest(new NativeSDKRepository.Callback<WalletOtpResponse>() { // from class: net.one97.paytm.nativesdk.instruments.wallet.viewmodel.WalletViewModel.3
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(WalletOtpResponse walletOtpResponse) {
                if (walletOtpResponse == null || walletOtpResponse.getBody() == null || walletOtpResponse.getBody().getResultInfo() == null || walletOtpResponse.getBody().getResultInfo().getResultCode() == null || TextUtils.isEmpty(walletOtpResponse.getBody().getResultInfo().getResultCode())) {
                    return;
                }
                WalletViewModel.this.mWalletOtpResponse.postValue(walletOtpResponse);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError volleyError, WalletOtpResponse walletOtpResponse) {
            }
        });
    }

    public void setAlreadySelected(boolean z10) {
        this.isAlreadySelected = z10;
    }

    public void setBalanceText() {
        PaymentModes paymentModes = this.paymentModes;
        if (paymentModes == null || paymentModes.getPayChannelOptions() == null || this.paymentModes.getPayChannelOptions().size() <= 0 || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo() == null || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance() == null) {
            return;
        }
        this.mSecondaryInformation.set(this.mContext.getString(R.string.pg_nativesdk_balance, AmountFormatUtils.priceWithDecimal(AmountFormatUtils.parseDouble(this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance().getValue()))));
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void setPaySecurelyText() {
        TwoFAConfig twoFaConfig = getTwoFaConfig();
        if (!checkForPasscodeFlow(twoFaConfig) || twoFaConfig.getPassCodeExist() == null || twoFaConfig.getPassCodeExist().booleanValue()) {
            super.setPaySecurelyText();
            return;
        }
        ProceedButtonState proceedButtonState = new ProceedButtonState(false, null, this.mContext.getString(R.string.pg_setup_passcode_pay, PaymentCalcUtils.getNetPayableAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee())));
        proceedButtonState.setEnableLockDrawable(true);
        this.walletListener.updateProceedButtonState(proceedButtonState);
    }

    public void setSelectedInstrument() {
        String str = (String) this.mPrimaryInformation.get();
        String str2 = (String) this.mSecondaryInformation.get();
        DirectPaymentBL.getInstance().closeOpnedView();
        SelectedInstrument selectedInstrument = new SelectedInstrument();
        selectedInstrument.setPrimaryName(str);
        selectedInstrument.setSecondaryName(str2);
        selectedInstrument.setBaseViewModel(this);
        DirectPaymentBL.getInstance().setSelectedInstrument(selectedInstrument);
        this.walletListener.setSelectedView();
        this.isAlreadySelected = true;
    }

    public void setValid(boolean z10) {
        this.isValid = z10;
    }

    public void setWalletErrorMsg(String str) {
        SpannableString spannableString = new SpannableString(str + " " + this.mContext.getString(R.string.pg_wallet_deactivate_know_more));
        int length = str.length();
        int length2 = spannableString.length();
        if (this.isActive.getIsNewWalletUser() != null && this.isActive.getIsNewWalletUser().booleanValue()) {
            this.availableVisibilityBalance.set(8);
            spannableString.setSpan(new ForegroundColorSpan(SafeColors.color(this.mContext, AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong)), 0, length, 17);
        }
        spannableString.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.instruments.wallet.viewmodel.WalletViewModel.4
            final long delay = 600;
            long startTime = 0;

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.startTime < 600) {
                    return;
                }
                this.startTime = jCurrentTimeMillis;
                WalletViewModel.this.showWalletErrorDialog();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(SafeColors.color(WalletViewModel.this.mContext, AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
                textPaint.setUnderlineText(false);
            }
        }, length, length2, 33);
        this.walletErrorMsg.set(spannableString);
    }

    public void setWalletInitialState() {
        IsActive isActive = this.paymentModes.getIsActive();
        this.isActive = isActive;
        setWalletErrorMsg(isActive.getMsg());
        this.isWalletErrorVisibility.set(0);
    }

    public void setWalletMsgForReactivation() {
        this.isWalletErrorVisibility.set(0);
        Context context = this.mContext;
        int i10 = R.string.pg_wallet_reactivate_wallet;
        String string = GTMLoader.getString(SDKConstants.PG_KEY_GTM_WALLET_REACTIVATION_STRING, context.getString(i10));
        if (TextUtils.isEmpty(string)) {
            string = this.mContext.getString(i10);
        }
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(SafeColors.color(this.mContext, AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong)), 0, spannableString.length(), 17);
        this.walletErrorMsg.set(spannableString);
    }

    public void setWalletMsgForReactivationGONE() {
        this.isWalletErrorVisibility.set(8);
    }

    public void validateWalletOtp(String str) {
        NativeSDKRepository.INSTANCE.getInstance().validateWalletOtpRequest(str, new NativeSDKRepository.Callback<WalletOtpResponse>() { // from class: net.one97.paytm.nativesdk.instruments.wallet.viewmodel.WalletViewModel.2
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError volleyError, WalletOtpResponse walletOtpResponse) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_SUBS_VERIFY_OTP_ERROR, "", ""));
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(WalletOtpResponse walletOtpResponse) {
                if (walletOtpResponse != null && walletOtpResponse.getBody() != null && walletOtpResponse.getBody().getResultInfo() != null && walletOtpResponse.getBody().getResultInfo().getResultCode() != null && !TextUtils.isEmpty(walletOtpResponse.getBody().getResultInfo().getResultCode())) {
                    WalletViewModel.this.mWalletValidateOtpResponse.postValue(walletOtpResponse);
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("click on Pay CTA_VerifyOTP", "APP_click_pay_VerifyOTP", "Verify_OTP_page"));
                }
                WalletViewModel.this.hideOtpView();
            }
        });
    }

    private void checkOverFlow() {
        if (ConvenienceFeeController.getInstance().isConvenienceFeeEnabled() && getUpdatedPaymentIntent() != null && ConvenienceFeeController.getInstance().checkConvenienceFeeOverFlow(PaymentModeUtils.getWalletPaymodeKey().name(), PaymentCalcUtils.getWalletBalance(true), getUpdatedPaymentIntent())) {
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                if (LwAUqfUpxBRxY.cBGeDVYwmPxT.equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable())) {
                    return;
                }
            }
            handleConvFeeOverflowScenario();
            clearChargesAndOffer();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }
}
