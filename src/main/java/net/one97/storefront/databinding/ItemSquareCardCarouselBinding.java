package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSquareCardCarouselBinding extends VI3TfJlk {
    public final RelativeLayout accLlParent;
    public final RoundedImageViewUtility iconIv;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView nameTv;
    public final TextView titleTv;

    public ItemSquareCardCarouselBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, RoundedImageViewUtility roundedImageViewUtility, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.accLlParent = relativeLayout;
        this.iconIv = roundedImageViewUtility;
        this.nameTv = textView;
        this.titleTv = textView2;
    }

    public static ItemSquareCardCarouselBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSquareCardCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemSquareCardCarouselBinding bind(View view, Object obj) {
        return (ItemSquareCardCarouselBinding) VI3TfJlk.bind(obj, view, R.layout.item_square_card_carousel);
    }

    @Deprecated
    public static ItemSquareCardCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSquareCardCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_square_card_carousel, viewGroup, z10, obj);
    }

    public static ItemSquareCardCarouselBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSquareCardCarouselBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSquareCardCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_square_card_carousel, null, false, obj);
    }
}
