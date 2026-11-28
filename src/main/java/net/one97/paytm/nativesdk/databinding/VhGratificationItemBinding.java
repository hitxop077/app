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
public abstract class VhGratificationItemBinding extends VI3TfJlk {
    public final ImageView ivGratificationIcon;
    public final View separator;
    public final TextView tvGratificationMsg;
    public final TextView tvGratificationTitle;

    public VhGratificationItemBinding(Object obj, View view, int i10, ImageView imageView, View view2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ivGratificationIcon = imageView;
        this.separator = view2;
        this.tvGratificationMsg = textView;
        this.tvGratificationTitle = textView2;
    }

    public static VhGratificationItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static VhGratificationItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static VhGratificationItemBinding bind(View view, Object obj) {
        return (VhGratificationItemBinding) VI3TfJlk.bind(obj, view, R.layout.vh_gratification_item);
    }

    @Deprecated
    public static VhGratificationItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (VhGratificationItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_gratification_item, viewGroup, z10, obj);
    }

    public static VhGratificationItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static VhGratificationItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VhGratificationItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_gratification_item, null, false, obj);
    }
}
