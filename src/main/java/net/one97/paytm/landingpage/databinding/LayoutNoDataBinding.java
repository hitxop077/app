package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LayoutNoDataBinding extends VI3TfJlk {
    public final ImageView noResultImage;
    public final TextView noResultSubText;

    public LayoutNoDataBinding(Object obj, View view, int i10, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.noResultImage = imageView;
        this.noResultSubText = textView;
    }

    public static LayoutNoDataBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutNoDataBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutNoDataBinding bind(View view, Object obj) {
        return (LayoutNoDataBinding) VI3TfJlk.bind(obj, view, GU39Hcg.layout_no_data);
    }

    @Deprecated
    public static LayoutNoDataBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutNoDataBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.layout_no_data, viewGroup, z10, obj);
    }

    public static LayoutNoDataBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutNoDataBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutNoDataBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.layout_no_data, null, false, obj);
    }
}
