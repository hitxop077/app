package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentTransactionLoaderBinding extends VI3TfJlk {
    public final View bottomSeparator1;
    public final LottieAnimationView ltvLoading;
    public final TextView tvMsg;
    public final TextView tvProcessingTitle;

    public FragmentTransactionLoaderBinding(Object obj, View view, int i10, View view2, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.bottomSeparator1 = view2;
        this.ltvLoading = lottieAnimationView;
        this.tvMsg = textView;
        this.tvProcessingTitle = textView2;
    }

    public static FragmentTransactionLoaderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentTransactionLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentTransactionLoaderBinding bind(View view, Object obj) {
        return (FragmentTransactionLoaderBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_transaction_loader);
    }

    @Deprecated
    public static FragmentTransactionLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentTransactionLoaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_transaction_loader, viewGroup, z10, obj);
    }

    public static FragmentTransactionLoaderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentTransactionLoaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentTransactionLoaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_transaction_loader, null, false, obj);
    }
}
