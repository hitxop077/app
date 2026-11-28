package net.one97.paytm.nativesdk.instruments.upipush.viewmodel;

import X7.bmQ.LXsi;
import aedbszp.MY3jR;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.CoBrandedUpiRuPayHelper;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiPushViewModel extends BaseViewModel {
    private static final String DEVICE_BINDING_ACTION_FILTER = "DEVICE_BINDING_ACTION_FILTER";
    private static final String UNREGISTER_DEVICE_BINDING_FILTER = "UNREGISTER_DEVICE_BINDING_FILTER";
    public JQAVH amount;
    private Context context;
    private final AtomicInteger convFeeApiCallCounter;
    public boolean isBalanceFetchHit;
    public boolean isChargesAndOfferFetched;
    private boolean isTimerDone;
    private boolean isUpiActivityStarted;
    private SetOnUpiPushListener listener;
    private PaymentModes paymentModes;
    private BroadcastReceiver receiver;
    private VpaBankAccountDetail vpaDetail;

    public UpiPushViewModel(Context context, VpaBankAccountDetail vpaBankAccountDetail, PaymentModes paymentModes, SetOnUpiPushListener setOnUpiPushListener) {
        super(context, setOnUpiPushListener);
        this.amount = new JQAVH();
        this.isBalanceFetchHit = false;
        this.convFeeApiCallCounter = new AtomicInteger(0);
        this.isUpiActivityStarted = false;
        this.isTimerDone = false;
        this.receiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.upipush.viewmodel.UpiPushViewModel.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (UpiPushViewModel.DEVICE_BINDING_ACTION_FILTER.equalsIgnoreCase(intent.getAction())) {
                    MY3jR.aXYSYCVY(context2).osx7Pl0E(UpiPushViewModel.this.receiver);
                } else if (UpiPushViewModel.UNREGISTER_DEVICE_BINDING_FILTER.equalsIgnoreCase(intent.getAction())) {
                    MY3jR.aXYSYCVY(context2).osx7Pl0E(UpiPushViewModel.this.receiver);
                }
            }
        };
        this.listener = setOnUpiPushListener;
        this.context = context;
        this.vpaDetail = vpaBankAccountDetail;
        this.paymentModes = paymentModes;
        setPaySecurelyText();
        this.isBioAuthApplicable = UpiUtils.checkForBioAuth(vpaBankAccountDetail, PaymentCalcUtils.getNetPayableAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee())) != null;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        cardPaymentIntentData.setAccountType(this.vpaDetail.getAccountType());
        cardPaymentIntentData.setUpiCreditLine(this.vpaDetail.isUpiCreditLine());
        String strBin6ForPaymentIntent = CoBrandedUpiRuPayHelper.bin6ForPaymentIntent(this.vpaDetail);
        if (strBin6ForPaymentIntent != null) {
            cardPaymentIntentData.setBin6(strBin6ForPaymentIntent);
        }
        this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(PayMethodType.UPI.name(), null, null, cardPaymentIntentData, null, Double.valueOf(getTotalInstantDiscount()), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        return UpiUtils.buildUpiPaymentOption(this.vpaDetail);
    }

    public boolean checkIfAmountSufficient(String str) {
        boolean zIsHybridCase = isHybridCase();
        double instrumentConvenienceFee = getInstrumentConvenienceFee();
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        return getTotalInstantDiscount() > 0.0d ? PaymentCalcUtils.isPayableAmountGreaterThanOwnedMoney(str, getTotalInstantDiscount(), isHybridCase(), getInstrumentConvenienceFee(), verticalFeeUtility.getPlatformFee()) : PaymentCalcUtils.isPayableAmountGreaterThanOwnedMoney(str, zIsHybridCase, instrumentConvenienceFee, verticalFeeUtility.getPlatformFee());
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
        this.listener.clearAllSelection();
        this.convFeeApiCallCounter.set(0);
    }

    public String getNetPayableAmount() {
        return PaymentCalcUtils.getNetPayableAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee());
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PayMethodType.UPI.name();
    }

    public Object getVerifyResponseModel() {
        return ConvenienceFeeController.INSTANCE.getInstance().getVerifyResponseModel(getUpdatedPaymentIntent());
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isEmiHybridDisabled() {
        return this.paymentModes.isEmiHybridDisabled();
    }

    public boolean isHybridCase() {
        return DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && DirectPaymentBL.getInstance().isPaytmWalletChecked();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isHybridDisabled() {
        return this.paymentModes.isHybridDisabled();
    }

    public Pair<Boolean, String> isLimitExhaust() {
        if (UpiUtils.isCCUpi(this.vpaDetail)) {
            if (((Boolean) PaymentCalcUtils.isLimitExhaustWithInfo(DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit(), this.paymentModes).first).booleanValue() && DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit() != null && DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit().second != null) {
                return new Pair<>(Boolean.TRUE, (String) DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit().second);
            }
            if (((Boolean) PaymentCalcUtils.isLimitExhaustUPI(this.paymentModes, SDKConstants.UPI_PUSH, this.context).first).booleanValue()) {
                return PaymentCalcUtils.isLimitExhaustUPI(this.paymentModes, SDKConstants.UPI_PUSH, this.context);
            }
            if (!UpiUtils.getCcOnUpiAllowed(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && DirectPaymentBL.getInstance().getUpiCCLimitInfo() != null && DirectPaymentBL.getInstance().getUpiCCLimitInfo().second != null) {
                return new Pair<>(Boolean.TRUE, (String) DirectPaymentBL.getInstance().getUpiCCLimitInfo().second);
            }
            if (((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes).first).booleanValue() && DirectPaymentBL.getInstance().getUpiCCLimitInfo() != null && DirectPaymentBL.getInstance().getUpiCCLimitInfo().second != null) {
                return new Pair<>(Boolean.TRUE, (String) DirectPaymentBL.getInstance().getUpiCCLimitInfo().second);
            }
        } else {
            if (((Boolean) PaymentCalcUtils.isLimitExhaustWithInfo(DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit(), this.paymentModes).first).booleanValue() && DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit() != null && DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit().second != null) {
                return new Pair<>(Boolean.TRUE, (String) DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit().second);
            }
            if (((Boolean) PaymentCalcUtils.isLimitExhaustUPI(this.paymentModes, SDKConstants.UPI_PUSH, this.context).first).booleanValue()) {
                return PaymentCalcUtils.isLimitExhaustUPI(this.paymentModes, SDKConstants.UPI_PUSH, this.context);
            }
            if (!UpiUtils.isAllowed(SDKConstants.UPI_CREDITLINE) && this.vpaDetail.isUpiCreditLine() != null) {
                Boolean bool = Boolean.TRUE;
                if (bool.equals(this.vpaDetail.isUpiCreditLine()) && this.vpaDetail.getAccountType() != null && this.vpaDetail.getAccountType().contains("CREDITLINE")) {
                    return new Pair<>(bool, (String) DirectPaymentBL.getInstance().getUpiCreditLineRemainingLimit().second);
                }
            }
            if (UpiUtils.isAllowed(SDKConstants.UPI_CREDITLINE) && this.vpaDetail.isUpiCreditLine() != null) {
                Boolean bool2 = Boolean.TRUE;
                if (bool2.equals(this.vpaDetail.isUpiCreditLine()) && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCreditLine(this.paymentModes).first).booleanValue()) {
                    return new Pair<>(bool2, (String) DirectPaymentBL.getInstance().getUpiCreditLineRemainingLimit().second);
                }
            }
            if (!UpiUtils.isAllowed(SDKConstants.UPI_CREDITLINE) && this.vpaDetail.isUpiCreditLine() != null) {
                Boolean bool3 = Boolean.TRUE;
                if (bool3.equals(this.vpaDetail.isUpiCreditLine()) && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCreditLine(this.paymentModes).first).booleanValue()) {
                    return new Pair<>(bool3, this.context.getString(R.string.pg_upi_limit_exhausted_credit_line));
                }
            }
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onChargesAndOfferFetched() {
        this.isChargesAndOfferFetched = true;
        super.onChargesAndOfferFetched();
        this.listener.hasSufficientBalance();
    }

    public void proceedClicked(VpaBankAccountDetail vpaBankAccountDetail, boolean z10, TransactionProcessor transactionProcessor) {
        if (PaymentModeUtils.isUpiCollectEnabled()) {
            PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_COllECT, SDKConstants.GA_KEY_NEW);
            HashMap<String, String> upiCollectParam = PayUtility.getUpiCollectParam(vpaBankAccountDetail.getName());
            PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), upiCollectParam);
            paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_COllECT);
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
            if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
                paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
            } else {
                paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
            }
            paymentInstrument.setBankCode(vpaBankAccountDetail.getBank());
            transactionProcessor.setPaymentType("upi_collect");
            transactionProcessor.setPaymentInstruments(paymentInstrument);
            transactionProcessor.setOfferBody(getPaymentOffer());
            transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent(true));
            transactionProcessor.setUserConsentOnConvertAddNPay(z10);
            transactionProcessor.startTransaction(null);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void setPaySecurelyText() {
        super.setPaySecurelyText();
    }

    public void setSelected() {
        updateBioMetricUI(PaymentCalcUtils.getNetPayableAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee()));
        setSelected(true);
    }

    public void updateBioMetricUI(String str) {
        this.isBioAuthApplicable = UpiUtils.checkForBioAuth(this.vpaDetail, str) != null;
        updateProceedButtonState(new ProceedButtonState(isPayButtonDisable(false), null, getProceedButtonText(), getInstrumentConvenienceFee(), getTotalInstantDiscount(), getUpdatedPlatformFee(), Boolean.valueOf(this.isBioAuthApplicable)));
    }

    public void setAmountIfNeeded() {
        this.amount.set(LXsi.IcEVGjCBP);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
