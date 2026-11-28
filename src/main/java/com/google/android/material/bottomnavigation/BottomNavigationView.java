package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.UvR31Td;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;
import g13xi.Bv3FS;
import g13xi.LNd998w;
import g13xi.N1vNRFSd;
import g13xi.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationView extends NavigationBarView {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst extends NavigationBarView.AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR implements ZKBAd.LNd998w {
        public MY3jR() {
        }

        @Override // com.google.android.material.internal.ZKBAd.LNd998w
        public HTDmd eszJ2B0a(View view, HTDmd hTDmd, ZKBAd.N1vNRFSd n1vNRFSd) {
            n1vNRFSd.zDWsfFRp += hTDmd.zPJpxWz();
            boolean z10 = B7egvu.mK94T(view) == 1;
            int iQLLw0g = hTDmd.qLLw0g();
            int iQ1ORKN = hTDmd.q1ORKN();
            n1vNRFSd.eszJ2B0a += z10 ? iQ1ORKN : iQLLw0g;
            int i10 = n1vNRFSd.eLbhX59K;
            if (!z10) {
                iQLLw0g = iQ1ORKN;
            }
            n1vNRFSd.eLbhX59K = i10 + iQLLw0g;
            n1vNRFSd.eszJ2B0a(view);
            return hTDmd;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface RFQ3AA8 extends NavigationBarView.RFQ3AA8 {
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public final int dUI84(int i10) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i10) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), suggestedMinimumHeight + getPaddingTop() + getPaddingBottom()), 1073741824);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public NavigationBarMenuView eLbhX59K(Context context) {
        return new BottomNavigationMenuView(context);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 5;
    }

    public final void ivfTYNl(Context context) {
        View view = new View(context);
        view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, LNd998w.design_bottom_navigation_shadow_color));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(N1vNRFSd.design_bottom_navigation_shadow_height)));
        addView(view);
    }

    public final boolean oZ7qYn() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, dUI84(i11));
    }

    public final void osx7Pl0E() {
        ZKBAd.osx7Pl0E(this, new MY3jR());
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) getMenuView();
        if (bottomNavigationMenuView.uYRSwDm() != z10) {
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(z10);
            getPresenter().ivfTYNl(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(AAnYcst aAnYcst) {
        setOnItemReselectedListener(aAnYcst);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(RFQ3AA8 rfq3aa8) {
        setOnItemSelectedListener(rfq3aa8);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.bottomNavigationStyle);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, Bv3FS.Widget_Design_BottomNavigationView);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Context context2 = getContext();
        UvR31Td uvR31TdZPJpxWz = IMpOqqn.zPJpxWz(context2, attributeSet, VVpVRy.BottomNavigationView, i10, i11, new int[0]);
        setItemHorizontalTranslationEnabled(uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.BottomNavigationView_itemHorizontalTranslationEnabled, true));
        int i12 = VVpVRy.BottomNavigationView_android_minHeight;
        if (uvR31TdZPJpxWz.rtsRj(i12)) {
            setMinimumHeight(uvR31TdZPJpxWz.osx7Pl0E(i12, 0));
        }
        if (uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.BottomNavigationView_compatShadowEnabled, true) && oZ7qYn()) {
            ivfTYNl(context2);
        }
        uvR31TdZPJpxWz.c1pvtY();
        osx7Pl0E();
    }
}
