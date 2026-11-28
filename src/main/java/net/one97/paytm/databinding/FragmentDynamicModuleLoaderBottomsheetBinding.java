package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class FragmentDynamicModuleLoaderBottomsheetBinding extends VI3TfJlk {
    public final TextView actionLabel;
    public final ImageView close;
    public final ConstraintLayout root;
    public final RecyclerView rvModuleLoader;
    public final TextView tvHeader;
    public final TextView tvHeading;
    public final TextView tvInfo;

    public FragmentDynamicModuleLoaderBottomsheetBinding(Object obj, View view, int i10, TextView textView, ImageView imageView, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.actionLabel = textView;
        this.close = imageView;
        this.root = constraintLayout;
        this.rvModuleLoader = recyclerView;
        this.tvHeader = textView2;
        this.tvHeading = textView3;
        this.tvInfo = textView4;
    }

    public static FragmentDynamicModuleLoaderBottomsheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentDynamicModuleLoaderBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentDynamicModuleLoaderBottomsheetBinding bind(View view, Object obj) {
        return (FragmentDynamicModuleLoaderBottomsheetBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_dynamic_module_loader_bottomsheet);
    }

    @Deprecated
    public static FragmentDynamicModuleLoaderBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentDynamicModuleLoaderBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_dynamic_module_loader_bottomsheet, viewGroup, z10, obj);
    }

    public static FragmentDynamicModuleLoaderBottomsheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentDynamicModuleLoaderBottomsheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentDynamicModuleLoaderBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_dynamic_module_loader_bottomsheet, null, false, obj);
    }
}
