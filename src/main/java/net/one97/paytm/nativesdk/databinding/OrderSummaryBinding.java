package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentsToolbar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class OrderSummaryBinding extends VI3TfJlk {
    public final ImageView ivHeaderLogo;
    public final Guideline leftGuideline;
    public final LottieAnimationView loading;
    public final TextView paymentDescription;
    public final LottieAnimationView paymentImage;
    public final TextView paymentStatus;
    public final Button retry;
    public final Guideline rightGuideline;
    public final CustomInstrumentsToolbar toolbar;
    public final View toolbarView;
    public final Guideline topGuideline;

    public OrderSummaryBinding(Object obj, View view, int i10, ImageView imageView, Guideline guideline, LottieAnimationView lottieAnimationView, TextView textView, LottieAnimationView lottieAnimationView2, TextView textView2, Button button, Guideline guideline2, CustomInstrumentsToolbar customInstrumentsToolbar, View view2, Guideline guideline3) {
        super(obj, view, i10);
        this.ivHeaderLogo = imageView;
        this.leftGuideline = guideline;
        this.loading = lottieAnimationView;
        this.paymentDescription = textView;
        this.paymentImage = lottieAnimationView2;
        this.paymentStatus = textView2;
        this.retry = button;
        this.rightGuideline = guideline2;
        this.toolbar = customInstrumentsToolbar;
        this.toolbarView = view2;
        this.topGuideline = guideline3;
    }

    public static OrderSummaryBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static OrderSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static OrderSummaryBinding bind(View view, Object obj) {
        return (OrderSummaryBinding) VI3TfJlk.bind(obj, view, R.layout.order_summary);
    }

    @Deprecated
    public static OrderSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (OrderSummaryBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.order_summary, viewGroup, z10, obj);
    }

    public static OrderSummaryBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static OrderSummaryBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (OrderSummaryBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.order_summary, null, false, obj);
    }
}
