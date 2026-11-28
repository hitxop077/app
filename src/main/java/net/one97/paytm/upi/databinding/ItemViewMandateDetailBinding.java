package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewMandateDetailBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView ivLogo;
    protected Go.N1vNRFSd mUiData;
    public final TextView tvDescription;

    public ItemViewMandateDetailBinding(Object obj, View view, int i10, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.ivLogo = imageView;
        this.tvDescription = textView;
    }

    public static ItemViewMandateDetailBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewMandateDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Go.N1vNRFSd getUiData() {
        return this.mUiData;
    }

    public abstract void setUiData(Go.N1vNRFSd n1vNRFSd);

    @Deprecated
    public static ItemViewMandateDetailBinding bind(View view, Object obj) {
        return (ItemViewMandateDetailBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_mandate_detail);
    }

    @Deprecated
    public static ItemViewMandateDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewMandateDetailBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_mandate_detail, viewGroup, z10, obj);
    }

    public static ItemViewMandateDetailBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewMandateDetailBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewMandateDetailBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_mandate_detail, null, false, obj);
    }
}
