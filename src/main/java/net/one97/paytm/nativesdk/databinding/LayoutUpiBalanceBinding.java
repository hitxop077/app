package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutUpiBalanceBinding extends VI3TfJlk {
    public final LottieAnimationView ltvLoadingCheckbalance;
    public final ConstraintLayout rootView;
    public final TextView tvSavedVpaCheckBalanceSavedVpa;
    public final TextView tvWalletError;

    public LayoutUpiBalanceBinding(Object obj, View view, int i10, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ltvLoadingCheckbalance = lottieAnimationView;
        this.rootView = constraintLayout;
        this.tvSavedVpaCheckBalanceSavedVpa = textView;
        this.tvWalletError = textView2;
    }

    public static LayoutUpiBalanceBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutUpiBalanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutUpiBalanceBinding bind(View view, Object obj) {
        return (LayoutUpiBalanceBinding) VI3TfJlk.bind(obj, view, R.layout.layout_upi_balance);
    }

    @Deprecated
    public static LayoutUpiBalanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutUpiBalanceBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_upi_balance, viewGroup, z10, obj);
    }

    public static LayoutUpiBalanceBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutUpiBalanceBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutUpiBalanceBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_upi_balance, null, false, obj);
    }
}
