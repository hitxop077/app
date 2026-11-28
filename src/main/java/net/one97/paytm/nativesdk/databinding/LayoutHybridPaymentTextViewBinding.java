package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutHybridPaymentTextViewBinding extends VI3TfJlk {
    public final ConstraintLayout clHybridPayment;
    public final Guideline guideline1;
    public final AppCompatImageView ivAddAmountInfo;
    public final TextView tvHybridPayText;

    public LayoutHybridPaymentTextViewBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, Guideline guideline, AppCompatImageView appCompatImageView, TextView textView) {
        super(obj, view, i10);
        this.clHybridPayment = constraintLayout;
        this.guideline1 = guideline;
        this.ivAddAmountInfo = appCompatImageView;
        this.tvHybridPayText = textView;
    }

    public static LayoutHybridPaymentTextViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutHybridPaymentTextViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutHybridPaymentTextViewBinding bind(View view, Object obj) {
        return (LayoutHybridPaymentTextViewBinding) VI3TfJlk.bind(obj, view, R.layout.layout_hybrid_payment_text_view);
    }

    @Deprecated
    public static LayoutHybridPaymentTextViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutHybridPaymentTextViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_hybrid_payment_text_view, viewGroup, z10, obj);
    }

    public static LayoutHybridPaymentTextViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutHybridPaymentTextViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutHybridPaymentTextViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_hybrid_payment_text_view, null, false, obj);
    }
}
