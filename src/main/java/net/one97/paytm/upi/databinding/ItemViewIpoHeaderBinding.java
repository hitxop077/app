package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewIpoHeaderBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView ivSetUpNew;
    protected Qo.RFQ3AA8 mCallback;
    protected So.AAnYcst mUiData;
    public final TextView tvSubTitle;
    public final TextView tvTitle;

    public ItemViewIpoHeaderBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ivSetUpNew = imageView;
        this.tvSubTitle = textView;
        this.tvTitle = textView2;
    }

    public static ItemViewIpoHeaderBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewIpoHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Qo.RFQ3AA8 getCallback() {
        return this.mCallback;
    }

    public So.AAnYcst getUiData() {
        return this.mUiData;
    }

    public abstract void setCallback(Qo.RFQ3AA8 rfq3aa8);

    public abstract void setUiData(So.AAnYcst aAnYcst);

    @Deprecated
    public static ItemViewIpoHeaderBinding bind(View view, Object obj) {
        return (ItemViewIpoHeaderBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_ipo_header);
    }

    @Deprecated
    public static ItemViewIpoHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewIpoHeaderBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_header, viewGroup, z10, obj);
    }

    public static ItemViewIpoHeaderBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewIpoHeaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewIpoHeaderBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_header, null, false, obj);
    }
}
