package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytTravelWidgetItemSdBinding extends VI3TfJlk {
    public final View divider;
    public final Guideline glStart;
    public final SFBaseImageView ivSearch;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    public final View newClickableView;
    public final TextView searchTv;
    public final View srpClickableView;
    public final TextView tvInfo;
    public final TextView tvResume;
    public final TextView tvSd;

    public LytTravelWidgetItemSdBinding(Object obj, View view, int i10, View view2, Guideline guideline, SFBaseImageView sFBaseImageView, View view3, TextView textView, View view4, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.divider = view2;
        this.glStart = guideline;
        this.ivSearch = sFBaseImageView;
        this.newClickableView = view3;
        this.searchTv = textView;
        this.srpClickableView = view4;
        this.tvInfo = textView2;
        this.tvResume = textView3;
        this.tvSd = textView4;
    }

    public static LytTravelWidgetItemSdBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytTravelWidgetItemSdBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    @Deprecated
    public static LytTravelWidgetItemSdBinding bind(View view, Object obj) {
        return (LytTravelWidgetItemSdBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_travel_widget_item_sd);
    }

    @Deprecated
    public static LytTravelWidgetItemSdBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytTravelWidgetItemSdBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_travel_widget_item_sd, viewGroup, z10, obj);
    }

    public static LytTravelWidgetItemSdBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytTravelWidgetItemSdBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytTravelWidgetItemSdBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_travel_widget_item_sd, null, false, obj);
    }
}
