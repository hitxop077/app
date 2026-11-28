package net.one97.paytm.nativesdk.transcation;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.databinding.CancelPaymentRetentionBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002>?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00100\u001a\u00020 H\u0016J&\u00101\u001a\u0004\u0018\u00010\u000b2\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u00108\u001a\u000209H\u0016J\u000f\u0010:\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0002\u0010<J\b\u0010=\u001a\u000209H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006@"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/CancelPaymentRetentionSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "closeButton", "Landroid/widget/ImageView;", "getCloseButton", "()Landroid/widget/ImageView;", "setCloseButton", "(Landroid/widget/ImageView;)V", "proceedToPayView", "Landroid/view/View;", "getProceedToPayView", "()Landroid/view/View;", "setProceedToPayView", "(Landroid/view/View;)V", "cancelTransaction", "Landroid/widget/TextView;", "getCancelTransaction", "()Landroid/widget/TextView;", "setCancelTransaction", "(Landroid/widget/TextView;)V", "saveAmountText", "getSaveAmountText", "setSaveAmountText", "saveAmount", "getSaveAmount", "setSaveAmount", "retentionHeaderText", "getRetentionHeaderText", "setRetentionHeaderText", "outsideBottomSheetClicked", "", "getOutsideBottomSheetClicked", "()I", "setOutsideBottomSheetClicked", "(I)V", "isCashbackPointOrCashbakAmount", "", "()Ljava/lang/String;", "setCashbackPointOrCashbakAmount", "(Ljava/lang/String;)V", "binding", "Lnet/one97/paytm/nativesdk/databinding/CancelPaymentRetentionBinding;", "getBinding", "()Lnet/one97/paytm/nativesdk/databinding/CancelPaymentRetentionBinding;", "setBinding", "(Lnet/one97/paytm/nativesdk/databinding/CancelPaymentRetentionBinding;)V", "getLayoutId", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "getPaymentRetentionSavingOrCashback", "", "()Ljava/lang/Double;", "initView", "Companion", "ICancelPaymentRetention", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CancelPaymentRetentionSheet extends BaseBottomSheetDialogFragment {
    private static ICancelPaymentRetention iCancelPaymentRetention;
    public CancelPaymentRetentionBinding binding;
    public TextView cancelTransaction;
    public ImageView closeButton;
    public View proceedToPayView;
    public TextView retentionHeaderText;
    public TextView saveAmount;
    public TextView saveAmountText;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private int outsideBottomSheetClicked = 1;
    private String isCashbackPointOrCashbakAmount = "N";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/CancelPaymentRetentionSheet$Companion;", "", "<init>", "()V", "iCancelPaymentRetention", "Lnet/one97/paytm/nativesdk/transcation/CancelPaymentRetentionSheet$ICancelPaymentRetention;", "getICancelPaymentRetention", "()Lnet/one97/paytm/nativesdk/transcation/CancelPaymentRetentionSheet$ICancelPaymentRetention;", "setICancelPaymentRetention", "(Lnet/one97/paytm/nativesdk/transcation/CancelPaymentRetentionSheet$ICancelPaymentRetention;)V", "getInstance", "Lnet/one97/paytm/nativesdk/transcation/CancelPaymentRetentionSheet;", "iCancelPaymentRetentionlistener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ICancelPaymentRetention getICancelPaymentRetention() {
            return CancelPaymentRetentionSheet.iCancelPaymentRetention;
        }

        @JvmStatic
        public final CancelPaymentRetentionSheet getInstance(ICancelPaymentRetention iCancelPaymentRetentionlistener) {
            Intrinsics.checkNotNullParameter(iCancelPaymentRetentionlistener, "iCancelPaymentRetentionlistener");
            CancelPaymentRetentionSheet cancelPaymentRetentionSheet = new CancelPaymentRetentionSheet();
            setICancelPaymentRetention(iCancelPaymentRetentionlistener);
            return cancelPaymentRetentionSheet;
        }

        public final void setICancelPaymentRetention(ICancelPaymentRetention iCancelPaymentRetention) {
            CancelPaymentRetentionSheet.iCancelPaymentRetention = iCancelPaymentRetention;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/CancelPaymentRetentionSheet$ICancelPaymentRetention;", "", "cancelTransaction", "", "proceedToPayment", "crossClicked", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ICancelPaymentRetention {
        void cancelTransaction();

        void crossClicked();

        void proceedToPayment();
    }

    @JvmStatic
    public static final CancelPaymentRetentionSheet getInstance(ICancelPaymentRetention iCancelPaymentRetention2) {
        return INSTANCE.getInstance(iCancelPaymentRetention2);
    }

    private final Double getPaymentRetentionSavingOrCashback() {
        return Double.valueOf(MerchantBL.getMerchantInstance().getCustomerCashbackPoints() > 0.0d ? MerchantBL.getMerchantInstance().getCustomerCashbackPoints() : MerchantBL.getMerchantInstance().getCustomerSavingsAmount());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(CancelPaymentRetentionSheet cancelPaymentRetentionSheet, View view) {
        cancelPaymentRetentionSheet.outsideBottomSheetClicked = 0;
        ICancelPaymentRetention iCancelPaymentRetention2 = iCancelPaymentRetention;
        if (iCancelPaymentRetention2 != null) {
            iCancelPaymentRetention2.crossClicked();
        }
        cancelPaymentRetentionSheet.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(CancelPaymentRetentionSheet cancelPaymentRetentionSheet, View view) {
        cancelPaymentRetentionSheet.outsideBottomSheetClicked = 0;
        ICancelPaymentRetention iCancelPaymentRetention2 = iCancelPaymentRetention;
        if (iCancelPaymentRetention2 != null) {
            iCancelPaymentRetention2.proceedToPayment();
        }
        cancelPaymentRetentionSheet.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(CancelPaymentRetentionSheet cancelPaymentRetentionSheet, View view) {
        cancelPaymentRetentionSheet.outsideBottomSheetClicked = 0;
        ICancelPaymentRetention iCancelPaymentRetention2 = iCancelPaymentRetention;
        if (iCancelPaymentRetention2 != null) {
            iCancelPaymentRetention2.cancelTransaction();
        }
        cancelPaymentRetentionSheet.dismissAllowingStateLoss();
    }

    public final CancelPaymentRetentionBinding getBinding() {
        CancelPaymentRetentionBinding cancelPaymentRetentionBinding = this.binding;
        if (cancelPaymentRetentionBinding != null) {
            return cancelPaymentRetentionBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final TextView getCancelTransaction() {
        TextView textView = this.cancelTransaction;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelTransaction");
        return null;
    }

    public final ImageView getCloseButton() {
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("closeButton");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.cancel_payment_retention;
    }

    public final int getOutsideBottomSheetClicked() {
        return this.outsideBottomSheetClicked;
    }

    public final TextView getRetentionHeaderText() {
        TextView textView = this.retentionHeaderText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retentionHeaderText");
        return null;
    }

    public final TextView getSaveAmount() {
        TextView textView = this.saveAmount;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("saveAmount");
        return null;
    }

    public final TextView getSaveAmountText() {
        TextView textView = this.saveAmountText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("saveAmountText");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        setCloseButton(getBinding().ivCrossLogo1);
        setProceedToPayView(getBinding().btProceedToPay);
        setCancelTransaction(getBinding().tvCancelPaymentText);
        setSaveAmountText(getBinding().tvMightMissSavingText);
        setSaveAmount(getBinding().tvSavingAmount);
        setRetentionHeaderText(getBinding().tvWantToLeavePageText);
        getCloseButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelPaymentRetentionSheet.initView$lambda$0(this.njNibPNp, view);
            }
        });
        getProceedToPayView().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelPaymentRetentionSheet.initView$lambda$1(this.njNibPNp, view);
            }
        });
        getCancelTransaction().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelPaymentRetentionSheet.initView$lambda$2(this.njNibPNp, view);
            }
        });
        if (MerchantBL.getMerchantInstance().getCustomerCashbackPoints() <= 0.0d && MerchantBL.getMerchantInstance().getCustomerSavingsAmount() <= 0.0d) {
            if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getCancellationBottomsheetBody()) || TextUtils.isEmpty(MerchantBL.getMerchantInstance().getCancellationBottomsheetHeader())) {
                return;
            }
            this.isCashbackPointOrCashbakAmount = "N";
            getSaveAmountText().setText(MerchantBL.getMerchantInstance().getCancellationBottomsheetBody());
            getRetentionHeaderText().setText(MerchantBL.getMerchantInstance().getCancellationBottomsheetHeader());
            ExtensionsKt.gone(getSaveAmount());
            return;
        }
        if (MerchantBL.getMerchantInstance().getCustomerCashbackPoints() > 0.0d) {
            this.isCashbackPointOrCashbakAmount = "Y";
            if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getRetentionBodyText())) {
                getSaveAmountText().setText(getString(R.string.pg_cancel_payment_retention_cashback_amount_text));
            } else {
                getSaveAmountText().setText(MerchantBL.getMerchantInstance().getRetentionBodyText());
            }
            getSaveAmount().setText(Html.fromHtml(getString(R.string.pg_cancel_payment_retention_cashback_amount, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getCustomerCashbackPoints()))));
        } else if (MerchantBL.getMerchantInstance().getCustomerSavingsAmount() > 0.0d) {
            this.isCashbackPointOrCashbakAmount = "Y";
            getSaveAmount().setText(Html.fromHtml(getString(R.string.pg_cancel_payment_retention_saving_amount, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getCustomerSavingsAmount()))));
            if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getRetentionBodyText())) {
                getSaveAmountText().setText(getString(R.string.pg_cancel_payment_retention_saving_amount_text));
            } else {
                getSaveAmountText().setText(MerchantBL.getMerchantInstance().getRetentionBodyText());
            }
        }
        if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getRetentionHeaderText())) {
            return;
        }
        getRetentionHeaderText().setText(MerchantBL.getMerchantInstance().getRetentionHeaderText());
    }

    /* JADX INFO: renamed from: isCashbackPointOrCashbakAmount, reason: from getter */
    public final String getIsCashbackPointOrCashbakAmount() {
        return this.isCashbackPointOrCashbakAmount;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Dialog dialog;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setBinding(CancelPaymentRetentionBinding.inflate(inflater));
        setMView(getBinding().getRoot());
        if (GTMLoader.getBoolean(SDKConstants.PG_KEY_CANCEL_PAYMENT_RETENTION_SHEET, true) && (dialog = getDialog()) != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        return getMView();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (this.outsideBottomSheetClicked == 1 && !GTMLoader.getBoolean(SDKConstants.PG_KEY_CANCEL_PAYMENT_RETENTION_SHEET, true)) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getCancelPaymentRetentionEventsParams("payment_gateway", SDKConstants.RETENTION_BACK_ON_PG, SDKConstants.OUTSIDE_BOTTOMSHEET, String.valueOf(getPaymentRetentionSavingOrCashback()), MerchantBL.getMerchantInstance().getAmount(), this.isCashbackPointOrCashbakAmount, "", MerchantBL.getMerchantInstance().getMid()));
        }
        super.onDestroyView();
    }

    public final void setBinding(CancelPaymentRetentionBinding cancelPaymentRetentionBinding) {
        Intrinsics.checkNotNullParameter(cancelPaymentRetentionBinding, "<set-?>");
        this.binding = cancelPaymentRetentionBinding;
    }

    public final void setCancelTransaction(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.cancelTransaction = textView;
    }

    public final void setCashbackPointOrCashbakAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isCashbackPointOrCashbakAmount = str;
    }

    public final void setCloseButton(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.closeButton = imageView;
    }

    public final void setOutsideBottomSheetClicked(int i10) {
        this.outsideBottomSheetClicked = i10;
    }

    public final void setProceedToPayView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.proceedToPayView = view;
    }

    public final void setRetentionHeaderText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.retentionHeaderText = textView;
    }

    public final void setSaveAmount(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.saveAmount = textView;
    }

    public final void setSaveAmountText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.saveAmountText = textView;
    }

    public final View getProceedToPayView() {
        View view = this.proceedToPayView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException(zkhTrzmEWKTQ.fMoZHjhiC);
        return null;
    }
}
