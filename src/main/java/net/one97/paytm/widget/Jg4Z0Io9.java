package net.one97.paytm.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class Jg4Z0Io9 extends LinearLayout {
    public static final int[] fdmP9GD = {R.attr.divider, R.attr.showDividers, R.attr.dividerPadding};
    public int gmzPK;
    public Drawable njNibPNp;
    public int vo5p9AUA;
    public int xINpNt2d;
    public int zYD7SXW6;

    public Jg4Z0Io9(Context context, int i10) {
        super(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, fdmP9GD, i10, 0);
        setDividerDrawable(typedArrayObtainStyledAttributes.getDrawable(0));
        this.xINpNt2d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.zYD7SXW6 = typedArrayObtainStyledAttributes.getInteger(1, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void aXYSYCVY(Canvas canvas) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8 && ivfTYNl(i10)) {
                eLbhX59K(canvas, childAt.getTop() - ((LinearLayout.LayoutParams) childAt.getLayoutParams()).topMargin);
            }
        }
        if (ivfTYNl(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            eLbhX59K(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.gmzPK : childAt2.getBottom());
        }
    }

    public final void eLbhX59K(Canvas canvas, int i10) {
        this.njNibPNp.setBounds(getPaddingLeft() + this.xINpNt2d, i10, (getWidth() - getPaddingRight()) - this.xINpNt2d, this.gmzPK + i10);
        this.njNibPNp.draw(canvas);
    }

    public final void eszJ2B0a(Canvas canvas) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8 && ivfTYNl(i10)) {
                zDWsfFRp(canvas, childAt.getLeft() - ((LinearLayout.LayoutParams) childAt.getLayoutParams()).leftMargin);
            }
        }
        if (ivfTYNl(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            zDWsfFRp(canvas, childAt2 == null ? (getWidth() - getPaddingRight()) - this.vo5p9AUA : childAt2.getRight());
        }
    }

    public final boolean ivfTYNl(int i10) {
        if (i10 != 0 && i10 != getChildCount() && (this.zYD7SXW6 & 2) != 0) {
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                if (getChildAt(i11).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        int iIndexOfChild = indexOfChild(view);
        int orientation = getOrientation();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (ivfTYNl(iIndexOfChild)) {
            if (orientation == 1) {
                layoutParams.topMargin = this.gmzPK;
            } else {
                layoutParams.leftMargin = this.vo5p9AUA;
            }
        }
        int childCount = getChildCount();
        if (iIndexOfChild == childCount - 1 && ivfTYNl(childCount)) {
            if (orientation == 1) {
                layoutParams.bottomMargin = this.gmzPK;
            } else {
                layoutParams.rightMargin = this.vo5p9AUA;
            }
        }
        super.measureChildWithMargins(view, i10, i11, i12, i13);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.njNibPNp != null) {
            if (getOrientation() == 1) {
                aXYSYCVY(canvas);
            } else {
                eszJ2B0a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout
    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.njNibPNp) {
            return;
        }
        this.njNibPNp = drawable;
        if (drawable != null) {
            this.vo5p9AUA = drawable.getIntrinsicWidth();
            this.gmzPK = drawable.getIntrinsicHeight();
        } else {
            this.vo5p9AUA = 0;
            this.gmzPK = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public final void zDWsfFRp(Canvas canvas, int i10) {
        this.njNibPNp.setBounds(i10, getPaddingTop() + this.xINpNt2d, this.vo5p9AUA + i10, (getHeight() - getPaddingBottom()) - this.xINpNt2d);
        this.njNibPNp.draw(canvas);
    }
}
