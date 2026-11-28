package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends ViewPager2.HicDZW {
    public ViewPager2.Lx1jI aXYSYCVY;
    public final LinearLayoutManager eszJ2B0a;

    public N1vNRFSd(LinearLayoutManager linearLayoutManager) {
        this.eszJ2B0a = linearLayoutManager;
    }

    public void aXYSYCVY(ViewPager2.Lx1jI lx1jI) {
        this.aXYSYCVY = lx1jI;
    }

    public ViewPager2.Lx1jI eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
    public void onPageScrolled(int i10, float f10, int i11) {
        if (this.aXYSYCVY == null) {
            return;
        }
        float f11 = -f10;
        for (int i12 = 0; i12 < this.eszJ2B0a.getChildCount(); i12++) {
            View childAt = this.eszJ2B0a.getChildAt(i12);
            if (childAt == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i12), Integer.valueOf(this.eszJ2B0a.getChildCount())));
            }
            this.aXYSYCVY.transformPage(childAt, (this.eszJ2B0a.getPosition(childAt) - i10) + f11);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
    public void onPageScrollStateChanged(int i10) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
    public void onPageSelected(int i10) {
    }
}
