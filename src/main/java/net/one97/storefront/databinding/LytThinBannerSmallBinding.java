package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytThinBannerSmallBinding extends VI3TfJlk {
    public final ConstraintLayout accViewPagerLayout;
    public final SFImageView avatar;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public LytThinBannerSmallBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFImageView sFImageView) {
        super(obj, view, i10);
        this.accViewPagerLayout = constraintLayout;
        this.avatar = sFImageView;
    }

    public static LytThinBannerSmallBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytThinBannerSmallBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static LytThinBannerSmallBinding bind(View view, Object obj) {
        return (LytThinBannerSmallBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_thin_banner_small);
    }

    @Deprecated
    public static LytThinBannerSmallBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytThinBannerSmallBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_thin_banner_small, viewGroup, z10, obj);
    }

    public static LytThinBannerSmallBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytThinBannerSmallBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytThinBannerSmallBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_thin_banner_small, null, false, obj);
    }
}
