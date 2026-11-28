package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.view.viewholder.HSVariantBottomSheetRVAdapterViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class HsVariantBottomSheetListItemBinding extends VI3TfJlk {
    public final TextView actualPrice;
    public final TextView discountPercent;
    protected HSVariantBottomSheetRVAdapterViewHolder mHolder;
    protected CJRGridProduct mItem;

    public HsVariantBottomSheetListItemBinding(Object obj, View view, int i10, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.actualPrice = textView;
        this.discountPercent = textView2;
    }

    public static HsVariantBottomSheetListItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static HsVariantBottomSheetListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public HSVariantBottomSheetRVAdapterViewHolder getHolder() {
        return this.mHolder;
    }

    public CJRGridProduct getItem() {
        return this.mItem;
    }

    public abstract void setHolder(HSVariantBottomSheetRVAdapterViewHolder hSVariantBottomSheetRVAdapterViewHolder);

    public abstract void setItem(CJRGridProduct cJRGridProduct);

    @Deprecated
    public static HsVariantBottomSheetListItemBinding bind(View view, Object obj) {
        return (HsVariantBottomSheetListItemBinding) VI3TfJlk.bind(obj, view, R.layout.hs_variant_bottom_sheet_list_item);
    }

    @Deprecated
    public static HsVariantBottomSheetListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (HsVariantBottomSheetListItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.hs_variant_bottom_sheet_list_item, viewGroup, z10, obj);
    }

    public static HsVariantBottomSheetListItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static HsVariantBottomSheetListItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HsVariantBottomSheetListItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.hs_variant_bottom_sheet_list_item, null, false, obj);
    }
}
