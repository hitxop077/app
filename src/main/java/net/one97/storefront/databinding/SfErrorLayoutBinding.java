package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfErrorLayoutBinding extends VI3TfJlk {
    public final RelativeLayout errorContainer;
    public final TextView tvData;

    public SfErrorLayoutBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, TextView textView) {
        super(obj, view, i10);
        this.errorContainer = relativeLayout;
        this.tvData = textView;
    }

    public static SfErrorLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfErrorLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SfErrorLayoutBinding bind(View view, Object obj) {
        return (SfErrorLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.sf_error_layout);
    }

    @Deprecated
    public static SfErrorLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfErrorLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_error_layout, viewGroup, z10, obj);
    }

    public static SfErrorLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfErrorLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfErrorLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_error_layout, null, false, obj);
    }
}
