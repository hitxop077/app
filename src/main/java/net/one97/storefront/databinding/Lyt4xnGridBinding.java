package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Lyt4xnGridBinding extends VI3TfJlk {
    public final RecyclerView accGridRv;

    public Lyt4xnGridBinding(Object obj, View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.accGridRv = recyclerView;
    }

    public static Lyt4xnGridBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static Lyt4xnGridBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static Lyt4xnGridBinding bind(View view, Object obj) {
        return (Lyt4xnGridBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_4xn_grid);
    }

    @Deprecated
    public static Lyt4xnGridBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Lyt4xnGridBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_4xn_grid, viewGroup, z10, obj);
    }

    public static Lyt4xnGridBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static Lyt4xnGridBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (Lyt4xnGridBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_4xn_grid, null, false, obj);
    }
}
