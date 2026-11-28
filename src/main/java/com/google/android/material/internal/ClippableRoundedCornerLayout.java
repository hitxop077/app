package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ClippableRoundedCornerLayout extends FrameLayout {
    public Path njNibPNp;
    public float vo5p9AUA;

    public ClippableRoundedCornerLayout(Context context) {
        super(context);
    }

    public void aXYSYCVY(float f10, float f11, float f12, float f13, float f14) {
        zDWsfFRp(new RectF(f10, f11, f12, f13), f14);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.njNibPNp == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.njNibPNp);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public void eLbhX59K(Rect rect, float f10) {
        aXYSYCVY(rect.left, rect.top, rect.right, rect.bottom, f10);
    }

    public void eszJ2B0a() {
        this.njNibPNp = null;
        this.vo5p9AUA = 0.0f;
        invalidate();
    }

    public float getCornerRadius() {
        return this.vo5p9AUA;
    }

    public void ivfTYNl(float f10) {
        aXYSYCVY(getLeft(), getTop(), getRight(), getBottom(), f10);
    }

    public void zDWsfFRp(RectF rectF, float f10) {
        if (this.njNibPNp == null) {
            this.njNibPNp = new Path();
        }
        this.vo5p9AUA = f10;
        this.njNibPNp.reset();
        this.njNibPNp.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        this.njNibPNp.close();
        invalidate();
    }

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
