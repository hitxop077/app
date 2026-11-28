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
public abstract class LytTravelWidgetItemHotelBinding extends VI3TfJlk {
    public final Guideline glStart;
    public final SFBaseImageView ivSearchHotel;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    public final TextView tvInfo;
    public final TextView tvSd;

    public LytTravelWidgetItemHotelBinding(Object obj, View view, int i10, Guideline guideline, SFBaseImageView sFBaseImageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.glStart = guideline;
        this.ivSearchHotel = sFBaseImageView;
        this.tvInfo = textView;
        this.tvSd = textView2;
    }

    public static LytTravelWidgetItemHotelBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytTravelWidgetItemHotelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static LytTravelWidgetItemHotelBinding bind(View view, Object obj) {
        return (LytTravelWidgetItemHotelBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_travel_widget_item_hotel);
    }

    @Deprecated
    public static LytTravelWidgetItemHotelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytTravelWidgetItemHotelBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_travel_widget_item_hotel, viewGroup, z10, obj);
    }

    public static LytTravelWidgetItemHotelBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytTravelWidgetItemHotelBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytTravelWidgetItemHotelBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_travel_widget_item_hotel, null, false, obj);
    }
}
