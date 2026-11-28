package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.JQAVH;
import androidx.appcompat.view.menu.W7Cnq5;
import androidx.core.view.B7egvu;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionSet;
import com.google.android.material.internal.LksRT6;
import java.util.HashSet;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;
import wodoxfe.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NavigationBarMenuView extends ViewGroup implements JQAVH {
    public boolean aunfN;
    public int bBHqyf;
    public int c7YX1WU9;
    public boolean cOkM2;
    public final ColorStateList ca3iT;
    public ColorStateList dNE3s;
    public boolean egwiL;
    public NavigationBarItemView[] fdmP9GD;
    public final wodoxfe.XbU7b gmzPK;
    public int gzG2nSGx;
    public ColorStateList hPPIn;
    public int i2VlO;
    public SFMiYa jac3rpKK;
    public int kEFka3;
    public int lw3QOa;
    public int lxTJQA;
    public int nhkrxQ;
    public final TransitionSet njNibPNp;
    public int pz7TsV;
    public final SparseArray qLTwSRg;
    public Drawable sRtu3PUY;
    public NavigationBarPresenter tEbMphw;
    public int unpHX;
    public final View.OnClickListener vo5p9AUA;
    public int vskcqLTQ;
    public androidx.appcompat.view.menu.N1vNRFSd vzUOf;
    public int xINpNt2d;
    public int xnFvJEz;
    public ColorStateList ytgMq;
    public final SparseArray zYD7SXW6;
    public ColorStateList zigsCJW;
    public static final int[] tsE7SX = {R.attr.state_checked};
    public static final int[] rNBr2J6 = {-16842910};

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            W7Cnq5 itemData = ((NavigationBarItemView) view).getItemData();
            if (NavigationBarMenuView.this.vzUOf.fIz14cTt(itemData, NavigationBarMenuView.this.tEbMphw, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public NavigationBarMenuView(Context context) {
        super(context);
        this.gmzPK = new GU39Hcg(5);
        this.zYD7SXW6 = new SparseArray(5);
        this.vskcqLTQ = 0;
        this.pz7TsV = 0;
        this.qLTwSRg = new SparseArray(5);
        this.kEFka3 = -1;
        this.nhkrxQ = -1;
        this.gzG2nSGx = -1;
        this.egwiL = false;
        this.ca3iT = ivfTYNl(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.njNibPNp = null;
        } else {
            AutoTransition autoTransition = new AutoTransition();
            this.njNibPNp = autoTransition;
            autoTransition.ixFdeR(0);
            autoTransition.nZaGFW(rsd3jae.JQAVH.osx7Pl0E(getContext(), g13xi.RFQ3AA8.motionDurationMedium4, getResources().getInteger(g13xi.GU39Hcg.material_motion_duration_long_1)));
            autoTransition.oG3PNj(rsd3jae.JQAVH.dUI84(getContext(), g13xi.RFQ3AA8.motionEasingStandard, dkax3h0.MY3jR.aXYSYCVY));
            autoTransition.xAepMXB(new LksRT6());
        }
        this.vo5p9AUA = new MY3jR();
        B7egvu.aB0u11(this, 1);
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.gmzPK.acquire();
        return navigationBarItemView == null ? dUI84(getContext()) : navigationBarItemView;
    }

    private void setBadgeIfNeeded(NavigationBarItemView navigationBarItemView) {
        com.google.android.material.badge.MY3jR mY3jR;
        int id2 = navigationBarItemView.getId();
        if (rjljd6i(id2) && (mY3jR = (com.google.android.material.badge.MY3jR) this.qLTwSRg.get(id2)) != null) {
            navigationBarItemView.setBadge(mY3jR);
        }
    }

    public abstract NavigationBarItemView dUI84(Context context);

    @Override // androidx.appcompat.view.menu.JQAVH
    public void eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        this.vzUOf = n1vNRFSd;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.gzG2nSGx;
    }

    public SparseArray<com.google.android.material.badge.MY3jR> getBadgeDrawables() {
        return this.qLTwSRg;
    }

    public ColorStateList getIconTintList() {
        return this.dNE3s;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.hPPIn;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.aunfN;
    }

    public int getItemActiveIndicatorHeight() {
        return this.c7YX1WU9;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.unpHX;
    }

    public SFMiYa getItemActiveIndicatorShapeAppearance() {
        return this.jac3rpKK;
    }

    public int getItemActiveIndicatorWidth() {
        return this.lxTJQA;
    }

    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.sRtu3PUY : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.lw3QOa;
    }

    public int getItemIconSize() {
        return this.i2VlO;
    }

    public int getItemPaddingBottom() {
        return this.nhkrxQ;
    }

    public int getItemPaddingTop() {
        return this.kEFka3;
    }

    public ColorStateList getItemRippleColor() {
        return this.ytgMq;
    }

    public int getItemTextAppearanceActive() {
        return this.xnFvJEz;
    }

    public int getItemTextAppearanceInactive() {
        return this.bBHqyf;
    }

    public ColorStateList getItemTextColor() {
        return this.zigsCJW;
    }

    public int getLabelVisibilityMode() {
        return this.xINpNt2d;
    }

    public androidx.appcompat.view.menu.N1vNRFSd getMenu() {
        return this.vzUOf;
    }

    public int getSelectedItemId() {
        return this.vskcqLTQ;
    }

    public int getSelectedItemPosition() {
        return this.pz7TsV;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public ColorStateList ivfTYNl(int i10) {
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
        int[] iArr = rNBr2J6;
        return new ColorStateList(new int[][]{iArr, tsE7SX, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListEszJ2B0a.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    public boolean oZ7qYn(int i10, int i11) {
        if (i10 == -1) {
            return i11 > 3;
        }
        return i10 == 0;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        n61oxo9k.LksRT6.iqeJCB(accessibilityNodeInfo).aB0u11(n61oxo9k.LksRT6.XbU7b.zDWsfFRp(1, this.vzUOf.z3luKc().size(), false, 1));
    }

    public final Drawable osx7Pl0E() {
        if (this.jac3rpKK == null || this.hPPIn == null) {
            return null;
        }
        HicDZW hicDZW = new HicDZW(this.jac3rpKK);
        hicDZW.oqgjooY(this.hPPIn);
        return hicDZW;
    }

    public void q1ORKN(int i10) {
        int size = this.vzUOf.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.vzUOf.getItem(i11);
            if (i10 == item.getItemId()) {
                this.vskcqLTQ = i10;
                this.pz7TsV = i11;
                item.setChecked(true);
                return;
            }
        }
    }

    public void qLLw0g(SparseArray sparseArray) {
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            if (this.qLTwSRg.indexOfKey(iKeyAt) < 0) {
                this.qLTwSRg.append(iKeyAt, (com.google.android.material.badge.MY3jR) sparseArray.get(iKeyAt));
            }
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                com.google.android.material.badge.MY3jR mY3jR = (com.google.android.material.badge.MY3jR) this.qLTwSRg.get(navigationBarItemView.getId());
                if (mY3jR != null) {
                    navigationBarItemView.setBadge(mY3jR);
                }
            }
        }
    }

    public final boolean rjljd6i(int i10) {
        return i10 != -1;
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.gzG2nSGx = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorLabelPadding(i10);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.dNE3s = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.hPPIn = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(osx7Pl0E());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.aunfN = z10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.c7YX1WU9 = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorHeight(i10);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.unpHX = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorMarginHorizontal(i10);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z10) {
        this.egwiL = z10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(SFMiYa sFMiYa) {
        this.jac3rpKK = sFMiYa;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(osx7Pl0E());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.lxTJQA = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorWidth(i10);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.sRtu3PUY = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.lw3QOa = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i10);
            }
        }
    }

    public void setItemIconSize(int i10) {
        this.i2VlO = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i10);
            }
        }
    }

    public void setItemOnTouchListener(int i10, View.OnTouchListener onTouchListener) {
        if (onTouchListener == null) {
            this.zYD7SXW6.remove(i10);
        } else {
            this.zYD7SXW6.put(i10, onTouchListener);
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView.getItemData().getItemId() == i10) {
                    navigationBarItemView.setOnTouchListener(onTouchListener);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i10) {
        this.nhkrxQ = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingBottom(i10);
            }
        }
    }

    public void setItemPaddingTop(int i10) {
        this.kEFka3 = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingTop(i10);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.ytgMq = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.xnFvJEz = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i10);
                ColorStateList colorStateList = this.zigsCJW;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.cOkM2 = z10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActiveBoldEnabled(z10);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.bBHqyf = i10;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i10);
                ColorStateList colorStateList = this.zigsCJW;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.zigsCJW = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.xINpNt2d = i10;
    }

    public void setPresenter(NavigationBarPresenter navigationBarPresenter) {
        this.tEbMphw = navigationBarPresenter;
    }

    public void uTIfLNK0() {
        TransitionSet transitionSet;
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = this.vzUOf;
        if (n1vNRFSd == null || this.fdmP9GD == null) {
            return;
        }
        int size = n1vNRFSd.size();
        if (size != this.fdmP9GD.length) {
            zDWsfFRp();
            return;
        }
        int i10 = this.vskcqLTQ;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.vzUOf.getItem(i11);
            if (item.isChecked()) {
                this.vskcqLTQ = item.getItemId();
                this.pz7TsV = i11;
            }
        }
        if (i10 != this.vskcqLTQ && (transitionSet = this.njNibPNp) != null) {
            androidx.transition.RFQ3AA8.aXYSYCVY(this, transitionSet);
        }
        boolean zOZ7qYn = oZ7qYn(this.xINpNt2d, this.vzUOf.z3luKc().size());
        for (int i12 = 0; i12 < size; i12++) {
            this.tEbMphw.uTIfLNK0(true);
            this.fdmP9GD[i12].setLabelVisibilityMode(this.xINpNt2d);
            this.fdmP9GD[i12].setShifting(zOZ7qYn);
            this.fdmP9GD[i12].ivfTYNl((W7Cnq5) this.vzUOf.getItem(i12), 0);
            this.tEbMphw.uTIfLNK0(false);
        }
    }

    public void zDWsfFRp() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.fdmP9GD;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.gmzPK.eszJ2B0a(navigationBarItemView);
                    navigationBarItemView.oZ7qYn();
                }
            }
        }
        if (this.vzUOf.size() == 0) {
            this.vskcqLTQ = 0;
            this.pz7TsV = 0;
            this.fdmP9GD = null;
            return;
        }
        zPJpxWz();
        this.fdmP9GD = new NavigationBarItemView[this.vzUOf.size()];
        boolean zOZ7qYn = oZ7qYn(this.xINpNt2d, this.vzUOf.z3luKc().size());
        for (int i10 = 0; i10 < this.vzUOf.size(); i10++) {
            this.tEbMphw.uTIfLNK0(true);
            this.vzUOf.getItem(i10).setCheckable(true);
            this.tEbMphw.uTIfLNK0(false);
            NavigationBarItemView newItem = getNewItem();
            this.fdmP9GD[i10] = newItem;
            newItem.setIconTintList(this.dNE3s);
            newItem.setIconSize(this.i2VlO);
            newItem.setTextColor(this.ca3iT);
            newItem.setTextAppearanceInactive(this.bBHqyf);
            newItem.setTextAppearanceActive(this.xnFvJEz);
            newItem.setTextAppearanceActiveBoldEnabled(this.cOkM2);
            newItem.setTextColor(this.zigsCJW);
            int i11 = this.kEFka3;
            if (i11 != -1) {
                newItem.setItemPaddingTop(i11);
            }
            int i12 = this.nhkrxQ;
            if (i12 != -1) {
                newItem.setItemPaddingBottom(i12);
            }
            int i13 = this.gzG2nSGx;
            if (i13 != -1) {
                newItem.setActiveIndicatorLabelPadding(i13);
            }
            newItem.setActiveIndicatorWidth(this.lxTJQA);
            newItem.setActiveIndicatorHeight(this.c7YX1WU9);
            newItem.setActiveIndicatorMarginHorizontal(this.unpHX);
            newItem.setActiveIndicatorDrawable(osx7Pl0E());
            newItem.setActiveIndicatorResizeable(this.egwiL);
            newItem.setActiveIndicatorEnabled(this.aunfN);
            Drawable drawable = this.sRtu3PUY;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.lw3QOa);
            }
            newItem.setItemRippleColor(this.ytgMq);
            newItem.setShifting(zOZ7qYn);
            newItem.setLabelVisibilityMode(this.xINpNt2d);
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.vzUOf.getItem(i10);
            newItem.ivfTYNl(w7Cnq5, 0);
            newItem.setItemPosition(i10);
            int itemId = w7Cnq5.getItemId();
            newItem.setOnTouchListener((View.OnTouchListener) this.zYD7SXW6.get(itemId));
            newItem.setOnClickListener(this.vo5p9AUA);
            int i14 = this.vskcqLTQ;
            if (i14 != 0 && itemId == i14) {
                this.pz7TsV = i10;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.vzUOf.size() - 1, this.pz7TsV);
        this.pz7TsV = iMin;
        this.vzUOf.getItem(iMin).setChecked(true);
    }

    public final void zPJpxWz() {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.vzUOf.size(); i10++) {
            hashSet.add(Integer.valueOf(this.vzUOf.getItem(i10).getItemId()));
        }
        for (int i11 = 0; i11 < this.qLTwSRg.size(); i11++) {
            int iKeyAt = this.qLTwSRg.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.qLTwSRg.delete(iKeyAt);
            }
        }
    }
}
