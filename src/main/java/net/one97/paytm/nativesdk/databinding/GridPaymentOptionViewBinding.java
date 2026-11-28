package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class GridPaymentOptionViewBinding extends VI3TfJlk {
    public final TextView errorMsg;
    public final ConstraintLayout newPaymentOptionView;
    public final RecyclerView rvGridViewPaymentOptions;
    public final TextView tvChoosePaymentSource;

    public GridPaymentOptionViewBinding(Object obj, View view, int i10, TextView textView, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView2) {
        super(obj, view, i10);
        this.errorMsg = textView;
        this.newPaymentOptionView = constraintLayout;
        this.rvGridViewPaymentOptions = recyclerView;
        this.tvChoosePaymentSource = textView2;
    }

    public static GridPaymentOptionViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static GridPaymentOptionViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static GridPaymentOptionViewBinding bind(View view, Object obj) {
        return (GridPaymentOptionViewBinding) VI3TfJlk.bind(obj, view, R.layout.grid_payment_option_view);
    }

    @Deprecated
    public static GridPaymentOptionViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (GridPaymentOptionViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.grid_payment_option_view, viewGroup, z10, obj);
    }

    public static GridPaymentOptionViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static GridPaymentOptionViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (GridPaymentOptionViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.grid_payment_option_view, null, false, obj);
    }
}
