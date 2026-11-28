package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class CancelPaymentRetentionBinding extends VI3TfJlk {
    public final View btProceedToPay;
    public final Space buttonTopBarrier;
    public final ConstraintLayout cancelPaymentRetention;
    public final ImageView ivCrossLogo1;
    public final TextView tvCancelPaymentText;
    public final TextView tvMightMissSavingText;
    public final TextView tvProceedToPay;
    public final TextView tvSavingAmount;
    public final TextView tvWantToLeavePageText;

    public CancelPaymentRetentionBinding(Object obj, View view, int i10, View view2, Space space, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.btProceedToPay = view2;
        this.buttonTopBarrier = space;
        this.cancelPaymentRetention = constraintLayout;
        this.ivCrossLogo1 = imageView;
        this.tvCancelPaymentText = textView;
        this.tvMightMissSavingText = textView2;
        this.tvProceedToPay = textView3;
        this.tvSavingAmount = textView4;
        this.tvWantToLeavePageText = textView5;
    }

    public static CancelPaymentRetentionBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CancelPaymentRetentionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static CancelPaymentRetentionBinding bind(View view, Object obj) {
        return (CancelPaymentRetentionBinding) VI3TfJlk.bind(obj, view, R.layout.cancel_payment_retention);
    }

    @Deprecated
    public static CancelPaymentRetentionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CancelPaymentRetentionBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cancel_payment_retention, viewGroup, z10, obj);
    }

    public static CancelPaymentRetentionBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CancelPaymentRetentionBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CancelPaymentRetentionBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cancel_payment_retention, null, false, obj);
    }
}
