package net.one97.paytm.nativesdk.instruments.upi_wallet.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.W7Cnq5;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.model.IsDisabled;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.databinding.UpiWalletLayoutBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upi_wallet.viewmodel.UpiWalletViewModel;
import net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u0016H\u0002J\b\u0010\u001f\u001a\u00020\u0016H\u0002J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0016H\u0016J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u0014H\u0016J\b\u0010&\u001a\u00020\u0016H\u0002J\b\u0010'\u001a\u00020\u0016H\u0002J\b\u0010(\u001a\u00020\u0016H\u0016J\b\u0010)\u001a\u00020\u0016H\u0016J\b\u0010*\u001a\u00020\u0016H\u0016J\b\u0010+\u001a\u00020\u0016H\u0016J\b\u0010,\u001a\u00020\u0004H\u0016J\b\u0010-\u001a\u00020\u0016H\u0016J\b\u0010.\u001a\u00020\u0016H\u0016J\u0010\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u0014H\u0016J\u0006\u00101\u001a\u00020\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upi_wallet/view/UpiWalletView;", "Lnet/one97/paytm/nativesdk/instruments/PGBaseView;", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;", "mContext", "Landroid/content/Context;", "instrument", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/Instruments;)V", "getMContext", "()Landroid/content/Context;", "getInstrument", "()Lnet/one97/paytm/nativesdk/instruments/Instruments;", "layoutBinding", "Lnet/one97/paytm/nativesdk/databinding/UpiWalletLayoutBinding;", "viewModel", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/viewmodel/UpiWalletViewModel;", "mLastClickTime", "", "isLayoutManuallyClicked", "", "refreshLayout", "", "isHybridCase", "updateView", "hideUpiWalletView", "getUpiWalletView", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "paymentMode", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "clickOnLayout", "sendAccessibilityEvent", "onProceedButtonClicked", "proceedButtonInfo", "Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;", "closeView", "openAutoInstrument", "isDefaultSelection", "selectedView", "enableView", "deselectView", "disableView", "balanceLoaderStart", "balanceLoaderStop", "getContext", "enableProceedButton", "disableProceedButton", "changeErrorMessageColor", "isInsufficientBalance", "disableUpiWalletPayOption", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiWalletView extends PGBaseView implements UPIWalletViewListener {
    public static final int $stable = 8;
    private final Instruments instrument;
    private boolean isLayoutManuallyClicked;
    private UpiWalletLayoutBinding layoutBinding;
    private final Context mContext;
    private long mLastClickTime;
    private UpiWalletViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiWalletView(Context mContext, Instruments instruments) {
        super(instruments, mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.instrument = instruments;
        this.isLayoutManuallyClicked = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void balanceLoaderStop$lambda$4(UpiWalletView upiWalletView) {
        UpiWalletLayoutBinding upiWalletLayoutBinding = upiWalletView.layoutBinding;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.llFetchBalance.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void balanceLoaderStop$lambda$5(UpiWalletView upiWalletView) {
        UpiWalletLayoutBinding upiWalletLayoutBinding = upiWalletView.layoutBinding;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        ViewKeyboardUtils.stopAnimation(upiWalletLayoutBinding.lavBalanceLoader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickOnLayout() {
        DirectPaymentBL.getInstance().closeOpnedView();
        setSelected(true);
        UpiWalletViewModel upiWalletViewModel = this.viewModel;
        if (upiWalletViewModel != null) {
            upiWalletViewModel.setSelected(true);
        }
        enableView();
        selectedView();
        enableProceedButton();
        if (this.isLayoutManuallyClicked) {
            PayUtility.sendDefaultPaymodeGAEvent();
            PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
            PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
        }
        UpiWalletViewModel upiWalletViewModel2 = this.viewModel;
        if (upiWalletViewModel2 != null) {
            upiWalletViewModel2.checkBalance();
        }
        sendAccessibilityEvent();
        UpiWalletViewModel upiWalletViewModel3 = this.viewModel;
        if (upiWalletViewModel3 != null && !upiWalletViewModel3.getIsUPIWalletAccountSynced()) {
            disableProceedButton();
        }
        this.isLayoutManuallyClicked = true;
    }

    private final void hideUpiWalletView() {
        this.isDefaultSelect = false;
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.llTopLayout.setVisibility(8);
        closeView();
    }

    private final boolean isHybridCase() {
        return DirectPaymentBL.getInstance().isWalletChecked() && Intrinsics.areEqual(DirectPaymentBL.getInstance().getPaymentFlowAvailable(), "HYBRID");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onProceedButtonClicked$lambda$3(DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    private final void selectedView() {
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        checkForScrollTo(upiWalletLayoutBinding.getRoot());
        PaytmBaseView.isOnceClicked = true;
    }

    private final void sendAccessibilityEvent() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.upi_wallet.view.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                UpiWalletView.sendAccessibilityEvent$lambda$2(this.njNibPNp);
            }
        }, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendAccessibilityEvent$lambda$2(UpiWalletView upiWalletView) {
        PaymentModes paymentMode;
        UpiWalletLayoutBinding upiWalletLayoutBinding = upiWalletView.layoutBinding;
        String displayNameRegional = null;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.llTopLayout.sendAccessibilityEvent(8);
        UpiWalletLayoutBinding upiWalletLayoutBinding2 = upiWalletView.layoutBinding;
        if (upiWalletLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding2 = null;
        }
        LinearLayout linearLayout = upiWalletLayoutBinding2.llTopLayout;
        Context context = upiWalletView.context;
        int i10 = R.string.pg_instrument_selected;
        UpiWalletViewModel upiWalletViewModel = upiWalletView.viewModel;
        if (upiWalletViewModel != null && (paymentMode = upiWalletViewModel.getPaymentMode()) != null) {
            displayNameRegional = paymentMode.getDisplayNameRegional();
        }
        linearLayout.setContentDescription(context.getString(i10, displayNameRegional));
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void balanceLoaderStart() {
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        UpiWalletLayoutBinding upiWalletLayoutBinding2 = null;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.llFetchBalance.setVisibility(0);
        UpiWalletLayoutBinding upiWalletLayoutBinding3 = this.layoutBinding;
        if (upiWalletLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            upiWalletLayoutBinding2 = upiWalletLayoutBinding3;
        }
        ViewKeyboardUtils.startAnimation(upiWalletLayoutBinding2.lavBalanceLoader);
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void balanceLoaderStop() {
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        UpiWalletLayoutBinding upiWalletLayoutBinding2 = null;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.llFetchBalance.post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.upi_wallet.view.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                UpiWalletView.balanceLoaderStop$lambda$4(this.njNibPNp);
            }
        });
        UpiWalletLayoutBinding upiWalletLayoutBinding3 = this.layoutBinding;
        if (upiWalletLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            upiWalletLayoutBinding2 = upiWalletLayoutBinding3;
        }
        upiWalletLayoutBinding2.lavBalanceLoader.post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.upi_wallet.view.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                UpiWalletView.balanceLoaderStop$lambda$5(this.njNibPNp);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void changeErrorMessageColor(boolean isInsufficientBalance) {
        int iColor = isInsufficientBalance ? SafeColors.color(this.mContext, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong) : SafeColors.color(this.mContext, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong);
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        UpiWalletLayoutBinding upiWalletLayoutBinding2 = null;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.tvBalanceError.setLetterSpacing(0.0f);
        UpiWalletLayoutBinding upiWalletLayoutBinding3 = this.layoutBinding;
        if (upiWalletLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            upiWalletLayoutBinding2 = upiWalletLayoutBinding3;
        }
        upiWalletLayoutBinding2.tvBalanceError.setTextColor(iColor);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        setSelected(false);
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.rbCheck.setChecked(false);
        UpiWalletViewModel upiWalletViewModel = this.viewModel;
        if (upiWalletViewModel != null) {
            upiWalletViewModel.setSelected(false);
        }
        this.isDefaultSelect = false;
        balanceLoaderStop();
        clearChargesAndOffer();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void deselectView() {
        closeView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        UpiWalletViewModel upiWalletViewModel = this.viewModel;
        if (upiWalletViewModel != null) {
            upiWalletViewModel.updateProceedButtonState(true);
        }
    }

    public final void disableUpiWalletPayOption() {
        UpiWalletViewModel upiWalletViewModel = this.viewModel;
        if (upiWalletViewModel != null) {
            upiWalletViewModel.upiWalletError(this.mContext.getString(R.string.pg_upi_wallet_payment_error));
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void disableView() {
        setDisabled(true);
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        UpiWalletLayoutBinding upiWalletLayoutBinding2 = null;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.llTopLayout.setClickable(false);
        UpiWalletLayoutBinding upiWalletLayoutBinding3 = this.layoutBinding;
        if (upiWalletLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding3 = null;
        }
        upiWalletLayoutBinding3.llTopLayout.setEnabled(false);
        UpiWalletViewModel upiWalletViewModel = this.viewModel;
        if (upiWalletViewModel != null) {
            upiWalletViewModel.setDisable(true);
        }
        deselectView();
        UpiWalletLayoutBinding upiWalletLayoutBinding4 = this.layoutBinding;
        if (upiWalletLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding4 = null;
        }
        upiWalletLayoutBinding4.rbCheck.setAlpha(0.4f);
        UpiWalletLayoutBinding upiWalletLayoutBinding5 = this.layoutBinding;
        if (upiWalletLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding5 = null;
        }
        upiWalletLayoutBinding5.txtPrimaryInfo.setAlpha(0.4f);
        UpiWalletLayoutBinding upiWalletLayoutBinding6 = this.layoutBinding;
        if (upiWalletLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding6 = null;
        }
        upiWalletLayoutBinding6.txtBankInfo.setAlpha(0.4f);
        UpiWalletLayoutBinding upiWalletLayoutBinding7 = this.layoutBinding;
        if (upiWalletLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding7 = null;
        }
        upiWalletLayoutBinding7.tvBalanceError.setAlpha(0.6f);
        UpiWalletLayoutBinding upiWalletLayoutBinding8 = this.layoutBinding;
        if (upiWalletLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding8 = null;
        }
        upiWalletLayoutBinding8.tvBalanceInfo.setAlpha(0.4f);
        UpiWalletLayoutBinding upiWalletLayoutBinding9 = this.layoutBinding;
        if (upiWalletLayoutBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            upiWalletLayoutBinding2 = upiWalletLayoutBinding9;
        }
        upiWalletLayoutBinding2.logoContainerUpiWallet.setAlpha(0.4f);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        UpiWalletViewModel upiWalletViewModel = this.viewModel;
        if (upiWalletViewModel != null) {
            upiWalletViewModel.updateProceedButtonState(false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.instruments.paytmIntent.listeners.PaytmIntentViewListener
    public Context getContext() {
        Context context = super.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final Instruments getInstrument() {
        return this.instrument;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final PaytmBaseView getUpiWalletView(PaymentModes paymentMode) {
        String msg;
        String logo;
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Object systemService = this.context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.layoutBinding = (UpiWalletLayoutBinding) W7Cnq5.oZ7qYn((LayoutInflater) systemService, R.layout.upi_wallet_layout, null, false);
        this.viewModel = new UpiWalletViewModel(this, paymentMode);
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.setViewModel(this.viewModel);
        UpiWalletLayoutBinding upiWalletLayoutBinding2 = this.layoutBinding;
        if (upiWalletLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding2 = null;
        }
        ChargesAndOfferDetailView llChangesAndOfferDetail = upiWalletLayoutBinding2.llChangesAndOfferDetail;
        Intrinsics.checkNotNullExpressionValue(llChangesAndOfferDetail, "llChangesAndOfferDetail");
        UpiWalletViewModel upiWalletViewModel = this.viewModel;
        PGBaseView.initializeChargesAndOfferDetailView$default(this, llChangesAndOfferDetail, upiWalletViewModel != null ? upiWalletViewModel.getChangesAndOfferDataListener() : null, ViewKeyboardUtils.getChargesAndOfferBottomView(), false, 8, null);
        UpiWalletLayoutBinding upiWalletLayoutBinding3 = this.layoutBinding;
        if (upiWalletLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding3 = null;
        }
        upiWalletLayoutBinding3.llTopLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upi_wallet.view.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.clickOnLayout();
            }
        });
        UpiWalletLayoutBinding upiWalletLayoutBinding4 = this.layoutBinding;
        if (upiWalletLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding4 = null;
        }
        upiWalletLayoutBinding4.rbCheck.setClickable(false);
        UpiWalletLayoutBinding upiWalletLayoutBinding5 = this.layoutBinding;
        if (upiWalletLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding5 = null;
        }
        upiWalletLayoutBinding5.rbCheck.setEnabled(false);
        UpiWalletLayoutBinding upiWalletLayoutBinding6 = this.layoutBinding;
        if (upiWalletLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding6 = null;
        }
        upiWalletLayoutBinding6.rbCheck.setFocusable(false);
        UpiWalletLayoutBinding upiWalletLayoutBinding7 = this.layoutBinding;
        if (upiWalletLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding7 = null;
        }
        upiWalletLayoutBinding7.rbCheck.setFocusableInTouchMode(false);
        UpiWalletLayoutBinding upiWalletLayoutBinding8 = this.layoutBinding;
        if (upiWalletLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding8 = null;
        }
        this.view = upiWalletLayoutBinding8.getRoot();
        LRNDetail lrnDetails = paymentMode.getLrnDetails();
        if (lrnDetails != null && (logo = lrnDetails.getLogo()) != null) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), logo, null, 2, null);
            int i10 = R.drawable.ic_upi_wallet;
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRIvfTYNl = c1237MY3jRU4hrVG5i.zPJpxWz(Integer.valueOf(i10)).aB0u11(Integer.valueOf(i10)).ivfTYNl(B7.AAnYcst.AUTOMATIC);
            UpiWalletLayoutBinding upiWalletLayoutBinding9 = this.layoutBinding;
            if (upiWalletLayoutBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                upiWalletLayoutBinding9 = null;
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRIvfTYNl, upiWalletLayoutBinding9.ivUpiInstrumentIcon, null, 2, null);
        }
        IsDisabled isDisabled = paymentMode.getIsDisabled();
        if (isDisabled != null && isDisabled.getStatus()) {
            disableView();
            UpiWalletViewModel upiWalletViewModel2 = this.viewModel;
            if (upiWalletViewModel2 != null) {
                IsDisabled isDisabled2 = paymentMode.getIsDisabled();
                if (isDisabled2 == null || (msg = isDisabled2.getMsg()) == null) {
                    msg = "";
                }
                upiWalletViewModel2.upiWalletError(msg);
            }
        }
        if (DirectPaymentBL.getInstance().getArqcFetchErrorCount() >= 2) {
            disableUpiWalletPayOption();
        }
        if (isHybridCase()) {
            hideUpiWalletView();
        }
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(final ProceedButtonInfo proceedButtonInfo) {
        Intrinsics.checkNotNullParameter(proceedButtonInfo, "proceedButtonInfo");
        if (System.currentTimeMillis() - this.mLastClickTime < 1000) {
            return;
        }
        this.mLastClickTime = System.currentTimeMillis();
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upi_wallet.view.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    UpiWalletView.onProceedButtonClicked$lambda$3(dialogInterface, i10);
                }
            });
            return;
        }
        if (isWalletReactivateFlowForAddNPay()) {
            registerWalletEventFlux(new OnWalletReactivationInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.upi_wallet.view.UpiWalletView.onProceedButtonClicked.2
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener
                public void onStatusReceived(boolean status) {
                    if (status) {
                        UpiWalletView upiWalletView = UpiWalletView.this;
                        Context context = ((PaytmBaseView) upiWalletView).context;
                        final UpiWalletView upiWalletView2 = UpiWalletView.this;
                        final ProceedButtonInfo proceedButtonInfo2 = proceedButtonInfo;
                        upiWalletView.isDeviceBindingRequiredForAddNPay(context, new OnDeviceBindingInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.upi_wallet.view.UpiWalletView$onProceedButtonClicked$2$onStatusReceived$1
                            @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener
                            public void onStatusReceived(boolean status2) {
                                UpiWalletViewModel upiWalletViewModel = upiWalletView2.viewModel;
                                if (upiWalletViewModel != null) {
                                    upiWalletViewModel.makeUpiWalletPayment(proceedButtonInfo2.getTransactionProcessor());
                                }
                            }
                        });
                    }
                }
            });
            openWallReactivationFlow();
        } else {
            UpiWalletViewModel upiWalletViewModel = this.viewModel;
            if (upiWalletViewModel != null) {
                upiWalletViewModel.makeUpiWalletPayment(proceedButtonInfo.getTransactionProcessor());
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
        PaymentModeUtils.updatePaymentOptionChangedHashmap(this, SDKConstants.GA_KEY_SAVED_CARDS);
        this.isLayoutManuallyClicked = false;
        this.isDefaultSelect = isDefaultSelection;
        if (isDisabled()) {
            this.isDefaultSelect = false;
            UpiWalletViewModel upiWalletViewModel = this.viewModel;
            if (upiWalletViewModel != null) {
                upiWalletViewModel.openNextInstrument();
                return;
            }
            return;
        }
        if (!isHybridCase()) {
            clickOnLayout();
            return;
        }
        hideUpiWalletView();
        UpiWalletViewModel upiWalletViewModel2 = this.viewModel;
        if (upiWalletViewModel2 != null) {
            upiWalletViewModel2.openNextInstrument();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        super.refreshLayout();
        updateView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upi_wallet.listeners.UPIWalletViewListener
    public void updateView() {
        UpiWalletViewModel upiWalletViewModel;
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.llTopLayout.setVisibility(0);
        if (isHybridCase()) {
            hideUpiWalletView();
            if (!isSelected() || (upiWalletViewModel = this.viewModel) == null) {
                return;
            }
            upiWalletViewModel.openNextInstrument();
            return;
        }
        if (isSelected()) {
            if (!isDisabled()) {
                clickOnLayout();
                return;
            }
            UpiWalletViewModel upiWalletViewModel2 = this.viewModel;
            if (upiWalletViewModel2 != null) {
                upiWalletViewModel2.openNextInstrument();
            }
        }
    }

    private final void enableView() {
        UpiWalletLayoutBinding upiWalletLayoutBinding = this.layoutBinding;
        UpiWalletLayoutBinding upiWalletLayoutBinding2 = null;
        String str = jGfEYZZVjlBl.rjOQjCK;
        if (upiWalletLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            upiWalletLayoutBinding = null;
        }
        upiWalletLayoutBinding.llTopLayout.setVisibility(0);
        setDisabled(false);
        UpiWalletViewModel upiWalletViewModel = this.viewModel;
        if (upiWalletViewModel != null) {
            upiWalletViewModel.setDisable(false);
        }
        if (isSelected()) {
            UpiWalletLayoutBinding upiWalletLayoutBinding3 = this.layoutBinding;
            if (upiWalletLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                upiWalletLayoutBinding3 = null;
            }
            upiWalletLayoutBinding3.rbCheck.setChecked(true);
        } else {
            UpiWalletLayoutBinding upiWalletLayoutBinding4 = this.layoutBinding;
            if (upiWalletLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                upiWalletLayoutBinding4 = null;
            }
            upiWalletLayoutBinding4.rbCheck.setChecked(false);
        }
        UpiWalletLayoutBinding upiWalletLayoutBinding5 = this.layoutBinding;
        if (upiWalletLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            upiWalletLayoutBinding5 = null;
        }
        upiWalletLayoutBinding5.llTopLayout.setClickable(true);
        UpiWalletLayoutBinding upiWalletLayoutBinding6 = this.layoutBinding;
        if (upiWalletLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            upiWalletLayoutBinding6 = null;
        }
        upiWalletLayoutBinding6.llTopLayout.setAlpha(1.0f);
        UpiWalletLayoutBinding upiWalletLayoutBinding7 = this.layoutBinding;
        if (upiWalletLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            upiWalletLayoutBinding7 = null;
        }
        upiWalletLayoutBinding7.rbCheck.setAlpha(1.0f);
        UpiWalletLayoutBinding upiWalletLayoutBinding8 = this.layoutBinding;
        if (upiWalletLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            upiWalletLayoutBinding8 = null;
        }
        upiWalletLayoutBinding8.txtPrimaryInfo.setAlpha(1.0f);
        UpiWalletLayoutBinding upiWalletLayoutBinding9 = this.layoutBinding;
        if (upiWalletLayoutBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            upiWalletLayoutBinding9 = null;
        }
        upiWalletLayoutBinding9.txtBankInfo.setAlpha(1.0f);
        UpiWalletLayoutBinding upiWalletLayoutBinding10 = this.layoutBinding;
        if (upiWalletLayoutBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            upiWalletLayoutBinding10 = null;
        }
        upiWalletLayoutBinding10.tvBalanceError.setAlpha(1.0f);
        UpiWalletLayoutBinding upiWalletLayoutBinding11 = this.layoutBinding;
        if (upiWalletLayoutBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            upiWalletLayoutBinding11 = null;
        }
        upiWalletLayoutBinding11.tvBalanceInfo.setAlpha(1.0f);
        UpiWalletLayoutBinding upiWalletLayoutBinding12 = this.layoutBinding;
        if (upiWalletLayoutBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        } else {
            upiWalletLayoutBinding2 = upiWalletLayoutBinding12;
        }
        upiWalletLayoutBinding2.logoContainerUpiWallet.setAlpha(1.0f);
    }
}
