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
import net.one97.storefront.view.adapter.SliderViewPagerAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemH1FullBannerBinding extends VI3TfJlk {
    public final ConstraintLayout accClItemH1Full;
    public final SFBaseImageView h1FullAvatar;
    protected SliderViewPagerAdapter mHandler;
    protected Item mItem;

    public ItemH1FullBannerBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.accClItemH1Full = constraintLayout;
        this.h1FullAvatar = sFBaseImageView;
    }

    public static ItemH1FullBannerBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemH1FullBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SliderViewPagerAdapter getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setHandler(SliderViewPagerAdapter sliderViewPagerAdapter);

    public abstract void setItem(Item item);

    @Deprecated
    public static ItemH1FullBannerBinding bind(View view, Object obj) {
        return (ItemH1FullBannerBinding) VI3TfJlk.bind(obj, view, R.layout.item_h1_full_banner);
    }

    @Deprecated
    public static ItemH1FullBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemH1FullBannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_h1_full_banner, viewGroup, z10, obj);
    }

    public static ItemH1FullBannerBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemH1FullBannerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemH1FullBannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_h1_full_banner, null, false, obj);
    }
}
