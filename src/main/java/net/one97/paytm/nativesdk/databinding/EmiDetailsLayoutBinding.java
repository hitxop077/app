package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiProceedButton;
import net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class EmiDetailsLayoutBinding extends VI3TfJlk {
    public final LoanBreakupView emiBottomSheetLoanBreakupView;
    public final ProgressBar emiPlanFetchProgress;
    public final EmiProceedButton emiProceedButton;
    public final ImageView ivBankLogo;
    public final LayoutResultNotFoundBinding listEmptyLayoutContainer;
    public final ConstraintLayout minHeightLayout;
    public final NestedScrollView nstdScroolView;
    public final RecyclerView rvEmi;
    public final TextView tvChooseMonthly;
    public final TextView tvErrorMessage;
    public final TextView tvKfsText2;
    public final TextView tvRetry;
    public final TextView tvTitleEmiPlan;

    public EmiDetailsLayoutBinding(Object obj, View view, int i10, LoanBreakupView loanBreakupView, ProgressBar progressBar, EmiProceedButton emiProceedButton, ImageView imageView, LayoutResultNotFoundBinding layoutResultNotFoundBinding, ConstraintLayout constraintLayout, NestedScrollView nestedScrollView, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.emiBottomSheetLoanBreakupView = loanBreakupView;
        this.emiPlanFetchProgress = progressBar;
        this.emiProceedButton = emiProceedButton;
        this.ivBankLogo = imageView;
        this.listEmptyLayoutContainer = layoutResultNotFoundBinding;
        this.minHeightLayout = constraintLayout;
        this.nstdScroolView = nestedScrollView;
        this.rvEmi = recyclerView;
        this.tvChooseMonthly = textView;
        this.tvErrorMessage = textView2;
        this.tvKfsText2 = textView3;
        this.tvRetry = textView4;
        this.tvTitleEmiPlan = textView5;
    }

    public static EmiDetailsLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static EmiDetailsLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static EmiDetailsLayoutBinding bind(View view, Object obj) {
        return (EmiDetailsLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.emi_details_layout);
    }

    @Deprecated
    public static EmiDetailsLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (EmiDetailsLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.emi_details_layout, viewGroup, z10, obj);
    }

    public static EmiDetailsLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static EmiDetailsLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EmiDetailsLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.emi_details_layout, null, false, obj);
    }
}
