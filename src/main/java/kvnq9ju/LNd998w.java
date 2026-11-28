package kvnq9ju;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w extends Drawable {
    public int aXYSYCVY;
    public float dUI84;
    public final Bitmap eszJ2B0a;
    public final BitmapShader ivfTYNl;
    public int q1ORKN;
    public boolean qLLw0g;
    public int uTIfLNK0;
    public int eLbhX59K = 119;
    public final Paint zDWsfFRp = new Paint(3);
    public final Matrix osx7Pl0E = new Matrix();
    public final Rect oZ7qYn = new Rect();
    public final RectF rjljd6i = new RectF();
    public boolean zPJpxWz = true;

    public LNd998w(Resources resources, Bitmap bitmap) {
        this.aXYSYCVY = Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
        if (resources != null) {
            this.aXYSYCVY = resources.getDisplayMetrics().densityDpi;
        }
        this.eszJ2B0a = bitmap;
        if (bitmap != null) {
            eszJ2B0a();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.ivfTYNl = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.uTIfLNK0 = -1;
            this.q1ORKN = -1;
            this.ivfTYNl = null;
        }
    }

    public static boolean zDWsfFRp(float f10) {
        return f10 > 0.05f;
    }

    public float aXYSYCVY() {
        return this.dUI84;
    }

    public final void dUI84() {
        this.dUI84 = Math.min(this.uTIfLNK0, this.q1ORKN) / 2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.eszJ2B0a;
        if (bitmap == null) {
            return;
        }
        oZ7qYn();
        if (this.zDWsfFRp.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.oZ7qYn, this.zDWsfFRp);
            return;
        }
        RectF rectF = this.rjljd6i;
        float f10 = this.dUI84;
        canvas.drawRoundRect(rectF, f10, f10, this.zDWsfFRp);
    }

    public abstract void eLbhX59K(int i10, int i11, int i12, Rect rect, Rect rect2);

    public final void eszJ2B0a() {
        this.q1ORKN = this.eszJ2B0a.getScaledWidth(this.aXYSYCVY);
        this.uTIfLNK0 = this.eszJ2B0a.getScaledHeight(this.aXYSYCVY);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.zDWsfFRp.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.zDWsfFRp.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.uTIfLNK0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.q1ORKN;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.eLbhX59K != 119 || this.qLLw0g || (bitmap = this.eszJ2B0a) == null || bitmap.hasAlpha() || this.zDWsfFRp.getAlpha() < 255 || zDWsfFRp(this.dUI84)) ? -3 : -1;
    }

    public void ivfTYNl(boolean z10) {
        this.qLLw0g = z10;
        this.zPJpxWz = true;
        if (!z10) {
            osx7Pl0E(0.0f);
            return;
        }
        dUI84();
        this.zDWsfFRp.setShader(this.ivfTYNl);
        invalidateSelf();
    }

    public void oZ7qYn() {
        LNd998w lNd998w;
        if (this.zPJpxWz) {
            if (this.qLLw0g) {
                int iMin = Math.min(this.q1ORKN, this.uTIfLNK0);
                lNd998w = this;
                lNd998w.eLbhX59K(this.eLbhX59K, iMin, iMin, getBounds(), this.oZ7qYn);
                int iMin2 = Math.min(lNd998w.oZ7qYn.width(), lNd998w.oZ7qYn.height());
                lNd998w.oZ7qYn.inset(Math.max(0, (lNd998w.oZ7qYn.width() - iMin2) / 2), Math.max(0, (lNd998w.oZ7qYn.height() - iMin2) / 2));
                lNd998w.dUI84 = iMin2 * 0.5f;
            } else {
                lNd998w = this;
                lNd998w.eLbhX59K(lNd998w.eLbhX59K, lNd998w.q1ORKN, lNd998w.uTIfLNK0, getBounds(), lNd998w.oZ7qYn);
            }
            lNd998w.rjljd6i.set(lNd998w.oZ7qYn);
            if (lNd998w.ivfTYNl != null) {
                Matrix matrix = lNd998w.osx7Pl0E;
                RectF rectF = lNd998w.rjljd6i;
                matrix.setTranslate(rectF.left, rectF.top);
                lNd998w.osx7Pl0E.preScale(lNd998w.rjljd6i.width() / lNd998w.eszJ2B0a.getWidth(), lNd998w.rjljd6i.height() / lNd998w.eszJ2B0a.getHeight());
                lNd998w.ivfTYNl.setLocalMatrix(lNd998w.osx7Pl0E);
                lNd998w.zDWsfFRp.setShader(lNd998w.ivfTYNl);
            }
            lNd998w.zPJpxWz = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.qLLw0g) {
            dUI84();
        }
        this.zPJpxWz = true;
    }

    public void osx7Pl0E(float f10) {
        if (this.dUI84 == f10) {
            return;
        }
        this.qLLw0g = false;
        if (zDWsfFRp(f10)) {
            this.zDWsfFRp.setShader(this.ivfTYNl);
        } else {
            this.zDWsfFRp.setShader(null);
        }
        this.dUI84 = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.zDWsfFRp.getAlpha()) {
            this.zDWsfFRp.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.zDWsfFRp.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.zDWsfFRp.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.zDWsfFRp.setFilterBitmap(z10);
        invalidateSelf();
    }
}
