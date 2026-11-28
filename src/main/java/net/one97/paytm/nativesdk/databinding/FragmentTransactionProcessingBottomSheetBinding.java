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
public abstract class FragmentTransactionProcessingBottomSheetBinding extends VI3TfJlk {
    public final LottieAnimationView ltvPaymentProcessing;
    public final ConstraintLayout rootLayout;
    public final TextView tvPaymentProcessingBottomSheetHeader;
    public final TextView tvPaymentProcessingBottomSheetText;

    public FragmentTransactionProcessingBottomSheetBinding(Object obj, View view, int i10, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ltvPaymentProcessing = lottieAnimationView;
        this.rootLayout = constraintLayout;
        this.tvPaymentProcessingBottomSheetHeader = textView;
        this.tvPaymentProcessingBottomSheetText = textView2;
    }

    public static FragmentTransactionProcessingBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentTransactionProcessingBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentTransactionProcessingBottomSheetBinding bind(View view, Object obj) {
        return (FragmentTransactionProcessingBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_transaction_processing_bottom_sheet);
    }

    @Deprecated
    public static FragmentTransactionProcessingBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentTransactionProcessingBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_transaction_processing_bottom_sheet, viewGroup, z10, obj);
    }

    public static FragmentTransactionProcessingBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentTransactionProcessingBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentTransactionProcessingBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_transaction_processing_bottom_sheet, null, false, obj);
    }
}
