package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.JQAVH;
import androidx.appcompat.widget.UvR31Td;
import androidx.core.view.B7egvu;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.IMpOqqn;
import g13xi.VVpVRy;
import nozcevf.W7Cnq5;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {
    public final NavigationBarPresenter gmzPK;
    public final LNd998w njNibPNp;
    public final NavigationBarMenuView vo5p9AUA;
    public MenuInflater zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public final void eszJ2B0a(Parcel parcel, ClassLoader classLoader) {
            this.njNibPNp = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.njNibPNp);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            eszJ2B0a(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        NavigationBarPresenter navigationBarPresenter = new NavigationBarPresenter();
        this.gmzPK = navigationBarPresenter;
        Context context2 = getContext();
        int[] iArr = VVpVRy.NavigationBarView;
        int i12 = VVpVRy.NavigationBarView_itemTextAppearanceInactive;
        int i13 = VVpVRy.NavigationBarView_itemTextAppearanceActive;
        UvR31Td uvR31TdZPJpxWz = IMpOqqn.zPJpxWz(context2, attributeSet, iArr, i10, i11, i12, i13);
        LNd998w lNd998w = new LNd998w(context2, getClass(), getMaxItemCount());
        this.njNibPNp = lNd998w;
        NavigationBarMenuView navigationBarMenuViewELbhX59K = eLbhX59K(context2);
        this.vo5p9AUA = navigationBarMenuViewELbhX59K;
        navigationBarPresenter.zPJpxWz(navigationBarMenuViewELbhX59K);
        navigationBarPresenter.aXYSYCVY(1);
        navigationBarMenuViewELbhX59K.setPresenter(navigationBarPresenter);
        lNd998w.aXYSYCVY(navigationBarPresenter);
        navigationBarPresenter.oZ7qYn(getContext(), lNd998w);
        int i14 = VVpVRy.NavigationBarView_itemIconTint;
        if (uvR31TdZPJpxWz.rtsRj(i14)) {
            navigationBarMenuViewELbhX59K.setIconTintList(uvR31TdZPJpxWz.eLbhX59K(i14));
        } else {
            navigationBarMenuViewELbhX59K.setIconTintList(navigationBarMenuViewELbhX59K.ivfTYNl(R.attr.textColorSecondary));
        }
        setItemIconSize(uvR31TdZPJpxWz.osx7Pl0E(VVpVRy.NavigationBarView_itemIconSize, getResources().getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_navigation_bar_item_default_icon_size)));
        if (uvR31TdZPJpxWz.rtsRj(i12)) {
            setItemTextAppearanceInactive(uvR31TdZPJpxWz.uYRSwDm(i12, 0));
        }
        if (uvR31TdZPJpxWz.rtsRj(i13)) {
            setItemTextAppearanceActive(uvR31TdZPJpxWz.uYRSwDm(i13, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.NavigationBarView_itemTextAppearanceActiveBoldEnabled, true));
        int i15 = VVpVRy.NavigationBarView_itemTextColor;
        if (uvR31TdZPJpxWz.rtsRj(i15)) {
            setItemTextColor(uvR31TdZPJpxWz.eLbhX59K(i15));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListDUI84 = ojf0p.LNd998w.dUI84(background);
        if (background == null || colorStateListDUI84 != null) {
            HicDZW hicDZW = new HicDZW(SFMiYa.ivfTYNl(context2, attributeSet, i10, i11).uTIfLNK0());
            if (colorStateListDUI84 != null) {
                hicDZW.oqgjooY(colorStateListDUI84);
            }
            hicDZW.sVizei(context2);
            B7egvu.ax4dV(this, hicDZW);
        }
        int i16 = VVpVRy.NavigationBarView_itemPaddingTop;
        if (uvR31TdZPJpxWz.rtsRj(i16)) {
            setItemPaddingTop(uvR31TdZPJpxWz.osx7Pl0E(i16, 0));
        }
        int i17 = VVpVRy.NavigationBarView_itemPaddingBottom;
        if (uvR31TdZPJpxWz.rtsRj(i17)) {
            setItemPaddingBottom(uvR31TdZPJpxWz.osx7Pl0E(i17, 0));
        }
        int i18 = VVpVRy.NavigationBarView_activeIndicatorLabelPadding;
        if (uvR31TdZPJpxWz.rtsRj(i18)) {
            setActiveIndicatorLabelPadding(uvR31TdZPJpxWz.osx7Pl0E(i18, 0));
        }
        int i19 = VVpVRy.NavigationBarView_elevation;
        if (uvR31TdZPJpxWz.rtsRj(i19)) {
            setElevation(uvR31TdZPJpxWz.osx7Pl0E(i19, 0));
        }
        kvnq9ju.MY3jR.yxejkub(getBackground().mutate(), qphrm.RFQ3AA8.aXYSYCVY(context2, uvR31TdZPJpxWz, VVpVRy.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(uvR31TdZPJpxWz.q1ORKN(VVpVRy.NavigationBarView_labelVisibilityMode, -1));
        int iUYRSwDm = uvR31TdZPJpxWz.uYRSwDm(VVpVRy.NavigationBarView_itemBackground, 0);
        if (iUYRSwDm != 0) {
            navigationBarMenuViewELbhX59K.setItemBackgroundRes(iUYRSwDm);
        } else {
            setItemRippleColor(qphrm.RFQ3AA8.aXYSYCVY(context2, uvR31TdZPJpxWz, VVpVRy.NavigationBarView_itemRippleColor));
        }
        int iUYRSwDm2 = uvR31TdZPJpxWz.uYRSwDm(VVpVRy.NavigationBarView_itemActiveIndicatorStyle, 0);
        if (iUYRSwDm2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iUYRSwDm2, VVpVRy.NavigationBarActiveIndicator);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.NavigationBarActiveIndicator_android_width, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.NavigationBarActiveIndicator_android_height, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(VVpVRy.NavigationBarActiveIndicator_marginHorizontal, 0));
            setItemActiveIndicatorColor(qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayObtainStyledAttributes, VVpVRy.NavigationBarActiveIndicator_android_color));
            setItemActiveIndicatorShapeAppearance(SFMiYa.aXYSYCVY(context2, typedArrayObtainStyledAttributes.getResourceId(VVpVRy.NavigationBarActiveIndicator_shapeAppearance, 0), 0).uTIfLNK0());
            typedArrayObtainStyledAttributes.recycle();
        }
        int i20 = VVpVRy.NavigationBarView_menu;
        if (uvR31TdZPJpxWz.rtsRj(i20)) {
            zDWsfFRp(uvR31TdZPJpxWz.uYRSwDm(i20, 0));
        }
        uvR31TdZPJpxWz.c1pvtY();
        addView(navigationBarMenuViewELbhX59K);
        lNd998w.bzHsCEa(new MY3jR());
    }

    public static /* synthetic */ RFQ3AA8 aXYSYCVY(NavigationBarView navigationBarView) {
        navigationBarView.getClass();
        return null;
    }

    public static /* synthetic */ AAnYcst eszJ2B0a(NavigationBarView navigationBarView) {
        navigationBarView.getClass();
        return null;
    }

    private MenuInflater getMenuInflater() {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new W7Cnq5(getContext());
        }
        return this.zYD7SXW6;
    }

    public abstract NavigationBarMenuView eLbhX59K(Context context);

    public int getActiveIndicatorLabelPadding() {
        return this.vo5p9AUA.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.vo5p9AUA.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.vo5p9AUA.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.vo5p9AUA.getItemActiveIndicatorMarginHorizontal();
    }

    public SFMiYa getItemActiveIndicatorShapeAppearance() {
        return this.vo5p9AUA.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.vo5p9AUA.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.vo5p9AUA.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.vo5p9AUA.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.vo5p9AUA.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.vo5p9AUA.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.vo5p9AUA.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.vo5p9AUA.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.vo5p9AUA.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.vo5p9AUA.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.vo5p9AUA.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.vo5p9AUA.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.vo5p9AUA.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.njNibPNp;
    }

    public JQAVH getMenuView() {
        return this.vo5p9AUA;
    }

    public NavigationBarPresenter getPresenter() {
        return this.gmzPK;
    }

    public int getSelectedItemId() {
        return this.vo5p9AUA.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q2br1ibc.JQAVH.ivfTYNl(this);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.njNibPNp.hOK23P5(savedState.njNibPNp);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.njNibPNp = bundle;
        this.njNibPNp.gOqrBax(bundle);
        return savedState;
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.vo5p9AUA.setActiveIndicatorLabelPadding(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        q2br1ibc.JQAVH.zDWsfFRp(this, f10);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.vo5p9AUA.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.vo5p9AUA.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.vo5p9AUA.setItemActiveIndicatorHeight(i10);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.vo5p9AUA.setItemActiveIndicatorMarginHorizontal(i10);
    }

    public void setItemActiveIndicatorShapeAppearance(SFMiYa sFMiYa) {
        this.vo5p9AUA.setItemActiveIndicatorShapeAppearance(sFMiYa);
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.vo5p9AUA.setItemActiveIndicatorWidth(i10);
    }

    public void setItemBackground(Drawable drawable) {
        this.vo5p9AUA.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        this.vo5p9AUA.setItemBackgroundRes(i10);
    }

    public void setItemIconSize(int i10) {
        this.vo5p9AUA.setItemIconSize(i10);
    }

    public void setItemIconSizeRes(int i10) {
        setItemIconSize(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.vo5p9AUA.setIconTintList(colorStateList);
    }

    public void setItemOnTouchListener(int i10, View.OnTouchListener onTouchListener) {
        this.vo5p9AUA.setItemOnTouchListener(i10, onTouchListener);
    }

    public void setItemPaddingBottom(int i10) {
        this.vo5p9AUA.setItemPaddingBottom(i10);
    }

    public void setItemPaddingTop(int i10) {
        this.vo5p9AUA.setItemPaddingTop(i10);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.vo5p9AUA.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i10) {
        this.vo5p9AUA.setItemTextAppearanceActive(i10);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.vo5p9AUA.setItemTextAppearanceActiveBoldEnabled(z10);
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.vo5p9AUA.setItemTextAppearanceInactive(i10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.vo5p9AUA.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.vo5p9AUA.getLabelVisibilityMode() != i10) {
            this.vo5p9AUA.setLabelVisibilityMode(i10);
            this.gmzPK.ivfTYNl(false);
        }
    }

    public void setSelectedItemId(int i10) {
        MenuItem menuItemFindItem = this.njNibPNp.findItem(i10);
        if (menuItemFindItem == null || this.njNibPNp.fIz14cTt(menuItemFindItem, this.gmzPK, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    public void zDWsfFRp(int i10) {
        this.gmzPK.uTIfLNK0(true);
        getMenuInflater().inflate(i10, this.njNibPNp);
        this.gmzPK.uTIfLNK0(false);
        this.gmzPK.ivfTYNl(true);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR implements androidx.appcompat.view.menu.N1vNRFSd.MY3jR {
        public MY3jR() {
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public boolean eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, MenuItem menuItem) {
            NavigationBarView.eszJ2B0a(NavigationBarView.this);
            NavigationBarView.aXYSYCVY(NavigationBarView.this);
            return false;
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public void aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        }
    }

    public void setOnItemReselectedListener(AAnYcst aAnYcst) {
    }

    public void setOnItemSelectedListener(RFQ3AA8 rfq3aa8) {
    }
}
