package net.one97.paytm.nativesdk.orflow.transaction.upiwallet;

import B7.AAnYcst;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.FragmentManager;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.databinding.LayoutBankOfferUpiWalletBinding;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.PayWithOtherInstrumentListener;
import net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView;
import net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u001bH\u0016J\b\u0010!\u001a\u00020\u001bH\u0016J\b\u0010\"\u001a\u00020\u001bH\u0016J\b\u0010#\u001a\u00020\u001bH\u0016J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001eH\u0016J\u001a\u0010&\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020*H\u0016J\u0012\u0010+\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010-\u001a\u00020\u001b2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020\u001bH\u0016J\b\u00101\u001a\u00020\u001bH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/upiwallet/BankOfferPaytmUpiWalletView;", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;", "Lnet/one97/paytm/nativesdk/orflow/transaction/BankOfferCardView;", "Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;", "mContext", "Landroid/content/Context;", "transactionDialogListener", "Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;)V", "getMContext", "()Landroid/content/Context;", "getTransactionDialogListener", "()Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/LayoutBankOfferUpiWalletBinding;", "viewModel", "Lnet/one97/paytm/nativesdk/orflow/transaction/upiwallet/BankOfferPaytmUpiWalletViewModel;", "mLastClickTime", "", "transactionProcessingBottomSheet", "Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "getView", "paymentMode", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "closeView", "", "openAutoInstrument", "isDefaultSelection", "", "deselectView", "disableView", "balanceLoaderStart", "balanceLoaderStop", "updateView", "changeErrorMessageColor", "isInsufficientBalance", "onProceedClick", SFConstants.VIEW, "Landroid/view/View;", "txnAmount", "", "setTransactionDialogListener", "listener", "setPayWithOtherPayModeListener", "payWithOtherPayModeListener", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/listeners/PayWithOtherInstrumentListener;", "onProgressStart", "onProgressStop", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferPaytmUpiWalletView extends PaytmBaseView implements UPIWalletViewListener, BankOfferCardView, TransactionListener {
    public static final int $stable = 8;
    private final Context mContext;
    private long mLastClickTime;
    private final TransactionDialogListener transactionDialogListener;
    private TransactionProcessingBottomSheet transactionProcessingBottomSheet;
    private LayoutBankOfferUpiWalletBinding viewBinding;
    private BankOfferPaytmUpiWalletViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankOfferPaytmUpiWalletView(Context mContext, TransactionDialogListener transactionDialogListener) {
        super(null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.transactionDialogListener = transactionDialogListener;
        this.context = mContext;
        this.viewBinding = (LayoutBankOfferUpiWalletBinding) W7Cnq5.oZ7qYn(LayoutInflater.from(mContext), R.layout.layout_bank_offer_upi_wallet, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onProceedClick$lambda$1(DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void balanceLoaderStart() {
        TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
        if (transactionDialogListener != null) {
            transactionDialogListener.enableDisableProceedButton(false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void balanceLoaderStop() {
        TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
        if (transactionDialogListener != null) {
            transactionDialogListener.enableDisableProceedButton(true);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void disableView() {
        TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
        if (transactionDialogListener != null) {
            transactionDialogListener.enableDisableProceedButton(false);
        }
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final TransactionDialogListener getTransactionDialogListener() {
        return this.transactionDialogListener;
    }

    public final PaytmBaseView getView(PaymentModes paymentMode) {
        String logo;
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        BankOfferPaytmUpiWalletViewModel bankOfferPaytmUpiWalletViewModel = new BankOfferPaytmUpiWalletViewModel(paymentMode, this);
        this.viewModel = bankOfferPaytmUpiWalletViewModel;
        this.viewBinding.setViewModel(bankOfferPaytmUpiWalletViewModel);
        LRNDetail lrnDetails = paymentMode.getLrnDetails();
        if (lrnDetails != null && (logo = lrnDetails.getLogo()) != null) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), logo, null, 2, null);
            int i10 = R.drawable.ic_upi_wallet;
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.zPJpxWz(Integer.valueOf(i10)).aB0u11(Integer.valueOf(i10)).ivfTYNl(AAnYcst.AUTOMATIC), this.viewBinding.ivUpiInstrumentIcon, null, 2, null);
        }
        this.view = this.viewBinding.getRoot();
        if (DirectPaymentBL.getInstance().getArqcFetchErrorCount() >= 2) {
            BankOfferPaytmUpiWalletViewModel bankOfferPaytmUpiWalletViewModel2 = this.viewModel;
            if (bankOfferPaytmUpiWalletViewModel2 != null) {
                bankOfferPaytmUpiWalletViewModel2.upiWalletError(this.mContext.getString(R.string.pg_upi_wallet_payment_error));
            }
            disableView();
        }
        return this;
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

    public void onProceedClick(View view, double txnAmount) {
        if (System.currentTimeMillis() - this.mLastClickTime < 1000) {
            return;
        }
        this.mLastClickTime = System.currentTimeMillis();
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.upiwallet.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    BankOfferPaytmUpiWalletView.onProceedClick$lambda$1(dialogInterface, i10);
                }
            });
            return;
        }
        BankOfferPaytmUpiWalletViewModel bankOfferPaytmUpiWalletViewModel = this.viewModel;
        if (bankOfferPaytmUpiWalletViewModel != null) {
            bankOfferPaytmUpiWalletViewModel.makeUpiWalletPayment(view, this);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void updateView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void changeErrorMessageColor(boolean isInsufficientBalance) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setPayWithOtherPayModeListener(PayWithOtherInstrumentListener payWithOtherPayModeListener) {
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setTransactionDialogListener(TransactionDialogListener listener) {
    }
}
