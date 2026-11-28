package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {
    public boolean fdmP9GD;
    public final Rect gmzPK;
    public Drawable njNibPNp;
    public final Rect vo5p9AUA;
    public boolean xINpNt2d;
    public int zYD7SXW6;

    public ForegroundLinearLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            if (this.fdmP9GD) {
                this.fdmP9GD = false;
                Rect rect = this.vo5p9AUA;
                Rect rect2 = this.gmzPK;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.xINpNt2d) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.zYD7SXW6, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.njNibPNp;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.njNibPNp.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.njNibPNp;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.zYD7SXW6;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.fdmP9GD = z10 | this.fdmP9GD;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.fdmP9GD = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.njNibPNp;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.njNibPNp);
            }
            this.njNibPNp = drawable;
            this.fdmP9GD = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.zYD7SXW6 == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i10) {
        if (this.zYD7SXW6 != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.zYD7SXW6 = i10;
            if (i10 == 119 && this.njNibPNp != null) {
                this.njNibPNp.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.njNibPNp;
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vo5p9AUA = new Rect();
        this.gmzPK = new Rect();
        this.zYD7SXW6 = 119;
        this.xINpNt2d = true;
        this.fdmP9GD = false;
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context, attributeSet, g13xi.VVpVRy.ForegroundLinearLayout, i10, 0, new int[0]);
        this.zYD7SXW6 = typedArrayRjljd6i.getInt(g13xi.VVpVRy.ForegroundLinearLayout_android_foregroundGravity, this.zYD7SXW6);
        Drawable drawable = typedArrayRjljd6i.getDrawable(g13xi.VVpVRy.ForegroundLinearLayout_android_foreground);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.xINpNt2d = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.ForegroundLinearLayout_foregroundInsidePadding, true);
        typedArrayRjljd6i.recycle();
    }
}
