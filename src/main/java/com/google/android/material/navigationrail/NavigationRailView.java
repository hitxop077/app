package com.google.android.material.navigationrail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.UvR31Td;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import com.google.android.material.navigation.NavigationBarView;
import g13xi.Bv3FS;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import xg1i86h.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NavigationRailView extends NavigationBarView {
    public Boolean dNE3s;
    public View fdmP9GD;
    public Boolean pz7TsV;
    public Boolean vskcqLTQ;
    public final int xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ZKBAd.LNd998w {
        public MY3jR() {
        }

        @Override // com.google.android.material.internal.ZKBAd.LNd998w
        public HTDmd eszJ2B0a(View view, HTDmd hTDmd, ZKBAd.N1vNRFSd n1vNRFSd) {
            N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.oZ7qYn());
            NavigationRailView navigationRailView = NavigationRailView.this;
            if (navigationRailView.mTWLV(navigationRailView.vskcqLTQ)) {
                n1vNRFSd.aXYSYCVY += n1vNRFSdOsx7Pl0E.aXYSYCVY;
            }
            NavigationRailView navigationRailView2 = NavigationRailView.this;
            if (navigationRailView2.mTWLV(navigationRailView2.pz7TsV)) {
                n1vNRFSd.zDWsfFRp += n1vNRFSdOsx7Pl0E.zDWsfFRp;
            }
            NavigationRailView navigationRailView3 = NavigationRailView.this;
            if (navigationRailView3.mTWLV(navigationRailView3.dNE3s)) {
                n1vNRFSd.eszJ2B0a += ZKBAd.yxejkub(view) ? n1vNRFSdOsx7Pl0E.eLbhX59K : n1vNRFSdOsx7Pl0E.eszJ2B0a;
            }
            n1vNRFSd.eszJ2B0a(view);
            return hTDmd;
        }
    }

    public NavigationRailView(Context context) {
        this(context, null);
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    private void qLLw0g() {
        ZKBAd.osx7Pl0E(this, new MY3jR());
    }

    public View getHeaderView() {
        return this.fdmP9GD;
    }

    public int getItemMinimumHeight() {
        return ((NavigationRailMenuView) getMenuView()).getItemMinimumHeight();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    public final boolean mTWLV(Boolean bool) {
        return bool != null ? bool.booleanValue() : B7egvu.sMxPLer(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        NavigationRailMenuView navigationRailMenuView = getNavigationRailMenuView();
        int i14 = 0;
        if (uTIfLNK0()) {
            int bottom = this.fdmP9GD.getBottom() + this.xINpNt2d;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i14 = bottom - top;
            }
        } else if (navigationRailMenuView.uYRSwDm()) {
            i14 = this.xINpNt2d;
        }
        if (i14 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i14, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i14);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iUYRSwDm = uYRSwDm(i10);
        super.onMeasure(iUYRSwDm, i11);
        if (uTIfLNK0()) {
            measureChild(getNavigationRailMenuView(), iUYRSwDm, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.fdmP9GD.getMeasuredHeight()) - this.xINpNt2d, Integer.MIN_VALUE));
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public NavigationRailMenuView eLbhX59K(Context context) {
        return new NavigationRailMenuView(context);
    }

    public void rjljd6i(int i10) {
        zPJpxWz(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this, false));
    }

    public void setItemMinimumHeight(int i10) {
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i10);
    }

    public void setMenuGravity(int i10) {
        getNavigationRailMenuView().setMenuGravity(i10);
    }

    public final boolean uTIfLNK0() {
        View view = this.fdmP9GD;
        return (view == null || view.getVisibility() == 8) ? false : true;
    }

    public final int uYRSwDm(int i10) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i10) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), 1073741824);
    }

    public void yxejkub() {
        View view = this.fdmP9GD;
        if (view != null) {
            removeView(view);
            this.fdmP9GD = null;
        }
    }

    public void zPJpxWz(View view) {
        yxejkub();
        this.fdmP9GD = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.xINpNt2d;
        addView(view, 0, layoutParams);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, RFQ3AA8.navigationRailStyle);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, Bv3FS.Widget_MaterialComponents_NavigationRailView);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.vskcqLTQ = null;
        this.pz7TsV = null;
        this.dNE3s = null;
        this.xINpNt2d = getResources().getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_navigation_rail_margin);
        Context context2 = getContext();
        UvR31Td uvR31TdZPJpxWz = IMpOqqn.zPJpxWz(context2, attributeSet, VVpVRy.NavigationRailView, i10, i11, new int[0]);
        int iUYRSwDm = uvR31TdZPJpxWz.uYRSwDm(VVpVRy.NavigationRailView_headerLayout, 0);
        if (iUYRSwDm != 0) {
            rjljd6i(iUYRSwDm);
        }
        setMenuGravity(uvR31TdZPJpxWz.qLLw0g(VVpVRy.NavigationRailView_menuGravity, 49));
        int i12 = VVpVRy.NavigationRailView_itemMinHeight;
        if (uvR31TdZPJpxWz.rtsRj(i12)) {
            setItemMinimumHeight(uvR31TdZPJpxWz.osx7Pl0E(i12, -1));
        }
        int i13 = VVpVRy.NavigationRailView_paddingTopSystemWindowInsets;
        if (uvR31TdZPJpxWz.rtsRj(i13)) {
            this.vskcqLTQ = Boolean.valueOf(uvR31TdZPJpxWz.eszJ2B0a(i13, false));
        }
        int i14 = VVpVRy.NavigationRailView_paddingBottomSystemWindowInsets;
        if (uvR31TdZPJpxWz.rtsRj(i14)) {
            this.pz7TsV = Boolean.valueOf(uvR31TdZPJpxWz.eszJ2B0a(i14, false));
        }
        int i15 = VVpVRy.NavigationRailView_paddingStartSystemWindowInsets;
        if (uvR31TdZPJpxWz.rtsRj(i15)) {
            this.dNE3s = Boolean.valueOf(uvR31TdZPJpxWz.eszJ2B0a(i15, false));
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.m3_navigation_rail_item_padding_top_with_large_font);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.m3_navigation_rail_item_padding_bottom_with_large_font);
        float fAXYSYCVY = dkax3h0.MY3jR.aXYSYCVY(0.0f, 1.0f, 0.3f, 1.0f, qphrm.RFQ3AA8.osx7Pl0E(context2) - 1.0f);
        float fELbhX59K = dkax3h0.MY3jR.eLbhX59K(getItemPaddingTop(), dimensionPixelOffset, fAXYSYCVY);
        float fELbhX59K2 = dkax3h0.MY3jR.eLbhX59K(getItemPaddingBottom(), dimensionPixelOffset2, fAXYSYCVY);
        setItemPaddingTop(Math.round(fELbhX59K));
        setItemPaddingBottom(Math.round(fELbhX59K2));
        uvR31TdZPJpxWz.c1pvtY();
        qLLw0g();
    }
}
