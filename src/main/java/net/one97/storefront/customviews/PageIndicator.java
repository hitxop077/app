package net.one97.storefront.customviews;

import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface PageIndicator extends ViewPager.HicDZW {
    void notifyDataSetChanged();

    @Override // androidx.viewpager.widget.ViewPager.HicDZW
    /* synthetic */ void onPageScrollStateChanged(int i10);

    @Override // androidx.viewpager.widget.ViewPager.HicDZW
    /* synthetic */ void onPageScrolled(int i10, float f10, int i11);

    @Override // androidx.viewpager.widget.ViewPager.HicDZW
    /* synthetic */ void onPageSelected(int i10);

    void setCurrentItem(int i10);

    void setOnPageChangeListener(ViewPager.HicDZW hicDZW);

    void setViewPager(ViewPager viewPager);

    void setViewPager(ViewPager viewPager, int i10);
}
