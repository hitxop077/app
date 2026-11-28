package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewEmptyBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView ivError;
    protected Qo.RFQ3AA8 mCallback;
    protected So.MY3jR mUiData;
    public final TextView tvError;

    public ItemViewEmptyBinding(Object obj, View view, int i10, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.ivError = imageView;
        this.tvError = textView;
    }

    public static ItemViewEmptyBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewEmptyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Qo.RFQ3AA8 getCallback() {
        return this.mCallback;
    }

    public So.MY3jR getUiData() {
        return this.mUiData;
    }

    public abstract void setCallback(Qo.RFQ3AA8 rfq3aa8);

    public abstract void setUiData(So.MY3jR mY3jR);

    @Deprecated
    public static ItemViewEmptyBinding bind(View view, Object obj) {
        return (ItemViewEmptyBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_empty);
    }

    @Deprecated
    public static ItemViewEmptyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewEmptyBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_empty, viewGroup, z10, obj);
    }

    public static ItemViewEmptyBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewEmptyBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewEmptyBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_empty, null, false, obj);
    }
}
