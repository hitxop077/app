package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewNoNetworkBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView ivErrorImage;
    protected Qo.RFQ3AA8 mCallback;
    protected So.RFQ3AA8 mUiData;
    public final TextView tvErrorMsg;
    public final TextView tvRetry;

    public ItemViewNoNetworkBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ivErrorImage = imageView;
        this.tvErrorMsg = textView;
        this.tvRetry = textView2;
    }

    public static ItemViewNoNetworkBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewNoNetworkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Qo.RFQ3AA8 getCallback() {
        return this.mCallback;
    }

    public So.RFQ3AA8 getUiData() {
        return this.mUiData;
    }

    public abstract void setCallback(Qo.RFQ3AA8 rfq3aa8);

    public abstract void setUiData(So.RFQ3AA8 rfq3aa8);

    @Deprecated
    public static ItemViewNoNetworkBinding bind(View view, Object obj) {
        return (ItemViewNoNetworkBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_no_network);
    }

    @Deprecated
    public static ItemViewNoNetworkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewNoNetworkBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_no_network, viewGroup, z10, obj);
    }

    public static ItemViewNoNetworkBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewNoNetworkBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewNoNetworkBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_no_network, null, false, obj);
    }
}
