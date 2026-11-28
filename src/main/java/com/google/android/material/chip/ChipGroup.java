package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.FlowLayout;
import com.google.android.material.internal.IMpOqqn;
import g13xi.Bv3FS;
import g13xi.VVpVRy;
import java.util.List;
import java.util.Set;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ChipGroup extends FlowLayout {
    public static final int zigsCJW = Bv3FS.Widget_MaterialComponents_ChipGroup;
    public final int dNE3s;
    public int fdmP9GD;
    public final N1vNRFSd i2VlO;
    public final com.google.android.material.internal.MY3jR pz7TsV;
    public LNd998w vskcqLTQ;
    public int xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements LNd998w {
        public AAnYcst(RFQ3AA8 rfq3aa8) {
        }

        @Override // com.google.android.material.chip.ChipGroup.LNd998w
        public void eszJ2B0a(ChipGroup chipGroup, List list) {
            if (ChipGroup.this.pz7TsV.q1ORKN()) {
                ChipGroup.this.getCheckedChipId();
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void eszJ2B0a(ChipGroup chipGroup, List list);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements com.google.android.material.internal.MY3jR.AAnYcst {
        public MY3jR() {
        }

        @Override // com.google.android.material.internal.MY3jR.AAnYcst
        public void eszJ2B0a(Set set) {
            if (ChipGroup.this.vskcqLTQ != null) {
                LNd998w lNd998w = ChipGroup.this.vskcqLTQ;
                ChipGroup chipGroup = ChipGroup.this;
                lNd998w.eszJ2B0a(chipGroup, chipGroup.pz7TsV.zPJpxWz(ChipGroup.this));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroup.OnHierarchyChangeListener njNibPNp;

        public N1vNRFSd() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(B7egvu.qLLw0g());
                }
                ChipGroup.this.pz7TsV.ivfTYNl((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.njNibPNp;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            ChipGroup chipGroup = ChipGroup.this;
            if (view == chipGroup && (view2 instanceof Chip)) {
                chipGroup.pz7TsV.uYRSwDm((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.njNibPNp;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }

        public /* synthetic */ N1vNRFSd(ChipGroup chipGroup, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    public ChipGroup(Context context) {
        this(context, null);
    }

    private int getVisibleChipCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof Chip) && oZ7qYn(i11)) {
                i10++;
            }
        }
        return i10;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public int dUI84(View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if ((childAt instanceof Chip) && oZ7qYn(i11)) {
                if (((Chip) childAt) == view) {
                    return i10;
                }
                i10++;
            }
        }
        return -1;
    }

    @Override // com.google.android.material.internal.FlowLayout
    public boolean eLbhX59K() {
        return super.eLbhX59K();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.pz7TsV.qLLw0g();
    }

    public List<Integer> getCheckedChipIds() {
        return this.pz7TsV.zPJpxWz(this);
    }

    public int getChipSpacingHorizontal() {
        return this.xINpNt2d;
    }

    public int getChipSpacingVertical() {
        return this.fdmP9GD;
    }

    public final boolean oZ7qYn(int i10) {
        return getChildAt(i10).getVisibility() == 0;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.dNE3s;
        if (i10 != -1) {
            this.pz7TsV.osx7Pl0E(i10);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        LksRT6.iqeJCB(accessibilityNodeInfo).aB0u11(LksRT6.XbU7b.zDWsfFRp(getRowCount(), eLbhX59K() ? getVisibleChipCount() : -1, false, rjljd6i() ? 1 : 2));
    }

    public boolean rjljd6i() {
        return this.pz7TsV.q1ORKN();
    }

    public void setChipSpacing(int i10) {
        setChipSpacingHorizontal(i10);
        setChipSpacingVertical(i10);
    }

    public void setChipSpacingHorizontal(int i10) {
        if (this.xINpNt2d != i10) {
            this.xINpNt2d = i10;
            setItemSpacing(i10);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i10) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i10));
    }

    public void setChipSpacingResource(int i10) {
        setChipSpacing(getResources().getDimensionPixelOffset(i10));
    }

    public void setChipSpacingVertical(int i10) {
        if (this.fdmP9GD != i10) {
            this.fdmP9GD = i10;
            setLineSpacing(i10);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i10) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i10));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i10) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new AAnYcst(rfq3aa8));
        }
    }

    public void setOnCheckedStateChangeListener(LNd998w lNd998w) {
        this.vskcqLTQ = lNd998w;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.i2VlO.njNibPNp = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z10) {
        this.pz7TsV.mTWLV(z10);
    }

    @Deprecated
    public void setShowDividerHorizontal(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean z10) {
        super.setSingleLine(z10);
    }

    public void setSingleSelection(boolean z10) {
        this.pz7TsV.rJCQt16(z10);
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.chipGroupStyle);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setSingleLine(int i10) {
        setSingleLine(getResources().getBoolean(i10));
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChipGroup(Context context, AttributeSet attributeSet, int i10) {
        int i11 = zigsCJW;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        com.google.android.material.internal.MY3jR mY3jR = new com.google.android.material.internal.MY3jR();
        this.pz7TsV = mY3jR;
        N1vNRFSd n1vNRFSd = new N1vNRFSd(this, null);
        this.i2VlO = n1vNRFSd;
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(getContext(), attributeSet, VVpVRy.ChipGroup, i10, i11, new int[0]);
        int dimensionPixelOffset = typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.ChipGroup_chipSpacing, 0);
        setChipSpacingHorizontal(typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.ChipGroup_chipSpacingHorizontal, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.ChipGroup_chipSpacingVertical, dimensionPixelOffset));
        setSingleLine(typedArrayRjljd6i.getBoolean(VVpVRy.ChipGroup_singleLine, false));
        setSingleSelection(typedArrayRjljd6i.getBoolean(VVpVRy.ChipGroup_singleSelection, false));
        setSelectionRequired(typedArrayRjljd6i.getBoolean(VVpVRy.ChipGroup_selectionRequired, false));
        this.dNE3s = typedArrayRjljd6i.getResourceId(VVpVRy.ChipGroup_checkedChip, -1);
        typedArrayRjljd6i.recycle();
        mY3jR.yxejkub(new MY3jR());
        super.setOnHierarchyChangeListener(n1vNRFSd);
        B7egvu.aB0u11(this, 1);
    }
}
