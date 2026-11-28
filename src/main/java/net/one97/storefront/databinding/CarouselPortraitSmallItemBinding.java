package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CarouselPortraitSmallItemBinding extends VI3TfJlk {
    public final TextView itemSubtitle;
    public final TextView itemTitle;
    public final RoundedImageViewUtility ivImage;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public CarouselPortraitSmallItemBinding(Object obj, View view, int i10, TextView textView, TextView textView2, RoundedImageViewUtility roundedImageViewUtility) {
        super(obj, view, i10);
        this.itemSubtitle = textView;
        this.itemTitle = textView2;
        this.ivImage = roundedImageViewUtility;
    }

    public static CarouselPortraitSmallItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CarouselPortraitSmallItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static CarouselPortraitSmallItemBinding bind(View view, Object obj) {
        return (CarouselPortraitSmallItemBinding) VI3TfJlk.bind(obj, view, R.layout.carousel_portrait_small_item);
    }

    @Deprecated
    public static CarouselPortraitSmallItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CarouselPortraitSmallItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.carousel_portrait_small_item, viewGroup, z10, obj);
    }

    public static CarouselPortraitSmallItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CarouselPortraitSmallItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CarouselPortraitSmallItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.carousel_portrait_small_item, null, false, obj);
    }
}
