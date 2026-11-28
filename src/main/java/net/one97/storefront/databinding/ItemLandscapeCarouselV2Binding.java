package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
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
public abstract class ItemLandscapeCarouselV2Binding extends VI3TfJlk {
    public final ConstraintLayout accLcItemLayout;
    public final SFBaseImageView imgItem;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView tvSubTitle;
    public final TextView tvTitle;

    public ItemLandscapeCarouselV2Binding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.accLcItemLayout = constraintLayout;
        this.imgItem = sFBaseImageView;
        this.tvSubTitle = textView;
        this.tvTitle = textView2;
    }

    public static ItemLandscapeCarouselV2Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemLandscapeCarouselV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemLandscapeCarouselV2Binding bind(View view, Object obj) {
        return (ItemLandscapeCarouselV2Binding) VI3TfJlk.bind(obj, view, R.layout.item_landscape_carousel_v2);
    }

    @Deprecated
    public static ItemLandscapeCarouselV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemLandscapeCarouselV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_landscape_carousel_v2, viewGroup, z10, obj);
    }

    public static ItemLandscapeCarouselV2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemLandscapeCarouselV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemLandscapeCarouselV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_landscape_carousel_v2, null, false, obj);
    }
}
