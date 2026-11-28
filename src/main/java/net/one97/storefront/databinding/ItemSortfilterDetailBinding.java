package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.view.viewholder.SFSortBottomSheetVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSortfilterDetailBinding extends VI3TfJlk {
    protected SFSortBottomSheetVH mHandler;
    protected CJRSortingKeys mItem;
    public final TextView sortFilterName;

    public ItemSortfilterDetailBinding(Object obj, View view, int i10, TextView textView) {
        super(obj, view, i10);
        this.sortFilterName = textView;
    }

    public static ItemSortfilterDetailBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSortfilterDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFSortBottomSheetVH getHandler() {
        return this.mHandler;
    }

    public CJRSortingKeys getItem() {
        return this.mItem;
    }

    public abstract void setHandler(SFSortBottomSheetVH sFSortBottomSheetVH);

    public abstract void setItem(CJRSortingKeys cJRSortingKeys);

    @Deprecated
    public static ItemSortfilterDetailBinding bind(View view, Object obj) {
        return (ItemSortfilterDetailBinding) VI3TfJlk.bind(obj, view, R.layout.item_sortfilter_detail);
    }

    @Deprecated
    public static ItemSortfilterDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSortfilterDetailBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_sortfilter_detail, viewGroup, z10, obj);
    }

    public static ItemSortfilterDetailBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSortfilterDetailBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSortfilterDetailBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_sortfilter_detail, null, false, obj);
    }
}
