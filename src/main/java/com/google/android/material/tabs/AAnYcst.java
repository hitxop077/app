package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final ViewPager2 aXYSYCVY;
    public boolean dUI84;
    public final boolean eLbhX59K;
    public final TabLayout eszJ2B0a;
    public final InterfaceC0860AAnYcst ivfTYNl;
    public RFQ3AA8 oZ7qYn;
    public RecyclerView.GU39Hcg osx7Pl0E;
    public TabLayout.LNd998w rjljd6i;
    public final boolean zDWsfFRp;
    public RecyclerView.JQAVH zPJpxWz;

    /* JADX INFO: renamed from: com.google.android.material.tabs.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0860AAnYcst {
        void eszJ2B0a(TabLayout.W7Cnq5 w7Cnq5, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onChanged() {
            AAnYcst.this.aXYSYCVY();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeChanged(int i10, int i11) {
            AAnYcst.this.aXYSYCVY();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeInserted(int i10, int i11) {
            AAnYcst.this.aXYSYCVY();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeMoved(int i10, int i11, int i12) {
            AAnYcst.this.aXYSYCVY();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeRemoved(int i10, int i11) {
            AAnYcst.this.aXYSYCVY();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeChanged(int i10, int i11, Object obj) {
            AAnYcst.this.aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends ViewPager2.HicDZW {
        public int aXYSYCVY;
        public int eLbhX59K;
        public final WeakReference eszJ2B0a;

        public RFQ3AA8(TabLayout tabLayout) {
            this.eszJ2B0a = new WeakReference(tabLayout);
            eszJ2B0a();
        }

        public void eszJ2B0a() {
            this.eLbhX59K = 0;
            this.aXYSYCVY = 0;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageScrollStateChanged(int i10) {
            this.aXYSYCVY = this.eLbhX59K;
            this.eLbhX59K = i10;
            TabLayout tabLayout = (TabLayout) this.eszJ2B0a.get();
            if (tabLayout != null) {
                tabLayout.hOK23P5(this.eLbhX59K);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
            TabLayout tabLayout = (TabLayout) this.eszJ2B0a.get();
            if (tabLayout != null) {
                int i12 = this.eLbhX59K;
                boolean z10 = true;
                if (i12 == 2 && this.aXYSYCVY != 1) {
                    z10 = false;
                }
                if (i12 == 2 && this.aXYSYCVY == 0) {
                    z10 = false;
                }
                tabLayout.aNB31q(i10, f10, z10, z10, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageSelected(int i10) {
            TabLayout tabLayout = (TabLayout) this.eszJ2B0a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.eLbhX59K;
            tabLayout.sgXstV(tabLayout.wtGiK9b(i10), i11 == 0 || (i11 == 2 && this.aXYSYCVY == 0));
        }
    }

    public AAnYcst(TabLayout tabLayout, ViewPager2 viewPager2, InterfaceC0860AAnYcst interfaceC0860AAnYcst) {
        this(tabLayout, viewPager2, true, interfaceC0860AAnYcst);
    }

    public void aXYSYCVY() {
        this.eszJ2B0a.ceTXybVl();
        RecyclerView.GU39Hcg gU39Hcg = this.osx7Pl0E;
        if (gU39Hcg != null) {
            int itemCount = gU39Hcg.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                TabLayout.W7Cnq5 w7Cnq5Fk0tr = this.eszJ2B0a.fk0tr();
                this.ivfTYNl.eszJ2B0a(w7Cnq5Fk0tr, i10);
                this.eszJ2B0a.qLLw0g(w7Cnq5Fk0tr, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.aXYSYCVY.getCurrentItem(), this.eszJ2B0a.getTabCount() - 1);
                if (iMin != this.eszJ2B0a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.eszJ2B0a;
                    tabLayout.myMyVU(tabLayout.wtGiK9b(iMin));
                }
            }
        }
    }

    public void eszJ2B0a() {
        if (this.dUI84) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.GU39Hcg adapter = this.aXYSYCVY.getAdapter();
        this.osx7Pl0E = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.dUI84 = true;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.eszJ2B0a);
        this.oZ7qYn = rfq3aa8;
        this.aXYSYCVY.zPJpxWz(rfq3aa8);
        LNd998w lNd998w = new LNd998w(this.aXYSYCVY, this.zDWsfFRp);
        this.rjljd6i = lNd998w;
        this.eszJ2B0a.oZ7qYn(lNd998w);
        if (this.eLbhX59K) {
            MY3jR mY3jR = new MY3jR();
            this.zPJpxWz = mY3jR;
            this.osx7Pl0E.registerAdapterDataObserver(mY3jR);
        }
        aXYSYCVY();
        this.eszJ2B0a.setScrollPosition(this.aXYSYCVY.getCurrentItem(), 0.0f, true);
    }

    public AAnYcst(TabLayout tabLayout, ViewPager2 viewPager2, boolean z10, InterfaceC0860AAnYcst interfaceC0860AAnYcst) {
        this(tabLayout, viewPager2, z10, true, interfaceC0860AAnYcst);
    }

    public AAnYcst(TabLayout tabLayout, ViewPager2 viewPager2, boolean z10, boolean z11, InterfaceC0860AAnYcst interfaceC0860AAnYcst) {
        this.eszJ2B0a = tabLayout;
        this.aXYSYCVY = viewPager2;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = interfaceC0860AAnYcst;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements TabLayout.LNd998w {
        public final boolean aXYSYCVY;
        public final ViewPager2 eszJ2B0a;

        public LNd998w(ViewPager2 viewPager2, boolean z10) {
            this.eszJ2B0a = viewPager2;
            this.aXYSYCVY = z10;
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabSelected(TabLayout.W7Cnq5 w7Cnq5) {
            this.eszJ2B0a.setCurrentItem(w7Cnq5.dUI84(), this.aXYSYCVY);
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabReselected(TabLayout.W7Cnq5 w7Cnq5) {
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabUnselected(TabLayout.W7Cnq5 w7Cnq5) {
        }
    }
}
