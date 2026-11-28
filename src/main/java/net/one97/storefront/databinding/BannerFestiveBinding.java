package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.BannerFestiveVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BannerFestiveBinding extends VI3TfJlk {
    public final SFImageView ivFestiveBanner;
    protected BannerFestiveVH mHandler;
    protected Item mItem;
    protected View mView;

    public BannerFestiveBinding(Object obj, android.view.View view, int i10, SFImageView sFImageView) {
        super(obj, view, i10);
        this.ivFestiveBanner = sFImageView;
    }

    public static BannerFestiveBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BannerFestiveBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public BannerFestiveVH getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setHandler(BannerFestiveVH bannerFestiveVH);

    public abstract void setItem(Item item);

    public abstract void setView(View view);

    @Deprecated
    public static BannerFestiveBinding bind(android.view.View view, Object obj) {
        return (BannerFestiveBinding) VI3TfJlk.bind(obj, view, R.layout.banner_festive);
    }

    @Deprecated
    public static BannerFestiveBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BannerFestiveBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.banner_festive, viewGroup, z10, obj);
    }

    public static BannerFestiveBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BannerFestiveBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BannerFestiveBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.banner_festive, null, false, obj);
    }
}
