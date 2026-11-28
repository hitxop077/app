package net.one97.paytm.nativesdk.orflow.transaction.upiwallet;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u0011\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\nJ\u0019\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010&\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R(\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010&\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R0\u0010<\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000f0\u000f0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010&\u001a\u0004\b=\u0010(\"\u0004\b>\u0010*R\"\u0010?\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00106\u001a\u0004\b@\u00108\"\u0004\bA\u0010:R\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010KR\u0016\u0010M\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010N\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006P"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/upiwallet/BankOfferPaytmUpiWalletViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseViewModel;", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "paymentMode", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;", "listener", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;)V", "", "checkIfUPIWalletAccountSynced", "()V", "handleSyncResponse", "handleBalanceInsufficient", "checkBalanceSufficient", SDKConstants.CTA_ID_CHECK_BALANCE, "", "errorMessage", "upiWalletError", "(Ljava/lang/String;)V", "Landroid/view/View;", "payButton", "Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;", "transactionListener", "makeUpiWalletPayment", "(Landroid/view/View;Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;)V", "deselectView", "Landroidx/appcompat/app/AppCompatActivity;", "context", "completeTransaction", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getPaymentMode", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;", "getListener", "()Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;", "Landroidx/databinding/JQAVH;", "primaryInformation", "Landroidx/databinding/JQAVH;", "getPrimaryInformation", "()Landroidx/databinding/JQAVH;", "setPrimaryInformation", "(Landroidx/databinding/JQAVH;)V", "bankInformation", "getBankInformation", "setBankInformation", "balanceInformation", "getBalanceInformation", "setBalanceInformation", "walletErrorMsg", "getWalletErrorMsg", "setWalletErrorMsg", "Landroidx/databinding/ObservableInt;", "walletErrorVisibility", "Landroidx/databinding/ObservableInt;", "getWalletErrorVisibility", "()Landroidx/databinding/ObservableInt;", "setWalletErrorVisibility", "(Landroidx/databinding/ObservableInt;)V", "kotlin.jvm.PlatformType", "amount", "getAmount", "setAmount", "balanceVisibility", "getBalanceVisibility", "setBalanceVisibility", "Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "upiWalletHelper", "Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "getUpiWalletHelper", "()Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "setUpiWalletHelper", "(Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;)V", "", "isUPIWalletAccountSynced", "Z", "errorSyncUpiWallet", "isBalanceFetched", "upiWalletBalance", "Ljava/lang/String;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferPaytmUpiWalletViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private JQAVH amount;
    private JQAVH balanceInformation;
    private ObservableInt balanceVisibility;
    private JQAVH bankInformation;
    private boolean errorSyncUpiWallet;
    private boolean isBalanceFetched;
    private boolean isUPIWalletAccountSynced;
    private final UPIWalletViewListener listener;
    private final PaymentModes paymentMode;
    private JQAVH primaryInformation;
    private String upiWalletBalance;
    private UpiWalletHelper upiWalletHelper;
    private JQAVH walletErrorMsg;
    private ObservableInt walletErrorVisibility;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankOfferPaytmUpiWalletViewModel(PaymentModes paymentMode, UPIWalletViewListener listener) {
        super(listener.getContext(), listener);
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.paymentMode = paymentMode;
        this.listener = listener;
        this.primaryInformation = new JQAVH();
        this.bankInformation = new JQAVH();
        this.balanceInformation = new JQAVH();
        this.walletErrorMsg = new JQAVH();
        this.walletErrorVisibility = new ObservableInt(8);
        this.amount = new JQAVH("");
        this.balanceVisibility = new ObservableInt(8);
        this.upiWalletHelper = new UpiWalletHelper(listener.getContext(), paymentMode, PaytmSDK.getUpiWalletCallBackListener());
        this.upiWalletBalance = "";
        JQAVH jqavh = this.primaryInformation;
        UpiWalletHelper.Companion companion = UpiWalletHelper.INSTANCE;
        jqavh.set(companion.getUpiWalletTitle(paymentMode));
        String bankInfoForUpiWallet = companion.getBankInfoForUpiWallet(listener.getContext(), paymentMode);
        if (bankInfoForUpiWallet != null) {
            this.bankInformation.set(bankInfoForUpiWallet);
        }
        checkIfUPIWalletAccountSynced();
    }

    private final void checkBalanceSufficient() {
        if (this.isUPIWalletAccountSynced) {
            String accRefId = this.paymentMode.getLrnDetails().getAccRefId();
            if (PaytmSDK.getUpiWalletCallBackListener() == null || accRefId == null) {
                upiWalletError$default(this, null, 1, null);
                return;
            }
            String upiLiteBalance = PaytmSDK.getUpiWalletCallBackListener().getUpiLiteBalance(accRefId);
            if (upiLiteBalance == null) {
                upiLiteBalance = "";
            }
            this.upiWalletBalance = upiLiteBalance;
            double d10 = AmountFormatUtils.parseDouble(PaymentCalcUtils.getNetPayableAmountOrFlow());
            Double dValueOf = Double.valueOf(d10);
            LRNDetail lrnDetails = this.paymentMode.getLrnDetails();
            if (PaymentCalcUtils.isLitePerTxnLimitBreached(dValueOf, lrnDetails != null ? lrnDetails.getPerTxnLimit() : null) && DirectPaymentBL.getInstance().getUpiLiteLimitInfo() != null && DirectPaymentBL.getInstance().getUpiLiteLimitInfo().second != null) {
                upiWalletError((String) DirectPaymentBL.getInstance().getUpiLiteLimitInfo().second);
                return;
            }
            if (AmountFormatUtils.parseDouble(this.upiWalletBalance) < d10) {
                handleBalanceInsufficient();
                return;
            }
            this.balanceInformation.set(getString(R.string.pg_upi_wallet_balance, this.upiWalletBalance));
            this.listener.balanceLoaderStop();
            this.balanceVisibility.set(0);
            this.isBalanceFetched = true;
        }
    }

    private final void checkIfUPIWalletAccountSynced() {
        if (PaytmSDK.getUpiWalletCallBackListener() != null) {
            this.listener.disableProceedButton();
            this.upiWalletHelper.fetchUpiWalletSyncStatus(new UpiWalletCallbackListener.UpiWalletSyncListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.upiwallet.BankOfferPaytmUpiWalletViewModel.checkIfUPIWalletAccountSynced.1
                @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                public void failure(CustomVolleyError volleyError) {
                    BankOfferPaytmUpiWalletViewModel.this.errorSyncUpiWallet = true;
                    BankOfferPaytmUpiWalletViewModel.upiWalletError$default(BankOfferPaytmUpiWalletViewModel.this, null, 1, null);
                }

                @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                public void success(boolean isSynced) {
                    BankOfferPaytmUpiWalletViewModel.this.isUPIWalletAccountSynced = isSynced;
                    BankOfferPaytmUpiWalletViewModel.this.getListener().enableProceedButton();
                    BankOfferPaytmUpiWalletViewModel.this.handleSyncResponse();
                }
            });
        }
    }

    private final void handleBalanceInsufficient() {
        upiWalletError(getString(R.string.pg_upi_wallet_insufficient_balance, this.upiWalletBalance));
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

    public static /* synthetic */ void upiWalletError$default(BankOfferPaytmUpiWalletViewModel bankOfferPaytmUpiWalletViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        bankOfferPaytmUpiWalletViewModel.upiWalletError(str);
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

    public final JQAVH getAmount() {
        return this.amount;
    }

    public final JQAVH getBalanceInformation() {
        return this.balanceInformation;
    }

    public final ObservableInt getBalanceVisibility() {
        return this.balanceVisibility;
    }

    public final JQAVH getBankInformation() {
        return this.bankInformation;
    }

    public final UPIWalletViewListener getListener() {
        return this.listener;
    }

    public final PaymentModes getPaymentMode() {
        return this.paymentMode;
    }

    public final JQAVH getPrimaryInformation() {
        return this.primaryInformation;
    }

    public final UpiWalletHelper getUpiWalletHelper() {
        return this.upiWalletHelper;
    }

    public final JQAVH getWalletErrorMsg() {
        return this.walletErrorMsg;
    }

    public final ObservableInt getWalletErrorVisibility() {
        return this.walletErrorVisibility;
    }

    public final void makeUpiWalletPayment(View payButton, TransactionListener transactionListener) {
        Intrinsics.checkNotNullParameter(transactionListener, "transactionListener");
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_WALLET, "Default");
        this.upiWalletHelper.makeUpiWalletPayment(payButton, transactionListener, PaymentCalcUtils.getNetPayableAmountOrFlow(), PromoHelper.INSTANCE.getInstance().getPaymentIntent());
        if (payButton != null) {
            payButton.setOnClickListener(null);
        }
    }

    public final void setAmount(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.amount = jqavh;
    }

    public final void setBalanceInformation(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.balanceInformation = jqavh;
    }

    public final void setBalanceVisibility(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<set-?>");
        this.balanceVisibility = observableInt;
    }

    public final void setBankInformation(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.bankInformation = jqavh;
    }

    public final void setPrimaryInformation(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.primaryInformation = jqavh;
    }

    public final void setUpiWalletHelper(UpiWalletHelper upiWalletHelper) {
        Intrinsics.checkNotNullParameter(upiWalletHelper, "<set-?>");
        this.upiWalletHelper = upiWalletHelper;
    }

    public final void setWalletErrorMsg(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.walletErrorMsg = jqavh;
    }

    public final void setWalletErrorVisibility(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<set-?>");
        this.walletErrorVisibility = observableInt;
    }

    public final void upiWalletError(String errorMessage) {
        this.balanceVisibility.set(8);
        this.listener.changeErrorMessageColor(false);
        if (errorMessage == null) {
            this.walletErrorMsg.set(getString(R.string.pg_upi_wallet_error_sync));
        } else {
            this.walletErrorMsg.set(errorMessage);
        }
        this.listener.balanceLoaderStop();
        this.walletErrorVisibility.set(0);
        this.listener.disableView();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity context) {
    }
}
