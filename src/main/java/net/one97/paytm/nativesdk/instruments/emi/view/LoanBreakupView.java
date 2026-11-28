package net.one97.paytm.nativesdk.instruments.emi.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.common.model.AppliedOfferDisplayItem;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.TenureDetail;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.LayoutLoanBreakupViewBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.H5BottomSheet;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001,B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000bJ*\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u000fJ\u0018\u0010\u001c\u001a\u00020\u00132\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u000fJ\u0006\u0010\u001e\u001a\u00020\u0013J\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020%H\u0002J\u0010\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00060\u0011R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/view/LoanBreakupView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "collapsible", "", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/LayoutLoanBreakupViewBinding;", "emiConvenienceFee", "", "visibilityController", "Lnet/one97/paytm/nativesdk/instruments/emi/view/LoanBreakupView$VisibilityController;", "onFinishInflate", "", "showOfferDisclaimer", "show", "setData", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "finalDetailsScreen", "convenienceFee", "platformFee", "showConvenienceFeeText", "feeAmount", "hideConvenienceFeeText", "setLoanBreakupViewInfoOnClickListener", "onClickListener", "Landroid/view/View$OnClickListener;", "renderVoucherOffers", "voucherOffers", "", "Lnet/one97/paytm/nativesdk/common/model/AppliedOfferDisplayItem;", "buildVoucherOfferText", "", "offer", "openTncBottomSheet", "tncUrl", "", "VisibilityController", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoanBreakupView extends FrameLayout {
    public static final int $stable = 8;
    private final boolean collapsible;
    private double emiConvenienceFee;
    private final LayoutLoanBreakupViewBinding viewBinding;
    private final VisibilityController visibilityController;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/view/LoanBreakupView$VisibilityController;", "", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/emi/view/LoanBreakupView;)V", "priceVisibility", "Landroidx/databinding/ObservableInt;", "getPriceVisibility", "()Landroidx/databinding/ObservableInt;", "convenienceFeeVisibility", "getConvenienceFeeVisibility", "platformFeeVisibilityController", "getPlatformFeeVisibilityController", "interestChargedVisibility", "getInterestChargedVisibility", "emiCashbackVisibilityController", "getEmiCashbackVisibilityController", "emiDiscountVisibilityController", "getEmiDiscountVisibilityController", "offerDisclaimerVisibilityController", "getOfferDisclaimerVisibilityController", "bankOfferCashbackController", "getBankOfferCashbackController", "bankOfferDiscountController", "getBankOfferDiscountController", "totalPayableAmountVisibilityController", "getTotalPayableAmountVisibilityController", "effectivePriceVisibilityController", "getEffectivePriceVisibilityController", "collapsibleTextViewDrawable", "getCollapsibleTextViewDrawable", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class VisibilityController {
        private final ObservableInt priceVisibility = new ObservableInt(8);
        private final ObservableInt convenienceFeeVisibility = new ObservableInt(8);
        private final ObservableInt platformFeeVisibilityController = new ObservableInt(8);
        private final ObservableInt interestChargedVisibility = new ObservableInt(8);
        private final ObservableInt emiCashbackVisibilityController = new ObservableInt(8);
        private final ObservableInt emiDiscountVisibilityController = new ObservableInt(8);
        private final ObservableInt offerDisclaimerVisibilityController = new ObservableInt(8);
        private final ObservableInt bankOfferCashbackController = new ObservableInt(8);
        private final ObservableInt bankOfferDiscountController = new ObservableInt(8);
        private final ObservableInt totalPayableAmountVisibilityController = new ObservableInt(8);
        private final ObservableInt effectivePriceVisibilityController = new ObservableInt(8);
        private final ObservableInt collapsibleTextViewDrawable = new ObservableInt(R.drawable.ll_arrow_down_drawable);

        public VisibilityController() {
        }

        public final ObservableInt getBankOfferCashbackController() {
            return this.bankOfferCashbackController;
        }

        public final ObservableInt getBankOfferDiscountController() {
            return this.bankOfferDiscountController;
        }

        public final ObservableInt getCollapsibleTextViewDrawable() {
            return this.collapsibleTextViewDrawable;
        }

        public final ObservableInt getConvenienceFeeVisibility() {
            return this.convenienceFeeVisibility;
        }

        public final ObservableInt getEffectivePriceVisibilityController() {
            return this.effectivePriceVisibilityController;
        }

        public final ObservableInt getEmiCashbackVisibilityController() {
            return this.emiCashbackVisibilityController;
        }

        public final ObservableInt getEmiDiscountVisibilityController() {
            return this.emiDiscountVisibilityController;
        }

        public final ObservableInt getInterestChargedVisibility() {
            return this.interestChargedVisibility;
        }

        public final ObservableInt getOfferDisclaimerVisibilityController() {
            return this.offerDisclaimerVisibilityController;
        }

        public final ObservableInt getPlatformFeeVisibilityController() {
            return this.platformFeeVisibilityController;
        }

        public final ObservableInt getPriceVisibility() {
            return this.priceVisibility;
        }

        public final ObservableInt getTotalPayableAmountVisibilityController() {
            return this.totalPayableAmountVisibilityController;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoanBreakupView(Context context, AttributeSet attr) {
        this(context, attr, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    private final CharSequence buildVoucherOfferText(AppliedOfferDisplayItem offer) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) offer.getOfferText());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(SafeColors.color(context, Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong)), length, spannableStringBuilder.length(), 33);
        final String tncUrl = offer.getTncUrl();
        if (tncUrl != null && !StringsKt.isBlank(tncUrl)) {
            spannableStringBuilder.append((CharSequence) "  ");
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) getContext().getString(R.string.pg_view_tnc));
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView.buildVoucherOfferText.1
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    LoanBreakupView.this.openTncBottomSheet(tncUrl);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds2) {
                    Intrinsics.checkNotNullParameter(ds2, "ds");
                    Context context2 = LoanBreakupView.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ds2.setColor(SafeColors.color(context2, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
                    ds2.setUnderlineText(false);
                    ds2.setFakeBoldText(true);
                }
            }, length2, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFinishInflate$lambda$0(LoanBreakupView loanBreakupView, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ConstraintLayout loanBreakupCollapsibleView = loanBreakupView.viewBinding.loanBreakupCollapsibleView;
        Intrinsics.checkNotNullExpressionValue(loanBreakupCollapsibleView, "loanBreakupCollapsibleView");
        if (loanBreakupCollapsibleView.getVisibility() == 0) {
            ConstraintLayout loanBreakupCollapsibleView2 = loanBreakupView.viewBinding.loanBreakupCollapsibleView;
            Intrinsics.checkNotNullExpressionValue(loanBreakupCollapsibleView2, "loanBreakupCollapsibleView");
            ExtensionsKt.gone(loanBreakupCollapsibleView2);
            loanBreakupView.visibilityController.getCollapsibleTextViewDrawable().set(R.drawable.ll_arrow_up);
        } else {
            ConstraintLayout loanBreakupCollapsibleView3 = loanBreakupView.viewBinding.loanBreakupCollapsibleView;
            Intrinsics.checkNotNullExpressionValue(loanBreakupCollapsibleView3, "loanBreakupCollapsibleView");
            ExtensionsKt.visible(loanBreakupCollapsibleView3);
            loanBreakupView.visibilityController.getCollapsibleTextViewDrawable().set(R.drawable.ll_arrow_down_drawable);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openTncBottomSheet(String tncUrl) {
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            return;
        }
        H5BottomSheet h5BottomSheet = new H5BottomSheet(new H5BottomSheet.OnCloseListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView$openTncBottomSheet$sheet$1
            @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.H5BottomSheet.OnCloseListener
            public void onClosed() {
            }
        });
        Bundle bundle = new Bundle();
        bundle.putString(SDKConstants.WEB_VIEW_URL, tncUrl);
        h5BottomSheet.setArguments(bundle);
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        h5BottomSheet.show(supportFragmentManager, "emiOfferTncSheet");
    }

    private final void renderVoucherOffers(List<AppliedOfferDisplayItem> voucherOffers) {
        LinearLayout voucherOffersContainer = this.viewBinding.voucherOffersContainer;
        Intrinsics.checkNotNullExpressionValue(voucherOffersContainer, "voucherOffersContainer");
        voucherOffersContainer.removeAllViews();
        if (voucherOffers.isEmpty()) {
            ExtensionsKt.gone(voucherOffersContainer);
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i10 = 0;
        for (Object obj : voucherOffers) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AppliedOfferDisplayItem appliedOfferDisplayItem = (AppliedOfferDisplayItem) obj;
            if (i10 > 0) {
                layoutInflaterFrom.inflate(R.layout.layout_emi_voucher_offer_separator, (ViewGroup) voucherOffersContainer, true);
            }
            View viewInflate = layoutInflaterFrom.inflate(R.layout.layout_emi_voucher_offer_row, (ViewGroup) voucherOffersContainer, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.tvVoucherOfferText);
            textView.setText(buildVoucherOfferText(appliedOfferDisplayItem));
            String tncUrl = appliedOfferDisplayItem.getTncUrl();
            if (tncUrl != null && !StringsKt.isBlank(tncUrl)) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            voucherOffersContainer.addView(viewInflate);
            i10 = i11;
        }
        ExtensionsKt.visible(voucherOffersContainer);
    }

    public static /* synthetic */ void setData$default(LoanBreakupView loanBreakupView, EmiDetailsModel emiDetailsModel, boolean z10, double d10, double d11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            d10 = 0.0d;
        }
        if ((i10 & 8) != 0) {
            d11 = 0.0d;
        }
        loanBreakupView.setData(emiDetailsModel, z10, d10, d11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConvenienceFeeText$lambda$2$lambda$1(Context context, double d10, View view) {
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        verticalFeeUtility.showChargesInfoDetailBottomSheet(context, true, String.valueOf(d10), String.valueOf(verticalFeeUtility.getPlatformFee()));
    }

    public final void hideConvenienceFeeText() {
        TextView tvConvFeeNoteReviewScreen = this.viewBinding.tvConvFeeNoteReviewScreen;
        Intrinsics.checkNotNullExpressionValue(tvConvFeeNoteReviewScreen, "tvConvFeeNoteReviewScreen");
        ExtensionsKt.gone(tvConvFeeNoteReviewScreen);
        RelativeLayout rlFeeNote = this.viewBinding.rlFeeNote;
        Intrinsics.checkNotNullExpressionValue(rlFeeNote, "rlFeeNote");
        ExtensionsKt.gone(rlFeeNote);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (!this.collapsible) {
            this.visibilityController.getCollapsibleTextViewDrawable().set(-1);
            return;
        }
        this.visibilityController.getCollapsibleTextViewDrawable().set(R.drawable.ll_arrow_up);
        TextView tvLoanBreakTitle = this.viewBinding.tvLoanBreakTitle;
        Intrinsics.checkNotNullExpressionValue(tvLoanBreakTitle, "tvLoanBreakTitle");
        ExtensionsKt.setSafeOnClickListener(tvLoanBreakTitle, new Function1() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoanBreakupView.onFinishInflate$lambda$0(this.njNibPNp, (View) obj);
            }
        });
    }

    public final void setData(EmiDetailsModel emiDetailsModel, boolean finalDetailsScreen, double convenienceFee, double platformFee) {
        String string;
        Tenure tenure;
        Integer value;
        String string2;
        Intrinsics.checkNotNullParameter(emiDetailsModel, "emiDetailsModel");
        this.emiConvenienceFee = convenienceFee;
        ConstraintLayout loanDetailsContainer = this.viewBinding.loanDetailsContainer;
        Intrinsics.checkNotNullExpressionValue(loanDetailsContainer, "loanDetailsContainer");
        ExtensionsKt.visible(loanDetailsContainer);
        TextView textView = this.viewBinding.tvLoanAmountValueNew;
        Context context = getContext();
        int i10 = R.string.pg_emi_amount_val;
        textView.setText(context.getString(i10, AmountFormatUtils.priceWithDecimal(emiDetailsModel.getLoanAmount())));
        TextView textView2 = this.viewBinding.tvEmiPlanNew;
        Context context2 = getContext();
        int i11 = R.string.pg_emi_plan_details_text;
        String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(emiDetailsModel.getEmiPerMonth());
        TenureDetail tenureDetails = emiDetailsModel.getTenureDetails();
        if (tenureDetails == null || (tenure = tenureDetails.getTenure()) == null || (value = tenure.getValue()) == null || (string2 = value.toString()) == null || (string = StringsKt.trim((CharSequence) string2).toString()) == null) {
            string = "";
        }
        textView2.setText(context2.getString(i11, strPriceWithDecimal, string));
        renderVoucherOffers(emiDetailsModel.getVoucherOffers());
        if (ExtensionsKt.safeDouble(Double.valueOf(emiDetailsModel.getInterestRate())) == 0.0d && ExtensionsKt.safeDouble(Double.valueOf(emiDetailsModel.getEmiGratificationCashbackAmount())) == 0.0d && ExtensionsKt.safeDouble(Double.valueOf(emiDetailsModel.getEmiGratificationDiscountAmount())) == 0.0d && ExtensionsKt.safeDouble(Double.valueOf(emiDetailsModel.getBankOfferGratificationDiscountAmount())) == 0.0d && ExtensionsKt.safeDouble(Double.valueOf(emiDetailsModel.getBankOfferGratificationCashbackAmount())) == 0.0d) {
            LinearLayout loanBreakUpContainer = this.viewBinding.loanBreakUpContainer;
            Intrinsics.checkNotNullExpressionValue(loanBreakUpContainer, "loanBreakUpContainer");
            ExtensionsKt.gone(loanBreakUpContainer);
            return;
        }
        LinearLayout loanBreakUpContainer2 = this.viewBinding.loanBreakUpContainer;
        Intrinsics.checkNotNullExpressionValue(loanBreakUpContainer2, "loanBreakUpContainer");
        ExtensionsKt.visible(loanBreakUpContainer2);
        if (ExtensionsKt.safeDouble(Double.valueOf(emiDetailsModel.getEmiGratificationDiscountAmount())) > 0.0d) {
            ExtensionsKt.visible(this.visibilityController.getEmiDiscountVisibilityController());
            this.viewBinding.tvEmiDiscount.setText(getContext().getString(i10, ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel.getEmiGratificationDiscountAmount()))));
        } else {
            ExtensionsKt.gone(this.visibilityController.getEmiDiscountVisibilityController());
        }
        if (ExtensionsKt.safeDouble(Double.valueOf(emiDetailsModel.getEmiGratificationCashbackAmount())) > 0.0d) {
            ExtensionsKt.visible(this.visibilityController.getEmiCashbackVisibilityController());
            this.viewBinding.tvEmiCashback.setText(getContext().getString(i10, ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel.getEmiGratificationCashbackAmount()))));
        } else {
            ExtensionsKt.gone(this.visibilityController.getEmiCashbackVisibilityController());
        }
        ExtensionsKt.gone(this.visibilityController.getInterestChargedVisibility());
        if (finalDetailsScreen) {
            ExtensionsKt.visible(this.visibilityController.getPriceVisibility());
            this.viewBinding.tvPrice.setText(getContext().getString(i10, AmountFormatUtils.priceWithDecimal(emiDetailsModel.getOriginalAmount())));
            ExtensionsKt.gone(this.visibilityController.getTotalPayableAmountVisibilityController());
            ExtensionsKt.visible(this.visibilityController.getTotalPayableAmountVisibilityController());
            this.viewBinding.tvTotalPayableAmount1.setText(getContext().getString(i10, AmountFormatUtils.priceWithDecimal(emiDetailsModel.getTotalAmountWithInterest())));
            this.viewBinding.tvTotalAmountAdditionalInfo.setText(getContext().getString(R.string.pg_total_payable_amount_additional_info, AmountFormatUtils.priceWithDecimal(emiDetailsModel.getTotalInterest()), String.valueOf(emiDetailsModel.getInterestRate())));
        } else {
            ExtensionsKt.gone(this.visibilityController.getPriceVisibility());
            ExtensionsKt.visible(this.visibilityController.getInterestChargedVisibility());
            this.viewBinding.tvTotalInterest.setText(getContext().getString(i10, AmountFormatUtils.priceWithDecimal(emiDetailsModel.getTotalInterest())));
            ExtensionsKt.gone(this.visibilityController.getTotalPayableAmountVisibilityController());
        }
        ExtensionsKt.gone(this.visibilityController.getBankOfferCashbackController());
        if (ExtensionsKt.safeDouble(Double.valueOf(emiDetailsModel.getBankOfferGratificationDiscountAmount())) > 0.0d) {
            ExtensionsKt.visible(this.visibilityController.getBankOfferDiscountController());
            this.viewBinding.tvAdditionalDiscount.setText(getContext().getString(i10, ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel.getBankOfferGratificationDiscountAmount()))));
        } else {
            ExtensionsKt.gone(this.visibilityController.getBankOfferDiscountController());
        }
        if (ExtensionsKt.safeDouble(Double.valueOf(emiDetailsModel.getBankOfferGratificationCashbackAmount())) > 0.0d) {
            ExtensionsKt.visible(this.visibilityController.getBankOfferCashbackController());
            this.viewBinding.tvAdditionalCashback.setText(getContext().getString(i10, ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel.getBankOfferGratificationCashbackAmount()))));
        } else {
            ExtensionsKt.gone(this.visibilityController.getBankOfferCashbackController());
        }
        this.viewBinding.separator2.setVisibility(0);
        ExtensionsKt.visible(this.visibilityController.getEffectivePriceVisibilityController());
        this.viewBinding.tvEffectivePriceNew.setText(getContext().getString(i10, AmountFormatUtils.priceWithDecimal(ExtensionsKt.safeDouble(emiDetailsModel.getEffectiveAmount()))));
        if (emiDetailsModel.isItemBasedOffer()) {
            this.viewBinding.tvLabelEffectivePriceNew.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_info_subs, 0);
            this.viewBinding.tvLabelEffectivePriceNew.setClickable(true);
        } else {
            this.viewBinding.tvLabelEffectivePriceNew.setCompoundDrawables(null, null, null, null);
            this.viewBinding.tvLabelEffectivePriceNew.setClickable(false);
            this.viewBinding.tvLabelEffectivePriceNew.setOnClickListener(null);
        }
        if (!ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled()) {
            hideConvenienceFeeText();
            return;
        }
        TextView tvConvFeeNoteReviewScreen = this.viewBinding.tvConvFeeNoteReviewScreen;
        Intrinsics.checkNotNullExpressionValue(tvConvFeeNoteReviewScreen, "tvConvFeeNoteReviewScreen");
        ExtensionsKt.visible(tvConvFeeNoteReviewScreen);
        RelativeLayout rlFeeNote = this.viewBinding.rlFeeNote;
        Intrinsics.checkNotNullExpressionValue(rlFeeNote, "rlFeeNote");
        ExtensionsKt.gone(rlFeeNote);
        if (convenienceFee > 0.0d) {
            showConvenienceFeeText(getContext(), convenienceFee);
            return;
        }
        TextView textView3 = this.viewBinding.tvConvFeeNoteReviewScreen;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView3.setText(PaymentCalcUtils.getConvenienceFeeSpannableString(context3));
    }

    public final void setLoanBreakupViewInfoOnClickListener(final View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.viewBinding.tvLabelEffectivePriceNew.setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView.setLoanBreakupViewInfoOnClickListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0L, 1, null);
            }

            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View v10) {
                onClickListener.onClick(v10);
            }
        });
    }

    public final void showConvenienceFeeText(final Context context, final double feeAmount) {
        if (context == null || feeAmount <= 0.0d) {
            return;
        }
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        if (verticalFeeUtility.getPlatformFee() <= 0.0d) {
            RelativeLayout rlFeeNote = this.viewBinding.rlFeeNote;
            Intrinsics.checkNotNullExpressionValue(rlFeeNote, "rlFeeNote");
            ExtensionsKt.gone(rlFeeNote);
            TextView tvConvFeeNoteReviewScreen = this.viewBinding.tvConvFeeNoteReviewScreen;
            Intrinsics.checkNotNullExpressionValue(tvConvFeeNoteReviewScreen, "tvConvFeeNoteReviewScreen");
            ExtensionsKt.visible(tvConvFeeNoteReviewScreen);
            this.viewBinding.tvConvFeeNoteReviewScreen.setText(PaymentCalcUtils.getConvenienceFeeSpannableString(context, feeAmount));
            this.emiConvenienceFee = feeAmount;
            return;
        }
        this.viewBinding.imvFeeInfo.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoanBreakupView.showConvenienceFeeText$lambda$2$lambda$1(context, feeAmount, view);
            }
        });
        this.viewBinding.tvFeeAmount.setText(context.getString(R.string.pg_emi_amount_val, ExtensionsKt.priceWithDecimal(Double.valueOf(feeAmount + verticalFeeUtility.getPlatformFee()))));
        RelativeLayout rlFeeNote2 = this.viewBinding.rlFeeNote;
        Intrinsics.checkNotNullExpressionValue(rlFeeNote2, "rlFeeNote");
        ExtensionsKt.visible(rlFeeNote2);
        TextView tvConvFeeNoteReviewScreen2 = this.viewBinding.tvConvFeeNoteReviewScreen;
        Intrinsics.checkNotNullExpressionValue(tvConvFeeNoteReviewScreen2, "tvConvFeeNoteReviewScreen");
        ExtensionsKt.gone(tvConvFeeNoteReviewScreen2);
    }

    public final void showOfferDisclaimer(boolean show) {
        if (show && (ExtensionsKt.isVisible(this.visibilityController.getBankOfferCashbackController()) || ExtensionsKt.isVisible(this.visibilityController.getBankOfferDiscountController()) || ExtensionsKt.isVisible(this.visibilityController.getEmiCashbackVisibilityController()) || ExtensionsKt.isVisible(this.visibilityController.getEmiDiscountVisibilityController()))) {
            ExtensionsKt.visible(this.visibilityController.getOfferDisclaimerVisibilityController());
        } else {
            ExtensionsKt.gone(this.visibilityController.getOfferDisclaimerVisibilityController());
        }
    }

    public /* synthetic */ LoanBreakupView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoanBreakupView(Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        LayoutLoanBreakupViewBinding layoutLoanBreakupViewBinding = (LayoutLoanBreakupViewBinding) androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(context), R.layout.layout_loan_breakup_view, this, true);
        this.viewBinding = layoutLoanBreakupViewBinding;
        VisibilityController visibilityController = new VisibilityController();
        this.visibilityController = visibilityController;
        layoutLoanBreakupViewBinding.setVisibilityController(visibilityController);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attr, R.styleable.LoanBreakupView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.collapsible = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LoanBreakupView_collapsible, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
