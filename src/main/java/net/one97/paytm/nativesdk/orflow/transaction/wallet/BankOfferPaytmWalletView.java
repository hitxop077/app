package net.one97.paytm.nativesdk.orflow.transaction.wallet;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.TwoFAConfig;
import net.one97.paytm.nativesdk.databinding.LayoutBankOfferWalletBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.PayWithOtherInstrumentListener;
import net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener;
import net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView;
import net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B+\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\nH\u0002J\b\u0010\"\u001a\u00020 H\u0016J\b\u0010#\u001a\u00020 H\u0016J\u0010\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020\nH\u0016J\b\u0010&\u001a\u00020 H\u0016J\b\u0010'\u001a\u00020 H\u0016J\u0010\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\nH\u0016J\b\u0010*\u001a\u00020 H\u0016J\u0010\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020\nH\u0016J\u0010\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\nH\u0016J\u0010\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020\nH\u0016J\u0010\u00101\u001a\u00020 2\u0006\u00102\u001a\u00020\nH\u0016J\u001a\u00103\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010\u001b2\u0006\u00105\u001a\u000206H\u0016J\u0012\u00107\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010\u001bH\u0002J\u0012\u00108\u001a\u00020 2\b\u00109\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010:\u001a\u00020 2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\"\u0010=\u001a\u00020 2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\b\u0010C\u001a\u00020 H\u0016J\b\u0010D\u001a\u00020 H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/wallet/BankOfferPaytmWalletView;", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "Lnet/one97/paytm/nativesdk/instruments/wallet/listeners/WalletListener;", "Lnet/one97/paytm/nativesdk/orflow/transaction/BankOfferCardView;", "Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;", "mContext", "Landroid/content/Context;", "instruments", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "isValid", "", "transactionDialogListener", "Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/Instruments;ZLnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;)V", "getMContext", "()Landroid/content/Context;", "()Z", "getTransactionDialogListener", "()Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/LayoutBankOfferWalletBinding;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "viewModel", "Lnet/one97/paytm/nativesdk/orflow/transaction/wallet/BankOfferPaytmWalletViewModel;", "payButtonView", "Landroid/view/View;", "transactionProcessingBottomSheet", "Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "getView", "enableDisableView", "", "enable", "refreshLayout", "closeView", "openAutoInstrument", "isDefaultSelection", "closeCachierSheet", "deselectView", "disableView", "isDisable", "setSelectedView", "loadInstruments", "addMoneyInstrument", "changeOutsidePaytmWallet", "isChecked", "changeBehaviour", "expand", "showInsufficientBalanceText", "shouldShow", "onProceedClick", SFConstants.VIEW, "txnAmount", "", "goForWalletTransaction", "setTransactionDialogListener", "listener", "setPayWithOtherPayModeListener", "payWithOtherPayModeListener", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/listeners/PayWithOtherInstrumentListener;", "onActivityResult", CJRWalletConstants.REQUEST_CODE, "", SDKConstants.GA_KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "onProgressStart", "onProgressStop", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferPaytmWalletView extends PaytmBaseView implements WalletListener, BankOfferCardView, TransactionListener {
    public static final int $stable = 8;
    private final boolean isValid;
    private final Context mContext;
    private View payButtonView;
    private PaymentModes paymentModes;
    private final TransactionDialogListener transactionDialogListener;
    private TransactionProcessingBottomSheet transactionProcessingBottomSheet;
    private LayoutBankOfferWalletBinding viewBinding;
    private BankOfferPaytmWalletViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankOfferPaytmWalletView(Context mContext, Instruments instruments, boolean z10, TransactionDialogListener transactionDialogListener) {
        super(instruments);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.isValid = z10;
        this.transactionDialogListener = transactionDialogListener;
        this.context = mContext;
        this.viewBinding = (LayoutBankOfferWalletBinding) W7Cnq5.oZ7qYn(LayoutInflater.from(mContext), R.layout.layout_bank_offer_wallet, null, false);
    }

    private final void enableDisableView(boolean enable) {
        BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel = this.viewModel;
        if (bankOfferPaytmWalletViewModel != null) {
            bankOfferPaytmWalletViewModel.enableDisableView(enable);
        }
        TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
        if (transactionDialogListener != null) {
            transactionDialogListener.enableDisableProceedButton(enable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goForWalletTransaction(View view) {
        BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel = this.viewModel;
        if (bankOfferPaytmWalletViewModel != null) {
            bankOfferPaytmWalletViewModel.goForWalletTransaction(view, this, false, null);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void deselectView() {
        BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel = this.viewModel;
        if (bankOfferPaytmWalletViewModel != null) {
            bankOfferPaytmWalletViewModel.onPayMethodDeselected();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void disableView(boolean isDisable) {
        enableDisableView(!isDisable);
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final TransactionDialogListener getTransactionDialogListener() {
        return this.transactionDialogListener;
    }

    public final PaytmBaseView getView(PaymentModes paymentModes) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        this.paymentModes = paymentModes;
        if (paymentModes != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel = new BankOfferPaytmWalletViewModel(context, paymentModes, this, this.isValid);
            this.viewModel = bankOfferPaytmWalletViewModel;
            this.viewBinding.setWalletViewModel(bankOfferPaytmWalletViewModel);
        }
        this.view = this.viewBinding.getRoot();
        return this;
    }

    /* JADX INFO: renamed from: isValid, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        super.onActivityResult(requestCode, resultCode, data);
        Integer num = SDKConstants.REQ_CODE_2FA_ENTER_PASS;
        if (num != null && requestCode == num.intValue()) {
            if (resultCode != -1) {
                PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_BANK_AUTH_BACK);
                return;
            }
            if (data == null || (stringExtra = data.getStringExtra("passcode")) == null) {
                stringExtra = "";
            }
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_BANK_AUTH_SUCCESSFUL);
            BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel = this.viewModel;
            if (bankOfferPaytmWalletViewModel != null) {
                bankOfferPaytmWalletViewModel.goForWalletTransaction(this.payButtonView, this, true, stringExtra);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public /* bridge */ /* synthetic */ void onProceedClick(View view, Double d10) {
        onProceedClick(view, d10.doubleValue());
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStart() {
        if (!(this.context instanceof AppCompatActivity)) {
            TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
            if (transactionDialogListener != null) {
                transactionDialogListener.showPaymentLoading();
            }
            showPaymentProgressbar(null);
            return;
        }
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = new TransactionProcessingBottomSheet();
        this.transactionProcessingBottomSheet = transactionProcessingBottomSheet;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        transactionProcessingBottomSheet.show(supportFragmentManager, TransactionProcessingBottomSheet.class.getSimpleName());
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStop() {
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.transactionProcessingBottomSheet;
        if (transactionProcessingBottomSheet != null) {
            if (transactionProcessingBottomSheet == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transactionProcessingBottomSheet");
                transactionProcessingBottomSheet = null;
            }
            transactionProcessingBottomSheet.dismissAllowingStateLoss();
            return;
        }
        TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
        if (transactionDialogListener != null) {
            transactionDialogListener.hidePaymentLoading();
        }
        hidePaymentProgressbar(null);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
        BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel = this.viewModel;
        if (bankOfferPaytmWalletViewModel != null) {
            bankOfferPaytmWalletViewModel.onPayMethodSelected();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        super.refreshLayout();
        BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel = this.viewModel;
        if (bankOfferPaytmWalletViewModel != null) {
            bankOfferPaytmWalletViewModel.initialize();
        }
    }

    public void onProceedClick(final View view, double txnAmount) {
        ArrayList<PayChannelOptions> payChannelOptions;
        PayChannelOptions payChannelOptions2;
        BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel = this.viewModel;
        if (bankOfferPaytmWalletViewModel == null || !bankOfferPaytmWalletViewModel.checkIfAmountSufficient$nativesdk_release()) {
            return;
        }
        this.payButtonView = view;
        PaymentModes paymentModes = this.paymentModes;
        TwoFAConfig twoFAConfig = (paymentModes == null || (payChannelOptions = paymentModes.getPayChannelOptions()) == null || (payChannelOptions2 = payChannelOptions.get(0)) == null) ? null : payChannelOptions2.getTwoFAConfig();
        if (PaymentModeUtils.isTwoFaRequired(twoFAConfig, Double.valueOf(txnAmount))) {
            Context context = this.mContext;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            PayUtility.open2FAScreen((Activity) context, SDKConstants.WALLET_SCOPE_BANK_AUTH, SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH, twoFAConfig != null ? twoFAConfig.getPassCodeExist() : null, AmountFormatUtils.getDoubleFormaAmount(txnAmount));
        } else {
            Context context2 = this.mContext;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            PayUtility.checkIfDeviceBindingExist((Activity) context2, new BankAuthFlowCallbackListener.DeviceBindingListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.wallet.BankOfferPaytmWalletView.onProceedClick.1
                @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
                public void deviceBindingFailure(boolean doesUserInterrupt) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                    if (doesUserInterrupt) {
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(((PaytmBaseView) BankOfferPaytmWalletView.this).context, 3, PayMethodType.BALANCE.toString());
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_BACK_BUTTON));
                    } else {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_FAILURE));
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(((PaytmBaseView) BankOfferPaytmWalletView.this).context, 2, PayMethodType.BALANCE.toString());
                    }
                }

                @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
                public void deviceBindingSuccess(boolean isDeviceBindingInitiated) {
                    if (isDeviceBindingInitiated) {
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(((PaytmBaseView) BankOfferPaytmWalletView.this).context, 1, PayMethodType.BALANCE.toString());
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_SUCCESS));
                        DirectPaymentBL.getInstance().setDeviceBindingInitiated(true);
                    } else {
                        UILoggerUtils.sendDeviceBindingUILoggerEvent(((PaytmBaseView) BankOfferPaytmWalletView.this).context, 0, PayMethodType.BALANCE.toString());
                    }
                    BankOfferPaytmWalletView.this.goForWalletTransaction(view);
                }
            });
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void closeCachierSheet() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void setSelectedView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void changeBehaviour(boolean expand) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void changeOutsidePaytmWallet(boolean isChecked) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void loadInstruments(boolean addMoneyInstrument) {
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setPayWithOtherPayModeListener(PayWithOtherInstrumentListener payWithOtherPayModeListener) {
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setTransactionDialogListener(TransactionDialogListener listener) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void showInsufficientBalanceText(boolean shouldShow) {
    }
}
