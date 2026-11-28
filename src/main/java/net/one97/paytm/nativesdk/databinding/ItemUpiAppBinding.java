package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ItemUpiAppBinding extends VI3TfJlk {
    public final ConstraintLayout bankLogoLayout;
    public final ImageView ivAppIcon;
    public final ImageView ivSelectedBankIcon;
    public final View outerView;
    public final TextView tvAppName;

    public ItemUpiAppBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, View view2, TextView textView) {
        super(obj, view, i10);
        this.bankLogoLayout = constraintLayout;
        this.ivAppIcon = imageView;
        this.ivSelectedBankIcon = imageView2;
        this.outerView = view2;
        this.tvAppName = textView;
    }

    public static ItemUpiAppBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemUpiAppBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemUpiAppBinding bind(View view, Object obj) {
        return (ItemUpiAppBinding) VI3TfJlk.bind(obj, view, R.layout.item_upi_app);
    }

    @Deprecated
    public static ItemUpiAppBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemUpiAppBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_upi_app, viewGroup, z10, obj);
    }

    public static ItemUpiAppBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemUpiAppBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemUpiAppBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_upi_app, null, false, obj);
    }
}
