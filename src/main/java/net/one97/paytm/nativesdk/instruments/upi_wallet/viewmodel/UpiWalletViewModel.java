package net.one97.paytm.nativesdk.instruments.upi_wallet.viewmodel;

import aedbszp.MY3jR;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\u0019\u0010\u0015\u001a\u00020\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u0019\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\nJ\u000f\u0010!\u001a\u00020\u0013H\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0014¢\u0006\u0004\b#\u0010\nJ\u000f\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\nJ\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010.R(\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u00106\u001a\b\u0012\u0004\u0012\u00020\u00130/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00101\u001a\u0004\b7\u00103\"\u0004\b8\u00105R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bH\u0010J\"\u0004\bK\u0010LR\"\u0010M\u001a\u00020G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010I\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR(\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00130/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u00101\u001a\u0004\bQ\u00103\"\u0004\bR\u00105R\"\u0010S\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010B\u001a\u0004\bT\u0010D\"\u0004\bU\u0010FR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010IR\u0016\u0010^\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006`"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upi_wallet/viewmodel/UpiWalletViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseViewModel;", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;", "listener", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "paymentMode", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;Lnet/one97/paytm/nativesdk/common/model/PaymentModes;)V", "", "checkIfUPIWalletAccountSynced", "()V", "handleSyncResponse", "handleBalanceInsufficient", "checkBalanceSufficient", "", "getNetPayableAmount", "()D", "disableWalletView", SDKConstants.CTA_ID_CHECK_BALANCE, "", "errorMessage", "upiWalletError", "(Ljava/lang/String;)V", "onChargesAndOfferFetched", "Landroidx/appcompat/app/AppCompatActivity;", "context", "completeTransaction", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "transactionProcessor", "makeUpiWalletPayment", "(Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;)V", "deselectView", "getPayMethod", "()Ljava/lang/String;", "buildPaymentIntent", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "buildPaymentOption", "()Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "openNextInstrument", "onWalletCheckChange", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;", "getListener", "()Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getPaymentMode", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "Landroidx/databinding/JQAVH;", "primaryInformation", "Landroidx/databinding/JQAVH;", "getPrimaryInformation", "()Landroidx/databinding/JQAVH;", "setPrimaryInformation", "(Landroidx/databinding/JQAVH;)V", "balanceInformation", "getBalanceInformation", "setBalanceInformation", "Landroidx/databinding/ObservableBoolean;", "radioChecked", "Landroidx/databinding/ObservableBoolean;", "getRadioChecked", "()Landroidx/databinding/ObservableBoolean;", "setRadioChecked", "(Landroidx/databinding/ObservableBoolean;)V", "Landroidx/databinding/ObservableInt;", "balanceVisibility", "Landroidx/databinding/ObservableInt;", "getBalanceVisibility", "()Landroidx/databinding/ObservableInt;", "setBalanceVisibility", "(Landroidx/databinding/ObservableInt;)V", "", "isUPIWalletAccountSynced", "Z", "()Z", "setUPIWalletAccountSynced", "(Z)V", "errorSyncUpiWallet", "getErrorSyncUpiWallet", "setErrorSyncUpiWallet", "insufficientAmountError", "getInsufficientAmountError", "setInsufficientAmountError", "insufficientErrorVisibility", "getInsufficientErrorVisibility", "setInsufficientErrorVisibility", "Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "upiWalletHelper", "Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "getUpiWalletHelper", "()Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "setUpiWalletHelper", "(Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;)V", "isBalanceFetched", "upiWalletBalance", SFMiYa.DEBIT_BANK, "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiWalletViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private JQAVH balanceInformation;
    private ObservableInt balanceVisibility;
    private boolean errorSyncUpiWallet;
    private JQAVH insufficientAmountError;
    private ObservableInt insufficientErrorVisibility;
    private boolean isBalanceFetched;
    private boolean isUPIWalletAccountSynced;
    private final UPIWalletViewListener listener;
    private final PaymentModes paymentMode;
    private JQAVH primaryInformation;
    private ObservableBoolean radioChecked;
    private double upiWalletBalance;
    private UpiWalletHelper upiWalletHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiWalletViewModel(UPIWalletViewListener listener, PaymentModes paymentMode) {
        super(listener.getContext(), listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        this.listener = listener;
        this.paymentMode = paymentMode;
        this.primaryInformation = new JQAVH();
        this.balanceInformation = new JQAVH();
        this.radioChecked = new ObservableBoolean(false);
        this.balanceVisibility = new ObservableInt(8);
        this.insufficientAmountError = new JQAVH();
        this.insufficientErrorVisibility = new ObservableInt(8);
        this.upiWalletHelper = new UpiWalletHelper(listener.getContext(), paymentMode, PaytmSDK.getUpiWalletCallBackListener());
        this.primaryInformation.set(UpiWalletHelper.INSTANCE.getUpiWalletTitle(paymentMode));
        checkIfUPIWalletAccountSynced();
    }

    private final void checkBalanceSufficient() {
        if (this.isUPIWalletAccountSynced) {
            String accRefId = this.paymentMode.getLrnDetails().getAccRefId();
            if (PaytmSDK.getUpiWalletCallBackListener() == null || accRefId == null) {
                upiWalletError$default(this, null, 1, null);
                return;
            }
            this.upiWalletBalance = this.upiWalletHelper.getBalance();
            double netPayableAmount = getNetPayableAmount();
            Double dValueOf = Double.valueOf(netPayableAmount);
            LRNDetail lrnDetails = this.paymentMode.getLrnDetails();
            if (PaymentCalcUtils.isLitePerTxnLimitBreached(dValueOf, lrnDetails != null ? lrnDetails.getPerTxnLimit() : null) && DirectPaymentBL.getInstance().getUpiLiteLimitInfo() != null && DirectPaymentBL.getInstance().getUpiLiteLimitInfo().second != null) {
                upiWalletError((String) DirectPaymentBL.getInstance().getUpiLiteLimitInfo().second);
                return;
            }
            double d10 = this.upiWalletBalance;
            if (d10 < netPayableAmount) {
                handleBalanceInsufficient();
                return;
            }
            this.balanceInformation.set(getString(R.string.pg_upi_wallet_balance, AmountFormatUtils.priceWithDecimal(d10)));
            this.listener.balanceLoaderStop();
            this.balanceVisibility.set(0);
            this.isBalanceFetched = true;
        }
    }

    private final void checkIfUPIWalletAccountSynced() {
        if (PaytmSDK.getUpiWalletCallBackListener() != null) {
            this.listener.disableProceedButton();
            this.upiWalletHelper.fetchUpiWalletSyncStatus(new UpiWalletCallbackListener.UpiWalletSyncListener() { // from class: net.one97.paytm.nativesdk.instruments.upi_wallet.viewmodel.UpiWalletViewModel.checkIfUPIWalletAccountSynced.1
                @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                public void failure(CustomVolleyError volleyError) {
                    UpiWalletViewModel.this.setErrorSyncUpiWallet(true);
                    UpiWalletViewModel.upiWalletError$default(UpiWalletViewModel.this, null, 1, null);
                }

                @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                public void success(boolean isSynced) {
                    UpiWalletViewModel.this.setUPIWalletAccountSynced(isSynced);
                    UpiWalletViewModel.this.getListener().enableProceedButton();
                    UpiWalletViewModel.this.handleSyncResponse();
                }
            });
        }
    }

    private final void disableWalletView() {
        if (this.isSelected) {
            openNextInstrument();
        }
        setDisable(true);
        this.listener.disableView();
    }

    private final double getNetPayableAmount() {
        return PaymentCalcUtils.getNetPayableAmountInDouble(getTotalInstantDiscount(), getInstrumentConvenienceFee());
    }

    private final void handleBalanceInsufficient() {
        upiWalletError(getString(R.string.pg_upi_wallet_insufficient_balance, Double.valueOf(this.upiWalletBalance)));
        this.listener.changeErrorMessageColor(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSyncResponse() {
        if (this.isUPIWalletAccountSynced) {
            checkBalance();
        } else {
            upiWalletError$default(this, null, 1, null);
        }
    }

    public static /* synthetic */ void upiWalletError$default(UpiWalletViewModel upiWalletViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        upiWalletViewModel.upiWalletError(str);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        VpaBankAccountDetail vpaBankAccountDetail = this.paymentMode.getLrnDetails().getVpaBankAccountDetail();
        cardPaymentIntentData.setAccountType(vpaBankAccountDetail != null ? vpaBankAccountDetail.getAccountType() : null);
        this.paymentIntents = ConvenienceFeeController.buildPaymentIntent$default(ConvenienceFeeController.INSTANCE.getInstance(), "UPI", null, null, cardPaymentIntentData, null, Double.valueOf(getTotalInstantDiscount()), null, 64, null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        double diffAmount = PaymentCalcUtils.getDiffAmount();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(diffAmount);
        paymentOption.setTransactionAmount(sb2.toString());
        paymentOption.setPayMethod("UPI");
        return paymentOption;
    }

    public final void checkBalance() {
        if (this.errorSyncUpiWallet) {
            return;
        }
        if (this.isBalanceFetched) {
            checkBalanceSufficient();
            return;
        }
        this.listener.balanceLoaderStart();
        if (this.isUPIWalletAccountSynced) {
            checkBalanceSufficient();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
        this.listener.deselectView();
    }

    public final JQAVH getBalanceInformation() {
        return this.balanceInformation;
    }

    public final ObservableInt getBalanceVisibility() {
        return this.balanceVisibility;
    }

    public final boolean getErrorSyncUpiWallet() {
        return this.errorSyncUpiWallet;
    }

    public final JQAVH getInsufficientAmountError() {
        return this.insufficientAmountError;
    }

    public final ObservableInt getInsufficientErrorVisibility() {
        return this.insufficientErrorVisibility;
    }

    public final UPIWalletViewListener getListener() {
        return this.listener;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PayMethodType.UPI.toString();
    }

    public final PaymentModes getPaymentMode() {
        return this.paymentMode;
    }

    public final JQAVH getPrimaryInformation() {
        return this.primaryInformation;
    }

    public final ObservableBoolean getRadioChecked() {
        return this.radioChecked;
    }

    public final UpiWalletHelper getUpiWalletHelper() {
        return this.upiWalletHelper;
    }

    /* JADX INFO: renamed from: isUPIWalletAccountSynced, reason: from getter */
    public final boolean getIsUPIWalletAccountSynced() {
        return this.isUPIWalletAccountSynced;
    }

    public final void makeUpiWalletPayment(TransactionProcessor transactionProcessor) {
        Intrinsics.checkNotNullParameter(transactionProcessor, "transactionProcessor");
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_WALLET, PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        this.upiWalletHelper.makeUpiWalletPayment(transactionProcessor, String.valueOf(getNetPayableAmount()), getUpdatedPaymentIntent(), getPaymentOffer());
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onChargesAndOfferFetched() {
        super.onChargesAndOfferFetched();
        checkBalanceSufficient();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onWalletCheckChange() {
        this.listener.updateView();
        super.onWalletCheckChange();
    }

    public final void openNextInstrument() {
        Intent intent = new Intent();
        intent.setAction(SDKConstants.SELECT_NEXT_INSTRUMENT);
        intent.putExtra(SDKConstants.SELECTED_INSTRUMENT, SDKConstants.GA_KEY_UPI_WALLET);
        MY3jR.aXYSYCVY(this.listener.getContext().getApplicationContext()).zDWsfFRp(intent);
    }

    public final void setBalanceInformation(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.balanceInformation = jqavh;
    }

    public final void setBalanceVisibility(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<set-?>");
        this.balanceVisibility = observableInt;
    }

    public final void setErrorSyncUpiWallet(boolean z10) {
        this.errorSyncUpiWallet = z10;
    }

    public final void setInsufficientAmountError(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.insufficientAmountError = jqavh;
    }

    public final void setInsufficientErrorVisibility(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<set-?>");
        this.insufficientErrorVisibility = observableInt;
    }

    public final void setPrimaryInformation(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.primaryInformation = jqavh;
    }

    public final void setRadioChecked(ObservableBoolean observableBoolean) {
        Intrinsics.checkNotNullParameter(observableBoolean, "<set-?>");
        this.radioChecked = observableBoolean;
    }

    public final void setUPIWalletAccountSynced(boolean z10) {
        this.isUPIWalletAccountSynced = z10;
    }

    public final void setUpiWalletHelper(UpiWalletHelper upiWalletHelper) {
        Intrinsics.checkNotNullParameter(upiWalletHelper, "<set-?>");
        this.upiWalletHelper = upiWalletHelper;
    }

    public final void upiWalletError(String errorMessage) {
        this.balanceVisibility.set(8);
        this.listener.changeErrorMessageColor(false);
        if (errorMessage == null) {
            this.insufficientAmountError.set(getString(R.string.pg_upi_wallet_error_sync));
        } else {
            this.insufficientAmountError.set(errorMessage);
        }
        this.listener.balanceLoaderStop();
        this.insufficientErrorVisibility.set(0);
        disableWalletView();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity context) {
    }
}
