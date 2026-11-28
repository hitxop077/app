package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PgProceedButtonViewBinding extends VI3TfJlk {
    public final ConstraintLayout btnProceed;
    public final Space buttonBottomBarrier;
    public final Space buttonTopBarrier;
    public final LottieAnimationView ltvBioAuthOverlay;
    public final LottieAnimationView ltvLoading;
    public final TextView paysecurely;
    public final View proceedButtonContainer;
    public final TextView proceedText;
    public final TextView tvProceedButtonTopText;
    public final TextView txtSecondaryInfo;

    public PgProceedButtonViewBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, Space space, Space space2, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, TextView textView, View view2, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.btnProceed = constraintLayout;
        this.buttonBottomBarrier = space;
        this.buttonTopBarrier = space2;
        this.ltvBioAuthOverlay = lottieAnimationView;
        this.ltvLoading = lottieAnimationView2;
        this.paysecurely = textView;
        this.proceedButtonContainer = view2;
        this.proceedText = textView2;
        this.tvProceedButtonTopText = textView3;
        this.txtSecondaryInfo = textView4;
    }

    public static PgProceedButtonViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PgProceedButtonViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PgProceedButtonViewBinding bind(View view, Object obj) {
        return (PgProceedButtonViewBinding) VI3TfJlk.bind(obj, view, R.layout.pg_proceed_button_view);
    }

    @Deprecated
    public static PgProceedButtonViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PgProceedButtonViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.pg_proceed_button_view, viewGroup, z10, obj);
    }

    public static PgProceedButtonViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PgProceedButtonViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PgProceedButtonViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.pg_proceed_button_view, null, false, obj);
    }
}
