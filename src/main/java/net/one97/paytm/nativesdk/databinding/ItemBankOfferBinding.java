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
public abstract class ItemBankOfferBinding extends VI3TfJlk {
    public final ImageView ivBankLogo;
    public final LinearLayout llBankLogo;
    public final View offersDivider;
    public final TextView tvOfferInfo;
    public final TextView tvOfferTerms;
    public final TextView tvOfferTitle;

    public ItemBankOfferBinding(Object obj, View view, int i10, ImageView imageView, LinearLayout linearLayout, View view2, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.ivBankLogo = imageView;
        this.llBankLogo = linearLayout;
        this.offersDivider = view2;
        this.tvOfferInfo = textView;
        this.tvOfferTerms = textView2;
        this.tvOfferTitle = textView3;
    }

    public static ItemBankOfferBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemBankOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemBankOfferBinding bind(View view, Object obj) {
        return (ItemBankOfferBinding) VI3TfJlk.bind(obj, view, R.layout.item_bank_offer);
    }

    @Deprecated
    public static ItemBankOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemBankOfferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_bank_offer, viewGroup, z10, obj);
    }

    public static ItemBankOfferBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemBankOfferBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemBankOfferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_bank_offer, null, false, obj);
    }
}
