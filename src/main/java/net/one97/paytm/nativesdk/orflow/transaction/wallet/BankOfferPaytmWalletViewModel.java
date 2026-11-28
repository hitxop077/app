package net.one97.paytm.nativesdk.orflow.transaction.wallet;

import Kc.AAnYcst;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.AccountBalance;
import net.one97.paytm.nativesdk.common.model.BalanceInfo;
import net.one97.paytm.nativesdk.common.model.IsActive;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.nativesdk.widget.WalletErrorSheetDialog;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001a\u0010\u0010J\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010%\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u00103R(\u00105\u001a\b\u0012\u0004\u0012\u00020\u0012048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010B\u001a\b\u0012\u0004\u0012\u00020\u0012048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00106\u001a\u0004\bC\u00108\"\u0004\bD\u0010:R(\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0012048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00106\u001a\u0004\bF\u00108\"\u0004\bG\u0010:R\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0017\u0010O\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bO\u0010=\u001a\u0004\bP\u0010?R\u0017\u0010\u001d\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b\u001d\u0010=\u001a\u0004\bQ\u0010?R(\u0010R\u001a\b\u0012\u0004\u0012\u00020\u0012048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u00106\u001a\u0004\bS\u00108\"\u0004\b\u0014\u0010:R\"\u0010T\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010J\u001a\u0004\bU\u0010L\"\u0004\bV\u0010NR0\u0010X\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u00010\u00120\u0012048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u00106\u001a\u0004\bY\u00108\"\u0004\bZ\u0010:R\u0017\u0010[\u001a\u00020H8\u0006¢\u0006\f\n\u0004\b[\u0010J\u001a\u0004\b\\\u0010LR\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006b"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/wallet/BankOfferPaytmWalletViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseViewModel;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "paymentModes", "Lnet/one97/paytm/nativesdk/instruments/wallet/listeners/WalletListener;", "walletListener", "", "isValid", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/instruments/wallet/listeners/WalletListener;Z)V", "", "setBalanceText", "()V", "isWalletInactive", "()Z", "isPositiveBalance", "", "errorMsg", "setWalletErrorMsg", "(Ljava/lang/String;)V", "showWalletErrorDialog", "initialize", "onPayMethodSelected", "onPayMethodDeselected", "checkIfAmountSufficient$nativesdk_release", "checkIfAmountSufficient", "enable", "enableDisableView", "(Z)V", "Landroid/view/View;", "payButton", "Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;", "transactionListener", "istwoFaRequired", SDKConstants.PASSCODE_TOKEN, "goForWalletTransaction", "(Landroid/view/View;Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;ZLjava/lang/String;)V", "Landroidx/appcompat/app/AppCompatActivity;", "completeTransaction", "(Landroidx/appcompat/app/AppCompatActivity;)V", "deselectView", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "Lnet/one97/paytm/nativesdk/instruments/wallet/listeners/WalletListener;", "getWalletListener", "()Lnet/one97/paytm/nativesdk/instruments/wallet/listeners/WalletListener;", "Landroidx/databinding/JQAVH;", "mPrimaryInformation", "Landroidx/databinding/JQAVH;", "getMPrimaryInformation", "()Landroidx/databinding/JQAVH;", "setMPrimaryInformation", "(Landroidx/databinding/JQAVH;)V", "Landroidx/databinding/ObservableBoolean;", "primaryInfoBold", "Landroidx/databinding/ObservableBoolean;", "getPrimaryInfoBold", "()Landroidx/databinding/ObservableBoolean;", "setPrimaryInfoBold", "(Landroidx/databinding/ObservableBoolean;)V", "mSecondaryInformation", "getMSecondaryInformation", "setMSecondaryInformation", "insufficuentAmountError", "getInsufficuentAmountError", "setInsufficuentAmountError", "Landroidx/databinding/ObservableInt;", "insufficuentAmountErrorVisibility", "Landroidx/databinding/ObservableInt;", "getInsufficuentAmountErrorVisibility", "()Landroidx/databinding/ObservableInt;", "setInsufficuentAmountErrorVisibility", "(Landroidx/databinding/ObservableInt;)V", "radioCheckStatus", "getRadioCheckStatus", "getEnableDisableView", "walletErrorMsg", "getWalletErrorMsg", "walletErrorVisibility", "getWalletErrorVisibility", "setWalletErrorVisibility", "kotlin.jvm.PlatformType", "amount", "getAmount", "setAmount", "availableVisibilityBalance", "getAvailableVisibilityBalance", "Lnet/one97/paytm/nativesdk/common/model/IsActive;", "isActive", "Lnet/one97/paytm/nativesdk/common/model/IsActive;", "isAlreadySelected", "Z", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferPaytmWalletViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private JQAVH amount;
    private final ObservableInt availableVisibilityBalance;
    private final Context context;
    private final ObservableBoolean enableDisableView;
    private JQAVH insufficuentAmountError;
    private ObservableInt insufficuentAmountErrorVisibility;
    private IsActive isActive;
    private boolean isAlreadySelected;
    private JQAVH mPrimaryInformation;
    private JQAVH mSecondaryInformation;
    private final PaymentModes paymentModes;
    private ObservableBoolean primaryInfoBold;
    private final ObservableBoolean radioCheckStatus;
    private JQAVH walletErrorMsg;
    private ObservableInt walletErrorVisibility;
    private final WalletListener walletListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankOfferPaytmWalletViewModel(Context context, PaymentModes paymentModes, WalletListener walletListener, boolean z10) {
        super(context, walletListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        Intrinsics.checkNotNullParameter(walletListener, "walletListener");
        this.context = context;
        this.paymentModes = paymentModes;
        this.walletListener = walletListener;
        this.mPrimaryInformation = new JQAVH();
        this.primaryInfoBold = new ObservableBoolean(false);
        this.mSecondaryInformation = new JQAVH();
        this.insufficuentAmountError = new JQAVH("");
        this.insufficuentAmountErrorVisibility = new ObservableInt(8);
        this.radioCheckStatus = new ObservableBoolean(false);
        this.enableDisableView = new ObservableBoolean(true);
        this.walletErrorMsg = new JQAVH();
        this.walletErrorVisibility = new ObservableInt(8);
        this.amount = new JQAVH("");
        this.availableVisibilityBalance = new ObservableInt(0);
        initialize();
        onPayMethodSelected();
    }

    private final boolean isPositiveBalance() {
        return (this.paymentModes.getPayChannelOptions() == null || this.paymentModes.getPayChannelOptions().size() <= 0 || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo() == null || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance() == null || AmountFormatUtils.parseDouble(this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance().getValue()) <= 0.0d) ? false : true;
    }

    private final boolean isWalletInactive() {
        return PaymentModeUtils.isWalletInActive(this.paymentModes);
    }

    private final void setBalanceText() {
        BalanceInfo balanceInfo;
        AccountBalance accountBalance;
        ArrayList<PayChannelOptions> payChannelOptions = this.paymentModes.getPayChannelOptions();
        if (payChannelOptions == null || payChannelOptions.size() <= 0 || (balanceInfo = payChannelOptions.get(0).getBalanceInfo()) == null || (accountBalance = balanceInfo.getAccountBalance()) == null) {
            return;
        }
        this.mSecondaryInformation.set(this.context.getString(R.string.pg_nativesdk_balance, AmountFormatUtils.priceWithDecimal(AmountFormatUtils.parseDouble(accountBalance.getValue()))));
    }

    private final void showWalletErrorDialog() {
        WalletErrorSheetDialog companion = WalletErrorSheetDialog.INSTANCE.getInstance();
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        companion.show(supportFragmentManager, WalletErrorSheetDialog.class.toString());
    }

    public final boolean checkIfAmountSufficient$nativesdk_release() {
        BalanceInfo balanceInfo;
        ArrayList<PayChannelOptions> payChannelOptions = this.paymentModes.getPayChannelOptions();
        if (payChannelOptions == null || payChannelOptions.size() <= 0 || (balanceInfo = payChannelOptions.get(0).getBalanceInfo()) == null || balanceInfo.getAccountBalance() == null) {
            return false;
        }
        String value = balanceInfo.getAccountBalance().getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ConvenienceFeeOrController.Companion companion = ConvenienceFeeOrController.INSTANCE;
        return PaymentCalcUtils.isPayableAmountGreaterThanOwnedMoney(value, false, companion.getInstance().isConvenienceFeeEnabled() ? companion.getInstance().getCurrentConvFee() : 0.0d, VerticalFeeUtility.INSTANCE.getPlatformFee());
    }

    public final void enableDisableView(boolean enable) {
        this.enableDisableView.set(enable);
    }

    public final JQAVH getAmount() {
        return this.amount;
    }

    public final ObservableInt getAvailableVisibilityBalance() {
        return this.availableVisibilityBalance;
    }

    public final Context getContext() {
        return this.context;
    }

    public final ObservableBoolean getEnableDisableView() {
        return this.enableDisableView;
    }

    public final JQAVH getInsufficuentAmountError() {
        return this.insufficuentAmountError;
    }

    public final ObservableInt getInsufficuentAmountErrorVisibility() {
        return this.insufficuentAmountErrorVisibility;
    }

    public final JQAVH getMPrimaryInformation() {
        return this.mPrimaryInformation;
    }

    public final JQAVH getMSecondaryInformation() {
        return this.mSecondaryInformation;
    }

    public final PaymentModes getPaymentModes() {
        return this.paymentModes;
    }

    public final ObservableBoolean getPrimaryInfoBold() {
        return this.primaryInfoBold;
    }

    public final ObservableBoolean getRadioCheckStatus() {
        return this.radioCheckStatus;
    }

    public final JQAVH getWalletErrorMsg() {
        return this.walletErrorMsg;
    }

    public final ObservableInt getWalletErrorVisibility() {
        return this.walletErrorVisibility;
    }

    public final WalletListener getWalletListener() {
        return this.walletListener;
    }

    public final void goForWalletTransaction(View payButton, TransactionListener transactionListener, boolean istwoFaRequired, String passCodeToken) {
        Intrinsics.checkNotNullParameter(transactionListener, "transactionListener");
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.wallet.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_BALANCE, SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getBalanceParam(this.paymentModes.getPaymentMode()));
        paymentInstrument.setTwoFaRequired(istwoFaRequired);
        paymentInstrument.setPassCodeToken(passCodeToken);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_BALANCE);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        DirectPaymentBL.getInstance().setPromoCodeBankOfferAI("");
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(this.context, "wallet", paymentInstrument);
        transactionProcessor.setTransactionListener(transactionListener);
        transactionProcessor.setPaymentIntent(PromoHelper.INSTANCE.getInstance().getPaymentIntent());
        transactionProcessor.startTransaction(payButton);
        if (payButton != null) {
            payButton.setOnClickListener(null);
        }
    }

    public final void initialize() {
        String msg;
        this.mPrimaryInformation.set(PaymentModeUtils.getConfigurableDisplayName(this.context, this.paymentModes));
        setBalanceText();
        this.isActive = this.paymentModes.getIsActive();
        if (!checkIfAmountSufficient$nativesdk_release()) {
            this.insufficuentAmountErrorVisibility.set(0);
            this.insufficuentAmountError.set(this.context.getString(R.string.pg_native_insufficent_balance));
            this.walletListener.disableView(true);
        }
        String str = "";
        if (!isWalletInactive()) {
            this.availableVisibilityBalance.set(0);
            this.walletErrorMsg.set("");
            this.walletErrorVisibility.set(8);
        } else {
            IsActive isActive = this.isActive;
            if (isActive != null && (msg = isActive.getMsg()) != null) {
                str = msg;
            }
            setWalletErrorMsg(str);
            this.walletListener.disableView(true);
        }
    }

    public final void onPayMethodDeselected() {
        this.isAlreadySelected = false;
        this.primaryInfoBold.set(false);
        this.radioCheckStatus.set(false);
    }

    public final void onPayMethodSelected() {
        if (this.isAlreadySelected) {
            return;
        }
        this.isAlreadySelected = true;
        this.radioCheckStatus.set(true);
        initialize();
        if (isWalletInactive()) {
            showWalletErrorDialog();
        } else {
            this.primaryInfoBold.set(true);
        }
    }

    public final void setInsufficuentAmountError(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.insufficuentAmountError = jqavh;
    }

    public final void setInsufficuentAmountErrorVisibility(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<set-?>");
        this.insufficuentAmountErrorVisibility = observableInt;
    }

    public final void setMPrimaryInformation(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.mPrimaryInformation = jqavh;
    }

    public final void setMSecondaryInformation(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.mSecondaryInformation = jqavh;
    }

    public final void setPrimaryInfoBold(ObservableBoolean observableBoolean) {
        Intrinsics.checkNotNullParameter(observableBoolean, "<set-?>");
        this.primaryInfoBold = observableBoolean;
    }

    public final void setWalletErrorMsg(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.walletErrorMsg = jqavh;
    }

    public final void setWalletErrorVisibility(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<set-?>");
        this.walletErrorVisibility = observableInt;
    }

    private final void setWalletErrorMsg(String errorMsg) {
        SpannableString spannableString = new SpannableString(errorMsg + " " + this.context.getString(R.string.pg_wallet_deactivate_know_more));
        int length = errorMsg.length();
        int length2 = spannableString.length();
        IsActive isActive = this.isActive;
        if (isActive != null ? Intrinsics.areEqual(isActive.getIsNewWalletUser(), Boolean.TRUE) : false) {
            this.availableVisibilityBalance.set(8);
            spannableString.setSpan(new ForegroundColorSpan(SafeColors.color(this.context, AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong)), 0, length, 17);
        }
        spannableString.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.orflow.transaction.wallet.BankOfferPaytmWalletViewModel$setWalletErrorMsg$clickableSpan$1
            private final long delay = 600;
            private long startTime;

            public final long getDelay() {
                return this.delay;
            }

            public final long getStartTime() {
                return this.startTime;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.startTime < this.delay) {
                    return;
                }
                this.startTime = jCurrentTimeMillis;
            }

            public final void setStartTime(long j10) {
                this.startTime = j10;
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds2) {
                Intrinsics.checkNotNullParameter(ds2, "ds");
                super.updateDrawState(ds2);
                ds2.setColor(SafeColors.color(this.this$0.getContext(), AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
                ds2.setUnderlineText(false);
            }
        }, length, length2, 33);
        this.walletErrorMsg.set(spannableString.toString());
        this.walletErrorVisibility.set(0);
    }

    public final void setAmount(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, LwAUqfUpxBRxY.yBKzd);
        this.amount = jqavh;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity context) {
    }
}
