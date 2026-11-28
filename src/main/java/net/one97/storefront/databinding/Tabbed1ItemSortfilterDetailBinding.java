package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.Tabbed1SortBottomSheetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Tabbed1ItemSortfilterDetailBinding extends VI3TfJlk {
    public final SFBaseImageView imagSelected;
    protected CustomAction mCustomAction;
    protected Tabbed1SortBottomSheetVH mHandler;
    protected CJRSortingKeys mItem;
    public final TextView sortFilterName;

    public Tabbed1ItemSortfilterDetailBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, TextView textView) {
        super(obj, view, i10);
        this.imagSelected = sFBaseImageView;
        this.sortFilterName = textView;
    }

    public static Tabbed1ItemSortfilterDetailBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static Tabbed1ItemSortfilterDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public Tabbed1SortBottomSheetVH getHandler() {
        return this.mHandler;
    }

    public CJRSortingKeys getItem() {
        return this.mItem;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(Tabbed1SortBottomSheetVH tabbed1SortBottomSheetVH);

    public abstract void setItem(CJRSortingKeys cJRSortingKeys);

    @Deprecated
    public static Tabbed1ItemSortfilterDetailBinding bind(View view, Object obj) {
        return (Tabbed1ItemSortfilterDetailBinding) VI3TfJlk.bind(obj, view, R.layout.tabbed1_item_sortfilter_detail);
    }

    @Deprecated
    public static Tabbed1ItemSortfilterDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Tabbed1ItemSortfilterDetailBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tabbed1_item_sortfilter_detail, viewGroup, z10, obj);
    }

    public static Tabbed1ItemSortfilterDetailBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static Tabbed1ItemSortfilterDetailBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (Tabbed1ItemSortfilterDetailBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tabbed1_item_sortfilter_detail, null, false, obj);
    }
}
