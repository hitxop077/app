package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Layout1x3Binding extends VI3TfJlk {
    public final Gyx10a ShimmerView;
    public final LinearLayout accLlParent;
    public final RecyclerView accRv;
    protected View mView;

    public Layout1x3Binding(Object obj, android.view.View view, int i10, Gyx10a gyx10a, LinearLayout linearLayout, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.ShimmerView = gyx10a;
        this.accLlParent = linearLayout;
        this.accRv = recyclerView;
    }

    public static Layout1x3Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static Layout1x3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setView(View view);

    @Deprecated
    public static Layout1x3Binding bind(android.view.View view, Object obj) {
        return (Layout1x3Binding) VI3TfJlk.bind(obj, view, R.layout.layout_1x3);
    }

    @Deprecated
    public static Layout1x3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Layout1x3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_1x3, viewGroup, z10, obj);
    }

    public static Layout1x3Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static Layout1x3Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (Layout1x3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_1x3, null, false, obj);
    }
}
