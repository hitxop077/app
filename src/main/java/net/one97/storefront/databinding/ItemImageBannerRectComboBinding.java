package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemImageBannerRectComboBinding extends VI3TfJlk {
    public final RoundedImageViewUtility accImage;
    protected Integer mCornerRadius;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected Integer mRoundedImageCornerRadius;

    public ItemImageBannerRectComboBinding(Object obj, View view, int i10, RoundedImageViewUtility roundedImageViewUtility) {
        super(obj, view, i10);
        this.accImage = roundedImageViewUtility;
    }

    public static ItemImageBannerRectComboBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemImageBannerRectComboBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Integer getCornerRadius() {
        return this.mCornerRadius;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public Integer getRoundedImageCornerRadius() {
        return this.mRoundedImageCornerRadius;
    }

    public abstract void setCornerRadius(Integer num);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setRoundedImageCornerRadius(Integer num);

    @Deprecated
    public static ItemImageBannerRectComboBinding bind(View view, Object obj) {
        return (ItemImageBannerRectComboBinding) VI3TfJlk.bind(obj, view, R.layout.item_image_banner_rect_combo);
    }

    @Deprecated
    public static ItemImageBannerRectComboBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemImageBannerRectComboBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_image_banner_rect_combo, viewGroup, z10, obj);
    }

    public static ItemImageBannerRectComboBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemImageBannerRectComboBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemImageBannerRectComboBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_image_banner_rect_combo, null, false, obj);
    }
}
