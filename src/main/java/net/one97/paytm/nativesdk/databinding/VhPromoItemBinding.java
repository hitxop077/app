package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class VhPromoItemBinding extends VI3TfJlk {
    public final View bottomSeparator;
    public final View dotSeparator;
    public final ImageView ivOfferIcon;
    public final LinearLayout llGratification;
    public final LinearLayout llOfferDetails;
    public final TextView tvApplyOffer;
    public final TextView tvErrorMsg;
    public final TextView tvOfferCode;
    public final TextView tvOfferText;
    public final TextView tvOfferTitle;

    public VhPromoItemBinding(Object obj, View view, int i10, View view2, View view3, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.bottomSeparator = view2;
        this.dotSeparator = view3;
        this.ivOfferIcon = imageView;
        this.llGratification = linearLayout;
        this.llOfferDetails = linearLayout2;
        this.tvApplyOffer = textView;
        this.tvErrorMsg = textView2;
        this.tvOfferCode = textView3;
        this.tvOfferText = textView4;
        this.tvOfferTitle = textView5;
    }

    public static VhPromoItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static VhPromoItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static VhPromoItemBinding bind(View view, Object obj) {
        return (VhPromoItemBinding) VI3TfJlk.bind(obj, view, R.layout.vh_promo_item);
    }

    @Deprecated
    public static VhPromoItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (VhPromoItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_item, viewGroup, z10, obj);
    }

    public static VhPromoItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static VhPromoItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VhPromoItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_item, null, false, obj);
    }
}
