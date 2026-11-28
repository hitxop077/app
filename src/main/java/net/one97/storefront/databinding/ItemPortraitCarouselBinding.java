package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemPortraitCarouselBinding extends VI3TfJlk {
    public final ConstraintLayout accPcItemLayout;
    public final AppCompatTextView btnCtaPc;
    public final SFBaseImageView imgItem;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final AppCompatTextView tvSubTitle;
    public final AppCompatTextView tvTitle;

    public ItemPortraitCarouselBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, SFBaseImageView sFBaseImageView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        super(obj, view, i10);
        this.accPcItemLayout = constraintLayout;
        this.btnCtaPc = appCompatTextView;
        this.imgItem = sFBaseImageView;
        this.tvSubTitle = appCompatTextView2;
        this.tvTitle = appCompatTextView3;
    }

    public static ItemPortraitCarouselBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemPortraitCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemPortraitCarouselBinding bind(View view, Object obj) {
        return (ItemPortraitCarouselBinding) VI3TfJlk.bind(obj, view, R.layout.item_portrait_carousel);
    }

    @Deprecated
    public static ItemPortraitCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemPortraitCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_portrait_carousel, viewGroup, z10, obj);
    }

    public static ItemPortraitCarouselBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemPortraitCarouselBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemPortraitCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_portrait_carousel, null, false, obj);
    }
}
