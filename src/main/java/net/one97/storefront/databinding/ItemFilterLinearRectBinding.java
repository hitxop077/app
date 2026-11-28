package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.grid.CJRFilterValue;
import net.one97.storefront.view.adapter.FilterValuesAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemFilterLinearRectBinding extends VI3TfJlk {
    public final CheckBox colorImageView;
    public final View divider;
    public final TextView filterName;
    protected CustomAction mCustomAction;
    protected FilterValuesAdapter.FilterValuesItemHolder mHandler;
    protected Boolean mIsApplied;
    protected CJRFilterValue mItem;
    protected Integer mPosition;

    public ItemFilterLinearRectBinding(Object obj, View view, int i10, CheckBox checkBox, View view2, TextView textView) {
        super(obj, view, i10);
        this.colorImageView = checkBox;
        this.divider = view2;
        this.filterName = textView;
    }

    public static ItemFilterLinearRectBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemFilterLinearRectBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public FilterValuesAdapter.FilterValuesItemHolder getHandler() {
        return this.mHandler;
    }

    public Boolean getIsApplied() {
        return this.mIsApplied;
    }

    public CJRFilterValue getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(FilterValuesAdapter.FilterValuesItemHolder filterValuesItemHolder);

    public abstract void setIsApplied(Boolean bool);

    public abstract void setItem(CJRFilterValue cJRFilterValue);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemFilterLinearRectBinding bind(View view, Object obj) {
        return (ItemFilterLinearRectBinding) VI3TfJlk.bind(obj, view, R.layout.item_filter_linear_rect);
    }

    @Deprecated
    public static ItemFilterLinearRectBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemFilterLinearRectBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_filter_linear_rect, viewGroup, z10, obj);
    }

    public static ItemFilterLinearRectBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemFilterLinearRectBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemFilterLinearRectBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_filter_linear_rect, null, false, obj);
    }
}
