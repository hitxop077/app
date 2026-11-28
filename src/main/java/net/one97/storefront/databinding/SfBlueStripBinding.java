package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfBlueStripBinding extends VI3TfJlk {
    public final LinearLayout accBlueStrip;
    public final View view;
    public final View view1;

    public SfBlueStripBinding(Object obj, View view, int i10, LinearLayout linearLayout, View view2, View view3) {
        super(obj, view, i10);
        this.accBlueStrip = linearLayout;
        this.view = view2;
        this.view1 = view3;
    }

    public static SfBlueStripBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfBlueStripBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SfBlueStripBinding bind(View view, Object obj) {
        return (SfBlueStripBinding) VI3TfJlk.bind(obj, view, R.layout.sf_blue_strip);
    }

    @Deprecated
    public static SfBlueStripBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfBlueStripBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_blue_strip, viewGroup, z10, obj);
    }

    public static SfBlueStripBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfBlueStripBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfBlueStripBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_blue_strip, null, false, obj);
    }
}
