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
public abstract class ItemEmiTenureDetailsBinding extends VI3TfJlk {
    public final LinearLayout emiItemRootView;
    public final ImageView imgEmiSelectionTick;
    public final TextView tvEmiAmount;
    public final TextView tvEmiType;
    public final TextView tvInterestRate;
    public final TextView tvTenureMonth;

    public ItemEmiTenureDetailsBinding(Object obj, View view, int i10, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.emiItemRootView = linearLayout;
        this.imgEmiSelectionTick = imageView;
        this.tvEmiAmount = textView;
        this.tvEmiType = textView2;
        this.tvInterestRate = textView3;
        this.tvTenureMonth = textView4;
    }

    public static ItemEmiTenureDetailsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemEmiTenureDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemEmiTenureDetailsBinding bind(View view, Object obj) {
        return (ItemEmiTenureDetailsBinding) VI3TfJlk.bind(obj, view, R.layout.item_emi_tenure_details);
    }

    @Deprecated
    public static ItemEmiTenureDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemEmiTenureDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_emi_tenure_details, viewGroup, z10, obj);
    }

    public static ItemEmiTenureDetailsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemEmiTenureDetailsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemEmiTenureDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_emi_tenure_details, null, false, obj);
    }
}
