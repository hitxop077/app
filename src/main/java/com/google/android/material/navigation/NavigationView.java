package com.google.android.material.navigation;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.widget.UvR31Td;
import androidx.core.view.AXWzg4r;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.EY5bX;
import com.google.android.material.internal.Gyx10a;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.VI3TfJlk;
import g13xi.Bv3FS;
import g13xi.VVpVRy;
import java.util.Objects;
import nozcevf.W7Cnq5;
import q2br1ibc.JQAVH;
import q2br1ibc.NUIvmoc;
import q2br1ibc.SFMiYa;
import rsd3jae.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NavigationView extends ScrimInsetsFrameLayout implements rsd3jae.AAnYcst {
    public ViewTreeObserver.OnGlobalLayoutListener bBHqyf;
    public boolean cOkM2;
    public MenuInflater ca3iT;
    public final Gyx10a dNE3s;
    public final DrawerLayout.N1vNRFSd gzG2nSGx;
    public final int i2VlO;
    public final HicDZW kEFka3;
    public final int lw3QOa;
    public final rsd3jae.RFQ3AA8 nhkrxQ;
    public final VI3TfJlk pz7TsV;
    public final NUIvmoc qLTwSRg;
    public int sRtu3PUY;
    public boolean xnFvJEz;
    public final boolean ytgMq;
    public final int[] zigsCJW;
    public static final int[] aunfN = {R.attr.state_checked};
    public static final int[] lxTJQA = {-16842910};
    public static final int c7YX1WU9 = Bv3FS.Widget_Design_NavigationView;

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends DrawerLayout.XbU7b {
        public MY3jR() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void onDrawerClosed(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                navigationView.nhkrxQ.osx7Pl0E();
                NavigationView.this.yxejkub();
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void onDrawerOpened(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                final rsd3jae.RFQ3AA8 rfq3aa8 = navigationView.nhkrxQ;
                Objects.requireNonNull(rfq3aa8);
                view.post(new Runnable() { // from class: com.google.android.material.navigation.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        rfq3aa8.ivfTYNl();
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ViewTreeObserver.OnGlobalLayoutListener {
        public RFQ3AA8() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.zigsCJW);
            boolean z10 = true;
            boolean z11 = NavigationView.this.zigsCJW[1] == 0;
            NavigationView.this.dNE3s.jdF33N(z11);
            NavigationView navigationView2 = NavigationView.this;
            navigationView2.setDrawTopInsetForeground(z11 && navigationView2.uYRSwDm());
            NavigationView.this.setDrawLeftInsetForeground(NavigationView.this.zigsCJW[0] == 0 || NavigationView.this.zigsCJW[0] + NavigationView.this.getWidth() == 0);
            Activity activityEszJ2B0a = com.google.android.material.internal.RFQ3AA8.eszJ2B0a(NavigationView.this.getContext());
            if (activityEszJ2B0a != null) {
                Rect rectEszJ2B0a = EY5bX.eszJ2B0a(activityEszJ2B0a);
                boolean z12 = rectEszJ2B0a.height() - NavigationView.this.getHeight() == NavigationView.this.zigsCJW[1];
                boolean z13 = Color.alpha(activityEszJ2B0a.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView3 = NavigationView.this;
                navigationView3.setDrawBottomInsetForeground(z12 && z13 && navigationView3.uTIfLNK0());
                if (rectEszJ2B0a.width() != NavigationView.this.zigsCJW[0] && rectEszJ2B0a.width() - NavigationView.this.getWidth() != NavigationView.this.zigsCJW[0]) {
                    z10 = false;
                }
                NavigationView.this.setDrawRightInsetForeground(z10);
            }
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    private ColorStateList dUI84(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListEszJ2B0a = epklhjf.MY3jR.eszJ2B0a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(phbrmr.MY3jR.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateListEszJ2B0a.getDefaultColor();
        int[] iArr = lxTJQA;
        return new ColorStateList(new int[][]{iArr, aunfN, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListEszJ2B0a.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    private MenuInflater getMenuInflater() {
        if (this.ca3iT == null) {
            this.ca3iT = new W7Cnq5(getContext());
        }
        return this.ca3iT;
    }

    @Override // rsd3jae.AAnYcst
    public void cancelBackProgress() {
        rJCQt16();
        this.kEFka3.osx7Pl0E();
        yxejkub();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.qLTwSRg.ivfTYNl(canvas, new wbuavrfk.MY3jR.InterfaceC2314MY3jR() { // from class: com.google.android.material.navigation.N1vNRFSd
            @Override // wbuavrfk.MY3jR.InterfaceC2314MY3jR
            public final void eszJ2B0a(Canvas canvas2) {
                super/*android.view.View*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    public void eszJ2B0a(HTDmd hTDmd) {
        this.dNE3s.uTIfLNK0(hTDmd);
    }

    public HicDZW getBackHelper() {
        return this.kEFka3;
    }

    public MenuItem getCheckedItem() {
        return this.dNE3s.uYRSwDm();
    }

    public int getDividerInsetEnd() {
        return this.dNE3s.yxejkub();
    }

    public int getDividerInsetStart() {
        return this.dNE3s.mTWLV();
    }

    public int getHeaderCount() {
        return this.dNE3s.rJCQt16();
    }

    public Drawable getItemBackground() {
        return this.dNE3s.jAM6dcNA();
    }

    public int getItemHorizontalPadding() {
        return this.dNE3s.rtsRj();
    }

    public int getItemIconPadding() {
        return this.dNE3s.oyaOvpOs();
    }

    public ColorStateList getItemIconTintList() {
        return this.dNE3s.sMxPLer();
    }

    public int getItemMaxLines() {
        return this.dNE3s.n84TFkA9();
    }

    public ColorStateList getItemTextColor() {
        return this.dNE3s.bsO5Vo();
    }

    public int getItemVerticalPadding() {
        return this.dNE3s.c1pvtY();
    }

    public Menu getMenu() {
        return this.pz7TsV;
    }

    public int getSubheaderInsetEnd() {
        return this.dNE3s.mK94T();
    }

    public int getSubheaderInsetStart() {
        return this.dNE3s.eTQUrp();
    }

    @Override // rsd3jae.AAnYcst
    public void handleBackInvoked() {
        Pair pairRJCQt16 = rJCQt16();
        DrawerLayout drawerLayout = (DrawerLayout) pairRJCQt16.first;
        androidx.activity.AAnYcst aAnYcstELbhX59K = this.kEFka3.eLbhX59K();
        if (aAnYcstELbhX59K == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.osx7Pl0E(this);
            return;
        }
        this.kEFka3.oZ7qYn(aAnYcstELbhX59K, ((DrawerLayout.LayoutParams) pairRJCQt16.second).eszJ2B0a, com.google.android.material.navigation.AAnYcst.aXYSYCVY(drawerLayout, this), com.google.android.material.navigation.AAnYcst.eLbhX59K(drawerLayout));
    }

    public final void jAM6dcNA() {
        this.bBHqyf = new RFQ3AA8();
        getViewTreeObserver().addOnGlobalLayoutListener(this.bBHqyf);
    }

    public final void mTWLV(int i10, int i11) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.LayoutParams)) {
            if ((this.sRtu3PUY > 0 || this.ytgMq) && (getBackground() instanceof q2br1ibc.HicDZW)) {
                boolean z10 = AXWzg4r.aXYSYCVY(((DrawerLayout.LayoutParams) getLayoutParams()).eszJ2B0a, B7egvu.mK94T(this)) == 3;
                q2br1ibc.HicDZW hicDZW = (q2br1ibc.HicDZW) getBackground();
                SFMiYa.AAnYcst aAnYcstYxejkub = hicDZW.gA0EO().bsO5Vo().yxejkub(this.sRtu3PUY);
                if (z10) {
                    aAnYcstYxejkub.egsKh(0.0f);
                    aAnYcstYxejkub.sMxPLer(0.0f);
                } else {
                    aAnYcstYxejkub.sgXstV(0.0f);
                    aAnYcstYxejkub.nyeBEo(0.0f);
                }
                SFMiYa sFMiYaUTIfLNK0 = aAnYcstYxejkub.uTIfLNK0();
                hicDZW.setShapeAppearanceModel(sFMiYaUTIfLNK0);
                this.qLTwSRg.dUI84(this, sFMiYaUTIfLNK0);
                this.qLTwSRg.osx7Pl0E(this, new RectF(0.0f, 0.0f, i10, i11));
                this.qLTwSRg.rjljd6i(this, true);
            }
        }
    }

    public final Drawable oZ7qYn(UvR31Td uvR31Td) {
        return rjljd6i(uvR31Td, qphrm.RFQ3AA8.aXYSYCVY(getContext(), uvR31Td, VVpVRy.NavigationView_itemShapeFillColor));
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        JQAVH.ivfTYNl(this);
        ViewParent parent = getParent();
        if ((parent instanceof DrawerLayout) && this.nhkrxQ.aXYSYCVY()) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            drawerLayout.fIz14cTt(this.gzG2nSGx);
            drawerLayout.eszJ2B0a(this.gzG2nSGx);
            if (drawerLayout.jdF33N(this)) {
                this.nhkrxQ.ivfTYNl();
            }
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.bBHqyf);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            ((DrawerLayout) parent).fIz14cTt(this.gzG2nSGx);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), this.i2VlO), 1073741824);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(this.i2VlO, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.pz7TsV.hOK23P5(savedState.njNibPNp);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.njNibPNp = bundle;
        this.pz7TsV.gOqrBax(bundle);
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        mTWLV(i10, i11);
    }

    public void q1ORKN(int i10) {
        this.dNE3s.kOOHmYh(true);
        getMenuInflater().inflate(i10, this.pz7TsV);
        this.dNE3s.kOOHmYh(false);
        this.dNE3s.ivfTYNl(false);
    }

    public View qLLw0g(int i10) {
        return this.dNE3s.wtGiK9b(i10);
    }

    public final Pair rJCQt16() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.LayoutParams)) {
            return new Pair((DrawerLayout) parent, (DrawerLayout.LayoutParams) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    public final Drawable rjljd6i(UvR31Td uvR31Td, ColorStateList colorStateList) {
        q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW(SFMiYa.aXYSYCVY(getContext(), uvR31Td.uYRSwDm(VVpVRy.NavigationView_itemShapeAppearance, 0), uvR31Td.uYRSwDm(VVpVRy.NavigationView_itemShapeAppearanceOverlay, 0)).uTIfLNK0());
        hicDZW.oqgjooY(colorStateList);
        return new InsetDrawable((Drawable) hicDZW, uvR31Td.osx7Pl0E(VVpVRy.NavigationView_itemShapeInsetStart, 0), uvR31Td.osx7Pl0E(VVpVRy.NavigationView_itemShapeInsetTop, 0), uvR31Td.osx7Pl0E(VVpVRy.NavigationView_itemShapeInsetEnd, 0), uvR31Td.osx7Pl0E(VVpVRy.NavigationView_itemShapeInsetBottom, 0));
    }

    public void setBottomInsetScrimEnabled(boolean z10) {
        this.cOkM2 = z10;
    }

    public void setCheckedItem(int i10) {
        MenuItem menuItemFindItem = this.pz7TsV.findItem(i10);
        if (menuItemFindItem != null) {
            this.dNE3s.gA0EO((androidx.appcompat.view.menu.W7Cnq5) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i10) {
        this.dNE3s.fk0tr(i10);
    }

    public void setDividerInsetStart(int i10) {
        this.dNE3s.z3luKc(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        JQAVH.zDWsfFRp(this, f10);
    }

    public void setForceCompatClippingEnabled(boolean z10) {
        this.qLTwSRg.oZ7qYn(this, z10);
    }

    public void setItemBackground(Drawable drawable) {
        this.dNE3s.ceTXybVl(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        setItemBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10));
    }

    public void setItemHorizontalPadding(int i10) {
        this.dNE3s.f4bPf(i10);
    }

    public void setItemHorizontalPaddingResource(int i10) {
        this.dNE3s.f4bPf(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconPadding(int i10) {
        this.dNE3s.myMyVU(i10);
    }

    public void setItemIconPaddingResource(int i10) {
        this.dNE3s.myMyVU(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconSize(int i10) {
        this.dNE3s.sgXstV(i10);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.dNE3s.ydGaB1bU(colorStateList);
    }

    public void setItemMaxLines(int i10) {
        this.dNE3s.aNB31q(i10);
    }

    public void setItemTextAppearance(int i10) {
        this.dNE3s.fIz14cTt(i10);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.dNE3s.sVizei(z10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.dNE3s.m7KrVcu(colorStateList);
    }

    public void setItemVerticalPadding(int i10) {
        this.dNE3s.rrOpSI(i10);
    }

    public void setItemVerticalPaddingResource(int i10) {
        this.dNE3s.rrOpSI(getResources().getDimensionPixelSize(i10));
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        Gyx10a gyx10a = this.dNE3s;
        if (gyx10a != null) {
            gyx10a.hOK23P5(i10);
        }
    }

    public void setSubheaderInsetEnd(int i10) {
        this.dNE3s.gOqrBax(i10);
    }

    public void setSubheaderInsetStart(int i10) {
        this.dNE3s.bzHsCEa(i10);
    }

    public void setTopInsetScrimEnabled(boolean z10) {
        this.xnFvJEz = z10;
    }

    @Override // rsd3jae.AAnYcst
    public void startBackProgress(androidx.activity.AAnYcst aAnYcst) {
        rJCQt16();
        this.kEFka3.zPJpxWz(aAnYcst);
    }

    public boolean uTIfLNK0() {
        return this.cOkM2;
    }

    public boolean uYRSwDm() {
        return this.xnFvJEz;
    }

    @Override // rsd3jae.AAnYcst
    public void updateBackProgress(androidx.activity.AAnYcst aAnYcst) {
        this.kEFka3.q1ORKN(aAnYcst, ((DrawerLayout.LayoutParams) rJCQt16().second).eszJ2B0a);
        if (this.ytgMq) {
            this.sRtu3PUY = dkax3h0.MY3jR.eLbhX59K(0, this.lw3QOa, this.kEFka3.eszJ2B0a(aAnYcst.eszJ2B0a()));
            mTWLV(getWidth(), getHeight());
        }
    }

    public final void yxejkub() {
        if (!this.ytgMq || this.sRtu3PUY == 0) {
            return;
        }
        this.sRtu3PUY = 0;
        mTWLV(getWidth(), getHeight());
    }

    public final boolean zPJpxWz(UvR31Td uvR31Td) {
        return uvR31Td.rtsRj(VVpVRy.NavigationView_itemShapeAppearance) || uvR31Td.rtsRj(VVpVRy.NavigationView_itemShapeAppearanceOverlay);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public Bundle njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.njNibPNp);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.navigationViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(Context context, AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListDUI84;
        int i11;
        int i12 = c7YX1WU9;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i12), attributeSet, i10);
        Gyx10a gyx10a = new Gyx10a();
        this.dNE3s = gyx10a;
        this.zigsCJW = new int[2];
        this.xnFvJEz = true;
        this.cOkM2 = true;
        this.sRtu3PUY = 0;
        this.qLTwSRg = NUIvmoc.eszJ2B0a(this);
        this.kEFka3 = new HicDZW(this);
        this.nhkrxQ = new rsd3jae.RFQ3AA8(this);
        this.gzG2nSGx = new MY3jR();
        Context context2 = getContext();
        VI3TfJlk vI3TfJlk = new VI3TfJlk(context2);
        this.pz7TsV = vI3TfJlk;
        UvR31Td uvR31TdZPJpxWz = IMpOqqn.zPJpxWz(context2, attributeSet, VVpVRy.NavigationView, i10, i12, new int[0]);
        int i13 = VVpVRy.NavigationView_android_background;
        if (uvR31TdZPJpxWz.rtsRj(i13)) {
            B7egvu.ax4dV(this, uvR31TdZPJpxWz.dUI84(i13));
        }
        int iOsx7Pl0E = uvR31TdZPJpxWz.osx7Pl0E(VVpVRy.NavigationView_drawerLayoutCornerSize, 0);
        this.sRtu3PUY = iOsx7Pl0E;
        this.ytgMq = iOsx7Pl0E == 0;
        this.lw3QOa = getResources().getDimensionPixelSize(g13xi.N1vNRFSd.m3_navigation_drawer_layout_corner_size);
        Drawable background = getBackground();
        ColorStateList colorStateListDUI85 = ojf0p.LNd998w.dUI84(background);
        if (background == null || colorStateListDUI85 != null) {
            q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW(SFMiYa.ivfTYNl(context2, attributeSet, i10, i12).uTIfLNK0());
            if (colorStateListDUI85 != null) {
                hicDZW.oqgjooY(colorStateListDUI85);
            }
            hicDZW.sVizei(context2);
            B7egvu.ax4dV(this, hicDZW);
        }
        int i14 = VVpVRy.NavigationView_elevation;
        if (uvR31TdZPJpxWz.rtsRj(i14)) {
            setElevation(uvR31TdZPJpxWz.osx7Pl0E(i14, 0));
        }
        setFitsSystemWindows(uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.NavigationView_android_fitsSystemWindows, false));
        this.i2VlO = uvR31TdZPJpxWz.osx7Pl0E(VVpVRy.NavigationView_android_maxWidth, 0);
        int i15 = VVpVRy.NavigationView_subheaderColor;
        ColorStateList colorStateListELbhX59K = uvR31TdZPJpxWz.rtsRj(i15) ? uvR31TdZPJpxWz.eLbhX59K(i15) : null;
        int i16 = VVpVRy.NavigationView_subheaderTextAppearance;
        int iUYRSwDm = uvR31TdZPJpxWz.rtsRj(i16) ? uvR31TdZPJpxWz.uYRSwDm(i16, 0) : 0;
        if (iUYRSwDm == 0 && colorStateListELbhX59K == null) {
            colorStateListELbhX59K = dUI84(R.attr.textColorSecondary);
        }
        int i17 = VVpVRy.NavigationView_itemIconTint;
        if (uvR31TdZPJpxWz.rtsRj(i17)) {
            colorStateListDUI84 = uvR31TdZPJpxWz.eLbhX59K(i17);
        } else {
            colorStateListDUI84 = dUI84(R.attr.textColorSecondary);
        }
        int i18 = VVpVRy.NavigationView_itemTextAppearance;
        int iUYRSwDm2 = uvR31TdZPJpxWz.rtsRj(i18) ? uvR31TdZPJpxWz.uYRSwDm(i18, 0) : 0;
        boolean zEszJ2B0a = uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.NavigationView_itemTextAppearanceActiveBoldEnabled, true);
        int i19 = VVpVRy.NavigationView_itemIconSize;
        if (uvR31TdZPJpxWz.rtsRj(i19)) {
            setItemIconSize(uvR31TdZPJpxWz.osx7Pl0E(i19, 0));
        }
        int i20 = VVpVRy.NavigationView_itemTextColor;
        ColorStateList colorStateListELbhX59K2 = uvR31TdZPJpxWz.rtsRj(i20) ? uvR31TdZPJpxWz.eLbhX59K(i20) : null;
        if (iUYRSwDm2 == 0 && colorStateListELbhX59K2 == null) {
            colorStateListELbhX59K2 = dUI84(R.attr.textColorPrimary);
        }
        Drawable drawableDUI84 = uvR31TdZPJpxWz.dUI84(VVpVRy.NavigationView_itemBackground);
        if (drawableDUI84 == null && zPJpxWz(uvR31TdZPJpxWz)) {
            drawableDUI84 = oZ7qYn(uvR31TdZPJpxWz);
            ColorStateList colorStateListAXYSYCVY = qphrm.RFQ3AA8.aXYSYCVY(context2, uvR31TdZPJpxWz, VVpVRy.NavigationView_itemRippleColor);
            if (colorStateListAXYSYCVY != null) {
                gyx10a.d3penA(new RippleDrawable(zmj5nmx.AAnYcst.zDWsfFRp(colorStateListAXYSYCVY), null, rjljd6i(uvR31TdZPJpxWz, null)));
            }
        }
        int i21 = VVpVRy.NavigationView_itemHorizontalPadding;
        if (uvR31TdZPJpxWz.rtsRj(i21)) {
            i11 = 0;
            setItemHorizontalPadding(uvR31TdZPJpxWz.osx7Pl0E(i21, 0));
        } else {
            i11 = 0;
        }
        int i22 = VVpVRy.NavigationView_itemVerticalPadding;
        if (uvR31TdZPJpxWz.rtsRj(i22)) {
            setItemVerticalPadding(uvR31TdZPJpxWz.osx7Pl0E(i22, i11));
        }
        setDividerInsetStart(uvR31TdZPJpxWz.osx7Pl0E(VVpVRy.NavigationView_dividerInsetStart, i11));
        setDividerInsetEnd(uvR31TdZPJpxWz.osx7Pl0E(VVpVRy.NavigationView_dividerInsetEnd, i11));
        setSubheaderInsetStart(uvR31TdZPJpxWz.osx7Pl0E(VVpVRy.NavigationView_subheaderInsetStart, i11));
        setSubheaderInsetEnd(uvR31TdZPJpxWz.osx7Pl0E(VVpVRy.NavigationView_subheaderInsetEnd, i11));
        setTopInsetScrimEnabled(uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.NavigationView_topInsetScrimEnabled, this.xnFvJEz));
        setBottomInsetScrimEnabled(uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.NavigationView_bottomInsetScrimEnabled, this.cOkM2));
        int iOsx7Pl0E2 = uvR31TdZPJpxWz.osx7Pl0E(VVpVRy.NavigationView_itemIconPadding, i11);
        setItemMaxLines(uvR31TdZPJpxWz.qLLw0g(VVpVRy.NavigationView_itemMaxLines, 1));
        vI3TfJlk.bzHsCEa(new AAnYcst());
        gyx10a.egsKh(1);
        gyx10a.oZ7qYn(context2, vI3TfJlk);
        if (iUYRSwDm != 0) {
            gyx10a.jNLC3lHE(iUYRSwDm);
        }
        gyx10a.yiLiUsMh(colorStateListELbhX59K);
        gyx10a.ydGaB1bU(colorStateListDUI84);
        gyx10a.hOK23P5(getOverScrollMode());
        if (iUYRSwDm2 != 0) {
            gyx10a.fIz14cTt(iUYRSwDm2);
        }
        gyx10a.sVizei(zEszJ2B0a);
        gyx10a.m7KrVcu(colorStateListELbhX59K2);
        gyx10a.ceTXybVl(drawableDUI84);
        gyx10a.myMyVU(iOsx7Pl0E2);
        vI3TfJlk.aXYSYCVY(gyx10a);
        addView((View) gyx10a.eImdmIyv(this));
        int i23 = VVpVRy.NavigationView_menu;
        if (uvR31TdZPJpxWz.rtsRj(i23)) {
            q1ORKN(uvR31TdZPJpxWz.uYRSwDm(i23, 0));
        }
        int i24 = VVpVRy.NavigationView_headerLayout;
        if (uvR31TdZPJpxWz.rtsRj(i24)) {
            qLLw0g(uvR31TdZPJpxWz.uYRSwDm(i24, 0));
        }
        uvR31TdZPJpxWz.c1pvtY();
        jAM6dcNA();
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.pz7TsV.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.dNE3s.gA0EO((androidx.appcompat.view.menu.W7Cnq5) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements androidx.appcompat.view.menu.N1vNRFSd.MY3jR {
        public AAnYcst() {
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public boolean eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public void aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        }
    }

    public void setNavigationItemSelectedListener(LNd998w lNd998w) {
    }
}
