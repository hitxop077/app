package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.customviews.OrFeesAndOfferViewController;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutOrFeeAndOfferBinding extends VI3TfJlk {
    public final AppCompatImageView imgInfoConvFee;
    public final AppCompatImageView imgInfoPlatformFee;
    protected OrFeesAndOfferViewController mViewModel;
    public final ConstraintLayout rootView;
    public final TextView tvConvenienceFeeAmount;
    public final TextView tvConvenienceFeeLabel;
    public final TextView tvInstantDiscountAmount;
    public final TextView tvInstantDiscountLabel;
    public final TextView tvPlatformFeeAmount;
    public final TextView tvPlatformFeeLabel;

    public LayoutOrFeeAndOfferBinding(Object obj, View view, int i10, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i10);
        this.imgInfoConvFee = appCompatImageView;
        this.imgInfoPlatformFee = appCompatImageView2;
        this.rootView = constraintLayout;
        this.tvConvenienceFeeAmount = textView;
        this.tvConvenienceFeeLabel = textView2;
        this.tvInstantDiscountAmount = textView3;
        this.tvInstantDiscountLabel = textView4;
        this.tvPlatformFeeAmount = textView5;
        this.tvPlatformFeeLabel = textView6;
    }

    public static LayoutOrFeeAndOfferBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutOrFeeAndOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public OrFeesAndOfferViewController getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(OrFeesAndOfferViewController orFeesAndOfferViewController);

    @Deprecated
    public static LayoutOrFeeAndOfferBinding bind(View view, Object obj) {
        return (LayoutOrFeeAndOfferBinding) VI3TfJlk.bind(obj, view, R.layout.layout_or_fee_and_offer);
    }

    @Deprecated
    public static LayoutOrFeeAndOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutOrFeeAndOfferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_or_fee_and_offer, viewGroup, z10, obj);
    }

    public static LayoutOrFeeAndOfferBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutOrFeeAndOfferBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutOrFeeAndOfferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_or_fee_and_offer, null, false, obj);
    }
}
