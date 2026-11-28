package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class GridPaymentOptionsItemBinding extends VI3TfJlk {
    public final ConstraintLayout gridParent;
    public final ImageView ivLogo1;
    public final ImageView ivLogo2;
    public final ImageView ivLogo3;
    public final ImageView ivOptionItemLogo;
    public final ImageView ivRightArrow;
    public final LinearLayout llSublogo;
    public final TextView tvGeneralPayModeInfo;
    public final TextView tvLimitExhaust;
    public final TextView tvMore;
    public final TextView tvOptionItemPrimaryInfo;
    public final TextView tvSubtext;

    public GridPaymentOptionsItemBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.gridParent = constraintLayout;
        this.ivLogo1 = imageView;
        this.ivLogo2 = imageView2;
        this.ivLogo3 = imageView3;
        this.ivOptionItemLogo = imageView4;
        this.ivRightArrow = imageView5;
        this.llSublogo = linearLayout;
        this.tvGeneralPayModeInfo = textView;
        this.tvLimitExhaust = textView2;
        this.tvMore = textView3;
        this.tvOptionItemPrimaryInfo = textView4;
        this.tvSubtext = textView5;
    }

    public static GridPaymentOptionsItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static GridPaymentOptionsItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static GridPaymentOptionsItemBinding bind(View view, Object obj) {
        return (GridPaymentOptionsItemBinding) VI3TfJlk.bind(obj, view, R.layout.grid_payment_options_item);
    }

    @Deprecated
    public static GridPaymentOptionsItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (GridPaymentOptionsItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.grid_payment_options_item, viewGroup, z10, obj);
    }

    public static GridPaymentOptionsItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static GridPaymentOptionsItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (GridPaymentOptionsItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.grid_payment_options_item, null, false, obj);
    }
}
