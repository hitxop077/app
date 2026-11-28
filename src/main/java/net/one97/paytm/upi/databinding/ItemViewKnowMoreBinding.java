package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewKnowMoreBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView ivLogo;
    protected So.XbU7b mUiData;
    public final TextView tvSubTitle;

    public ItemViewKnowMoreBinding(Object obj, View view, int i10, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.ivLogo = imageView;
        this.tvSubTitle = textView;
    }

    public static ItemViewKnowMoreBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewKnowMoreBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public So.XbU7b getUiData() {
        return this.mUiData;
    }

    public abstract void setUiData(So.XbU7b xbU7b);

    @Deprecated
    public static ItemViewKnowMoreBinding bind(View view, Object obj) {
        return (ItemViewKnowMoreBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_know_more);
    }

    @Deprecated
    public static ItemViewKnowMoreBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewKnowMoreBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_know_more, viewGroup, z10, obj);
    }

    public static ItemViewKnowMoreBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewKnowMoreBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewKnowMoreBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_know_more, null, false, obj);
    }
}
