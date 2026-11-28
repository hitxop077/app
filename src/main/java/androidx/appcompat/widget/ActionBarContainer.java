package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ActionBarContainer extends FrameLayout {
    public boolean dNE3s;
    public Drawable fdmP9GD;
    public View gmzPK;
    public int i2VlO;
    public boolean njNibPNp;
    public boolean pz7TsV;
    public View vo5p9AUA;
    public Drawable vskcqLTQ;
    public Drawable xINpNt2d;
    public View zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void eszJ2B0a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public final boolean aXYSYCVY(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.xINpNt2d;
        if (drawable != null && drawable.isStateful()) {
            this.xINpNt2d.setState(getDrawableState());
        }
        Drawable drawable2 = this.fdmP9GD;
        if (drawable2 != null && drawable2.isStateful()) {
            this.fdmP9GD.setState(getDrawableState());
        }
        Drawable drawable3 = this.vskcqLTQ;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.vskcqLTQ.setState(getDrawableState());
    }

    public final int eszJ2B0a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public View getTabContainer() {
        return this.vo5p9AUA;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.xINpNt2d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.fdmP9GD;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.vskcqLTQ;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.gmzPK = findViewById(phbrmr.XbU7b.action_bar);
        this.zYD7SXW6 = findViewById(phbrmr.XbU7b.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.njNibPNp || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[PHI: r1
  0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.vo5p9AUA;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.pz7TsV) {
            Drawable drawable2 = this.vskcqLTQ;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.xINpNt2d != null) {
                if (this.gmzPK.getVisibility() == 0) {
                    this.xINpNt2d.setBounds(this.gmzPK.getLeft(), this.gmzPK.getTop(), this.gmzPK.getRight(), this.gmzPK.getBottom());
                } else {
                    View view2 = this.zYD7SXW6;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.xINpNt2d.setBounds(0, 0, 0, 0);
                    } else {
                        this.xINpNt2d.setBounds(this.zYD7SXW6.getLeft(), this.zYD7SXW6.getTop(), this.zYD7SXW6.getRight(), this.zYD7SXW6.getBottom());
                    }
                }
                z12 = true;
            }
            this.dNE3s = z13;
            if (!z13 || (drawable = this.fdmP9GD) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iEszJ2B0a;
        int i12;
        if (this.gmzPK == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.i2VlO) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.gmzPK == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.vo5p9AUA;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (aXYSYCVY(this.gmzPK)) {
            iEszJ2B0a = !aXYSYCVY(this.zYD7SXW6) ? eszJ2B0a(this.zYD7SXW6) : 0;
        } else {
            iEszJ2B0a = eszJ2B0a(this.gmzPK);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iEszJ2B0a + eszJ2B0a(this.vo5p9AUA), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : IntCompanionObject.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.xINpNt2d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.xINpNt2d);
        }
        this.xINpNt2d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.gmzPK;
            if (view != null) {
                this.xINpNt2d.setBounds(view.getLeft(), this.gmzPK.getTop(), this.gmzPK.getRight(), this.gmzPK.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.pz7TsV ? !(this.xINpNt2d != null || this.fdmP9GD != null) : this.vskcqLTQ == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        MY3jR.eszJ2B0a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.vskcqLTQ;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.vskcqLTQ);
        }
        this.vskcqLTQ = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.pz7TsV && (drawable2 = this.vskcqLTQ) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.pz7TsV ? !(this.xINpNt2d != null || this.fdmP9GD != null) : this.vskcqLTQ == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        MY3jR.eszJ2B0a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.fdmP9GD;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.fdmP9GD);
        }
        this.fdmP9GD = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.dNE3s && (drawable2 = this.fdmP9GD) != null) {
                drawable2.setBounds(this.vo5p9AUA.getLeft(), this.vo5p9AUA.getTop(), this.vo5p9AUA.getRight(), this.vo5p9AUA.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.pz7TsV ? !(this.xINpNt2d != null || this.fdmP9GD != null) : this.vskcqLTQ == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        MY3jR.eszJ2B0a(this);
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.vo5p9AUA;
        if (view != null) {
            removeView(view);
        }
        this.vo5p9AUA = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.njNibPNp = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.xINpNt2d;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.fdmP9GD;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.vskcqLTQ;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.xINpNt2d && !this.pz7TsV) {
            return true;
        }
        if (drawable == this.fdmP9GD && this.dNE3s) {
            return true;
        }
        return (drawable == this.vskcqLTQ && this.pz7TsV) || super.verifyDrawable(drawable);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new AAnYcst(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, phbrmr.JQAVH.ActionBar);
        this.xINpNt2d = typedArrayObtainStyledAttributes.getDrawable(phbrmr.JQAVH.ActionBar_background);
        this.fdmP9GD = typedArrayObtainStyledAttributes.getDrawable(phbrmr.JQAVH.ActionBar_backgroundStacked);
        this.i2VlO = typedArrayObtainStyledAttributes.getDimensionPixelSize(phbrmr.JQAVH.ActionBar_height, -1);
        boolean z10 = true;
        if (getId() == phbrmr.XbU7b.split_action_bar) {
            this.pz7TsV = true;
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getDrawable(phbrmr.JQAVH.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.pz7TsV ? this.xINpNt2d != null || this.fdmP9GD != null : this.vskcqLTQ != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
