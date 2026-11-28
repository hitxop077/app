package c97kw;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import phbrmr.HicDZW;
import phbrmr.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst extends Drawable {
    public static final float uTIfLNK0 = (float) Math.toRadians(45.0d);
    public float aXYSYCVY;
    public final Path dUI84;
    public float eLbhX59K;
    public final Paint eszJ2B0a;
    public float ivfTYNl;
    public final int oZ7qYn;
    public boolean osx7Pl0E;
    public int q1ORKN;
    public float qLLw0g;
    public boolean rjljd6i;
    public float zDWsfFRp;
    public float zPJpxWz;

    public AAnYcst(Context context) {
        Paint paint = new Paint();
        this.eszJ2B0a = paint;
        this.dUI84 = new Path();
        this.rjljd6i = false;
        this.q1ORKN = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, JQAVH.DrawerArrowToggle, phbrmr.MY3jR.drawerArrowStyle, HicDZW.Base_Widget_AppCompat_DrawerArrowToggle);
        eLbhX59K(typedArrayObtainStyledAttributes.getColor(JQAVH.DrawerArrowToggle_color, 0));
        aXYSYCVY(typedArrayObtainStyledAttributes.getDimension(JQAVH.DrawerArrowToggle_thickness, 0.0f));
        ivfTYNl(typedArrayObtainStyledAttributes.getBoolean(JQAVH.DrawerArrowToggle_spinBars, true));
        zDWsfFRp(Math.round(typedArrayObtainStyledAttributes.getDimension(JQAVH.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.oZ7qYn = typedArrayObtainStyledAttributes.getDimensionPixelSize(JQAVH.DrawerArrowToggle_drawableSize, 0);
        this.eLbhX59K = Math.round(typedArrayObtainStyledAttributes.getDimension(JQAVH.DrawerArrowToggle_barLength, 0.0f));
        this.aXYSYCVY = Math.round(typedArrayObtainStyledAttributes.getDimension(JQAVH.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.zDWsfFRp = typedArrayObtainStyledAttributes.getDimension(JQAVH.DrawerArrowToggle_arrowShaftLength, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float eszJ2B0a(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public void aXYSYCVY(float f10) {
        if (this.eszJ2B0a.getStrokeWidth() != f10) {
            this.eszJ2B0a.setStrokeWidth(f10);
            this.qLLw0g = (float) (((double) (f10 / 2.0f)) * Math.cos(uTIfLNK0));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.q1ORKN;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? kvnq9ju.MY3jR.osx7Pl0E(this) == 0 : kvnq9ju.MY3jR.osx7Pl0E(this) == 1))) {
            z10 = true;
        }
        float f10 = this.aXYSYCVY;
        float fEszJ2B0a = eszJ2B0a(this.eLbhX59K, (float) Math.sqrt(f10 * f10 * 2.0f), this.zPJpxWz);
        float fEszJ2B0a2 = eszJ2B0a(this.eLbhX59K, this.zDWsfFRp, this.zPJpxWz);
        float fRound = Math.round(eszJ2B0a(0.0f, this.qLLw0g, this.zPJpxWz));
        float fEszJ2B0a3 = eszJ2B0a(0.0f, uTIfLNK0, this.zPJpxWz);
        float fEszJ2B0a4 = eszJ2B0a(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.zPJpxWz);
        double d10 = fEszJ2B0a;
        double d11 = fEszJ2B0a3;
        boolean z11 = z10;
        float fRound2 = Math.round(Math.cos(d11) * d10);
        float fRound3 = Math.round(d10 * Math.sin(d11));
        this.dUI84.rewind();
        float fEszJ2B0a5 = eszJ2B0a(this.ivfTYNl + this.eszJ2B0a.getStrokeWidth(), -this.qLLw0g, this.zPJpxWz);
        float f11 = (-fEszJ2B0a2) / 2.0f;
        this.dUI84.moveTo(f11 + fRound, 0.0f);
        this.dUI84.rLineTo(fEszJ2B0a2 - (fRound * 2.0f), 0.0f);
        this.dUI84.moveTo(f11, fEszJ2B0a5);
        this.dUI84.rLineTo(fRound2, fRound3);
        this.dUI84.moveTo(f11, -fEszJ2B0a5);
        this.dUI84.rLineTo(fRound2, -fRound3);
        this.dUI84.close();
        canvas.save();
        float strokeWidth = this.eszJ2B0a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f12 = this.ivfTYNl;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (f12 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + f12);
        if (this.osx7Pl0E) {
            canvas.rotate(fEszJ2B0a4 * (this.rjljd6i ^ z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.dUI84, this.eszJ2B0a);
        canvas.restore();
    }

    public void eLbhX59K(int i10) {
        if (i10 != this.eszJ2B0a.getColor()) {
            this.eszJ2B0a.setColor(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.oZ7qYn;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.oZ7qYn;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void ivfTYNl(boolean z10) {
        if (this.osx7Pl0E != z10) {
            this.osx7Pl0E = z10;
            invalidateSelf();
        }
    }

    public void osx7Pl0E(boolean z10) {
        if (this.rjljd6i != z10) {
            this.rjljd6i = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.eszJ2B0a.getAlpha()) {
            this.eszJ2B0a.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.eszJ2B0a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f10) {
        if (this.zPJpxWz != f10) {
            this.zPJpxWz = f10;
            invalidateSelf();
        }
    }

    public void zDWsfFRp(float f10) {
        if (f10 != this.ivfTYNl) {
            this.ivfTYNl = f10;
            invalidateSelf();
        }
    }
}
