package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.viewmodel.EMIDetailsViewViewController;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class EmiDetailViewBinding extends VI3TfJlk {
    public final ConstraintLayout emiDetailContainer;
    public final Guideline guideline1;
    public final Guideline guideline2;
    public final ImageView imgEmiCross;
    protected EMIDetailsViewViewController mViewController;
    public final TextView tvAdditionalCashback;
    public final TextView tvAdditionalCashbackTitle;
    public final TextView tvAmount;
    public final TextView tvAmountTitle;
    public final TextView tvChangePlan;
    public final TextView tvEffectivePrice;
    public final TextView tvEmiAmount;
    public final TextView tvEmiAmountTitle;
    public final TextView tvEmiCashback;
    public final TextView tvEmiCashbackTitle;
    public final TextView tvEmiDiscount;
    public final TextView tvEmiDiscountTitle;
    public final TextView tvInterestRate;
    public final TextView tvLabelEffectivePrice;
    public final TextView tvLabelTotalLoanAmount;
    public final TextView tvStdCashback;
    public final TextView tvStdCashbackLabel;
    public final TextView tvTotalLoanAmount;

    public EmiDetailViewBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18) {
        super(obj, view, i10);
        this.emiDetailContainer = constraintLayout;
        this.guideline1 = guideline;
        this.guideline2 = guideline2;
        this.imgEmiCross = imageView;
        this.tvAdditionalCashback = textView;
        this.tvAdditionalCashbackTitle = textView2;
        this.tvAmount = textView3;
        this.tvAmountTitle = textView4;
        this.tvChangePlan = textView5;
        this.tvEffectivePrice = textView6;
        this.tvEmiAmount = textView7;
        this.tvEmiAmountTitle = textView8;
        this.tvEmiCashback = textView9;
        this.tvEmiCashbackTitle = textView10;
        this.tvEmiDiscount = textView11;
        this.tvEmiDiscountTitle = textView12;
        this.tvInterestRate = textView13;
        this.tvLabelEffectivePrice = textView14;
        this.tvLabelTotalLoanAmount = textView15;
        this.tvStdCashback = textView16;
        this.tvStdCashbackLabel = textView17;
        this.tvTotalLoanAmount = textView18;
    }

    public static EmiDetailViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static EmiDetailViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public EMIDetailsViewViewController getViewController() {
        return this.mViewController;
    }

    public abstract void setViewController(EMIDetailsViewViewController eMIDetailsViewViewController);

    @Deprecated
    public static EmiDetailViewBinding bind(View view, Object obj) {
        return (EmiDetailViewBinding) VI3TfJlk.bind(obj, view, R.layout.emi_detail_view);
    }

    @Deprecated
    public static EmiDetailViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (EmiDetailViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.emi_detail_view, viewGroup, z10, obj);
    }

    public static EmiDetailViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static EmiDetailViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EmiDetailViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.emi_detail_view, null, false, obj);
    }
}
