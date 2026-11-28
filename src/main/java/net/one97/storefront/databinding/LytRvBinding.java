package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytRvBinding extends VI3TfJlk {
    public final RecyclerView accRvThinBanner;

    public LytRvBinding(Object obj, View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.accRvThinBanner = recyclerView;
    }

    public static LytRvBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytRvBinding bind(View view, Object obj) {
        return (LytRvBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_rv);
    }

    @Deprecated
    public static LytRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_rv, viewGroup, z10, obj);
    }

    public static LytRvBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytRvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_rv, null, false, obj);
    }
}
