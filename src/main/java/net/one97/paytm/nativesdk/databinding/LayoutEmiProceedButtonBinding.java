package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutEmiProceedButtonBinding extends VI3TfJlk {
    public final Button btnProceedWithSelectedPlan;
    public final ConstraintLayout buttonContainer;
    public final LottieAnimationView emiProceedLoading;
    public final LinearLayout tncLayout;
    public final TextView tvTnC;

    public LayoutEmiProceedButtonBinding(Object obj, View view, int i10, Button button, ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i10);
        this.btnProceedWithSelectedPlan = button;
        this.buttonContainer = constraintLayout;
        this.emiProceedLoading = lottieAnimationView;
        this.tncLayout = linearLayout;
        this.tvTnC = textView;
    }

    public static LayoutEmiProceedButtonBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutEmiProceedButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutEmiProceedButtonBinding bind(View view, Object obj) {
        return (LayoutEmiProceedButtonBinding) VI3TfJlk.bind(obj, view, R.layout.layout_emi_proceed_button);
    }

    @Deprecated
    public static LayoutEmiProceedButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutEmiProceedButtonBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_proceed_button, viewGroup, z10, obj);
    }

    public static LayoutEmiProceedButtonBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutEmiProceedButtonBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutEmiProceedButtonBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_proceed_button, null, false, obj);
    }
}
