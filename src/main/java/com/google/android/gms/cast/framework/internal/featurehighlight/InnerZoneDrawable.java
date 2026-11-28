package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import n6gcj6.HicDZW;
import n6gcj6.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
class InnerZoneDrawable extends Drawable {
    public final Paint aXYSYCVY;
    public float dUI84;
    public final Rect eLbhX59K;
    public final Paint eszJ2B0a;
    public final int ivfTYNl;
    public float oZ7qYn;
    public float osx7Pl0E;
    public float qLLw0g;
    public float rjljd6i;
    public final int zDWsfFRp;
    public float zPJpxWz;

    public InnerZoneDrawable(Context context) {
        Paint paint = new Paint();
        this.eszJ2B0a = paint;
        Paint paint2 = new Paint();
        this.aXYSYCVY = paint2;
        this.eLbhX59K = new Rect();
        this.dUI84 = 1.0f;
        Resources resources = context.getResources();
        this.zDWsfFRp = resources.getDimensionPixelSize(XbU7b.cast_libraries_material_featurehighlight_inner_radius);
        this.ivfTYNl = resources.getInteger(HicDZW.cast_libraries_material_featurehighlight_pulse_base_alpha);
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint.setColor(-1);
        paint2.setColor(-1);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f10 = this.qLLw0g;
        if (f10 > 0.0f) {
            float f11 = this.osx7Pl0E;
            float f12 = this.zPJpxWz;
            this.aXYSYCVY.setAlpha((int) (this.ivfTYNl * f10));
            canvas.drawCircle(this.oZ7qYn, this.rjljd6i, f11 * f12, this.aXYSYCVY);
        }
        canvas.drawCircle(this.oZ7qYn, this.rjljd6i, this.osx7Pl0E * this.dUI84, this.eszJ2B0a);
    }

    public final void eszJ2B0a(Rect rect) {
        this.eLbhX59K.set(rect);
        this.oZ7qYn = this.eLbhX59K.exactCenterX();
        this.rjljd6i = this.eLbhX59K.exactCenterY();
        this.osx7Pl0E = Math.max(this.zDWsfFRp, Math.max(this.eLbhX59K.width() / 2.0f, this.eLbhX59K.height() / 2.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.eszJ2B0a.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.eszJ2B0a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setPulseAlpha(float f10) {
        this.qLLw0g = f10;
        invalidateSelf();
    }

    public void setPulseScale(float f10) {
        this.zPJpxWz = f10;
        invalidateSelf();
    }

    public void setScale(float f10) {
        this.dUI84 = f10;
        invalidateSelf();
    }
}
