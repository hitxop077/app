package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSmartCardCarouselBinding extends VI3TfJlk {
    public final LinearLayout clReferOfferItem;
    public final SFBaseImageView ivOfferIcon;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final AppCompatTextView tvOfferCta;
    public final AppCompatTextView tvOfferText;

    public ItemSmartCardCarouselBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, SFBaseImageView sFBaseImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.clReferOfferItem = linearLayout;
        this.ivOfferIcon = sFBaseImageView;
        this.tvOfferCta = appCompatTextView;
        this.tvOfferText = appCompatTextView2;
    }

    public static ItemSmartCardCarouselBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartCardCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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

    public View getView() {
        return this.mView;
    }

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static ItemSmartCardCarouselBinding bind(android.view.View view, Object obj) {
        return (ItemSmartCardCarouselBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_card_carousel);
    }

    @Deprecated
    public static ItemSmartCardCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartCardCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_card_carousel, viewGroup, z10, obj);
    }

    public static ItemSmartCardCarouselBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartCardCarouselBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartCardCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_card_carousel, null, false, obj);
    }
}
