package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.viewmodel.DcEmiMobileNumberEligibilityCheckViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentMobileNumberInputBinding extends VI3TfJlk {
    public final Button btnProceedWithSelectedPlan;
    public final TextInputEditText etMobileNumber;
    public final ImageView imgCancel;
    public final LottieAnimationView lottieLoader;
    protected DcEmiMobileNumberEligibilityCheckViewModel mViewModel;
    public final TextInputLayout tilMobile;
    public final AppCompatTextView tvHeading;
    public final AppCompatTextView tvMobileNumberDisclaimer;

    public FragmentMobileNumberInputBinding(Object obj, View view, int i10, Button button, TextInputEditText textInputEditText, ImageView imageView, LottieAnimationView lottieAnimationView, TextInputLayout textInputLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.btnProceedWithSelectedPlan = button;
        this.etMobileNumber = textInputEditText;
        this.imgCancel = imageView;
        this.lottieLoader = lottieAnimationView;
        this.tilMobile = textInputLayout;
        this.tvHeading = appCompatTextView;
        this.tvMobileNumberDisclaimer = appCompatTextView2;
    }

    public static FragmentMobileNumberInputBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentMobileNumberInputBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public DcEmiMobileNumberEligibilityCheckViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel);

    @Deprecated
    public static FragmentMobileNumberInputBinding bind(View view, Object obj) {
        return (FragmentMobileNumberInputBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_mobile_number_input);
    }

    @Deprecated
    public static FragmentMobileNumberInputBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentMobileNumberInputBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_mobile_number_input, viewGroup, z10, obj);
    }

    public static FragmentMobileNumberInputBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentMobileNumberInputBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentMobileNumberInputBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_mobile_number_input, null, false, obj);
    }
}
