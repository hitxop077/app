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
public abstract class ItemVpH1BannerHomeBinding extends VI3TfJlk {
    public final ConstraintLayout accItemH1Home;
    public final SFBaseImageView h1ViewpagerImage;
    protected SliderViewPagerAdapter mHandler;
    protected Item mItem;

    public ItemVpH1BannerHomeBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.accItemH1Home = constraintLayout;
        this.h1ViewpagerImage = sFBaseImageView;
    }

    public static ItemVpH1BannerHomeBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemVpH1BannerHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemVpH1BannerHomeBinding bind(View view, Object obj) {
        return (ItemVpH1BannerHomeBinding) VI3TfJlk.bind(obj, view, R.layout.item_vp_h1_banner_home);
    }

    @Deprecated
    public static ItemVpH1BannerHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemVpH1BannerHomeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_vp_h1_banner_home, viewGroup, z10, obj);
    }

    public static ItemVpH1BannerHomeBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemVpH1BannerHomeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemVpH1BannerHomeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_vp_h1_banner_home, null, false, obj);
    }
}
