package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentEmiItemWiseSubventionDetailsBinding extends VI3TfJlk {
    public final Guideline glLeft;
    public final Guideline glRight;
    public final ImageView imgCancel;
    public final View line1;
    public final ConstraintLayout loanDetailsContainer;
    public final ConstraintLayout mainLayout;
    public final ConstraintLayout otherOfferDetailsContainer;
    public final RecyclerView rvItemWiseList;
    public final View spacer1;
    public final AppCompatTextView tvFinalEffectivePriceEmi;
    public final AppCompatTextView tvFinalEffectivePriceEmiLable;
    public final AppCompatTextView tvHeading;
    public final AppCompatTextView tvInterestRateDetails;
    public final AppCompatTextView tvLoanAmount;
    public final AppCompatTextView tvLoanAmountLabel;
    public final AppCompatTextView tvTotalEffectivePriceOffer;
    public final AppCompatTextView tvTotalEffectivePriceOfferLabel;
    public final AppCompatTextView tvTotalPayableAmount;
    public final AppCompatTextView tvTotalPayableAmountLabel;
    public final AppCompatTextView tvTotalPayableAmountOffer;
    public final AppCompatTextView tvTotalPayableAmountOfferLable;

    public FragmentEmiItemWiseSubventionDetailsBinding(Object obj, View view, int i10, Guideline guideline, Guideline guideline2, ImageView imageView, View view2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, RecyclerView recyclerView, View view3, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6, AppCompatTextView appCompatTextView7, AppCompatTextView appCompatTextView8, AppCompatTextView appCompatTextView9, AppCompatTextView appCompatTextView10, AppCompatTextView appCompatTextView11, AppCompatTextView appCompatTextView12) {
        super(obj, view, i10);
        this.glLeft = guideline;
        this.glRight = guideline2;
        this.imgCancel = imageView;
        this.line1 = view2;
        this.loanDetailsContainer = constraintLayout;
        this.mainLayout = constraintLayout2;
        this.otherOfferDetailsContainer = constraintLayout3;
        this.rvItemWiseList = recyclerView;
        this.spacer1 = view3;
        this.tvFinalEffectivePriceEmi = appCompatTextView;
        this.tvFinalEffectivePriceEmiLable = appCompatTextView2;
        this.tvHeading = appCompatTextView3;
        this.tvInterestRateDetails = appCompatTextView4;
        this.tvLoanAmount = appCompatTextView5;
        this.tvLoanAmountLabel = appCompatTextView6;
        this.tvTotalEffectivePriceOffer = appCompatTextView7;
        this.tvTotalEffectivePriceOfferLabel = appCompatTextView8;
        this.tvTotalPayableAmount = appCompatTextView9;
        this.tvTotalPayableAmountLabel = appCompatTextView10;
        this.tvTotalPayableAmountOffer = appCompatTextView11;
        this.tvTotalPayableAmountOfferLable = appCompatTextView12;
    }

    public static FragmentEmiItemWiseSubventionDetailsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentEmiItemWiseSubventionDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentEmiItemWiseSubventionDetailsBinding bind(View view, Object obj) {
        return (FragmentEmiItemWiseSubventionDetailsBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_emi_item_wise_subvention_details);
    }

    @Deprecated
    public static FragmentEmiItemWiseSubventionDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentEmiItemWiseSubventionDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_emi_item_wise_subvention_details, viewGroup, z10, obj);
    }

    public static FragmentEmiItemWiseSubventionDetailsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentEmiItemWiseSubventionDetailsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEmiItemWiseSubventionDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_emi_item_wise_subvention_details, null, false, obj);
    }
}
