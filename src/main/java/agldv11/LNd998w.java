package agldv11;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w extends Drawable {
    public final RectF eLbhX59K;
    public float eszJ2B0a;
    public float ivfTYNl;
    public ColorStateList oZ7qYn;
    public PorterDuffColorFilter rjljd6i;
    public final Rect zDWsfFRp;
    public ColorStateList zPJpxWz;
    public boolean osx7Pl0E = false;
    public boolean dUI84 = true;
    public PorterDuff.Mode qLLw0g = PorterDuff.Mode.SRC_IN;
    public final Paint aXYSYCVY = new Paint(5);

    public LNd998w(ColorStateList colorStateList, float f10) {
        this.eszJ2B0a = f10;
        ivfTYNl(colorStateList);
        this.eLbhX59K = new RectF();
        this.zDWsfFRp = new Rect();
    }

    public ColorStateList aXYSYCVY() {
        return this.oZ7qYn;
    }

    public void dUI84(float f10, boolean z10, boolean z11) {
        if (f10 == this.ivfTYNl && this.osx7Pl0E == z10 && this.dUI84 == z11) {
            return;
        }
        this.ivfTYNl = f10;
        this.osx7Pl0E = z10;
        this.dUI84 = z11;
        rjljd6i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.aXYSYCVY;
        if (this.rjljd6i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.rjljd6i);
            z10 = true;
        }
        RectF rectF = this.eLbhX59K;
        float f10 = this.eszJ2B0a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public float eLbhX59K() {
        return this.ivfTYNl;
    }

    public final PorterDuffColorFilter eszJ2B0a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.zDWsfFRp, this.eszJ2B0a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.zPJpxWz;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.oZ7qYn;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    public final void ivfTYNl(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.oZ7qYn = colorStateList;
        this.aXYSYCVY.setColor(colorStateList.getColorForState(getState(), this.oZ7qYn.getDefaultColor()));
    }

    public void oZ7qYn(float f10) {
        if (f10 == this.eszJ2B0a) {
            return;
        }
        this.eszJ2B0a = f10;
        rjljd6i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        rjljd6i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.oZ7qYn;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.aXYSYCVY.getColor();
        if (z10) {
            this.aXYSYCVY.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.zPJpxWz;
        if (colorStateList2 == null || (mode = this.qLLw0g) == null) {
            return z10;
        }
        this.rjljd6i = eszJ2B0a(colorStateList2, mode);
        return true;
    }

    public void osx7Pl0E(ColorStateList colorStateList) {
        ivfTYNl(colorStateList);
        invalidateSelf();
    }

    public final void rjljd6i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.eLbhX59K.set(rect.left, rect.top, rect.right, rect.bottom);
        this.zDWsfFRp.set(rect);
        if (this.osx7Pl0E) {
            this.zDWsfFRp.inset((int) Math.ceil(N1vNRFSd.eszJ2B0a(this.ivfTYNl, this.eszJ2B0a, this.dUI84)), (int) Math.ceil(N1vNRFSd.aXYSYCVY(this.ivfTYNl, this.eszJ2B0a, this.dUI84)));
            this.eLbhX59K.set(this.zDWsfFRp);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.aXYSYCVY.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.aXYSYCVY.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.zPJpxWz = colorStateList;
        this.rjljd6i = eszJ2B0a(colorStateList, this.qLLw0g);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.qLLw0g = mode;
        this.rjljd6i = eszJ2B0a(this.zPJpxWz, mode);
        invalidateSelf();
    }

    public float zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
