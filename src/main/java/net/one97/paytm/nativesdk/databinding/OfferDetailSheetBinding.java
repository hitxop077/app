package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class OfferDetailSheetBinding extends VI3TfJlk {
    public final ImageView ivClose;
    public final LottieAnimationView ltvLoading;
    public final TextView tvOfferDetail;
    public final TextView tvPromoCode;
    public final TextView tvTitle;

    public OfferDetailSheetBinding(Object obj, View view, int i10, ImageView imageView, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.ivClose = imageView;
        this.ltvLoading = lottieAnimationView;
        this.tvOfferDetail = textView;
        this.tvPromoCode = textView2;
        this.tvTitle = textView3;
    }

    public static OfferDetailSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static OfferDetailSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static OfferDetailSheetBinding bind(View view, Object obj) {
        return (OfferDetailSheetBinding) VI3TfJlk.bind(obj, view, R.layout.offer_detail_sheet);
    }

    @Deprecated
    public static OfferDetailSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (OfferDetailSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.offer_detail_sheet, viewGroup, z10, obj);
    }

    public static OfferDetailSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static OfferDetailSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (OfferDetailSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.offer_detail_sheet, null, false, obj);
    }
}
