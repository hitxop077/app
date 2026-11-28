package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class FragmentDynamicModuleLoaderBinding extends VI3TfJlk {
    public final RelativeLayout container;
    public final RecyclerView rvModuleLoader;
    public final TextView tvHeading;

    public FragmentDynamicModuleLoaderBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i10);
        this.container = relativeLayout;
        this.rvModuleLoader = recyclerView;
        this.tvHeading = textView;
    }

    public static FragmentDynamicModuleLoaderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentDynamicModuleLoaderBinding bind(View view, Object obj) {
        return (FragmentDynamicModuleLoaderBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_dynamic_module_loader);
    }

    @Deprecated
    public static FragmentDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentDynamicModuleLoaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_dynamic_module_loader, viewGroup, z10, obj);
    }

    public static FragmentDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentDynamicModuleLoaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_dynamic_module_loader, null, false, obj);
    }
}
