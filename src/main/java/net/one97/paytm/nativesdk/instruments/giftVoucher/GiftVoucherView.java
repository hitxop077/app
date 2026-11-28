package net.one97.paytm.nativesdk.instruments.giftVoucher;

import aedbszp.MY3jR;
import android.animation.ObjectAnimator;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VaiTyLF;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.InvalidLifeCycleOwner;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.common.model.AccountBalance;
import net.one97.paytm.nativesdk.common.model.BalanceInfo;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.giftVoucher.GiftVoucherView;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0007\u0018\u0000 ;*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004:\u0001;B/\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0012J\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b\r\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010.¨\u0006<"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/giftVoucher/GiftVoucherView;", "Landroidx/lifecycle/VaiTyLF;", "T", "Lnet/one97/paytm/nativesdk/instruments/PGBaseView;", "Landroidx/lifecycle/LksRT6;", "viewModelStoreOwner", "Landroid/content/Context;", "context", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "instruments", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "paymentModes", "", "isValid", "<init>", "(Landroidx/lifecycle/VaiTyLF;Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/Instruments;Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Z)V", "", "selectOrDeselect", "()V", "showBankOfferText", "selectNextInstrument", "disableView", "selectView", "updateAmountView", "scrollToTop", "deselectWallet", "onInstrumentSelected", "isDefaultSelection", "openAutoInstrument", "(Z)V", "closeView", "refreshLayout", "Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;", "buttonInfo", "onProceedButtonClicked", "(Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;)V", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "Z", "()Z", "Lnet/one97/paytm/nativesdk/instruments/giftVoucher/GiftVoucherViewModel;", "viewModel", "Lnet/one97/paytm/nativesdk/instruments/giftVoucher/GiftVoucherViewModel;", "Landroid/widget/TextView;", "gvName", "Landroid/widget/TextView;", "amount", "Landroid/view/View;", "mGiftVoucherPayButton", "Landroid/view/View;", "instrumentContainer", "Landroid/widget/RadioButton;", "instrumentRadioButton", "Landroid/widget/RadioButton;", "", "gvBalance", SFMiYa.DEBIT_BANK, "mTvErrorOffer", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GiftVoucherView<T extends VaiTyLF> extends PGBaseView implements LksRT6 {
    private static final String TAG = "GiftVoucherView";
    private final TextView amount;
    private double gvBalance;
    private final TextView gvName;
    private final View instrumentContainer;
    private final RadioButton instrumentRadioButton;
    private final boolean isValid;
    private final View mGiftVoucherPayButton;
    private TextView mTvErrorOffer;
    private final PaymentModes paymentModes;
    private final GiftVoucherViewModel viewModel;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GiftVoucherView(T viewModelStoreOwner, Context context, Instruments instruments, PaymentModes paymentModes, boolean z10) throws InvalidLifeCycleOwner {
        PayChannelOptions payChannelOptions;
        BalanceInfo balanceInfo;
        AccountBalance accountBalance;
        String value;
        Double doubleOrNull;
        super(instruments, context);
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        this.paymentModes = paymentModes;
        this.isValid = z10;
        ExtensionsKt.attachToLifecycleOwner(this, context);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        this.viewModel = (GiftVoucherViewModel) new KpPYc30(viewModelStoreOwner, new GiftVoucherViewModelFactory(paymentModes, (Application) applicationContext)).eszJ2B0a(GiftVoucherViewModel.class);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.instrument_gift_voucher, (ViewGroup) null, false);
        this.view = viewInflate;
        this.context = context;
        View viewFindViewById = viewInflate.findViewById(R.id.instrument_container);
        this.instrumentContainer = viewFindViewById;
        TextView textView = (TextView) viewInflate.findViewById(R.id.gv_name);
        this.gvName = textView;
        this.instrumentRadioButton = (RadioButton) viewInflate.findViewById(R.id.radio_button);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.amount);
        this.amount = textView2;
        textView.setText(paymentModes.getDisplayNameRegional());
        this.mTvErrorOffer = (TextView) viewInflate.findViewById(R.id.tv_bank_offer_error);
        this.mGiftVoucherPayButton = viewInflate.findViewById(R.id.giftVoucherPayButton);
        InstrumentProceedButton instrumentProceedButton = (InstrumentProceedButton) viewInflate.findViewById(R.id.proceed_button);
        this.instrumentProceedButton = instrumentProceedButton;
        instrumentProceedButton.registerProceedButtonLifecycle((RkdvoZ) context);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: Zf.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.selectOrDeselect();
            }
        });
        updateAmountView();
        ArrayList<PayChannelOptions> payChannelOptions2 = paymentModes.getPayChannelOptions();
        if (payChannelOptions2 != null && (payChannelOptions = (PayChannelOptions) CollectionsKt.firstOrNull((List) payChannelOptions2)) != null && (balanceInfo = payChannelOptions.getBalanceInfo()) != null && (accountBalance = balanceInfo.getAccountBalance()) != null && (value = accountBalance.getValue()) != null && (doubleOrNull = StringsKt.toDoubleOrNull(value)) != null) {
            this.gvBalance = doubleOrNull.doubleValue();
        }
        textView2.setText(context.getString(R.string.pg_nativesdk_balance, String.valueOf(this.gvBalance)));
        if (z10) {
            return;
        }
        disableView();
    }

    private final void deselectWallet() {
        try {
            Intent intent = new Intent();
            intent.setAction(SDKConstants.DESELECT_WALLET);
            MY3jR.aXYSYCVY(this.context).ivfTYNl(intent);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private final void disableView() {
        setDisabled(true);
        this.gvName.setTypeface(null, 0);
        this.gvName.setAlpha(0.4f);
        this.amount.setAlpha(0.4f);
        this.instrumentContainer.setAlpha(0.4f);
        this.instrumentRadioButton.setAlpha(0.4f);
        this.instrumentContainer.setClickable(false);
        this.instrumentContainer.setFocusable(false);
    }

    private final void onInstrumentSelected() {
        DirectPaymentBL.getInstance().closeOpnedView();
        if (DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
            deselectWallet();
        }
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
    }

    private final void scrollToTop() {
        new Handler().postDelayed(new Runnable() { // from class: Zf.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                GiftVoucherView.scrollToTop$lambda$5(this.njNibPNp);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToTop$lambda$5(GiftVoucherView giftVoucherView) {
        ObjectAnimator.ofInt(giftVoucherView.instruments.getScrollView(), "scrollY", (int) giftVoucherView.getView().getY()).setDuration(500L).start();
    }

    private final void selectNextInstrument() {
        Intent intent = new Intent();
        intent.setAction(SDKConstants.SELECT_NEXT_INSTRUMENT);
        intent.putExtra(SDKConstants.SELECTED_INSTRUMENT, "Gift Voucher");
        MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectOrDeselect() {
        try {
            if (B7egvu.hOK23P5(this.view)) {
                if (this.instrumentRadioButton.isChecked()) {
                    closeView();
                } else {
                    selectView();
                }
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private final void selectView() {
        String amount = MerchantBL.getMerchantInstance().getAmount();
        Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
        if (AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null)) > this.gvBalance) {
            disableView();
            selectNextInstrument();
            return;
        }
        setDisabled(false);
        this.instrumentRadioButton.setChecked(true);
        setSelected(true);
        onInstrumentSelected();
        this.gvName.setTypeface(null, 1);
        this.mGiftVoucherPayButton.setVisibility(0);
        scrollToTop();
        updateAmountView();
    }

    private final void showBankOfferText() {
        TextView textView = this.mTvErrorOffer;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    private final void updateAmountView() {
        TextView textView = (TextView) this.view.findViewById(R.id.paysecurely);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        textView.setText(PaymentCalcUtils.getNetPaySecurelyText(context, 0.0d, 0.0d));
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        DirectPaymentBL.getInstance().setPaytmBaseView(null);
        this.instrumentRadioButton.setChecked(false);
        setSelected(false);
        this.gvName.setTypeface(null, 0);
        this.mGiftVoucherPayButton.setVisibility(8);
    }

    public final PaymentModes getPaymentModes() {
        return this.paymentModes;
    }

    /* JADX INFO: renamed from: isValid, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo buttonInfo) {
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        if (OfferPromoUtils.shouldShowValidatePromoError()) {
            showBankOfferText();
        } else {
            this.viewModel.goForTransaction(buttonInfo.getTransactionProcessor());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
        selectView();
        PaytmBaseView.isOnceClicked = true;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        super.refreshLayout();
        closeView();
    }
}
