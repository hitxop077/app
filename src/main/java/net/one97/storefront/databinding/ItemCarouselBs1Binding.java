package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemCarouselBs1Binding extends VI3TfJlk {
    public final LinearLayout accBs1LlParent;
    public final RoundedImageViewUtility imgBs1;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final SFRobotoTextView tvName;

    public ItemCarouselBs1Binding(Object obj, View view, int i10, LinearLayout linearLayout, RoundedImageViewUtility roundedImageViewUtility, SFRobotoTextView sFRobotoTextView) {
        super(obj, view, i10);
        this.accBs1LlParent = linearLayout;
        this.imgBs1 = roundedImageViewUtility;
        this.tvName = sFRobotoTextView;
    }

    public static ItemCarouselBs1Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemCarouselBs1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemCarouselBs1Binding bind(View view, Object obj) {
        return (ItemCarouselBs1Binding) VI3TfJlk.bind(obj, view, R.layout.item_carousel_bs1);
    }

    @Deprecated
    public static ItemCarouselBs1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemCarouselBs1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_bs1, viewGroup, z10, obj);
    }

    public static ItemCarouselBs1Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemCarouselBs1Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemCarouselBs1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_bs1, null, false, obj);
    }
}
