package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FragmentHsVariantBottomSheetBinding extends VI3TfJlk {
    public final ProgressBar progressBar;
    public final TextView variantNameTV;
    public final RecyclerView variantRV;

    public FragmentHsVariantBottomSheetBinding(Object obj, View view, int i10, ProgressBar progressBar, TextView textView, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.progressBar = progressBar;
        this.variantNameTV = textView;
        this.variantRV = recyclerView;
    }

    public static FragmentHsVariantBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentHsVariantBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentHsVariantBottomSheetBinding bind(View view, Object obj) {
        return (FragmentHsVariantBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_hs_variant_bottom_sheet);
    }

    @Deprecated
    public static FragmentHsVariantBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentHsVariantBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_hs_variant_bottom_sheet, viewGroup, z10, obj);
    }

    public static FragmentHsVariantBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentHsVariantBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentHsVariantBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_hs_variant_bottom_sheet, null, false, obj);
    }
}
