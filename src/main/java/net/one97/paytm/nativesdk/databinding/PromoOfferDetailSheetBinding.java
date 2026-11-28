package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PromoOfferDetailSheetBinding extends VI3TfJlk {
    public final ImageView ivClose;
    public final TextView offerTermsTitle;
    public final TextView tvOfferDetailText;
    public final TextView tvPromoText;
    public final TextView tvTitle;

    public PromoOfferDetailSheetBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.ivClose = imageView;
        this.offerTermsTitle = textView;
        this.tvOfferDetailText = textView2;
        this.tvPromoText = textView3;
        this.tvTitle = textView4;
    }

    public static PromoOfferDetailSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PromoOfferDetailSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PromoOfferDetailSheetBinding bind(View view, Object obj) {
        return (PromoOfferDetailSheetBinding) VI3TfJlk.bind(obj, view, R.layout.promo_offer_detail_sheet);
    }

    @Deprecated
    public static PromoOfferDetailSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PromoOfferDetailSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.promo_offer_detail_sheet, viewGroup, z10, obj);
    }

    public static PromoOfferDetailSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PromoOfferDetailSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PromoOfferDetailSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.promo_offer_detail_sheet, null, false, obj);
    }
}
