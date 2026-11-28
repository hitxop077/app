package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LayoutPoweredByBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView imgLogo;
    protected boolean mIsHorizontal;
    public final TextView tvPoweredByHorizontal;
    public final TextView tvPoweredByVertical;

    public LayoutPoweredByBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.imgLogo = imageView;
        this.tvPoweredByHorizontal = textView;
        this.tvPoweredByVertical = textView2;
    }

    public static LayoutPoweredByBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutPoweredByBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public boolean getIsHorizontal() {
        return this.mIsHorizontal;
    }

    public abstract void setIsHorizontal(boolean z10);

    @Deprecated
    public static LayoutPoweredByBinding bind(View view, Object obj) {
        return (LayoutPoweredByBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.layout_powered_by);
    }

    @Deprecated
    public static LayoutPoweredByBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutPoweredByBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.layout_powered_by, viewGroup, z10, obj);
    }

    public static LayoutPoweredByBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutPoweredByBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutPoweredByBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.layout_powered_by, null, false, obj);
    }
}
