package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.CirclePageIndicator;
import net.one97.storefront.view.adapter.SlidingViewPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemH1BannerBinding extends VI3TfJlk {
    public final RelativeLayout accH1ViewPagerLayout;
    public final SlidingViewPager accMallImagePager;
    public final CirclePageIndicator sliderPageIndicator;

    public ItemH1BannerBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, SlidingViewPager slidingViewPager, CirclePageIndicator circlePageIndicator) {
        super(obj, view, i10);
        this.accH1ViewPagerLayout = relativeLayout;
        this.accMallImagePager = slidingViewPager;
        this.sliderPageIndicator = circlePageIndicator;
    }

    public static ItemH1BannerBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemH1BannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemH1BannerBinding bind(View view, Object obj) {
        return (ItemH1BannerBinding) VI3TfJlk.bind(obj, view, R.layout.item_h1_banner);
    }

    @Deprecated
    public static ItemH1BannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemH1BannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_h1_banner, viewGroup, z10, obj);
    }

    public static ItemH1BannerBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemH1BannerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemH1BannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_h1_banner, null, false, obj);
    }
}
