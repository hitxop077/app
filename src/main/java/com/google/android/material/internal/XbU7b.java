package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b extends Drawable {
    public final Drawable aXYSYCVY;
    public final float[] eLbhX59K;
    public final Drawable eszJ2B0a;
    public float zDWsfFRp;

    public XbU7b(Drawable drawable, Drawable drawable2) {
        this.eszJ2B0a = drawable.getConstantState().newDrawable().mutate();
        Drawable drawableMutate = drawable2.getConstantState().newDrawable().mutate();
        this.aXYSYCVY = drawableMutate;
        drawableMutate.setAlpha(0);
        this.eLbhX59K = new float[2];
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.eszJ2B0a.draw(canvas);
        this.aXYSYCVY.draw(canvas);
    }

    public void eszJ2B0a(float f10) {
        if (this.zDWsfFRp != f10) {
            this.zDWsfFRp = f10;
            GU39Hcg.eszJ2B0a(f10, this.eLbhX59K);
            this.eszJ2B0a.setAlpha((int) (this.eLbhX59K[0] * 255.0f));
            this.aXYSYCVY.setAlpha((int) (this.eLbhX59K[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.eszJ2B0a.getIntrinsicHeight(), this.aXYSYCVY.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.eszJ2B0a.getIntrinsicWidth(), this.aXYSYCVY.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.eszJ2B0a.getMinimumHeight(), this.aXYSYCVY.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.eszJ2B0a.getMinimumWidth(), this.aXYSYCVY.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.eszJ2B0a.isStateful() || this.aXYSYCVY.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.zDWsfFRp <= 0.5f) {
            this.eszJ2B0a.setAlpha(i10);
            this.aXYSYCVY.setAlpha(0);
        } else {
            this.eszJ2B0a.setAlpha(0);
            this.aXYSYCVY.setAlpha(i10);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.eszJ2B0a.setBounds(i10, i11, i12, i13);
        this.aXYSYCVY.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.eszJ2B0a.setColorFilter(colorFilter);
        this.aXYSYCVY.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.eszJ2B0a.setState(iArr) || this.aXYSYCVY.setState(iArr);
    }
}
