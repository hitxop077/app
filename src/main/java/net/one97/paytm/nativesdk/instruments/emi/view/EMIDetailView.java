package net.one97.paytm.nativesdk.instruments.emi.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.databinding.EmiDetailViewBinding;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.instruments.emi.viewmodel.EMIDetailsViewViewController;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001/B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0016J\u009f\u0001\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\b\b\u0002\u0010$\u001a\u00020\u000f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u000f¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\u0018H\u0002J\u0006\u0010-\u001a\u00020\u0018J\u0006\u0010.\u001a\u00020\u0018R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u00060"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/view/EMIDetailView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "style", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/EmiDetailViewBinding;", "viewController", "Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EMIDetailsViewViewController;", "isDetailsShown", "", "()Z", "setDetailsShown", "(Z)V", "getChangePlan", "Landroid/widget/TextView;", "getCross", "Landroid/widget/ImageView;", "setEmiDetails", "", "loanAmount", "", "amount", "", "emiAmount", "emiCashback", "emiDiscount", "additionalcashback", "additionalDiscount", "month", "interest", "isCrossVisible", "convFee", "platformFee", EMIConstants.EFFECTIVE_PRICE, "planKind", "Lnet/one97/paytm/nativesdk/instruments/emi/view/EMIDetailView$PlanType;", "isMultiItem", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lnet/one97/paytm/nativesdk/instruments/emi/view/EMIDetailView$PlanType;Z)V", "invalidateState", "hideDetail", "showDetail", "PlanType", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EMIDetailView extends LinearLayout {
    public static final int $stable = 8;
    private boolean isDetailsShown;
    private final EmiDetailViewBinding viewBinding;
    private final EMIDetailsViewViewController viewController;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/view/EMIDetailView$PlanType;", "", "<init>", "(Ljava/lang/String;I)V", "STD", SDKConstants.SUBVENTION, "LINK", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum PlanType {
        STD,
        SUBVENTION,
        LINK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PlanType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EMIDetailView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void invalidateState() {
        this.viewController.getDiscountVisibility().set(8);
        this.viewController.getCashBackVisibility().set(8);
        this.viewController.getEmiGratificationVisibility().set(8);
        this.viewController.getEffectivePriceVisibility().set(8);
    }

    public final TextView getChangePlan() {
        TextView tvChangePlan = this.viewBinding.tvChangePlan;
        Intrinsics.checkNotNullExpressionValue(tvChangePlan, "tvChangePlan");
        return tvChangePlan;
    }

    public final ImageView getCross() {
        ImageView imgEmiCross = this.viewBinding.imgEmiCross;
        Intrinsics.checkNotNullExpressionValue(imgEmiCross, "imgEmiCross");
        return imgEmiCross;
    }

    public final void hideDetail() {
        View root = this.viewBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ExtensionsKt.gone(root);
    }

    /* JADX INFO: renamed from: isDetailsShown, reason: from getter */
    public final boolean getIsDetailsShown() {
        return this.isDetailsShown;
    }

    public final void setDetailsShown(boolean z10) {
        this.isDetailsShown = z10;
    }

    public final void setEmiDetails(Double loanAmount, String amount, String emiAmount, String emiCashback, String emiDiscount, String additionalcashback, String additionalDiscount, String month, String interest, boolean isCrossVisible, Double convFee, Double platformFee, Double effectivePrice, PlanType planKind, boolean isMultiItem) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(interest, "interest");
        Intrinsics.checkNotNullParameter(planKind, "planKind");
        invalidateState();
        if (loanAmount == null || loanAmount.doubleValue() <= 0.0d) {
            TextView tvTotalLoanAmount = this.viewBinding.tvTotalLoanAmount;
            Intrinsics.checkNotNullExpressionValue(tvTotalLoanAmount, "tvTotalLoanAmount");
            ExtensionsKt.gone(tvTotalLoanAmount);
            TextView tvLabelTotalLoanAmount = this.viewBinding.tvLabelTotalLoanAmount;
            Intrinsics.checkNotNullExpressionValue(tvLabelTotalLoanAmount, "tvLabelTotalLoanAmount");
            ExtensionsKt.gone(tvLabelTotalLoanAmount);
        } else {
            this.viewBinding.tvTotalLoanAmount.setText(getContext().getString(R.string.pg_emi_amount_val, AmountFormatUtils.priceWithDecimal(loanAmount.doubleValue())));
            TextView tvTotalLoanAmount2 = this.viewBinding.tvTotalLoanAmount;
            Intrinsics.checkNotNullExpressionValue(tvTotalLoanAmount2, "tvTotalLoanAmount");
            ExtensionsKt.visible(tvTotalLoanAmount2);
            TextView tvLabelTotalLoanAmount2 = this.viewBinding.tvLabelTotalLoanAmount;
            Intrinsics.checkNotNullExpressionValue(tvLabelTotalLoanAmount2, "tvLabelTotalLoanAmount");
            ExtensionsKt.visible(tvLabelTotalLoanAmount2);
        }
        if (TextUtils.isEmpty(amount) || AmountFormatUtils.parseDouble(emiAmount) <= 0.0d) {
            TextView tvAmount = this.viewBinding.tvAmount;
            Intrinsics.checkNotNullExpressionValue(tvAmount, "tvAmount");
            ExtensionsKt.gone(tvAmount);
            TextView tvAmountTitle = this.viewBinding.tvAmountTitle;
            Intrinsics.checkNotNullExpressionValue(tvAmountTitle, "tvAmountTitle");
            ExtensionsKt.gone(tvAmountTitle);
        } else {
            this.viewBinding.tvAmount.setText(getContext().getString(R.string.pg_emi_amount_val, AmountFormatUtils.priceWithDecimal(amount)));
            TextView tvAmount2 = this.viewBinding.tvAmount;
            Intrinsics.checkNotNullExpressionValue(tvAmount2, "tvAmount");
            ExtensionsKt.visible(tvAmount2);
            TextView tvAmountTitle2 = this.viewBinding.tvAmountTitle;
            Intrinsics.checkNotNullExpressionValue(tvAmountTitle2, "tvAmountTitle");
            ExtensionsKt.visible(tvAmountTitle2);
        }
        if (TextUtils.isEmpty(emiAmount) || AmountFormatUtils.parseDouble(emiAmount) <= 0.0d) {
            TextView tvEmiAmount = this.viewBinding.tvEmiAmount;
            Intrinsics.checkNotNullExpressionValue(tvEmiAmount, "tvEmiAmount");
            ExtensionsKt.gone(tvEmiAmount);
            TextView tvEmiAmountTitle = this.viewBinding.tvEmiAmountTitle;
            Intrinsics.checkNotNullExpressionValue(tvEmiAmountTitle, "tvEmiAmountTitle");
            ExtensionsKt.gone(tvEmiAmountTitle);
        } else {
            this.viewBinding.tvEmiAmount.setText(getContext().getString(R.string.pg_emi_amount_val, AmountFormatUtils.priceWithDecimal(emiAmount)));
            TextView tvEmiAmount2 = this.viewBinding.tvEmiAmount;
            Intrinsics.checkNotNullExpressionValue(tvEmiAmount2, "tvEmiAmount");
            ExtensionsKt.visible(tvEmiAmount2);
            TextView tvEmiAmountTitle2 = this.viewBinding.tvEmiAmountTitle;
            Intrinsics.checkNotNullExpressionValue(tvEmiAmountTitle2, "tvEmiAmountTitle");
            ExtensionsKt.visible(tvEmiAmountTitle2);
            this.viewBinding.tvEmiAmountTitle.setContentDescription(SDKUtility.wordInAString(getContext().getString(R.string.pg_emi_amount_label), "EMI"));
        }
        if (TextUtils.isEmpty(emiCashback) || AmountFormatUtils.parseDouble(emiCashback) <= 0.0d) {
            this.viewController.getEmiGratificationVisibility().set(8);
        } else {
            this.viewBinding.tvEmiCashback.setText(getContext().getString(R.string.pg_emi_amount_val, AmountFormatUtils.priceWithDecimal(emiCashback)));
            this.viewController.getEmiGratificationVisibility().set(0);
        }
        if (TextUtils.isEmpty(emiDiscount) || AmountFormatUtils.parseDouble(emiDiscount) <= 0.0d) {
            this.viewController.getEmiDiscountVisibility().set(8);
            TextView textView = this.viewBinding.tvEmiCashbackTitle;
            textView.setContentDescription(SDKUtility.wordInAString(textView.getText().toString(), "EMI"));
        } else {
            this.viewBinding.tvEmiDiscount.setText(getContext().getString(R.string.pg_emi_amount_val, AmountFormatUtils.priceWithDecimal(emiDiscount)));
            ExtensionsKt.visible(this.viewController.getEmiDiscountVisibility());
        }
        if (!TextUtils.isEmpty(additionalcashback) && AmountFormatUtils.parseDouble(additionalcashback) > 0.0d) {
            if (planKind == PlanType.STD) {
                this.viewController.getCashBackVisibility().set(0);
                this.viewController.getDiscountVisibility().set(8);
                this.viewBinding.tvStdCashback.setText(getContext().getString(R.string.pg_emi_amount_val, AmountFormatUtils.priceWithDecimal(additionalcashback)));
            } else {
                this.viewController.getCashBackVisibility().set(8);
                this.viewBinding.tvAdditionalCashback.setText(getContext().getString(R.string.pg_emi_amount_val, AmountFormatUtils.priceWithDecimal(additionalcashback)));
                this.viewController.getDiscountVisibility().set(0);
                this.viewBinding.tvAdditionalCashbackTitle.setText(getContext().getString(R.string.pg_additional_cashback));
            }
        }
        if (TextUtils.isEmpty(interest) || AmountFormatUtils.parseDouble(interest) < 0.0d || TextUtils.isEmpty(month) || AmountFormatUtils.parseInt(month) <= 0) {
            TextView tvInterestRate = this.viewBinding.tvInterestRate;
            Intrinsics.checkNotNullExpressionValue(tvInterestRate, "tvInterestRate");
            ExtensionsKt.gone(tvInterestRate);
        } else {
            this.viewBinding.tvInterestRate.setText(getContext().getString(R.string.pg_emi_details_new, interest, month));
            TextView tvInterestRate2 = this.viewBinding.tvInterestRate;
            Intrinsics.checkNotNullExpressionValue(tvInterestRate2, "tvInterestRate");
            ExtensionsKt.visible(tvInterestRate2);
        }
        if ((DirectPaymentBL.getInstance().isLinkEMIFlow() || !(DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() == null)) && !TextUtils.isEmpty(emiAmount)) {
            TextView tvChangePlan = this.viewBinding.tvChangePlan;
            Intrinsics.checkNotNullExpressionValue(tvChangePlan, "tvChangePlan");
            ExtensionsKt.gone(tvChangePlan);
            ImageView imgEmiCross = this.viewBinding.imgEmiCross;
            Intrinsics.checkNotNullExpressionValue(imgEmiCross, "imgEmiCross");
            ExtensionsKt.gone(imgEmiCross);
        } else if (isCrossVisible) {
            ImageView imgEmiCross2 = this.viewBinding.imgEmiCross;
            Intrinsics.checkNotNullExpressionValue(imgEmiCross2, "imgEmiCross");
            ExtensionsKt.visible(imgEmiCross2);
        } else {
            ImageView imgEmiCross3 = this.viewBinding.imgEmiCross;
            Intrinsics.checkNotNullExpressionValue(imgEmiCross3, "imgEmiCross");
            ExtensionsKt.gone(imgEmiCross3);
        }
        if (!TextUtils.isEmpty(emiAmount) && AmountFormatUtils.parseDouble(emiAmount) <= 0.0d && !TextUtils.isEmpty(additionalcashback) && AmountFormatUtils.parseDouble(additionalcashback) <= 0.0d) {
            this.isDetailsShown = false;
            hideDetail();
        }
        if ((effectivePrice != null ? effectivePrice.doubleValue() : 0.0d) > 0.0d) {
            Intrinsics.checkNotNull(effectivePrice);
            dDoubleValue = effectivePrice.doubleValue();
        } else {
            dDoubleValue = AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null));
            if (ExtensionsKt.isNotNullNotBlank(emiCashback)) {
                dDoubleValue -= AmountFormatUtils.parseDouble(emiCashback);
            }
            if (ExtensionsKt.isNotNullNotBlank(additionalcashback)) {
                dDoubleValue -= AmountFormatUtils.parseDouble(additionalcashback);
            }
        }
        if (dDoubleValue > 0.0d) {
            this.viewController.getEffectivePriceVisibility().set(0);
            this.viewBinding.tvEffectivePrice.setText(getContext().getString(R.string.pg_emi_amount_val, AmountFormatUtils.priceWithDecimal(dDoubleValue)));
        } else {
            this.viewController.getEffectivePriceVisibility().set(8);
        }
        this.viewController.getValueBold().set(planKind != PlanType.STD);
    }

    public final void showDetail() {
        if (this.isDetailsShown) {
            View root = this.viewBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ExtensionsKt.visible(root);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EMIDetailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ EMIDetailView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EMIDetailView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isDetailsShown = true;
        EmiDetailViewBinding emiDetailViewBinding = (EmiDetailViewBinding) androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(context), R.layout.emi_detail_view, this, true);
        this.viewBinding = emiDetailViewBinding;
        EMIDetailsViewViewController eMIDetailsViewViewController = new EMIDetailsViewViewController();
        this.viewController = eMIDetailsViewViewController;
        emiDetailViewBinding.setViewController(eMIDetailsViewViewController);
    }
}
