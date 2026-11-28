package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemCarouselFourBinding extends VI3TfJlk {
    public final LinearLayout accCarousel4Container;
    public final SFImageView image1;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final SFRobotoTextView tvName;

    public ItemCarouselFourBinding(Object obj, View view, int i10, LinearLayout linearLayout, SFImageView sFImageView, SFRobotoTextView sFRobotoTextView) {
        super(obj, view, i10);
        this.accCarousel4Container = linearLayout;
        this.image1 = sFImageView;
        this.tvName = sFRobotoTextView;
    }

    public static ItemCarouselFourBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemCarouselFourBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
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

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemCarouselFourBinding bind(View view, Object obj) {
        return (ItemCarouselFourBinding) VI3TfJlk.bind(obj, view, R.layout.item_carousel_four);
    }

    @Deprecated
    public static ItemCarouselFourBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemCarouselFourBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_four, viewGroup, z10, obj);
    }

    public static ItemCarouselFourBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemCarouselFourBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemCarouselFourBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_four, null, false, obj);
    }
}
