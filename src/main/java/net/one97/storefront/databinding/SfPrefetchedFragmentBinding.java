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
public abstract class SfPrefetchedFragmentBinding extends VI3TfJlk {
    public final RecyclerView sfPrefetchList;

    public SfPrefetchedFragmentBinding(Object obj, View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.sfPrefetchList = recyclerView;
    }

    public static SfPrefetchedFragmentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfPrefetchedFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SfPrefetchedFragmentBinding bind(View view, Object obj) {
        return (SfPrefetchedFragmentBinding) VI3TfJlk.bind(obj, view, R.layout.sf_prefetched_fragment);
    }

    @Deprecated
    public static SfPrefetchedFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfPrefetchedFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_prefetched_fragment, viewGroup, z10, obj);
    }

    public static SfPrefetchedFragmentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfPrefetchedFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfPrefetchedFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_prefetched_fragment, null, false, obj);
    }
}
