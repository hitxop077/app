package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ButtonBarLayout extends LinearLayout {
    public int gmzPK;
    public boolean njNibPNp;
    public boolean vo5p9AUA;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = -1;
        int[] iArr = phbrmr.JQAVH.ButtonBarLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        B7egvu.ajI4U(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.njNibPNp = typedArrayObtainStyledAttributes.getBoolean(phbrmr.JQAVH.ButtonBarLayout_allowStacking, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.njNibPNp);
        }
    }

    private void setStacked(boolean z10) {
        if (this.vo5p9AUA != z10) {
            if (!z10 || this.njNibPNp) {
                this.vo5p9AUA = z10;
                setOrientation(z10 ? 1 : 0);
                setGravity(z10 ? 8388613 : 80);
                View viewFindViewById = findViewById(phbrmr.XbU7b.spacer);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z10 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    public final boolean aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public final int eszJ2B0a(int i10) {
        int childCount = getChildCount();
        while (i10 < childCount) {
            if (getChildAt(i10).getVisibility() == 0) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iMakeMeasureSpec;
        boolean z10;
        int size = View.MeasureSpec.getSize(i10);
        int paddingBottom = 0;
        if (this.njNibPNp) {
            if (size > this.gmzPK && aXYSYCVY()) {
                setStacked(false);
            }
            this.gmzPK = size;
        }
        if (aXYSYCVY() || View.MeasureSpec.getMode(i10) != 1073741824) {
            iMakeMeasureSpec = i10;
            z10 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z10 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i11);
        if (this.njNibPNp && !aXYSYCVY() && (getMeasuredWidthAndState() & p497q7.SFMiYa.QR_KEY_BLACK) == 16777216) {
            setStacked(true);
            z10 = true;
        }
        if (z10) {
            super.onMeasure(i10, i11);
        }
        int iEszJ2B0a = eszJ2B0a(0);
        if (iEszJ2B0a >= 0) {
            View childAt = getChildAt(iEszJ2B0a);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (aXYSYCVY()) {
                int iEszJ2B0a2 = eszJ2B0a(iEszJ2B0a + 1);
                if (iEszJ2B0a2 >= 0) {
                    paddingTop += getChildAt(iEszJ2B0a2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        if (B7egvu.eTQUrp(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i11 == 0) {
                super.onMeasure(i10, i11);
            }
        }
    }

    public void setAllowStacking(boolean z10) {
        if (this.njNibPNp != z10) {
            this.njNibPNp = z10;
            if (!z10 && aXYSYCVY()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
