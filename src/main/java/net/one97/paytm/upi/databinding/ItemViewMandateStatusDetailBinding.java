package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewMandateStatusDetailBinding extends androidx.databinding.VI3TfJlk {
    public final TextView btViewPaymentRequest;
    public final View divider3;
    public final ImageView ivLogo;
    protected Yo.AAnYcst mCallback;
    protected Zo.AAnYcst mUiData;
    public final TextView tvDescription;
    public final TextView tvTitle;

    public ItemViewMandateStatusDetailBinding(Object obj, View view, int i10, TextView textView, View view2, ImageView imageView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.btViewPaymentRequest = textView;
        this.divider3 = view2;
        this.ivLogo = imageView;
        this.tvDescription = textView2;
        this.tvTitle = textView3;
    }

    public static ItemViewMandateStatusDetailBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewMandateStatusDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Yo.AAnYcst getCallback() {
        return this.mCallback;
    }

    public Zo.AAnYcst getUiData() {
        return this.mUiData;
    }

    public abstract void setCallback(Yo.AAnYcst aAnYcst);

    public abstract void setUiData(Zo.AAnYcst aAnYcst);

    @Deprecated
    public static ItemViewMandateStatusDetailBinding bind(View view, Object obj) {
        return (ItemViewMandateStatusDetailBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_mandate_status_detail);
    }

    @Deprecated
    public static ItemViewMandateStatusDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewMandateStatusDetailBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_mandate_status_detail, viewGroup, z10, obj);
    }

    public static ItemViewMandateStatusDetailBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewMandateStatusDetailBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewMandateStatusDetailBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_mandate_status_detail, null, false, obj);
    }
}
