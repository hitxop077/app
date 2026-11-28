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
public abstract class ItemBankOffer2Binding extends VI3TfJlk {
    public final ImageView ivBankLogo;
    public final TextView tvApply;
    public final TextView tvOfferInfo;
    public final TextView tvOfferTerms;
    public final TextView tvOfferTermsDummy;
    public final TextView tvOfferTitle;

    public ItemBankOffer2Binding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.ivBankLogo = imageView;
        this.tvApply = textView;
        this.tvOfferInfo = textView2;
        this.tvOfferTerms = textView3;
        this.tvOfferTermsDummy = textView4;
        this.tvOfferTitle = textView5;
    }

    public static ItemBankOffer2Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemBankOffer2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemBankOffer2Binding bind(View view, Object obj) {
        return (ItemBankOffer2Binding) VI3TfJlk.bind(obj, view, R.layout.item_bank_offer2);
    }

    @Deprecated
    public static ItemBankOffer2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemBankOffer2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_bank_offer2, viewGroup, z10, obj);
    }

    public static ItemBankOffer2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemBankOffer2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemBankOffer2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_bank_offer2, null, false, obj);
    }
}
