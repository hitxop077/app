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
public abstract class FragmentSmartIconListBinding extends VI3TfJlk {
    public final RecyclerView recyclerViewItem;

    public FragmentSmartIconListBinding(Object obj, View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.recyclerViewItem = recyclerView;
    }

    public static FragmentSmartIconListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentSmartIconListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentSmartIconListBinding bind(View view, Object obj) {
        return (FragmentSmartIconListBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_smart_icon_list);
    }

    @Deprecated
    public static FragmentSmartIconListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentSmartIconListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_smart_icon_list, viewGroup, z10, obj);
    }

    public static FragmentSmartIconListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentSmartIconListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSmartIconListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_smart_icon_list, null, false, obj);
    }
}
