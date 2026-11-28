package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends ViewPager2.HicDZW {
    public final List eszJ2B0a;

    public AAnYcst(int i10) {
        this.eszJ2B0a = new ArrayList(i10);
    }

    public void aXYSYCVY(ViewPager2.HicDZW hicDZW) {
        this.eszJ2B0a.remove(hicDZW);
    }

    public final void eLbhX59K(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    public void eszJ2B0a(ViewPager2.HicDZW hicDZW) {
        this.eszJ2B0a.add(hicDZW);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
    public void onPageScrollStateChanged(int i10) {
        try {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((ViewPager2.HicDZW) it2.next()).onPageScrollStateChanged(i10);
            }
        } catch (ConcurrentModificationException e10) {
            eLbhX59K(e10);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
    public void onPageScrolled(int i10, float f10, int i11) {
        try {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((ViewPager2.HicDZW) it2.next()).onPageScrolled(i10, f10, i11);
            }
        } catch (ConcurrentModificationException e10) {
            eLbhX59K(e10);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
    public void onPageSelected(int i10) {
        try {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((ViewPager2.HicDZW) it2.next()).onPageSelected(i10);
            }
        } catch (ConcurrentModificationException e10) {
            eLbhX59K(e10);
        }
    }
}
