package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentEmiBankListBinding extends VI3TfJlk {
    public final LottieAnimationView bankFlowDiscoveryLoading;
    public final Button btnBankSelectProceed;
    public final ConstraintLayout clProceedButtonContainer;
    public final ProgressBar emiFetchSubventionBankProgressbar;
    public final RecyclerView rvEmiMajorBankList;
    public final TextView tvErrorMessage;

    public FragmentEmiBankListBinding(Object obj, View view, int i10, LottieAnimationView lottieAnimationView, Button button, ConstraintLayout constraintLayout, ProgressBar progressBar, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i10);
        this.bankFlowDiscoveryLoading = lottieAnimationView;
        this.btnBankSelectProceed = button;
        this.clProceedButtonContainer = constraintLayout;
        this.emiFetchSubventionBankProgressbar = progressBar;
        this.rvEmiMajorBankList = recyclerView;
        this.tvErrorMessage = textView;
    }

    public static FragmentEmiBankListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentEmiBankListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentEmiBankListBinding bind(View view, Object obj) {
        return (FragmentEmiBankListBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_emi_bank_list);
    }

    @Deprecated
    public static FragmentEmiBankListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentEmiBankListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_emi_bank_list, viewGroup, z10, obj);
    }

    public static FragmentEmiBankListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentEmiBankListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEmiBankListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_emi_bank_list, null, false, obj);
    }
}
