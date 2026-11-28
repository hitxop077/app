package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.view.viewholder.Tabbed1SortingViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Tabbed1ItemFilterBinding extends VI3TfJlk {
    public final LinearLayout filterTxt;
    public final TextView filterTxtValue1;
    public final TextView filterTxtValue2;
    protected CustomAction mCustomAction;
    protected Boolean mFilterApplied;
    protected Tabbed1SortingViewHolder mHandler;
    protected CJRFilterItem mItem;

    public Tabbed1ItemFilterBinding(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.filterTxt = linearLayout;
        this.filterTxtValue1 = textView;
        this.filterTxtValue2 = textView2;
    }

    public static Tabbed1ItemFilterBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static Tabbed1ItemFilterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public Boolean getFilterApplied() {
        return this.mFilterApplied;
    }

    public Tabbed1SortingViewHolder getHandler() {
        return this.mHandler;
    }

    public CJRFilterItem getItem() {
        return this.mItem;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setFilterApplied(Boolean bool);

    public abstract void setHandler(Tabbed1SortingViewHolder tabbed1SortingViewHolder);

    public abstract void setItem(CJRFilterItem cJRFilterItem);

    @Deprecated
    public static Tabbed1ItemFilterBinding bind(View view, Object obj) {
        return (Tabbed1ItemFilterBinding) VI3TfJlk.bind(obj, view, R.layout.tabbed1_item_filter);
    }

    @Deprecated
    public static Tabbed1ItemFilterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Tabbed1ItemFilterBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tabbed1_item_filter, viewGroup, z10, obj);
    }

    public static Tabbed1ItemFilterBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static Tabbed1ItemFilterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (Tabbed1ItemFilterBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tabbed1_item_filter, null, false, obj);
    }
}
