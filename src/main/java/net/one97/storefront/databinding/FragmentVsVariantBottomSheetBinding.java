package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FragmentVsVariantBottomSheetBinding extends VI3TfJlk {
    public final Button doneBtn;
    public final ProgressBar progressBar;
    public final SFBaseImageView varianrIV;
    public final TextView variantNameTV;
    public final RecyclerView variantRV;

    public FragmentVsVariantBottomSheetBinding(Object obj, View view, int i10, Button button, ProgressBar progressBar, SFBaseImageView sFBaseImageView, TextView textView, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.doneBtn = button;
        this.progressBar = progressBar;
        this.varianrIV = sFBaseImageView;
        this.variantNameTV = textView;
        this.variantRV = recyclerView;
    }

    public static FragmentVsVariantBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentVsVariantBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentVsVariantBottomSheetBinding bind(View view, Object obj) {
        return (FragmentVsVariantBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_vs_variant_bottom_sheet);
    }

    @Deprecated
    public static FragmentVsVariantBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentVsVariantBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_vs_variant_bottom_sheet, viewGroup, z10, obj);
    }

    public static FragmentVsVariantBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentVsVariantBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentVsVariantBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_vs_variant_bottom_sheet, null, false, obj);
    }
}
