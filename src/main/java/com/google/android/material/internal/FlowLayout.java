package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B7egvu;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class FlowLayout extends ViewGroup {
    public boolean gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;
    public int zYD7SXW6;

    public FlowLayout(Context context) {
        this(context, null);
    }

    public static int eszJ2B0a(int i10, int i11, int i12) {
        if (i11 != Integer.MIN_VALUE) {
            return i11 != 1073741824 ? i12 : i10;
        }
        return Math.min(i12, i10);
    }

    public int aXYSYCVY(View view) {
        Object tag = view.getTag(g13xi.W7Cnq5.row_index_key);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    public boolean eLbhX59K() {
        return this.gmzPK;
    }

    public int getItemSpacing() {
        return this.vo5p9AUA;
    }

    public int getLineSpacing() {
        return this.njNibPNp;
    }

    public int getRowCount() {
        return this.zYD7SXW6;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iEszJ2B0a;
        int iAXYSYCVY;
        if (getChildCount() == 0) {
            this.zYD7SXW6 = 0;
            return;
        }
        this.zYD7SXW6 = 1;
        boolean z11 = B7egvu.mK94T(this) == 1;
        int paddingRight = z11 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z11 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i14 = (i12 - i10) - paddingLeft;
        int measuredWidth = paddingRight;
        int i15 = paddingTop;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(g13xi.W7Cnq5.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iAXYSYCVY = androidx.core.view.XR9Xco.aXYSYCVY(marginLayoutParams);
                    iEszJ2B0a = androidx.core.view.XR9Xco.eszJ2B0a(marginLayoutParams);
                } else {
                    iEszJ2B0a = 0;
                    iAXYSYCVY = 0;
                }
                int measuredWidth2 = measuredWidth + iAXYSYCVY + childAt.getMeasuredWidth();
                if (!this.gmzPK && measuredWidth2 > i14) {
                    i15 = this.njNibPNp + paddingTop;
                    this.zYD7SXW6++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(g13xi.W7Cnq5.row_index_key, Integer.valueOf(this.zYD7SXW6 - 1));
                int i17 = measuredWidth + iAXYSYCVY;
                int measuredWidth3 = childAt.getMeasuredWidth() + i17;
                int measuredHeight = childAt.getMeasuredHeight() + i15;
                if (z11) {
                    childAt.layout(i14 - measuredWidth3, i15, (i14 - measuredWidth) - iAXYSYCVY, measuredHeight);
                } else {
                    childAt.layout(i17, i15, measuredWidth3, measuredHeight);
                }
                measuredWidth += iAXYSYCVY + iEszJ2B0a + childAt.getMeasuredWidth() + this.vo5p9AUA;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i14 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : IntCompanionObject.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i14 - getPaddingRight();
        int i15 = paddingTop;
        int i16 = 0;
        for (int i17 = 0; i17 < getChildCount(); i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i10, i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i12 = marginLayoutParams.leftMargin;
                    i13 = marginLayoutParams.rightMargin;
                } else {
                    i12 = 0;
                    i13 = 0;
                }
                int i18 = paddingLeft2;
                if (paddingLeft2 + i12 + childAt.getMeasuredWidth() <= paddingRight || eLbhX59K()) {
                    paddingLeft = i18;
                } else {
                    paddingLeft = getPaddingLeft();
                    i15 = this.njNibPNp + paddingTop;
                }
                int measuredWidth = paddingLeft + i12 + childAt.getMeasuredWidth();
                int measuredHeight = i15 + childAt.getMeasuredHeight();
                if (measuredWidth > i16) {
                    i16 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i12 + i13 + childAt.getMeasuredWidth() + this.vo5p9AUA;
                if (i17 == getChildCount() - 1) {
                    i16 += i13;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(eszJ2B0a(size, mode, i16 + getPaddingRight()), eszJ2B0a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    public void setItemSpacing(int i10) {
        this.vo5p9AUA = i10;
    }

    public void setLineSpacing(int i10) {
        this.njNibPNp = i10;
    }

    public void setSingleLine(boolean z10) {
        this.gmzPK = z10;
    }

    public final void zDWsfFRp(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, g13xi.VVpVRy.FlowLayout, 0, 0);
        this.njNibPNp = typedArrayObtainStyledAttributes.getDimensionPixelSize(g13xi.VVpVRy.FlowLayout_lineSpacing, 0);
        this.vo5p9AUA = typedArrayObtainStyledAttributes.getDimensionPixelSize(g13xi.VVpVRy.FlowLayout_itemSpacing, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.gmzPK = false;
        zDWsfFRp(context, attributeSet);
    }
}
