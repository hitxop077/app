package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemCarouselBs1LowDimensionsImageClassBinding extends VI3TfJlk {
    public final SFBaseImageView imgBs1;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public ItemCarouselBs1LowDimensionsImageClassBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.imgBs1 = sFBaseImageView;
    }

    public static ItemCarouselBs1LowDimensionsImageClassBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemCarouselBs1LowDimensionsImageClassBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFItemRVViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemCarouselBs1LowDimensionsImageClassBinding bind(View view, Object obj) {
        return (ItemCarouselBs1LowDimensionsImageClassBinding) VI3TfJlk.bind(obj, view, R.layout.item_carousel_bs1_low_dimensions_image_class);
    }

    @Deprecated
    public static ItemCarouselBs1LowDimensionsImageClassBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemCarouselBs1LowDimensionsImageClassBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_bs1_low_dimensions_image_class, viewGroup, z10, obj);
    }

    public static ItemCarouselBs1LowDimensionsImageClassBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemCarouselBs1LowDimensionsImageClassBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemCarouselBs1LowDimensionsImageClassBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_bs1_low_dimensions_image_class, null, false, obj);
    }
}
