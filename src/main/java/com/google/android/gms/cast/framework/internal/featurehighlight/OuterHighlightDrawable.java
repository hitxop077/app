package com.google.android.gms.cast.framework.internal.featurehighlight;

import an89d.U080F;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import dklu2j7.GMtmhHQ;
import n6gcj6.N1vNRFSd;
import n6gcj6.XbU7b;
import xg1i86h.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
class OuterHighlightDrawable extends Drawable {
    public final int aXYSYCVY;
    public float dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public float oZ7qYn;
    public final Paint osx7Pl0E;
    public float q1ORKN;
    public float qLLw0g;
    public float rjljd6i;
    public int uTIfLNK0;
    public float zPJpxWz;
    public final Rect zDWsfFRp = new Rect();
    public final Rect ivfTYNl = new Rect();

    public OuterHighlightDrawable(Context context) {
        Paint paint = new Paint();
        this.osx7Pl0E = paint;
        this.oZ7qYn = 1.0f;
        this.qLLw0g = 0.0f;
        this.q1ORKN = 0.0f;
        this.uTIfLNK0 = 244;
        if (U080F.dUI84()) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
            aXYSYCVY(LNd998w.mTWLV(typedValue.data, 244));
        } else {
            aXYSYCVY(context.getResources().getColor(N1vNRFSd.cast_libraries_material_featurehighlight_outer_highlight_default_color));
        }
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Resources resources = context.getResources();
        this.eszJ2B0a = resources.getDimensionPixelSize(XbU7b.cast_libraries_material_featurehighlight_center_threshold);
        this.aXYSYCVY = resources.getDimensionPixelSize(XbU7b.cast_libraries_material_featurehighlight_center_horizontal_offset);
        this.eLbhX59K = resources.getDimensionPixelSize(XbU7b.cast_libraries_material_featurehighlight_outer_padding);
    }

    public static final float ivfTYNl(float f10, float f11, Rect rect) {
        float f12 = rect.left;
        float f13 = rect.top;
        float f14 = rect.right;
        float f15 = rect.bottom;
        float fEszJ2B0a = GMtmhHQ.eszJ2B0a(f10, f11, f12, f13);
        float fEszJ2B0a2 = GMtmhHQ.eszJ2B0a(f10, f11, f14, f13);
        float fEszJ2B0a3 = GMtmhHQ.eszJ2B0a(f10, f11, f14, f15);
        float fEszJ2B0a4 = GMtmhHQ.eszJ2B0a(f10, f11, f12, f15);
        if (fEszJ2B0a <= fEszJ2B0a2 || fEszJ2B0a <= fEszJ2B0a3 || fEszJ2B0a <= fEszJ2B0a4) {
            if (fEszJ2B0a2 <= fEszJ2B0a3 || fEszJ2B0a2 <= fEszJ2B0a4) {
                fEszJ2B0a = fEszJ2B0a3 > fEszJ2B0a4 ? fEszJ2B0a3 : fEszJ2B0a4;
            } else {
                fEszJ2B0a = fEszJ2B0a2;
            }
        }
        return (float) Math.ceil(fEszJ2B0a);
    }

    public final void aXYSYCVY(int i10) {
        this.osx7Pl0E.setColor(i10);
        this.uTIfLNK0 = this.osx7Pl0E.getAlpha();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawCircle(this.rjljd6i + this.qLLw0g, this.zPJpxWz + this.q1ORKN, this.dUI84 * this.oZ7qYn, this.osx7Pl0E);
    }

    public final void eLbhX59K(Rect rect, Rect rect2) {
        this.zDWsfFRp.set(rect);
        this.ivfTYNl.set(rect2);
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterY = rect.exactCenterY();
        Rect bounds = getBounds();
        if (Math.min(fExactCenterY - bounds.top, bounds.bottom - fExactCenterY) < this.eszJ2B0a) {
            this.rjljd6i = fExactCenterX;
            this.zPJpxWz = fExactCenterY;
        } else {
            this.rjljd6i = fExactCenterX <= bounds.exactCenterX() ? rect2.exactCenterX() + this.aXYSYCVY : rect2.exactCenterX() - this.aXYSYCVY;
            fExactCenterY = rect2.exactCenterY();
            this.zPJpxWz = fExactCenterY;
        }
        this.dUI84 = this.eLbhX59K + Math.max(ivfTYNl(this.rjljd6i, fExactCenterY, rect), ivfTYNl(this.rjljd6i, this.zPJpxWz, rect2));
        invalidateSelf();
    }

    public final int eszJ2B0a() {
        return this.osx7Pl0E.getColor();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.osx7Pl0E.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.osx7Pl0E.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.osx7Pl0E.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setScale(float f10) {
        this.oZ7qYn = f10;
        invalidateSelf();
    }

    public void setTranslationX(float f10) {
        this.qLLw0g = f10;
        invalidateSelf();
    }

    public void setTranslationY(float f10) {
        this.q1ORKN = f10;
        invalidateSelf();
    }

    public final boolean zDWsfFRp(float f10, float f11) {
        return GMtmhHQ.eszJ2B0a(f10, f11, this.rjljd6i, this.zPJpxWz) < this.dUI84;
    }
}
