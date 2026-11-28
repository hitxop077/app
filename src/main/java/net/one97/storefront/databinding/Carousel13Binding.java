package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Carousel13Binding extends VI3TfJlk {
    public final RecyclerView carousel13Rv;
    protected View mView;

    public Carousel13Binding(Object obj, android.view.View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.carousel13Rv = recyclerView;
    }

    public static Carousel13Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static Carousel13Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setView(View view);

    @Deprecated
    public static Carousel13Binding bind(android.view.View view, Object obj) {
        return (Carousel13Binding) VI3TfJlk.bind(obj, view, R.layout.carousel_1_3);
    }

    @Deprecated
    public static Carousel13Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Carousel13Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.carousel_1_3, viewGroup, z10, obj);
    }

    public static Carousel13Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static Carousel13Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (Carousel13Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.carousel_1_3, null, false, obj);
    }
}
