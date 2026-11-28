package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSquareBannerBinding extends VI3TfJlk {
    public final ConstraintLayout accSqImage;
    public final SFBaseImageView avatar;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public ItemSquareBannerBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.accSqImage = constraintLayout;
        this.avatar = sFBaseImageView;
    }

    public static ItemSquareBannerBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSquareBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemSquareBannerBinding bind(View view, Object obj) {
        return (ItemSquareBannerBinding) VI3TfJlk.bind(obj, view, R.layout.item_square_banner);
    }

    @Deprecated
    public static ItemSquareBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSquareBannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_square_banner, viewGroup, z10, obj);
    }

    public static ItemSquareBannerBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSquareBannerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSquareBannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_square_banner, null, false, obj);
    }
}
