package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements ViewPager2.Lx1jI {
    public final int eszJ2B0a;

    public LNd998w(int i10) {
        HicDZW.ivfTYNl(i10, "Margin must be non-negative");
        this.eszJ2B0a = i10;
    }

    public final ViewPager2 eszJ2B0a(View view) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof ViewPager2)) {
            return (ViewPager2) parent2;
        }
        throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
    }

    @Override // androidx.viewpager2.widget.ViewPager2.Lx1jI
    public void transformPage(View view, float f10) {
        ViewPager2 viewPager2EszJ2B0a = eszJ2B0a(view);
        float f11 = this.eszJ2B0a * f10;
        if (viewPager2EszJ2B0a.getOrientation() != 0) {
            view.setTranslationY(f11);
            return;
        }
        if (viewPager2EszJ2B0a.dUI84()) {
            f11 = -f11;
        }
        view.setTranslationX(f11);
    }
}
