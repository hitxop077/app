package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutLoanBreakupViewBinding extends VI3TfJlk {
    public final Guideline gl1;
    public final Guideline gl2;
    public final ImageView imgConvFee;
    public final ImageView imgPlatformFee;
    public final AppCompatImageView imvFeeInfo;
    public final LinearLayout loanBreakUpContainer;
    public final ConstraintLayout loanBreakupCollapsibleView;
    public final ConstraintLayout loanDetailsContainer;
    protected LoanBreakupView.VisibilityController mVisibilityController;
    public final RelativeLayout rlFeeNote;
    public final View separator2;
    public final TextView tvAdditionalCashback;
    public final TextView tvAdditionalDiscount;
    public final TextView tvConvFeeNoteReviewScreen;
    public final TextView tvConvenienceFee;
    public final TextView tvConvenienceFeeLabel;
    public final TextView tvEffectivePriceNew;
    public final TextView tvEmiCashback;
    public final TextView tvEmiDiscount;
    public final TextView tvEmiPlanLabelNew;
    public final TextView tvEmiPlanNew;
    public final TextView tvFeeAmount;
    public final TextView tvFeeNote;
    public final TextView tvFeeNoteDescription;
    public final TextView tvInterestChargedDisclaimer;
    public final TextView tvLabelAdditionalCashback;
    public final TextView tvLabelAdditionalDiscount;
    public final TextView tvLabelEffectivePriceNew;
    public final TextView tvLabelEmiCashback;
    public final TextView tvLabelEmiDiscount;
    public final TextView tvLabelPrice;
    public final TextView tvLabelTotalInterest;
    public final TextView tvLabelTotalPayableAmount1;
    public final TextView tvLoanAmountLabelNew;
    public final TextView tvLoanAmountValueNew;
    public final TextView tvLoanBreakTitle;
    public final TextView tvOfferDisclaimer;
    public final TextView tvPlatformFee;
    public final TextView tvPlatformFeeLabel;
    public final TextView tvPrice;
    public final TextView tvTotalAmountAdditionalInfo;
    public final TextView tvTotalInterest;
    public final TextView tvTotalPayableAmount1;
    public final LinearLayout voucherOffersContainer;

    public LayoutLoanBreakupViewBinding(Object obj, View view, int i10, Guideline guideline, Guideline guideline2, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView, LinearLayout linearLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RelativeLayout relativeLayout, View view2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, TextView textView25, TextView textView26, TextView textView27, TextView textView28, TextView textView29, TextView textView30, TextView textView31, TextView textView32, LinearLayout linearLayout2) {
        super(obj, view, i10);
        this.gl1 = guideline;
        this.gl2 = guideline2;
        this.imgConvFee = imageView;
        this.imgPlatformFee = imageView2;
        this.imvFeeInfo = appCompatImageView;
        this.loanBreakUpContainer = linearLayout;
        this.loanBreakupCollapsibleView = constraintLayout;
        this.loanDetailsContainer = constraintLayout2;
        this.rlFeeNote = relativeLayout;
        this.separator2 = view2;
        this.tvAdditionalCashback = textView;
        this.tvAdditionalDiscount = textView2;
        this.tvConvFeeNoteReviewScreen = textView3;
        this.tvConvenienceFee = textView4;
        this.tvConvenienceFeeLabel = textView5;
        this.tvEffectivePriceNew = textView6;
        this.tvEmiCashback = textView7;
        this.tvEmiDiscount = textView8;
        this.tvEmiPlanLabelNew = textView9;
        this.tvEmiPlanNew = textView10;
        this.tvFeeAmount = textView11;
        this.tvFeeNote = textView12;
        this.tvFeeNoteDescription = textView13;
        this.tvInterestChargedDisclaimer = textView14;
        this.tvLabelAdditionalCashback = textView15;
        this.tvLabelAdditionalDiscount = textView16;
        this.tvLabelEffectivePriceNew = textView17;
        this.tvLabelEmiCashback = textView18;
        this.tvLabelEmiDiscount = textView19;
        this.tvLabelPrice = textView20;
        this.tvLabelTotalInterest = textView21;
        this.tvLabelTotalPayableAmount1 = textView22;
        this.tvLoanAmountLabelNew = textView23;
        this.tvLoanAmountValueNew = textView24;
        this.tvLoanBreakTitle = textView25;
        this.tvOfferDisclaimer = textView26;
        this.tvPlatformFee = textView27;
        this.tvPlatformFeeLabel = textView28;
        this.tvPrice = textView29;
        this.tvTotalAmountAdditionalInfo = textView30;
        this.tvTotalInterest = textView31;
        this.tvTotalPayableAmount1 = textView32;
        this.voucherOffersContainer = linearLayout2;
    }

    public static LayoutLoanBreakupViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutLoanBreakupViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public LoanBreakupView.VisibilityController getVisibilityController() {
        return this.mVisibilityController;
    }

    public abstract void setVisibilityController(LoanBreakupView.VisibilityController visibilityController);

    @Deprecated
    public static LayoutLoanBreakupViewBinding bind(View view, Object obj) {
        return (LayoutLoanBreakupViewBinding) VI3TfJlk.bind(obj, view, R.layout.layout_loan_breakup_view);
    }

    @Deprecated
    public static LayoutLoanBreakupViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutLoanBreakupViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_loan_breakup_view, viewGroup, z10, obj);
    }

    public static LayoutLoanBreakupViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutLoanBreakupViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutLoanBreakupViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_loan_breakup_view, null, false, obj);
    }
}
